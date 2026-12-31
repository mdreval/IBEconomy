<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png" alt="IB Economy"></p>

## IB Economy 1.6.1

**English**

- **`config.yml` is about three times shorter.** The settings of 47 big features moved to their own files: `economy/`, `shops/`, `game/`, `land/`, `interface/`, `holograms/`, `cases/`, `clans/`, `admin/`. In `config.yml` each of them keeps its switch (`enabled`) and the path to its file. [What is where](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#settings-files) · [the full list](https://github.com/mdreval/IBEconomy/blob/main/docs/CONFIG.md#config-files)
- **Nothing to do when updating.** On the first start the plugin moves your settings by itself and checks that every value is the same. The old whole file stays in `backups/config/`.
- **The editor, the settings search, undo and the web panel work as before.** The search now names the file a setting is in.
- **Going back to 1.6.0?** Put the newest `config-v53-<date>.yml` from `backups/config/` in place of `config.yml`: 1.6.0 does not read the new files.
- **The boss's health bar shows its real health.** Quick hits were counted in full, though the game takes only a part of them, so the boss died too early. Damage and the shares of the prize are counted by the real loss too.
- **`/history` is easier to read.** Money that came in is green with +, money that left is red with −, in the window and in the chat. The hopper in the window filters: transfers, bank, shops, jobs and rewards, games, admin, taxes; or `/history shop`.
- **Fixed in `/history`:** sales, wages, prizes and winnings were shown in red like expenses; arena, duel, event and item move entries had `tx-event_prize` instead of a name.
- **Fixed in `/eco undo`:** the chat showed `%what%` instead of the number and the amount.
- **Language files are tidied up.** Repeated lines are gone in all 10 languages.

**Русский**

- **`config.yml` стал примерно втрое короче.** Настройки 47 больших функций переехали в свои файлы: `economy/`, `shops/`, `game/`, `land/`, `interface/`, `holograms/`, `cases/`, `clans/`, `admin/`. В `config.yml` от каждой остался выключатель (`enabled`) и путь к файлу. [Что где лежит](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#settings-files) · [полный список](https://github.com/mdreval/IBEconomy/blob/main/docs/CONFIG.ru.md#config-files)
- **При обновлении ничего делать не нужно.** При первом запуске плагин сам раскладывает ваши настройки и проверяет, что все значения остались прежними. Старый файл целиком лежит в `backups/config/`.
- **Редактор, поиск настроек, отмена и веб-панель работают как раньше.** Поиск теперь показывает, в каком файле настройка.
- **Возвращаетесь на 1.6.0?** Положите самый новый `config-v53-<дата>.yml` из `backups/config/` вместо `config.yml`: версия 1.6.0 новые файлы не читает.
- **Полоса босса показывает его настоящее здоровье.** Частые удары считались целиком, хотя игра засчитывает их не полностью, и босс умирал раньше времени. Урон и доли награды тоже считаются по настоящей убыли.
- **`/history` стало понятнее.** Пришедшие деньги зелёные с «+», ушедшие красные с «−», в окне и в чате. Воронка в окне — фильтр: переводы, банк, магазины, работа и награды, игры, админ, налоги; или `/history shop`.
- **Исправлено в `/history`:** продажи, зарплата, призы и выигрыши были красными, как траты; у арены, дуэлей, событий и переноса вещей вместо названия стояло `tx-event_prize`.
- **Исправлено в `/eco undo`:** в чате стояло `%what%` вместо номера и суммы.
- **Поправлены файлы локализации.** Убраны повторяющиеся строки на всех 10 языках.
