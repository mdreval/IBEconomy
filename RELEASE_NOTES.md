## IB Economy 1.1.0

**English**

Every new feature has its own section in `config.yml` with `enabled: true/false`. After the update the new sections are appended to the end of your `config.yml` automatically; your settings and comments are not touched.

Finance
- **Server treasury** (`treasury`, on): transfer tax, exchange fee, taxes, lottery and bounty fees, death losses and shop purchases go to the treasury instead of vanishing. `/treasury`, `/treasury give|take`.
- **Loans** (`loans`): `/loan take|repay`, interest, term, limits by bank level, minimum playtime, one-time overdue fine, transfer block and automatic collection while overdue; can be paid from the treasury.
- **Term deposits** (`term-deposits`): `/termdeposit open <plan> <amount>`, plans with days, interest and limits; early close returns the money without interest.
- **Wealth tax** (`wealth-tax`) and **inactivity tax** (`inactive-tax`) against inflation.
- **Undo** (`undo`, on): `/eco undo <id>`; every history line now starts with `#id`. A transfer is returned to the sender; an operation cannot be undone twice.
- **Economy statistics** (`stats`, on): `/eco stats [days]` and a Stats page in the web panel — total money, money created and removed by type, daily snapshots.

Game mechanics
- **Money loss on death** (`death-loss`): per map, PvP only or any death, to the killer, as a banknote or to the treasury.
- **Bounties** (`bounty`): `/bounty set <player> <amount>`, menu, expiry with refund.
- **Daily reward** (`daily`, on): `/daily` with a streak bonus and multipliers by permission.
- **Lottery** (`lottery`): tickets, a pot per map, automatic draws.
- **Coin flip** (`coinflip`, off by default): a challenge with clickable Accept/Deny.

Trade
- **Selling items** (`sell`): `/sell hand|all|<item>`, `/worth`; prices in `prices.yml` with their own prices per map; daily earning limit; no selling in creative.
- **Donation shop** (`donation-shop`): `/donateshop`, a menu from `shop.yml`, console commands after payment, once-only items.
- **Recurring payments** (`subscriptions`): charge players with a permission every N days — for example claim rent by the number of claims (PlaceholderAPI) or a VIP fee; commands on success and on failure.
- **Personal banknotes**: `/withdraw <amount> [currency] <player>` — only that player can cash it (`banknotes.personal`).
- **Physical coins** (`coins`, off by default): `/coins withdraw|deposit`, right-click to deposit, an issue ledger per map against duplicated coins.

Integrations and convenience
- **Clan or town bank** (`clans`): `/clanbank`, works with any clan plugin through PlaceholderAPI (SimpleClans, Towny...), optional member fee.
- **Discord bot commands** (`discord-bot`): `!balance` and `!top` through DiscordSRV.
- **NPCs and holograms**: `/ibe open <player> <top|history|bank|shop|command...>` from the console.
- **Map names per language**: `group-names: {survival_group: {en: Survival, ru: Выживание}}`.
- **Notifications** (`notifications`, on): ActionBar `+500$` and a coin sound on income.
- **Daily transfer limit** (`pay-limit`) per currency, bypass `ibeconomy.bypass.paylimit`.
- **Networks**: `network.run-global-tasks` — taxes, lottery and deposits run on one server only.

New placeholders: `treasury`, `loan_debt|due|overdue`, `terms_count|total`, `bounty`, `daily_streak|ready|next`, `lottery_pot|tickets|next`, `clan_name|balance`, `pay_left`. New permissions with defaults for players, OP and nobody — see the documentation; all admin permissions are part of `ibeconomy.admin`. All texts are translated into 10 languages.

**Русский**

У каждой новой функции свой раздел в `config.yml` со строкой `enabled: true/false`. После обновления новые разделы дописываются в конец вашего `config.yml` автоматически; ваши настройки и комментарии не трогаются.

Финансы
- **Казна сервера** (`treasury`, вкл.): налог с переводов, комиссия обмена, налоги, взносы лотереи и наград, потери при смерти и покупки в магазине идут в казну, а не исчезают. `/treasury`, `/treasury give|take`.
- **Кредиты** (`loans`): `/loan take|repay`, проценты, срок, лимит по уровню банка, минимум наигранного времени, разовый штраф за просрочку, запрет переводов и автосписание при просрочке; можно выдавать из казны.
- **Срочные вклады** (`term-deposits`): `/termdeposit open <план> <сумма>`, планы со сроком, процентом и лимитами; досрочное закрытие возвращает деньги без процентов.
- **Налог на богатство** (`wealth-tax`) и **налог за неактивность** (`inactive-tax`) против инфляции.
- **Отмена операций** (`undo`, вкл.): `/eco undo <номер>`; каждая строка истории теперь начинается с `#номера`. Перевод возвращается отправителю; дважды отменить нельзя.
- **Статистика экономики** (`stats`, вкл.): `/eco stats [дни]` и страница «Статистика» в веб-панели — сколько денег всего, сколько создано и изъято по типам, снимки по дням.

Игровые механики
- **Потеря денег при смерти** (`death-loss`): по картам, только PvP или любая смерть, убийце, чеком или в казну.
- **Награды за голову** (`bounty`): `/bounty set <игрок> <сумма>`, меню, истечение срока с возвратом.
- **Ежедневная награда** (`daily`, вкл.): `/daily` с бонусом за серию и множителями по правам.
- **Лотерея** (`lottery`): билеты, банк на каждой карте, автоматический розыгрыш.
- **Монетка** (`coinflip`, по умолчанию выкл.): вызов с кнопками «Принять/Отказать».

Торговля
- **Продажа предметов** (`sell`): `/sell hand|all|<предмет>`, `/worth`; цены в `prices.yml`, на картах можно свои; лимит заработка в сутки; в творческом режиме продавать нельзя.
- **Донат-магазин** (`donation-shop`): `/donateshop`, меню из `shop.yml`, команды консоли после оплаты, товары «один раз».
- **Регулярные платежи** (`subscriptions`): списание с игроков с правом раз в N дней — например, аренда привата по числу приватов (PlaceholderAPI) или взнос VIP; команды при успехе и при неуплате.
- **Именные чеки**: `/withdraw <сумма> [валюта] <игрок>` — обналичить может только этот игрок (`banknotes.personal`).
- **Физические монеты** (`coins`, по умолчанию выкл.): `/coins withdraw|deposit`, сдача ПКМ, учёт выпуска на каждой карте против дюпа.

Интеграции и удобство
- **Казна клана или города** (`clans`): `/clanbank`, работает с любым плагином кланов через PlaceholderAPI (SimpleClans, Towny...), взносы участников по желанию.
- **Команды бота Discord** (`discord-bot`): `!balance` и `!top` через DiscordSRV.
- **NPC и голограммы**: `/ibe open <игрок> <top|history|bank|shop|команда...>` из консоли.
- **Названия карт на разных языках**: `group-names: {survival_group: {en: Survival, ru: Выживание}}`.
- **Уведомления** (`notifications`, вкл.): ActionBar `+500$` и звук монетки при поступлении денег.
- **Лимит переводов в сутки** (`pay-limit`) по валютам, обход — `ibeconomy.bypass.paylimit`.
- **Сети серверов**: `network.run-global-tasks` — налоги, лотерея и вклады считаются только на одном сервере.

Новые плейсхолдеры: `treasury`, `loan_debt|due|overdue`, `terms_count|total`, `bounty`, `daily_streak|ready|next`, `lottery_pot|tickets|next`, `clan_name|balance`, `pay_left`. Новые права с правильными значениями по умолчанию для игроков, OP и «никому» — см. документацию; все админские права входят в `ibeconomy.admin`. Все тексты переведены на 10 языков.

## IB Economy 1.0.0

**English**

First release.

- Several currencies, each in its own file in `currencies/`, with its own command, limits, tax and cooldown.
- Balances per map (world groups) or one per server, chosen per currency.
- Vault and VaultUnlocked; market transfers are credited on the sender's map.
- Compatibility mode: `economy-provider: ibeconomy | auto | CMI | Essentials | ...`.
- Playtime reward, bank with levels and interest, banknotes, currency exchange, shared accounts.
- Pay confirmation, `/pay *`, payment requests with clickable buttons, menus for top, bank, history and admins.
- Anomaly protection with optional freeze, CSV backups and restore, Discord webhook, read-only web panel.
- Import from EasyEco, EssentialsX, PlayerPoints and any Vault economy.
- 10 languages; per-player language from the game client.
- Server networks (BungeeCord, Velocity, Waterfall): `network.enabled: true` + shared MySQL, sync through the database or Redis. Off by default.
- Playtime reward per map: `disabled-maps` and `maps` for each reward.
- Balanced economy: modest bank interest by default, no interest for AFK players, and alt protection (`pay.min-playtime-minutes`: money can be given away only after an hour of play).
- Money stays on its map: banknotes can be cashed in only on the map where they were written (`banknotes.same-map-only`).
- Spigot, Bukkit, Paper, Purpur, Folia, Youer. Minecraft 1.21.x and 26.x (every build is started on Paper 1.21.11 and the latest Paper 26.x in GitHub Actions). Java 21+.

**Русский**

Первый выпуск.

- Несколько валют, каждая в своём файле в `currencies/`, со своей командой, лимитами, налогом и задержкой.
- Балансы по картам (группам миров) или один на сервер — выбирается для каждой валюты.
- Vault и VaultUnlocked; переводы через рынок зачисляются на карту отправителя.
- Режим совместимости: `economy-provider: ibeconomy | auto | CMI | Essentials | ...`.
- Награда за время в игре, банк с уровнями и процентами, чеки, обмен валют, общие счета.
- Подтверждение перевода, `/pay *`, запросы оплаты с кнопками, меню топа, банка, истории и админа.
- Защита от аномалий с заморозкой, резервные копии CSV и восстановление, Discord webhook, веб-панель для просмотра.
- Импорт из EasyEco, EssentialsX, PlayerPoints и любой экономики Vault.
- 10 языков; язык каждого игрока по его клиенту.
- Сети серверов (BungeeCord, Velocity, Waterfall): `network.enabled: true` + общий MySQL, синхронизация через базу или Redis. По умолчанию выключено.
- Награда за онлайн по картам: `disabled-maps` и `maps` у каждой награды.
- Сбалансированная экономика: скромные проценты банка по умолчанию, AFK-игрокам проценты не идут, защита от твинков (`pay.min-playtime-minutes`: отдавать деньги можно только после часа игры).
- Деньги не уходят со своей карты: чек обналичивается только на той карте, где выписан (`banknotes.same-map-only`).
- Spigot, Bukkit, Paper, Purpur, Folia, Youer. Minecraft 1.21.x и 26.x (каждая сборка запускается на Paper 1.21.11 и последнем Paper 26.x в GitHub Actions). Java 21+.
