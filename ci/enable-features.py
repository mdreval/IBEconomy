#!/usr/bin/env python3
"""Включить все функции 1.1 в config.yml для проверки в CI. / Turn on every 1.1 feature in config.yml for the CI check.

ci/enable-features.py <config.yml>   (файл меняется на месте / the file is changed in place)
"""
import re
import sys

FEATURES = {"treasury", "wealth-tax", "inactive-tax", "loans", "term-deposits", "undo", "stats", "death-loss", "bounty", "daily",
            "lottery", "coinflip", "sell", "donation-shop", "subscriptions", "coins", "clans", "discord-bot", "notifications", "pay-limit",
            "donations", "pay-menu", "trade", "signs", "holograms", "public-top"}

path = sys.argv[1]
lines = open(path, encoding="utf-8").read().split("\n")
section = None
for i, line in enumerate(lines):
    top = re.match(r"^([A-Za-z0-9_-]+):", line)
    if top:
        section = top.group(1)
    elif section in FEATURES and line.strip() == "enabled: false" and line.startswith("  ") and not line.startswith("   "):
        lines[i] = "  enabled: true"
open(path, "w", encoding="utf-8").write("\n".join(lines))
print("Enabled:", ", ".join(sorted(FEATURES)))
