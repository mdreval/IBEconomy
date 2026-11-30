"""Конфиг для проверки сетевого режима в GitHub Actions (MySQL и Redis из services).
Config for the network mode check in GitHub Actions (MySQL and Redis from services).

python3 ci/network-config.py <source config.yml> <target config.yml> <database|redis>
"""
import sys

import yaml

source, target, sync = sys.argv[1], sys.argv[2], sys.argv[3]
with open(source, encoding="utf-8") as handle:
    config = yaml.safe_load(handle)
config["storage"]["type"] = "mysql"
config["storage"]["mysql"].update({"host": "127.0.0.1", "port": 3306, "database": "ibe", "user": "root", "password": "root",
                                   "parameters": "useSSL=false&allowPublicKeyRetrieval=true&characterEncoding=utf8"})
config["network"].update({"enabled": True, "server-name": "ci-1", "sync": sync})
config["network"]["redis"].update({"host": "127.0.0.1", "port": 6379})
with open(target, "w", encoding="utf-8") as handle:
    yaml.safe_dump(config, handle, allow_unicode=True, sort_keys=False)
