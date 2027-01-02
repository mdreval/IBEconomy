#!/usr/bin/env python3
"""
Собирает страницу для Hangar из README.md: те же ссылки на языки, та же таблица функций, команды, права и плейсхолдеры.
Builds the Hangar page out of README.md: the same language links, the same table of features, commands, permissions, placeholders.

  python3 ci/hangar_page.py            записать docs/HANGAR.md / write docs/HANGAR.md

ci/hangar.py делает то же самое сам при каждой публикации, поэтому страница всегда как README.
ci/hangar.py does the same by itself on every publication, so the page always follows README.
"""
import os
import re

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REPOSITORY = "https://github.com/mdreval/IBEconomy"
FILES = REPOSITORY + "/blob/main/"
IMAGES = "https://raw.githubusercontent.com/mdreval/IBEconomy/main/"
LIMIT = 75000  # столько берёт Hangar / as much as Hangar takes
# Открыты сразу, остальные под спойлером. / Open at once, the others are under a spoiler.
FIRST = ("1.6.0-arena.png", "1.5.4-shop.png", "1.5.6-editor.png")
MORE = ("1.6.0-duels.png", "1.6.0-airdrop-trader.png", "1.6.0-boss.png", "1.5.3-clan-menu.png", "1.5.0-market-orders-shops.png",
        "1.5.4-map-menus.png", "1.5.8-moving.png", "1.6.0-battle-items.png", "1.6.0-courier.png", "1.5.6-tops.png", "1.4.8-traders.png")
# Только для GitHub. / For GitHub only.
SKIP = re.compile(r"/mapevents tp |\.teleport`|[Vv]ape")


def sections():
    with open(os.path.join(ROOT, "README.md"), encoding="utf-8") as file:
        parts = re.split(r"(?m)^(?=## )", file.read())
    found = {"": parts[0]}
    for part in parts[1:]:
        title, _, text = part.partition("\n")
        found[title[3:].strip()] = text.strip()
    return found


def absolute(text):
    """Ссылки README ведут внутрь репозитория, здесь они нужны целиком. / README links are relative, here they must be whole."""
    text = re.sub(r'(src|href)="(docs/images/[^"]+)"', r'\1="' + IMAGES + r'\2"', text)
    text = re.sub(r"\]\((docs/images/[^)]+)\)", "](" + IMAGES + r"\1)", text)
    text = re.sub(r'href="(?!https?:|#|mailto:)([^"]+)"', 'href="' + FILES + r'\1"', text)
    return re.sub(r"\]\((?!https?:|#|mailto:)([^)\s]+)\)", "](" + FILES + r"\1)", text)


def clean(text):
    return "\n".join(line for line in text.split("\n") if not SKIP.search(line))


def pictures(text, names, width):
    rows = []
    for name in names:
        row = re.search(r'<img src="([^"]*/%s)"[^>]*></a><br><sub>(.*?)</sub>' % re.escape(name), text)
        if row is None:
            raise SystemExit("::error::README.md has no picture " + name)
        rows.append('<p align="center"><img src="%s" alt="" width="%d"><br><sub>%s</sub></p>' % (IMAGES + row.group(1), width, row.group(2)))
    return "\n".join(rows)


def intro(parts):
    """Начало README без мелких картинок: баннер, языки, гайды, сайты, описание. / The top of README without small pictures."""
    top = parts[""]
    top = re.sub(r'<p align="center">\s*<a href="docs/images/screenshots/.*?</p>\n*', "", top, flags=re.S)
    top = re.sub(r' · <a href="https://hangar\.papermc\.io/[^"]*"><b>Hangar</b></a>', "", top)
    return absolute(top).strip()


def features(parts):
    return "## Features\n\n" + absolute(clean(parts["Features"]))


def build():
    parts = sections()
    shots = parts["Screenshots"]
    page = [intro(parts), features(parts),
            "## Screenshots\n\n%s\n\n<details>\n<summary><b>Show more screenshots</b></summary>\n\n%s\n\n</details>\n\n[All screenshots](%s#screenshots)"
            % (pictures(shots, FIRST, 760), pictures(shots, MORE, 700), REPOSITORY)]
    for name in ("Requirements", "Installation", "Moving from another plugin"):
        page.append("## %s\n\n%s" % (name, absolute(clean(parts[name]))))
    ending = "## License\n\n" + absolute(parts["License"]) + "\n\nFound a bug or have an idea? [Open an issue](" + REPOSITORY + "/issues)."
    lists = [("Commands", "commands"), ("Permissions", "permissions"), ("Placeholders (PlaceholderAPI)", "placeholders-placeholderapi")]
    links = ["## %s\n\n[The whole list is on GitHub](%s#%s)" % (name, REPOSITORY, anchor) for name, anchor in lists]
    done = []
    for index, (name, _) in enumerate(lists):
        whole = "## %s\n\n%s" % (name, absolute(clean(parts[name])))
        whole = re.sub(r" \(1\.(?:[0-5]\.\d+|6\.[01])\)", "", whole)  # старые пометки версий — место для списков / old version marks — room for the lists
        # не влезает — вместо списка ссылка / doesn't fit — a link instead of the list
        if len("\n\n".join(page + done + [whole] + links[index + 1:] + [ending])) > LIMIT - 500:
            whole = links[index]
        done.append(whole)
    return "\n\n".join(page + done + [ending]) + "\n"


def about():
    """Что это за плагин — под списком изменений каждой версии. / What the plugin is — under the changes of every version."""
    parts = sections()
    top = re.sub(r'^<p align="center"><img [^\n]*\n+', "", intro(parts))
    top = re.sub(r"(?m)^# IB Economy$", "## What is IB Economy", top)
    return "---\n\n%s\n\n<details>\n<summary><b>All features</b></summary>\n\n%s\n\n</details>" % (
        top, features(parts).replace("## Features\n\n", "", 1))


if __name__ == "__main__":
    text = build()
    with open(os.path.join(ROOT, "docs", "HANGAR.md"), "w", encoding="utf-8", newline="\n") as file:
        file.write(text)
    print("docs/HANGAR.md: %d of %d characters" % (len(text), LIMIT))
