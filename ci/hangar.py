#!/usr/bin/env python3
"""
Выкладывает готовый jar из релиза GitHub на Hangar и обновляет там описание плагина.
Publishes the jar of a GitHub release to Hangar and updates the plugin's page there.

  python3 ci/hangar.py <проект/project> <версия/version> <jar> <изменения/changelog.md> <страница/page.md>

Вместо jar можно поставить "-": тогда обновится только страница. / Put "-" instead of the jar to update only the page.
Ключ берётся только из переменной HANGAR_API_TOKEN. / The key is read only from the HANGAR_API_TOKEN variable.
"""
import json
import os
import sys
import urllib.error
import urllib.parse
import urllib.request
import uuid

import hangar_page

API = os.environ.get("HANGAR_API", "https://hangar.papermc.io/api/v1")
AGENT = "IBEconomy-release (https://github.com/mdreval/IBEconomy)"
CHANNEL = "Release"
MINECRAFT = ("1.21", "26")
MAX_TEXT = hangar_page.LIMIT


def call(method, path, body=None, kind="application/json", token=None, missing_ok=False):
    request = urllib.request.Request(API + path, data=body, method=method)
    request.add_header("User-Agent", AGENT)
    if body is not None:
        request.add_header("Content-Type", kind)
    if token:
        request.add_header("Authorization", "HangarAuth " + token)
    try:
        with urllib.request.urlopen(request, timeout=120) as response:
            return response.read().decode("utf-8")
    except urllib.error.HTTPError as error:
        if missing_ok and error.code == 404:
            return None
        text = error.read().decode("utf-8", "replace")[:1000]
        # без адреса: в нём может быть ключ / no address here: it may hold the key
        sys.exit("::error::Hangar: %s, %s: %s" % (error.code, path.split("?")[0], " ".join(text.split())))
    except urllib.error.URLError as error:
        sys.exit("::error::Hangar does not answer: %s" % error.reason)


def minecraft_versions():
    """Все 1.21.x и 26.x, которые знает Hangar. / Every 1.21.x and 26.x that Hangar knows."""
    found = []
    for group in json.loads(call("GET", "/platforms/PAPER/versions")):
        for version in group["subVersions"] or [group["version"]]:
            if any(version == base or version.startswith(base + ".") for base in MINECRAFT):
                found.append(version)
    if not found:
        sys.exit("::error::Hangar returned no Minecraft versions")
    return found


def read(path):
    with open(path, encoding="utf-8") as file:
        text = file.read().strip()
    return fits(path, text)


def fits(path, text):
    if len(text) > MAX_TEXT:
        sys.exit("::error::%s: %d characters, Hangar takes at most %d" % (path, len(text), MAX_TEXT))
    return text


def multipart(info, jar):
    edge = "ibe" + uuid.uuid4().hex
    with open(jar, "rb") as file:
        data = file.read()
    head = ('--%s\r\nContent-Disposition: form-data; name="versionUpload"\r\nContent-Type: application/json\r\n\r\n%s\r\n'
            '--%s\r\nContent-Disposition: form-data; name="files"; filename="%s"\r\nContent-Type: application/octet-stream\r\n\r\n'
            % (edge, json.dumps(info), edge, os.path.basename(jar)))
    return head.encode("utf-8") + data + ("\r\n--%s--\r\n" % edge).encode("utf-8"), "multipart/form-data; boundary=" + edge


def main():
    project, version, jar, changelog, page = sys.argv[1:6]
    key = os.environ.get("HANGAR_API_TOKEN", "").strip()
    if not key:
        print("::warning::HANGAR_API_TOKEN is not set, nothing was sent to Hangar")
        return
    # страница берётся из README, файл page — её копия в репозитории / the page comes from README, the page file is its copy
    page_text = fits(page, hangar_page.build())
    where = "/projects/" + urllib.parse.quote(project)
    token = json.loads(call("POST", "/authenticate?apiKey=" + urllib.parse.quote(key), b""))["token"]
    print("::add-mask::" + token)

    if jar != "-":
        if call("GET", where + "/versions/" + urllib.parse.quote(version), token=token, missing_ok=True) is not None:
            print("Hangar already has %s, the jar was not sent again" % version)
        else:
            info = {
                "version": version,
                "channel": CHANNEL,
                "description": fits(changelog, read(changelog) + "\n\n" + hangar_page.about()),
                "files": [{"platforms": ["PAPER"], "externalUrl": None}],
                "platformDependencies": {"PAPER": minecraft_versions()},
                "pluginDependencies": {},
            }
            body, kind = multipart(info, jar)
            print("Published: " + json.loads(call("POST", where + "/upload", body, kind, token))["url"])

    call("PATCH", "/pages/editmain/" + urllib.parse.quote(project), json.dumps({"content": page_text}).encode("utf-8"), token=token)
    print("The page is updated from README.md")


main()
