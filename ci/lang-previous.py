"""Собрать src/main/resources/lang-previous.yml: хеши прежних текстов плагина. Запускать перед релизом, если менялись старые тексты.
Build src/main/resources/lang-previous.yml: hashes of the plugin's former texts. Run before a release when old texts were changed.

python3 ci/lang-previous.py <folder with released jars>   (IBEconomy-1.0.0.jar, ...; the current version is skipped)
"""
import glob
import os
import re
import sys
import zipfile

import yaml

ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..")
LANG = os.path.join(ROOT, "src/main/resources/lang")
VERSION = re.search(r"^version=(\S+)", open(os.path.join(ROOT, "gradle.properties"), encoding="utf-8").read(), re.M)[1]


def java_hash(text):
    value = 0
    raw = text.encode("utf-16-be")
    for i in range(0, len(raw), 2):
        value = (31 * value + (raw[i] << 8 | raw[i + 1])) & 0xFFFFFFFF
    return value - (1 << 32) if value >= 1 << 31 else value


jars = [jar for jar in glob.glob(os.path.join(sys.argv[1], "IBEconomy-*.jar")) if f"-{VERSION}.jar" not in jar]
test_file = os.path.join(sys.argv[1], "test-texts.yml")
tests = yaml.safe_load(open(test_file, encoding="utf-8")) if os.path.isfile(test_file) else {}
out = ["# Не редактировать: хеши прежних текстов плагина (ci/lang-previous.py). / Do not edit: hashes of former plugin texts."]
for name in sorted(os.listdir(LANG)):
    now = yaml.safe_load(open(os.path.join(LANG, name), encoding="utf-8"))
    old = {}
    for jar in jars:
        with zipfile.ZipFile(jar) as archive:
            if f"lang/{name}" not in archive.namelist():
                continue
            for key, text in yaml.safe_load(archive.read(f"lang/{name}")).items():
                if key in now and isinstance(text, str) and text != now[key]:
                    old.setdefault(key, set()).add(java_hash(text))
    # тексты пробных сборок, которых не было в релизах / texts of test builds that were never released
    for key, texts in tests.get(name[:-4], {}).items():
        for text in texts:
            if key in now and text != now[key]:
                old.setdefault(key, set()).add(java_hash(text))
    out.append(name[:-4] + ":")
    out += [f"  {key}: {sorted(hashes)}" for key, hashes in sorted(old.items())]
    print(name, len(old))
open(os.path.join(ROOT, "src/main/resources/lang-previous.yml"), "w", encoding="utf-8").write("\n".join(out) + "\n")
