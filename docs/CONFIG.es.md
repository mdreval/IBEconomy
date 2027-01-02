# IB Economy — guía de configuración

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · **Español** · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Cada ajuste del plugin, sección por sección, con palabras sencillas. Volver al [README](README.es.md).

## Contenido

- [Antes de empezar](#before-you-start)
- [Archivos del plugin](#files-of-the-plugin)
- [Lo básico: idioma, quién guarda el dinero, mapas, almacenamiento](#basics)
- [Transferencias, top, recompensas](#transfers-top-rewards)
- [Billetes, banco, cambio](#banknotes-bank-exchange)
- [Discord, copias, menú de admin, cuentas compartidas, protección, panel web](#service)
- [Tesoro e impuestos](#treasury-and-taxes)
- [Préstamos, depósitos a plazo, deshacer, estadísticas](#loans-deposits-undo-stats)
- [Pérdida al morir, recompensas por cabeza, diaria, lotería, cara o cruz](#pvp-and-games)
- [Venta, tienda de donaciones, suscripciones, monedas, clanes](#selling-and-shops)
- [Bot de Discord, avisos, límites, donaciones, menú de pago, intercambio](#bot-notifications-trade)
- [Carteles, hologramas, top público, bienvenida, actualizaciones](#signs-holograms-greeting)
- [Nombres de comandos](#command-names)
- [Temporadas, dinero entre mapas, tienda de regiones](#seasons-maps-realty)
- [Ganancias y minas](#earnings-and-mines)
- [Impuesto sobre ingresos, metas, referidos, seguro, préstamos entre jugadores, protección contra multicuentas, códigos promo, Bedrock](#more-features)
- [Premios del top](#top-rewards)
- [Protecciones por bloque](#block-privates)
- [Comerciantes (NPC)](#traders)
- [Cajas](#cases)
- [Casino](#casino)
- [Subasta y correo](#auction)
- [Misiones](#quests)
- [Pase de temporada](#season-pass)
- [Eventos económicos](#economy-events)
- [Menú principal](#main-menu)
- [Nuevo en 1.5.0: pedidos, bolsa, tiendas, cofre vendedor, comandos de pago, votos](#v150)
- [Novedades de 1.5.4: ajustes en archivos aparte](#v154)
- [Promociones de la tienda y precios de /sell](#promotions)
- [Archivos de monedas](#currency-files)
- [shops/prices.yml y shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Antes de empezar

- Los ajustes comunes y los interruptores de todas las funciones están en `plugins/IBEconomy/config.yml`. Los ajustes de las funciones grandes están en sus archivos: [lista](#config-files). Ábrelos con cualquier editor de texto (Notepad++, VS Code) y guarda en UTF-8.
- Tras editar escribe `/ibe reload` (o reinicia el servidor). Los ajustes de red y los nombres de comandos necesitan reinicio.
- **Reglas de YAML.** Sangría solo con espacios, nunca tabulaciones; mantén la sangría de las líneas vecinas. El texto con caracteres especiales va entre comillas: `name: "&6Moneda"`. Una lista es `[a, b, c]` o un `- elemento` por línea. `{}` y `[]` significan «vacío».
- **Mapas.** Muchos ajustes aceptan un mapa. Puedes escribir el grupo (`survival_group`), el nombre corto (`survival`) o cualquier mundo de ese mapa.
- **Moneda.** `currency: ""` es la moneda principal (normalmente dólares). Si no, escribe el id de la moneda: el nombre del archivo en `currencies/` (`rubies`).
- **Colores.** `&a`, `&6`, `&l`, etc. funcionan en nombres y textos.
- **Cualquier función se puede apagar** con `enabled: false` en su sección.
- **Las actualizaciones arreglan el archivo solas.** Si borras una sección entera por error, vuelve con los valores por defecto al final del archivo en el siguiente arranque. Los mapas de protecciones, tipos de bloque, efectos y monedas propias que borres no vuelven: es tu decisión.
- `config-version` arriba es la versión del archivo. No la cambies: el plugin la usa para hacer actualizaciones únicas (por ejemplo, añadir ajustes nuevos una vez).
- ¿Quieres devolver una sección a sus valores por defecto? Borra su archivo (por ejemplo `economy/bank.yml`) y reinicia: se crea uno nuevo con valores por defecto y comentarios. Si desaparece el propio `config.yml`, el plugin lo recupera de la última copia buena en `backups/config/`.

<a id="files-of-the-plugin"></a>
## Archivos del plugin

| Archivo | Qué es |
|---|---|
| `config.yml` | Ajustes comunes, funciones pequeñas, interruptores de todas las funciones. |
| `currencies/*.yml` | Un archivo por moneda: `dollars.yml`, `rubies.yml`. Ver [Archivos de monedas](#currency-files). |
| `lang/*.yml` | Todos los mensajes en 10 idiomas. Cualquier texto se puede editar; las líneas que faltan se añaden al arrancar. |
| `shops/prices.yml` | Precios para `/sell` y los carteles `[SellAll]`. |
| `shops/shop.yml` | Artículos de la tienda de donaciones `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Minas, hologramas y metas del servidor creados en el juego. Puedes editarlos y hacer `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Plantillas de hologramas (textos, colores, animaciones) · comerciantes, sus artículos y plantillas. `traders-state.yml` guarda las existencias. Plantillas: `shops/traders-templates.yml`, comerciantes colocados: `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Plantillas de cajas (premios, precios, rangos, tótems mágicos) · cajas colocadas. |
| `data.db` | La base SQLite (saldos, historial, protecciones...). No editar. |
| `backups/` | Copias de saldos `balances-<fecha>.csv`. |
| `backups/full-….zip` | Copia de seguridad completa (1.6.0). [→](GUIDE.es.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Novedades de 1.6.0: por dónde empezar. [→](GUIDE.es.md#v160) |
| `web-token.txt` | Token de acceso al panel web. |
| `admin-actions.log` | Registro de acciones de admin, congelaciones y avisos de multicuentas. |

<a id="config-files"></a>
### Dónde está cada sección

En esta referencia un ajuste se escribe con su sección: `bank.afk-minutes` es la línea `afk-minutes` de la sección `bank`. La primera palabra indica qué archivo abrir. El interruptor de una sección, por ejemplo `bank.enabled`, está en `config.yml`. Las secciones que no aparecen en la tabla también están en `config.yml`.

| Sección | Archivo | Qué es |
|---|---|---|
| `bank` | `economy/bank.yml` | Banco |
| `loans` | `economy/loans.yml` | Préstamos |
| `term-deposits` | `economy/term-deposits.yml` | Depósitos a plazo |
| `treasury` | `economy/treasury.yml` | Tesoro del servidor |
| `auto-balance` | `economy/auto-balance.yml` | Autoequilibrio |
| `economy-events` | `economy/economy-events.yml` | Eventos de economía |
| `map-transfer` | `economy/map-transfer.yml` | Dinero entre mapas |
| `earnings` | `economy/earnings.yml` | Dinero por mobs y minerales |
| `command-costs` | `economy/command-costs.yml` | Comandos de pago |
| `subscriptions` | `economy/subscriptions.yml` | Pagos periódicos |
| `auction` | `shops/auction.yml` | Subasta |
| `market` | `shops/market.yml` | Bolsa |
| `donation-market` | `shops/donation-market.yml` | Mercado donante |
| `orders` | `shops/orders.yml` | Pedidos |
| `sell` | `shops/sell.yml` | Venta al servidor |
| `sell-chests` | `shops/sell-chests.yml` | Cofre vendedor y vara |
| `signs` | `shops/signs.yml` | Carteles de tienda |
| `player-shops` | `shops/player-shops.yml` | Escaparate y búsqueda |
| `donations` | `shops/donations.yml` | Recarga desde web |
| `traders` | `shops/traders-settings.yml` | Comerciantes |
| `jobs` | `game/jobs.yml` | Trabajos |
| `quests` | `game/quests.yml` | Misiones |
| `pass` | `game/pass.yml` | Pase de temporada |
| `daily` | `game/daily.yml` | Recompensa diaria |
| `playtime-rewards` | `game/playtime-rewards.yml` | Premio por tiempo de juego |
| `boosters` | `game/boosters.yml` | Potenciadores |
| `mines` | `game/mines-settings.yml` | Minas |
| `casino` | `game/casino.yml` | Casino |
| `contracts` | `game/contracts-settings.yml` | Contratos del servidor |
| `votes` | `game/votes.yml` | Premios por votar |
| `private-blocks` | `land/private-blocks.yml` | Bloques privados |
| `realty` | `land/realty.yml` | Inmuebles |
| `menu` | `interface/menu.yml` | Menú principal |
| `menu-items` | `interface/menu-items.yml` | Objetos de menú |
| `custom-menus` | `interface/custom-menus.yml` | Menús propios |
| `holograms` | `holograms/holograms-settings.yml` | Hologramas |
| `player-tops` | `holograms/player-tops.yml` | Top de muertes y tiempo |
| `top-statues` | `holograms/top-statues.yml` | Estatuas del top |
| `top-rewards` | `holograms/top-rewards.yml` | Premios del top |
| `public-top` | `holograms/public-top.yml` | Top en web |
| `cases` | `cases/cases-settings.yml` | Cajas |
| `clan-system` | `clans/clan-system.yml` | Clanes |
| `web-panel` | `admin/web-panel.yml` | Panel web |
| `dupe-watch` | `admin/dupe-watch.yml` | Vigilancia de dupes |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Wipe de dinero programado |
| `join-message` | `admin/join-message.yml` | Saludo |
| `commands` | `admin/commands.yml` | Nombres de comandos |

<a id="basics"></a>
## Lo básico: idioma, quién guarda el dinero, mapas, almacenamiento

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `config-version` | `1` | Versión del archivo. No cambiar. |
| `language` | `en` | Idioma de los mensajes: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Cada jugador ve los mensajes en el idioma de su cliente de Minecraft; la consola usa `language`. |
| `startup-banner` | `true` | El logo de IB Economy con versión, almacenamiento, monedas y funciones en la consola al arrancar. `false` — una línea corta. |
| `economy-provider` | `ibeconomy` | Quién guarda el dinero. `ibeconomy` — este plugin (recomendado), se registra en Vault y se queda con `/balance /pay /baltop`. Un nombre de plugin (`CMI`, `Essentials`, `XConomy`...) — ese plugin guarda la moneda principal, IB Economy añade monedas y funciones por Vault. `auto` — otro plugin de economía si se encuentra. |
| `external-mode.disable-own-balance-commands` | `true` | Si otro plugin guarda el dinero, no se registran nuestros `/balance /pay /baltop /paytoggle /eco` para no chocar. |
| `world-groups` | `{}` | Mapas. Los mundos de un grupo comparten saldo: `survival_group: [survival, survival_nether, survival_the_end]`. Los mundos no listados son del grupo `default`. No renombres un grupo que ya tiene dinero. |
| `group-names` | `{}` | Nombres de mapas para los jugadores: `survival_group: "Supervivencia"` o uno por idioma (`en: "Anarchy"`, `es: "Anarquía"`). |
| `no-income-maps` | `[hub]` | en esos mapas no se gana dinero por mapa: `/sell` y sell all, carteles de venta, comerciantes sin mapa propio, mobs y minerales, cambio a dólares, préstamos, cobro de cheques, códigos promo en dólares, el banco y los depósitos a plazo. Los rubíes (moneda global) no se limitan. `[]` — sin límite. [Hub y mapas cerrados](GUIDE.es.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — archivo `data.db`, nada que configurar. `mysql` — MySQL/MariaDB (necesario para una red de servidores). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | Conexión MySQL. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Opciones extra de conexión. |
| `storage.mysql.pool-size` | `4` | Cuántas conexiones se mantienen abiertas. |
| `storage.table-prefix` | `ibeco_` | Prefijo de las tablas del plugin. |
| `storage.autosave-seconds` | `5` | Cada cuánto se escriben los saldos cambiados en la base. Al apagar se escribe todo. |
| `storage.offline-cache-minutes` | `5` | Cuánto tiempo quedan en memoria los saldos de jugadores desconectados tras usarlos. |
| `history.enabled` | `true` | Registrar cada operación (quién, cuánto, dónde, por qué) para `/history` y `/eco history`. |
| `history.keep-days` | `90` | Días que se guarda el historial. |
| `format.thousands-separator` | `" "` | Separador de miles: `1 500`. |
| `format.decimal-separator` | `"."` | Separador decimal: `1 500.50`. |

**Red de servidores** (`network`). Un servidor — deja `enabled: false` y no toques nada. Varios servidores tras BungeeCord/Velocity con dinero compartido: en cada uno `storage.type: mysql` con la misma base, `network.enabled: true`, un `server-name` único, los mismos `currencies/` y `world-groups`. Necesita reinicio. Paso a paso, con ejemplos listos para tres servidores: [guía de la red](NETWORK.es.md).

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `network.enabled` | `false` | Activar el modo red. |
| `network.server-name` | `""` | Nombre único de este servidor (`survival`, `skyblock`). |
| `network.sync` | `database` | Cómo se enteran los servidores de los cambios: `database` (tabla `ibeco_sync`, nada que instalar, unos `poll-millis` de retraso) o `redis` (al instante, necesita Redis). |
| `network.poll-millis` | `500` | Cada cuánto se revisa la base en modo `database`. |
| `network.run-global-tasks` | `true` | Impuestos, lotería, depósitos y otras tareas comunes. Deja `true` en todos: se elige un servidor solo, y si se apaga, otro lo sustituye. `false` — este servidor nunca las hace. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Conexión Redis; `username` solo para Redis 6+ con ACL. |

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `hooks.vault` | `true` | Registrarse en Vault (moneda principal). |
| `hooks.vault-unlocked` | `true` | Registrarse en VaultUnlocked (todas las monedas). |
| `hooks.route-transfers-to-sender-group` | `true` | Cuando una tienda o mercado mueve dinero entre jugadores por Vault, el receptor lo recibe en el mapa del emisor. |

<a id="transfers-top-rewards"></a>
## Transferencias, top, recompensas

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `pay.offline-income-message` | `true` | Al entrar, decir cuánto dinero llegó mientras el jugador no estaba. |
| `pay.confirm-above` | `10000` | Las transferencias desde esta cantidad piden confirmación en un menú. `0` — nunca. |
| `pay.requests` | `true` | `/payrequest` — pedir dinero a un jugador (botones Pagar / Rechazar). |
| `pay.min-playtime-minutes` | `60` | Dar dinero (`/pay`, billetes, cuentas compartidas) solo tras tantos minutos de juego. Frena multicuentas nuevas. `0` — sin límite. `ibeconomy.bypass.playtime` lo salta. |
| `top.size` | `100` | Cuántos jugadores guarda el top. |
| `top.refresh-seconds` | `60` | Cada cuánto se recalcula el top. |
| `top.menu` | `true` | `/baltop` abre un menú con cabezas; `false` — texto en el chat. |

**Recompensa por tiempo de juego** (`playtime-rewards`): dinero cada N minutos de juego activo; el tiempo AFK no cuenta.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `enabled` | `true` | Encendido/apagado. |
| `interval-minutes` | `30` | Cada cuánto se paga. |
| `disabled-maps` | `[hub]` | Mapas donde el tiempo no cuenta. |
| `afk-minutes` | `5` | Quien no hace nada más tiempo está AFK. |
| `mode` | `best` | `best` — solo la recompensa mayor para la que el jugador tiene permiso; `all` — todas las que encajan. |
| `rewards.<nombre>.permission` | `""` / `ibeconomy.reward.vip` | Quién la recibe. Vacío — todos. Sirve cualquier nombre de permiso. |
| `rewards.<nombre>.currency` | `""` | Moneda de la recompensa. |
| `rewards.<nombre>.amount` | `50` / `100` | Cantidad. |
| `rewards.<nombre>.commands` | `[]` | Comandos de consola al pagar, `%player%` es el nombre. |
| `rewards.<nombre>.maps` | `[]` | Solo en estos mapas (vacío — en todos). Así cada mapa paga distinto. |

<a id="banknotes-bank-exchange"></a>
## Billetes, banco, cambio

**Billetes** — `/withdraw <cantidad> [moneda]` convierte dinero en un objeto; clic derecho lo cobra. Cada billete funciona una vez; una copia duplicada no.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `banknotes.enabled` | `true` | Encendido/apagado. |
| `banknotes.material` | `PAPER` | Objeto del billete. |
| `banknotes.minimum` | `1` | Billete mínimo. |
| `banknotes.same-map-only` | `true` | Se cobra solo en el mapa donde se escribió, así el dinero de anarquía no llega a supervivencia. |
| `banknotes.personal` | `true` | `/withdraw <cantidad> [moneda] <jugador>` — solo ese jugador puede cobrarlo (`ibeconomy.banknote.personal`). |

**Banco** — `/bank`: ahorros con intereses. Las tiendas y `/pay` no gastan el dinero del banco.

Archivos: `economy/bank.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `bank.enabled` | `true` | Encendido/apagado. |
| `bank.currency` | `""` | Moneda del banco. |
| `bank.interest-interval-minutes` | `60` | Cada cuánto se suman intereses. |
| `bank.interest-only-online` | `true` | Intereses solo para jugadores conectados. |
| `bank.afk-minutes` | `5` | Los jugadores AFK no reciben intereses. `0` — todos los reciben. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Cuánto cabe en el nivel. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Interés por pago. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Tope de un pago (`0` — sin tope). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Precio del nivel (`/bank upgrade`). Añade más niveles igual. |

**Cambio** — `/exchange <de> <a> <cantidad>`.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `exchange.enabled` | `true` | Encendido/apagado. |
| `exchange.fee-percent` | `0` | Comisión en porcentaje (al tesoro). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` significa 1 a = N b. Solo funcionan las direcciones listadas. No permitas el cambio en ambos sentidos entre una moneda por mapa y una de todo el servidor, o el dinero podrá pasar de un mapa a otro. |
| `exchange.credit-maps` | `[]` | Mapas para los botones al cambiar en el hub (`no-income-maps`): ahí `/exchange` pregunta en el chat a qué mapa acreditar los dólares, como `/daily`; también `/exchange rubies dollars 5 virus`. `[]` — todos los mapas salvo `no-income-maps`. |

<a id="service"></a>
## Discord, copias, menú de admin, cuentas compartidas, protección, panel web

Archivos: `admin/web-panel.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `discord.enabled` | `false` | Avisos a un canal de Discord por webhook. |
| `discord.webhook-url` | `""` | Ajustes del canal → Integraciones → Webhooks → copiar URL. |
| `discord.large-transfer` | `10000` | Avisar de transferencias desde esta cantidad. |
| `discord.admin-actions` | `true` | Avisar de give/take/set de admins, borrados e importaciones. |
| `discord.donations` | `true` | Avisar de recargas de donación. |
| `backups.every-hours` | `24` | Copia automática de saldos cada N horas (`0` — solo a mano, `/ibe backup`). |
| `backups.keep` | `7` | Cuántas copias recientes se guardan. Restaurar: `/ibe restore <archivo>`. |
| `backups.full` | `true` | copia completa junto con los saldos (1.6.0). [→](GUIDE.es.md#full-backup) |
| `backups.full-keep` | `5` | cuántas guardar |
| `backups.history-days` | `30` | cuántos días de historial incluir, 0 — todo |
| `backups.files-in-mysql` | `true` | guardar una copia de los archivos del plugin en la propia base MySQL (1.6.0). [→](GUIDE.es.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: cantidad de un clic; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — una cuenta para un clan, pueblo o equipo; los miembros ingresan y retiran. |
| `shared-accounts.max-per-player` | `3` | Cuántas cuentas puede tener un jugador. |
| `protection.enabled` | `true` | Vigila a quien recibe demasiado dinero demasiado rápido y avisa a los admins (`ibeconomy.protection.alerts`) y a Discord. |
| `protection.window-minutes` | `10` | Ventana de tiempo de la comprobación. |
| `protection.freeze` | `false` | `true` — congelar a ese jugador al momento (sin transferencias, billetes, cambio ni retiros del banco) hasta `/ibe unfreeze <jugador>`. |
| `protection.limits.<moneda>` | `dollars: 100000`, `rubies: 1000` | Límite por ventana. Las monedas sin línea no se revisan. |
| `web-panel.enabled` | `false` | Página de admin en el navegador (solo lectura): totales, top, búsqueda de jugador, historial, estadísticas. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — solo esta máquina (usa un túnel SSH). |
| `web-panel.port` | `8765` | Puerto; ábrelo en tu hosting. |
| `web-panel.token` | `""` | Token de acceso; vacío — se crea en `web-token.txt`. Para internet pon HTTPS delante. |

<a id="treasury-and-taxes"></a>
## Tesoro e impuestos

**Tesoro** — impuestos, comisiones y pérdidas no desaparecen, van aquí; de él se pueden pagar premios y préstamos. `/treasury` — ver; admins: `give`, `take`, `add`.

Archivos: `economy/treasury.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `treasury.enabled` | `true` | Encendido/apagado. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Nombre del comando y alias. |
| `treasury.collect.<origen>` | `true` | Qué va al tesoro: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — ese dinero simplemente sale de la economía. |

**Impuesto a la riqueza** — cada `interval-hours` se cobra un porcentaje de lo que supera `threshold`. Ejemplo: umbral 1 000 000, 0.5%, saldo 3 000 000 → impuesto 10 000.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `wealth-tax.enabled` | `false` | Encendido/apagado. |
| `wealth-tax.interval-hours` | `24` | Cada cuánto. |
| `wealth-tax.threshold` | `1000000` | El dinero por debajo nunca paga. |
| `wealth-tax.percent` | `0.5` | Porcentaje de la parte sobre el umbral. |
| `wealth-tax.currencies` / `maps` | `[]` | Solo estas monedas / mapas (vacío — todos). |
| `wealth-tax.exempt-players` | `[]` | Nombres que nunca pagan (también el permiso `ibeconomy.tax.exempt`). |

**Impuesto a inactivos** — quien lleva `after-days` días sin entrar pierde un porcentaje cada `interval-hours`; su dinero vuelve a la economía.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `inactive-tax.enabled` | `false` | Encendido/apagado. |
| `inactive-tax.after-days` | `60` | Días sin entrar. |
| `inactive-tax.interval-hours` | `24` | Cada cuánto. |
| `inactive-tax.percent` | `5` | Porcentaje del saldo. |
| `inactive-tax.min-balance` | `1000` | Nunca por debajo de esto. |
| `inactive-tax.currencies` / `maps` | `[]` | Solo estos (vacío — todos). |

<a id="loans-deposits-undo-stats"></a>
## Préstamos, depósitos a plazo, deshacer, estadísticas

**Préstamos del servidor** — `/loan take <cantidad>`, `/loan repay [cantidad|all]`.

Archivos: `economy/loans.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `loans.enabled` | `true` | Encendido/apagado. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Comando. |
| `loans.currency` | `""` | Moneda. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Tamaño del préstamo. |
| `loans.max-by-bank-level.<nivel>` | `2: 10000`, `3: 25000` | Préstamos mayores con niveles de banco más altos. |
| `loans.interest-percent` | `10` | Deuda = cantidad + este porcentaje. |
| `loans.term-days` | `7` | Días para devolver. |
| `loans.min-playtime-hours` | `5` | Horas jugadas necesarias para pedir. |
| `loans.from-treasury` | `false` | `true` — los préstamos salen del tesoro (tesoro vacío — sin préstamos). |
| `loans.overdue.fine-percent` | `5` | Multa única por retraso. |
| `loans.overdue.block-transfers` | `true` | Los morosos no pueden usar `/pay` ni escribir billetes. |
| `loans.overdue.auto-collect` | `true` | La deuda se cobra sola del saldo. |

**Depósitos a plazo** — `/termdeposit open <plan> <cantidad>`: el dinero queda bloqueado unos días y vuelve con intereses; `close <id>` antes — sin intereses.

Archivos: `economy/term-deposits.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `term-deposits.enabled` | `true` | Encendido/apagado. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Comando. |
| `term-deposits.currency` | `""` | Moneda. |
| `term-deposits.max-active` | `3` | Depósitos a la vez por jugador. |
| `term-deposits.interest-from-treasury` | `false` | `true` — el tesoro paga los intereses (ninguno si no alcanza). |
| `term-deposits.plans.<plan>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Planes: duración, interés, cantidad mínima y máxima. Añade los tuyos. |
| `undo.enabled` | `true` | `/eco undo <id>` revierte una operación de `/eco history`; una transferencia vuelve al emisor. |
| `stats.enabled` | `true` | `/eco stats [días]` y la página de estadísticas del panel web: dinero creado y retirado. |
| `stats.keep-days` | `200` | Días de instantáneas diarias guardados. |

<a id="pvp-and-games"></a>
## Pérdida al morir, recompensas por cabeza, diaria, lotería, cara o cruz

**Pérdida al morir** — los jugadores pierden parte del saldo al morir (solo en los mapas listados).

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `death-loss.enabled` | `false` | Encendido/apagado. |
| `death-loss.maps` | `[anarchy]` | Dónde funciona. |
| `death-loss.only-pvp` | `true` | Solo si lo mató un jugador. |
| `death-loss.percent` | `10` | Porcentaje del saldo. |
| `death-loss.max` | `0` | Tope (`0` — ninguno). |
| `death-loss.min-balance` | `0` | Por debajo no se pierde nada. |
| `death-loss.to` | `killer` | A dónde va el dinero: `killer`, `banknote` (cae como billete), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | Lo mismo si no lo mató un jugador (`only-pvp: false`). |

No afecta a: `ibeconomy.deathloss.exempt`; un seguro puede cubrirlo.

**Recompensa por cabeza** — `/bounty set <jugador> <cantidad>`; mata al objetivo para cobrarla.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `bounty.enabled` | `true` | Encendido/apagado. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Comando. |
| `bounty.currency` | `""` | Moneda. |
| `bounty.min` / `max` | `100` / `0` | Límites (`0` — sin máximo). |
| `bounty.fee-percent` | `5` | Comisión al ponerla (al tesoro). |
| `bounty.expire-days` | `7` | Las no cobradas vuelven a quien las puso. |
| `bounty.maps` | `[]` | Solo en estos mapas. |
| `bounty.disabled-maps` | `[hub]` | Aquí no se pueden poner recompensas (el hub); se cobran en el mapa donde se pusieron. |
| `bounty.menu` | `true` | `/bounty list` como menú. |
| `bounty.discord` | `true` | Anunciar en Discord. |

**Recompensa diaria** — `/daily`.

Archivos: `game/daily.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `daily.enabled` | `true` | Encendido/apagado. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Comando. |
| `daily.currency` | `""` | Moneda. |
| `daily.amount` | `100` | Recompensa base. |
| `daily.streak-bonus` | `50` | Extra por cada día seguido. |
| `daily.max-streak` | `7` | La racha deja de crecer aquí. |
| `daily.cooldown-hours` | `20` | Horas entre recompensas. |
| `daily.reset-after-hours` | `48` | Si faltas más, la racha empieza de nuevo. |
| `daily.multipliers.<permiso>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Multiplicador por permiso; gana el mayor. Sirve cualquier nombre de permiso. |
| `daily.disabled-maps` | `[]` | Sin `/daily` ahí. |
| `daily.remind-on-join` | `true` | Recordar al entrar cuando esté lista. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | En el hub `/daily` muestra botones de mapas y el jugador elige. |
| `daily.reward-maps` | `[]` | Mapas a los que puede ir la recompensa (vacío — todos). `/daily <mapa>` — directo ahí. |
| `daily.choose-map` | `true` | `false` — «no disponible aquí» en vez de botones. |

**Lotería** — `/lottery buy [cantidad]`.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `lottery.enabled` | `true` | Encendido/apagado. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Comando. |
| `lottery.currency` | `""` | Moneda. |
| `lottery.ticket-price` | `100` | Precio de un boleto. |
| `lottery.max-tickets` | `10` | Boletos por jugador por sorteo. |
| `lottery.draw-every-hours` | `24` | Cada cuánto hay sorteo. |
| `lottery.treasury-percent` | `10` | Parte del bote para el tesoro. |
| `lottery.min-players` | `2` | Con menos jugadores el bote pasa al siguiente. |
| `lottery.broadcast` / `discord` | `true` | Anunciar al ganador. |

**Cara o cruz** — desde 1.3.3 en el [casino](#casino) (`casino.coinflip`); la antigua sección `coinflip:` se mueve sola.

<a id="selling-and-shops"></a>
## Venta, tienda de donaciones, suscripciones, monedas, clanes

**Venta al servidor** — `/sell hand|all|<objeto>`, `/worth [objeto]`. Los precios están en `shops/prices.yml`.

Archivos: `shops/sell.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `sell.enabled` | `true` | Encendido/apagado (los precios igual funcionan para carteles `[SellAll]`). |
| `sell.command` / `aliases` | `sell` / `[]` | Comando. |
| `sell.worth-command` | `worth` | Nombre del comando de precios (vacío — ninguno). |
| `sell.currency` | `""` | Moneda. |
| `sell.daily-limit` | `50000` | Dinero que un jugador puede ganar vendiendo al día (`0` — sin límite). |
| `sell.plain-items-only` | `true` | No se compran objetos con nombre o encantados. |
| `sell.damaged-items` | `scaled` | 1.4.8: herramientas y armaduras gastadas: `scaled` — precio × durabilidad restante, `full` — precio completo, `none` — no se compran. |
| `sell.disabled-maps` | `[]` | Sin venta ahí. |
| `sell.floating.enabled` | `false` | Precios flotantes: vender mucho baja el precio. |
| `sell.floating.step` | `640` | Cada tantos objetos vendidos... |
| `sell.floating.drop-percent` | `5` | ...el precio baja este porcentaje... |
| `sell.floating.min-percent` | `30` | ...pero no por debajo de este porcentaje del base. |
| `sell.floating.recover-percent-per-hour` | `10` | Los precios se recuperan cada hora. |

**Tienda de donaciones** — `/donateshop`, un menú de `shops/shop.yml` que ejecuta comandos de consola.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `donation-shop.enabled` | `true` | Encendido/apagado. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Comando. |
| `donation-shop.currency` | `rubies` | Moneda por defecto de los artículos. |
| `donation-shop.disabled-maps` | `[hub]` | Mapas donde `shops.default` no se abre (una sección propia, `shops.hub`, sí funciona). |

**Suscripciones** — pagos regulares: impuesto de protección, cuota VIP, lo que sea. `/subscriptions` — qué se cobra y cuándo.

Archivos: `economy/subscriptions.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `subscriptions.enabled` | `false` | Encendido/apagado. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Comando. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — este pago está desactivado (los ejemplos lo están). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Nombre para los jugadores. `{t:clave}` — un texto de lang en el idioma del jugador (`{t:sub-name-privat-tax}` — «Impuesto de protección»). |
| `list.<id>.permission` | `group.vip` | Quién paga (jugadores con este permiso). Vacío — todos. |
| `list.<id>.currency` | `""` | Moneda. |
| `list.<id>.amount` | `1000` | Cantidad fija. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Un número de un marcador: `%ibeco_privat_count%` — las protecciones de bloque del jugador (sin PlaceholderAPI), o uno de PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...cada unidad cuesta esto. |
| `list.<id>.every-days` | `30` | Cada cuánto. |
| `list.<id>.to` | `treasury` | `treasury` o `none`. |
| `list.<id>.retry-hours` | `24` | Sin dinero suficiente — reintentar tras esto. |
| `list.<id>.maps` | `[]` | 1.4.3: de qué saldo de mapa se cobra (p. ej. `[survival]` — donde están las protecciones), esté donde esté el jugador. Vacío — el mapa actual del jugador, pero nunca en el hub (`no-income-maps`): allí no se cobra nada ni se muestra «no pagado», el pago espera a que el jugador entre a un mapa. |
| `list.<id>.on-success` / `on-fail` | `[]` / comandos | Comandos de consola tras pagar / cuando el jugador no puede pagar (p. ej. quitar el rango). |

**Monedas físicas** — `/coins withdraw <cantidad>` da monedas como objetos, `/coins deposit [hand|all]` las recoge. El servidor cuenta las monedas emitidas, así que los duplicados se rechazan.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `coins.enabled` | `true` | Encendido/apagado. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Comando. |
| `coins.currency` | `""` | Moneda. |
| `coins.name` | `"&6Coin %value%"` | Nombre del objeto. |
| `coins.same-map-only` | `true` | Depositar solo en el mapa donde se sacaron. |
| `coins.right-click-deposit` | `true` | Clic derecho en una moneda para depositarla. |
| `coins.denominations.<valor>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Valor → objeto. |

**Banco de clan** — `/clanbank`, funciona con cualquier plugin de clanes por PlaceholderAPI.

Archivos: `clans/clan-system.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Clanes propios: sí/no, propios o de otro plugin (`auto`, `own`, `other`), lista de otros plugins de clanes, comandos. Los demás ajustes están en `clans/clans.yml`. [→](GUIDE.es.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Interruptores de las partes: base, tareas, potenciadores, salarios, alianzas, guerras, puntos. [→](GUIDE.es.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Cada ajuste está explicado en el archivo. [→](GUIDE.es.md#clan-system) |
| `clans.enabled` | `true` | Encendido/apagado. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Comando. |
| `clans.currency` | `""` | Moneda. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Da el nombre del clan (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Dice si el jugador es el líder (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Valores que significan «líder». Solo los líderes retiran. |
| `clans.show-in-top` | `false` | Bancos de clan en el top. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Los miembros pagan al banco del clan regularmente. |

<a id="bot-notifications-trade"></a>
## Bot de Discord, avisos, límites, donaciones, menú de pago, intercambio

Archivos: `shops/donations.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [jugador]` y `!top [moneda]` en Discord (necesita DiscordSRV; vincula la cuenta con `/discord link`). |
| `discord-bot.prefix` | `!` | Prefijo de comandos. |
| `discord-bot.channels` | `[]` | Ids de canales donde responde el bot (vacío — todos). |
| `discord-bot.top-map` | `default` | Mapas que muestra `!top`: uno, una lista o `all`. |
| `discord-bot.top-size` | `10` | Puestos en `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Nombres de los comandos del bot. |
| `notifications.enabled` | `true` | «+500$» sobre la barra rápida y un sonido al recibir dinero. |
| `notifications.actionbar` | `true` | Mostrarlo en la barra de acción. |
| `notifications.sound` | `entity.experience_orb.pickup` | Sonido (vacío — ninguno). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Volumen y tono. |
| `notifications.income-only` | `true` | Solo dinero entrante. |
| `notifications.min-amount` | `0` | Cantidades menores sin aviso. |
| `notifications.types` | `[]` | Solo estos tipos de operación (vacío — todos). |
| `pay-limit.enabled` | `true` | Límite diario de `/pay` (contra la venta de dinero del juego). |
| `pay-limit.limits.<moneda>` | `dollars: 100000`, `rubies: 500` | Límite por día. Sin límite: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <jugador> <cantidad> <id-de-pago>` para tiendas de donación (Tebex, EasyDonate). Un id de pago nunca se entrega dos veces. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Comando. |
| `donations.console-only` | `true` | Solo la consola/RCON puede usarlo; `false` — también jugadores con `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Moneda de donación. |
| `donations.broadcast` | `false` | Anunciar recargas en el chat. |
| `donations.bonus` | `{}` | Bonus de recarga: `1000: 10` — desde 1000, +10%. |
| `pay-menu.enabled` | `true` | `/pay` sin argumentos abre un menú de cabezas → cantidad → confirmación. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Botones de cantidad; «Otra cantidad» se escribe en el chat. |
| `pay-menu.all-currencies` | `true` | Botón para cambiar de moneda. |
| `pay-menu.hide-vanished` | `true` | Ocultar admins invisibles. |
| `trade.enabled` | `true` | `/trade <jugador>` — ventana segura para objetos y dinero; ambos confirman. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Comando. |
| `trade.max-distance` | `32` | Qué tan cerca deben estar (`0` — en cualquier lugar del mismo mapa). |
| `trade.same-map` | `true` | Intercambio solo en el mismo mapa: objetos y dinero no pasan de un mapa a otro, ni con `max-distance: 0`. |
| `trade.currency` | `""` | Moneda. |
| `trade.money-buttons` | `[100, 1000, 10000]` | Botones «+cantidad». |

<a id="signs-holograms-greeting"></a>
## Carteles, hologramas, top público, bienvenida, actualizaciones

**Carteles.** La línea 1 es la etiqueta. `[Buy]` — comprar al servidor, `[Sell]` — vender al servidor (los crean los admins). `[Trade]` sobre un cofre — una tienda de jugador. `[SellAll]` — vende todo el inventario a precios de `shops/prices.yml`. Línea 2 — cantidad, línea 3 — objeto (`hand` — el que tienes en la mano), línea 4 — precio (`100`, `100 rubies`, para `[Trade]` `B 100 : S 60`).

Archivos: `shops/signs.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `signs.enabled` | `true` | Encendido/apagado. |
| `signs.currency` | `""` | Moneda por defecto. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Etiquetas de la línea 1. |
| `signs.colors.*` | `&1` | Color de la etiqueta. |

**Hologramas** — integrados (TextDisplay, 1.19.4+). `/ibholo create [nombre] <plantilla> [argumento]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Plantillas, textos, colores y animaciones están en `holograms/holograms-templates.yml` (el archivo explica cada opción); los hologramas colocados, en `holograms/holograms.yml`.

Archivos: `holograms/holograms-settings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `holograms.enabled` | `true` | Activar/desactivar. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Comando. |
| `holograms.size` | `10` | Puestos en un top nuevo (`/ibholo set <nombre> size` cambia uno). |
| `holograms.animations` | `true` | Animaciones de todos los hologramas (uno: `/ibholo set <nombre> animation on/off`). |
| `holograms.animation-ticks` | `2` | Velocidad de fotogramas: `2` — 10 por segundo, más — más lento. |
| `holograms.clicks` | `true` | Clics en hologramas y botones. |
| `holograms.click-cooldown-ms` | `600` | Pausa entre clics de un jugador. |
| `holograms.view-distance` | `48` | Desde qué distancia se actualiza un holograma y se muestra uno personal. |
| `holograms.height` | `1.2` | Cuántos bloques sobre tus pies se coloca un holograma nuevo. |
| `holograms.separator` | `"&8&m       …"` | El separador `{line}` en las plantillas. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Qué operaciones cuentan como ganancias para `week` y `day`. Añade `PAY_IN` para contar también los pagos. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — un fondo bajo el texto, `lines` — una franja por línea, `none` — sin fondo; la separación entre franjas en partes de línea. `padding-top`/`padding-bottom` admiten fracciones (0.5). Por holograma: `/ibholo set <nombre> background-mode|line-spacing|padding-top <valor>`. [Hologramas propios](GUIDE.es.md#holograms). |

**Top público** — una página web para jugadores: top de siempre, semanal y diario. Sin login.

Archivos: `holograms/public-top.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `public-top.enabled` | `true` | Encendido/apagado. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Dirección y puerto. |
| `public-top.title` | `""` | Título de la página (vacío — el estándar de `lang/`). |
| `public-top.language` | `""` | Idioma de la página (vacío — `language`). |
| `public-top.size` | `25` | Puestos mostrados. |
| `public-top.currencies` / `maps` | `[]` | Cuáles (vacío — todos). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Imágenes de cabezas (vacío — ninguna). |
| `public-top.head-source` | `skin` | `skin` — cabezas con la skin del jugador en el servidor (CMI, SkinsRestorer, también offline; la página sirve `/head/<uuid>.png`); `url` — solo `head-url`, como antes. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Color principal de la página. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Cada cuánto se refrescan los datos. |

**Bienvenida al entrar** — una cabeza dibujada con bloques y el dinero de cada mapa, banco, puesto en el top, préstamo, diaria y botones. Prueba: `/ibe welcome [jugador]`.

Archivos: `admin/join-message.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `join-message.enabled` | `true` | Encendido/apagado. |
| `join-message.delay-ticks` | `20` | Retraso tras entrar (20 ticks = 1 s). |
| `join-message.wait-for-login` | `true` | Con AuthMe — mostrar tras `/login`. |
| `join-message.cmi-hint` | `true` | Aviso en consola si CMI también da la bienvenida. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | La cabeza 8×8. |
| `join-message.head.wait-seconds` | `5` | Cuántos segundos esperar la skin antes del saludo (los plugins de skins la ponen 1–3 s tras entrar). 1.4.5. |
| `join-message.maps` | `[]` | Mapas a mostrar (vacío — todos). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Nunca mostrados. |
| `join-message.chat-width` | `320` | Ancho del chat en píxeles: una línea larga del saludo pasa a la siguiente y queda junto a la cabeza. |
| `join-message.hide-empty-maps` | `false` | Saltar mapas sin nada. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Qué líneas mostrar. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Comandos de los botones (vacío — sin botón). |
| `join-message.extra-lines` | `[]` | Tus propias líneas (funcionan colores y placeholders). |

**Comprobar actualizaciones** — busca una versión nueva y avisa a los admins (`ibeconomy.update.notify`). No se instala nada solo. `/ibe update` comprueba ahora.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `update-check.enabled` | `true` | Encendido/apagado. |
| `update-check.notify-admins` | `true` | Avisar a los admins al entrar. |
| `update-check.interval-seconds` | `3600` | Cada cuánto (mínimo 60). |
| `update-check.source` | `auto` | `auto` — Spigot y luego GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Usar GitHub si Spigot no responde. |
| `update-check.spigot-resource-id` | `141083` | Página del plugin en Spigot. |
| `metrics` | `true` | Estadística anónima de [bStats](https://bstats.org): servidores, jugadores en línea, versiones, país. Desde 1.5.4 también: funciones usadas en la semana, qué está apagado o encendido, idioma, número de mapas y monedas, almacenamiento, plugins vecinos, total de jugadores, clanes, hologramas, comerciantes y operaciones. Solo números y nombres de funciones: sin IP, apodos, nombres del servidor, mapas o monedas, ni cantidades de dinero. Apagar: `false` aquí o `enabled: false` en `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Nombres de comandos

`commands` renombra los comandos principales. Cada uno tiene `enabled`, `name`, `aliases`; `enabled: false` — el comando no se registra. Necesita reinicio.

Archivos: `economy/bank.yml`

| Comando | Nombre por defecto | Alias por defecto |
|---|---|---|
| `balance` | `balance` | `bal, money` |
| `pay` | `pay` | — |
| `baltop` | `baltop` | `balancetop, moneytop` |
| `paytoggle` | `paytoggle` | `togglepay` |
| `eco` | `eco` | `economy` |
| `main` | `ibeconomy` | `ibe, ibeco` |
| `withdraw` | `withdraw` | `banknote` |
| `bank` | `bank` | — |
| `exchange` | `exchange` | `convert` |
| `payrequest` | `payrequest` | `requestmoney` |
| `history` | `history` | `transactions` |
| `account` | `account` | `sharedaccount` |

`commands.override-other-plugins: true` — tomar estos nombres aunque CMI o EssentialsX los hayan registrado. Las demás funciones tienen `command` y `aliases` en su propia sección.

<a id="seasons-maps-realty"></a>
## Temporadas, dinero entre mapas, tienda de regiones

Archivos: `economy/map-transfer.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `seasons.enabled` | `true` | Antes de un borrado de mapa (`/ibe reset`) el top del mapa se guarda como temporada; `/halloffame <mapa> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Comando. |
| `seasons.keep-top` | `10` | Puestos guardados. |
| `seasons.backup-before-wipe` | `true` | Copia completa de saldos antes de cada borrado. |
| `map-transfer.enabled` | `true` | `/mapmoney <a> <cantidad>` — mover tu propio dinero a otro mapa, con comisión. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Comando. |
| `map-transfer.currency` | `""` | Moneda. |
| `map-transfer.no-return` | `true` | Tras Anarquía → Supervivencia, nunca Supervivencia → Anarquía (sin ida y vuelta). |
| `map-transfer.once` | `false` | Cada ruta solo una vez. |
| `map-transfer.min` | `100` | Cantidad mínima. |
| `map-transfer.daily-limit` | `0` | Por día (`0` — sin límite). |
| `map-transfer.routes` | `[]` | Rutas permitidas: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — cualquier mapa. Sin ruta — no permitido. |

**Tienda de regiones** (necesita WorldGuard 7). Crea una región (`/rg define house1`) y luego `/realty add house1 sale 50000` o `rent 5000 7`.

Archivos: `land/realty.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `realty.enabled` | `true` | Encendido/apagado. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Comando. |
| `realty.currency` | `""` | Moneda por defecto. |
| `realty.max-owned` | `3` | Regiones por jugador (`0` — sin límite; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` devuelve este porcentaje. |
| `realty.warn-hours` | `24` | Aviso antes de que termine el alquiler. |
| `realty.confirm-menu` | `true` | Confirmar compras en un menú. |
| `realty.label.enabled` | `true` | Carteles «Se vende» en los lados de las casas. |
| `realty.label.new-houses` | `true` | Si las casas nuevas los reciben. |
| `realty.label.sides` | `[north, south, east, west]` | En qué lados. |
| `realty.label.height` | `1.2` | Borde inferior sobre el suelo, en bloques. |
| `realty.label.template` | `house` | Plantilla de `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` sin días. |
| `realty.cleanup.min-days` | `180` | No se puede menos (medio año). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: % del precio que recupera el dueño cuando se le quita la casa por inactividad (`0` — nada). |
| `realty.cleanup.auto` | `false` | 1.4.4: una vez al día quitar casas de dueños ausentes `auto-days` días. |
| `realty.cleanup.auto-days` | `365` | Plazo de la limpieza automática (un año). [Cómo funciona](GUIDE.es.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Ganancias y minas

**Ganancias** — dinero por mobs y minerales, pagado una vez por minuto.

Archivos: `economy/earnings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `earnings.enabled` | `true` | Encendido/apagado. |
| `earnings.currency` | `""` | Moneda. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Dónde paga / dónde nunca. |
| `earnings.ores-only-in-mines` | `false` | Los minerales pagan solo dentro de minas. |
| `earnings.action-bar` | `true` | Mostrar «+cantidad». |
| `earnings.vip-bonus-percent` | `0` | Extra para `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Mobs que pagan por chunk por ventana: las granjas dejan de pagar. `0` — sin límite. |
| `earnings.chunk-window-minutes` | `10` | La ventana. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Mobs de spawners, huevos, cría, gólems y slimes divididos no pagan. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Los bloques colocados por jugadores no pagan. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Toque de seda no paga. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Máximo que se gana por hora (`0` — sin tope). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Dinero por mob. |
| `earnings.ores.<BLOQUE>` | `DIAMOND_ORE: 15`... | Dinero por mineral. |

**Minas** — zonas que se rellenan de mineral. Selecciona con `/ibmine wand` (o WorldEdit, o `pos1`/`pos2`) y luego `/ibmine create <nombre> [bloques|copy]`.

Archivos: `game/mines-settings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `mines.enabled` | `true` | Encendido/apagado. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Comando. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Mezcla para `/ibmine create <nombre>` (bloque: peso). |
| `mines.wand-item` | `GOLDEN_AXE` | Hacha de selección. |
| `mines.auto-pickup` | `true` | Lo que cae va directo al inventario de quien rompe; lo que no cabe queda en el suelo solo para él. |
| `mines.auto-pickup-exp` | `true` | La experiencia del mineral también va directo a él. |
| `mines.open-in-regions` | `true` | Una mina nueva dentro de otra región de WorldGuard (hub, spawn) deja romper bloques solo en la propia mina |

Cada mina en `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — sin temporizador), `reset-percent` (rellenar cuando se ha extraído tanto).

<a id="more-features"></a>
## Impuesto sobre ingresos, metas, referidos, seguro, préstamos entre jugadores, protección contra multicuentas, códigos promo, Bedrock

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `income-tax.enabled` | `false` | Un porcentaje de los ingresos va al tesoro. |
| `income-tax.currency` | `""` | Moneda. |
| `income-tax.percent` | `5` | Porcentaje. |
| `income-tax.min-income` | `0` | Ingresos menores no pagan. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Ingresos gravados: también `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Sin impuesto ahí. |
| `server-goals.enabled` | `true` | Los jugadores aportan juntos: `/goal give <meta> <cantidad>`; al llegar a la meta se ejecutan tus comandos. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Comando. |
| `server-goals.announce-from` | `1000` | Anunciar aportes desde esta cantidad (`0` — nunca). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. O créalas en el juego: `/goal create`. |
| `referrals.enabled` | `true` | Un novato escribe `/referral <quien-invitó>`; ambos reciben una recompensa tras un tiempo de juego. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Comando. |
| `referrals.currency` | `""` | Moneda. |
| `referrals.claim-within-minutes` | `60` | El novato debe nombrar a quien lo invitó dentro de este tiempo de juego. |
| `referrals.required-minutes` | `120` | Tiempo de juego antes del pago. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Recompensas. |
| `referrals.max-per-player` | `20` | Invitaciones que cuentan por jugador. |
| `referrals.block-same-ip` | `true` | No puedes invitar a tu propia multicuenta. |
| `referrals.commands` | `[]` | Comandos (`%player%` — novato, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <días>` — asegurado no pierdes dinero al morir. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Comando. |
| `insurance.currency` | `""` | Moneda. |
| `insurance.price-per-day` | `100` | Precio. |
| `insurance.max-days` | `30` | Seguro más largo. |
| `insurance.cover-percent` | `100` | Cuánto de la pérdida cubre. |
| `player-loans.enabled` | `true` | `/lend <jugador> <cantidad> <porcentaje> <días>` — préstamos entre jugadores. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Comando. |
| `player-loans.currency` | `""` | Moneda. |
| `player-loans.max-active-per-borrower` | `3` | Préstamos a la vez por deudor. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Límites de una oferta. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Límites de cantidad (`0` — ninguno). |
| `player-loans.overdue-blocks-transfers` | `true` | Los deudores atrasados no pueden enviar dinero hasta pagar. |
| `alt-protection.enabled` | `true` | Revisa transferencias entre jugadores de la misma IP. |
| `alt-protection.mode` | `notify` | `notify` — permitir y avisar a los admins; `block` — rechazar. |
| `alt-protection.remember-ips` | `5` | Últimas IP recordadas por jugador. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Qué se revisa. Sin revisión: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <código>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Comando. |
| `promo-codes.codes.<CÓDIGO>` | `{}` | `amount`, `currency`, `uses` (`0` — ilimitado), `per-player`, `expires` (`AAAA-MM-DD`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Los jugadores de Bedrock (Geyser + Floodgate) ven formularios en vez de menús de cofre. |
| `bedrock-menus.max-buttons` | `54` | Botones por formulario. |

<a id="top-rewards"></a>
## Premios del top

Premios para los mejores jugadores de un periodo, por separado en cada mapa.

Archivos: `holograms/top-rewards.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `top-rewards.enabled` | `true` | Encendido/apagado. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Comando. |
| `top-rewards.currency` | `""` | Moneda. |
| `top-rewards.by` | `earned` | `earned` — quien más ganó en el periodo (las transferencias no cuentan); `balance` — quien tiene más al final. |
| `top-rewards.from-treasury` | `true` | Los premios salen del tesoro; si no alcanza, el premio se reduce (`/treasury add`). `false` — dinero nuevo. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Qué mapas (vacío — todos) / cuáles saltar. |
| `top-rewards.broadcast` / `discord` | `true` | Anunciar a los ganadores. |
| `periods.<nombre>.enabled` | `true` | Periodo encendido/apagado (`week`, `month` o uno tuyo). |
| `periods.<nombre>.days` | `7` / `30` | Duración. |
| `periods.<nombre>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Premio para el 1.º, 2.º, 3.º... puesto. |
| `periods.<nombre>.commands` | `[]` | Comandos por puesto: una lista por puesto, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Protecciones por bloque

Un jugador coloca un bloque de protección y aparece una región de WorldGuard a su alrededor (necesita WorldGuard 7). Cada mapa tiene sus ajustes en `maps`. Comandos: `/privat`, `/phome`.

Archivos: `land/private-blocks.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `private-blocks.enabled` | `true` | Encendido/apagado. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Comando. |
| `private-blocks.home-command-enabled` | `true` | `/phome` encendido/apagado. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Comando de teletransporte. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` sin días. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: una vez al día borrar protecciones de jugadores ausentes `auto-days` días. |
| `private-blocks.cleanup.auto-days` | `365` | Plazo de la limpieza automática (un año). [Cómo funciona](GUIDE.es.md#privat-cleanup). |
| `maps.<mapa>` | `anarchy`, `survival` | Un mapa de protecciones, cualquier nombre. Copia un bloque para añadir otro. |

### Cómo funcionan `size` y `height`

El bloque de protección es el centro. La región llega el mismo número de bloques a cada lado:

- **Ancho y largo** — `size`. El bloque más `(size − 1) / 2` bloques a cada lado: `size: 5` son 2 + 1 + 2 = 5 bloques. Usa tamaños impares (5, 7, 11...) para que el bloque quede justo en el medio.
- **Altura** — `height` bloques **hacia abajo** desde el bloque, la capa del propio bloque y `height` bloques **hacia arriba**. Altura total = `height` + 1 + `height`.
- **Un cubo** (anarquía) necesita `height = (size − 1) / 2`:

| Tipo | `size` | `height` | Abajo + bloque + arriba | Región |
|---|---|---|---|---|
| hierro | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| oro | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| diamante | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| esmeralda | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| netherita | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — toda la altura del mundo, de la roca madre al cielo (por defecto en supervivencia). Una protección nunca es más alta que el mundo.
- Cualquier forma es posible: `size: 11, height: 10` es 11×11 y 21 bloques de alto.
- Un `height` o `size` nuevo vale solo para las protecciones colocadas después; las ya puestas conservan su tamaño.
- 1.2.2 convirtió una vez en cubos los tipos de anarquía con `height: 0`. Después los valores son tuyos.

Ajustes dentro de cada mapa (valor de anarquía / valor de supervivencia):

Archivos: `land/private-blocks.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `enabled` | `true` / `true` | Mapa encendido/apagado. |
| `worlds` | `[anarchy]` / `[survival]` | Mundos del mapa, nombres como en la carpeta del servidor (nether y end son mundos aparte). En otros mundos el bloque es normal. |
| `source` | `any` | `any` — cualquier bloque así se vuelve protección (fabricado, minado); `item` — solo bloques de `/privat give` o `/privat shop`. |
| `sneak-places-normal-block` | `true` | Agachado se coloca un bloque normal. |
| `limit` | `3` | Protecciones por jugador en el mapa. Más: `ibeconomy.privat.limit.<n>` o `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Jugadores por protección (`/privat add`). |
| `priority` | `10` | Prioridad de la región. Da 10+ al spawn y al hub y las protecciones nunca se solaparán. |
| `allow-inside-lower-priority` | `true` | Una protección puede estar dentro de zonas grandes de menor prioridad; ahí mandan sus reglas. |
| `currency` | `""` | Moneda de la tienda, reparaciones y escudo. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Flags de WorldGuard de cada protección nueva. Sirve cualquier flag (`use: deny`, `greeting: "texto"`). |
| `types.<tipo>.block` | `IRON_BLOCK`... | Bloque que se vuelve protección. Añade tus propios tipos. |
| `types.<tipo>.name` | `""` | Nombre para jugadores (vacío — `privat-type-<tipo>` de `lang/`). |
| `types.<tipo>.size` | `5 / 7 / 11 / 15 / 71` | Ancho y largo. |
| `types.<tipo>.height` | anarquía `2 / 3 / 5 / 7 / 35`, supervivencia `0` | `0` — toda la altura del mundo. `N` — N bloques arriba y N abajo, ver arriba. Altura nueva — solo para protecciones nuevas. |
| `types.<tipo>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Vidas al inicio / tras mejoras. |
| `types.<tipo>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Precio en `/privat shop`. `0` — no se vende. Servidor nuevo: hierro, oro, diamante, esmeralda. Tras actualizar: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Aspecto de la ventana: título, filas (`0`: las necesarias), cristal del marco y del relleno. Lugar de un bloque: `types.<tipo>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Ventana de elección de mapa en el hub: título (vacío: el normal), cristal del marco y del relleno. El `shop.frame` de los mapas no la cambia. |
| `shop.group` | `""` | Los mapas con la misma palabra van bajo un botón al elegir mapa. Vacío: automático, `anarchy1`, `anarchy2` → anarchy. |
| `types.<tipo>.repair-price` / `upgrade-price` | `500 / 5000` ... | Reparación por punto / mejora por nivel. |
| `types.<tipo>.hidden` | — | `true` — el tipo es oculto desde el inicio. |
| `types.<tipo>.source` | `""`, netherite `item` | De dónde viene el bloque: `any` — también fabricado, `item` — solo comprado o dado; vacío — como `source` del mapa. |
| `types.<tipo>.currency` | `""`, netherite `rubies` | Moneda del precio en `/privat shop` (`rubies` — rubíes); vacío — como `currency` del mapa. |
| `damaged-by` | anarquía `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, supervivencia `[]` | Qué quita resistencia. `[]` — protecciones permanentes: sin corazones, sin reparar ni mejorar en el menú. |
| `damage-radius` | `4.0` | Explosiones más cerca de esto quitan 1. En 0 el bloque desaparece y la protección se elimina. |
| `damage-when-cancelled` | `true` | Quitar resistencia aunque un flag de WorldGuard haya cancelado la explosión. |
| `explosions-break-blocks` | `true` / `false` | La TNT rompe bloques dentro de protecciones ajenas (asaltos). |
| `raid.seconds` | `120` | Modo asalto tras un impacto: no se puede quitar, reparar ni poner escudo. |
| `raid.notify` | `true` / `false` | Título, sonido y mensaje al dueño y a los miembros. |
| `repair-delay-minutes` | `10` | Reparar solo tras este tiempo desde la última explosión. |
| `shield.enabled` | `true` / `false` | Escudo antiasalto de pago: las explosiones no hacen nada. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Moneda, precio, escudo más largo, pausa entre escudos, opciones del menú. |
| `hide.enabled` | `true` / `false` | Protección oculta: solo los miembros ven el holograma. |
| `hide.currency` / `price` | `rubies` / `100` | Su precio. |
| `effects.enabled` | `true` | Efectos para los miembros dentro de su protección. |
| `effects.minutes` | `60` | Cuánto dura un efecto comprado. |
| `effects.list.<efecto>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — dinero, `rubies`), `level`, `types` (vacío — todos los tipos), `icon`. |
| `enter-leave-message` | `chat` | Mensaje al entrar o salir de tu protección: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Holograma sobre el bloque. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Líneas: `type, owner, size, durability` (corazones), `shield`, `id`. Resistencia y escudo solo aparecen donde el mapa los tiene. Sin `lines` — automático. |
| `hologram.height` | `1.3` | Altura sobre el bloque. |
| `hologram.view-range` | `0.5` | Distancia de visión (`1.0` ≈ 64 bloques). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — quitar o mostrar el texto sobre tu bloque. |
| `border-seconds` | `5` | Borde de partículas tras colocar. |
| `lightning-on-place` | `false` | Rayo inofensivo al colocar. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Sonidos. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Los miembros también pueden teletransportarse. |
| `home.from-worlds` | `[]` | Desde dónde (vacío — desde cualquier lugar). |
| `home.warmup-seconds` | `5` | Quedarse quieto antes del teletransporte (admins — al instante). |
| `home.cooldown-seconds` | `60` | Pausa entre teletransportes. |
| `shop.enabled` | `true` | `/privat shop` — comprar bloques de protección. |
| `shop.worlds` | `[]` | Dónde más se abre (p. ej. el hub). |
| `shop.pay-map` | `""` | Con dinero de qué mapa (vacío — el mapa donde está el jugador). |

<a id="traders"></a>
## Comerciantes (NPC)

Comerciantes propios sin otros plugins: `/ibtrader create <id> [plantilla|mob]`. Los comerciantes y sus artículos se guardan en `shops/traders.yml` — allí se explica cada ajuste de artículo (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Las plantillas están en `shops/traders-templates.yml`: allí nombres y subtítulos son claves como `{t:trader-preset-farmer}` y se muestran en el idioma del servidor (`language`), así que al cambiar el idioma los comerciantes se traducen solos. Desde 1.3.1 un `shops/traders.yml` antiguo se divide solo al arrancar: los comerciantes colocados se quedan, las plantillas propias y cambiadas pasan a `shops/traders-templates.yml` y se guarda una copia como `shops/traders.yml.1.3.0.bak`.

Archivos: `shops/traders-settings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `traders.enabled` | `true` | Activar/desactivar. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Comando de admin. |
| `traders.look-at-players` | `true` | Los comerciantes nuevos se giran hacia el jugador más cercano. |
| `traders.remote-permission` | `""` | **Desde un menú — para todos (1.5.4).** Cualquier jugador abre un comerciante con un botón de menú (`trader:ore-buyer`) sin ir al NPC. ¿Solo para rangos? Escribe en `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (una tienda: `ibeconomy.trader.remote.ore-buyer`) y dáselo al grupo. Clic izquierdo compra, derecho vende. |
| `traders.animations` | `true` | Nombre animado encima de la cabeza. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Animación del nombre (`none` — fijo). |
| `traders.label-background` | `"#90101018"` | Fondo del nombre (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: la plantilla de holograma para el rótulo sobre los comerciantes (`holograms/holograms-templates.yml`): líneas, ancho, fondo, tamaño, marco, líneas personales. Propia de un comerciante: `/ibtrader set <id> label <plantilla>`. `""` — el rótulo simple (los dos ajustes de arriba). |
| `traders.buy-to-treasury` | `true` | El dinero de las compras va al tesoro. |
| `traders.sell-from-treasury` | `false` | `true` — el tesoro paga lo que el comerciante compra (sin dinero — no hay trato); `false` — dinero nuevo, como `/sell`. |

Permisos: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (todos) — comerciar. En el historial y las estadísticas las operaciones son `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Cajas

Cajas propias sin otros plugins: `/ibcase create <id> <plantilla>` convierte en caja el bloque que miras. Las cajas colocadas se guardan en `cases/cases.yml`; las plantillas en `cases/cases-templates.yml`: el contenido (`rewards` con `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), el precio (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity` y las secciones `rarities`, `ranks` (grupos de LuckPerms con `weight`) y `totems` mágicos. Los nombres `{t:key}` siguen el `language` del servidor. Llaves: `/ibcase givekey <jugador> <plantilla> [cantidad] [virtual|item]`.

Archivos: `cases/cases-settings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `cases.enabled` | `true` | Activar/desactivar. |
| `cases.disabled-maps` | `[hub]` | Mapas para los que los cofres no funcionan. Un cofre con mapa (`/ibcase create <id> <plantilla> <mapa>`) paga a ese mapa incluso en el hub. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Comando. |
| `cases.animation` | `circle` | Sobre un bloque: `circle` (por defecto) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — ver la [guía](GUIDE.es.md#case-animations). |
| `cases.menu-animation` | `roulette` | Sin bloque (holograma, NPC, `/ibe open`): `roulette` (por defecto) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Salió un rango que el jugador ya tiene o uno menor: `reroll` — otro premio; `compensate` — devolver la llave o el dinero. |
| `cases.show-chances` | `true` | Porcentajes en el menú. |
| `cases.broadcast` / `discord` | `true` / `true` | Anunciar premios de rarezas con `broadcast: true` en el chat / Discord. |
| `cases.command-open` | `false` | Los jugadores pueden abrir el menú de cualquier caja con `/ibcase open <plantilla>`. |
| `cases.hologram` / `animations` | `true` / `true` | El texto sobre el bloque / su animación. |
| `cases.fireworks` | `true` | Fuegos artificiales en premios épicos y legendarios. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Animación del nombre (`none` — fijo). |
| `cases.label-background` | `"#90101018"` | Fondo del holograma (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Alturas sobre el bloque y distancia a la que se ve. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Cómo se ve una llave objeto. |
| `cases.history-size` | `20` | Cuántos premios guarda `/ibcase history`. |
| `cases.above` | `none` | Sobre la caja: `none` (solo texto) · `key` · `preview` (premios por turnos). |
| `cases.effect` / `effect-color` | `ring` / `""` | Partículas alrededor de una caja: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; color `#RRGGBB`. |

`animation`, `menu-animation` son valores por defecto; `animation`, `effect`, `effect-color`, `above` y `hologram` se pueden fijar para cada caja en `cases/cases-templates.yml` — la línea de la caja manda.

**Premios propios de un mapa (1.5.0):** `maps` dentro de una caja en `cases/cases-templates.yml`. `maps: {}` — premios comunes en todas partes. El nombre del mapa es un grupo de `world-groups`, su nombre corto o el de un mundo; si no existe, la consola avisa. Por comando: `/ibcase template map donate here copy|empty|reset` y `/ibcase addprize`. → [Una caja, premios propios en cada mapa (1.5.0)](GUIDE.es.md#case-maps)

Permisos: `ibeconomy.case.admin` (OP) — crear cajas, llaves y tótems; `ibeconomy.case.use` (todos) — abrir. Operaciones de dinero en el historial: `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Placeholders: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<plantilla>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Archivos de monedas

Cada archivo en `currencies/` es una moneda; el nombre del archivo es su id (`dollars`, `rubies`). Copia un archivo para añadir una moneda.

| Ajuste | Por defecto (dollars / rubies) | Qué hace |
|---|---|---|
| `primary` | `true` / `false` | La moneda principal (Vault, tiendas, trabajos). Exactamente una. |
| `enabled` | `true` | Encendido/apagado. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Nombres. |
| `symbol` | `$` / `♦` | Símbolo. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Cómo se ven las cantidades. |
| `decimals` | `2` / `0` | Decimales. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Objeto en los menús. |
| `per-world-group` | `true` / `false` | `true` — saldo propio en cada mapa; `false` — uno para el servidor. |
| `starting-balance` | `500` / `0` | Dinero de un jugador nuevo. |
| `starting-balance-per-group` | `{}` | Por mapa: `hub_group: 0` (o `/ibe startbalance`). |
| `max-balance` | `-1` | Máximo (`-1` — ninguno). |
| `allow-negative` / `min-balance` | `false` / `0` | Si se permite deuda y hasta dónde. |
| `pay.enabled` | `true` | Se puede enviar con `/pay`. |
| `pay.tax-percent` | `0` | Impuesto de transferencia. |
| `pay.minimum` | `1` | Transferencia mínima. |
| `pay.cooldown-seconds` | `0` / `5` | Pausa entre transferencias. |
| `protected-from-wipes` | `false` / `true` | Un borrado necesita `--force`. |
| `permission` | `""` | Quién puede verla y usarla (vacío — todos). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Comando propio: `/rubies give|take|set`. |
| `show-in-top` | `true` | Aparece en `/baltop`. |

<a id="casino"></a>
## Casino

Nueve juegos y el menú `/casino` — [cómo funcionan](GUIDE.es.md#casino). Apagado por defecto. `<juego>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Archivos: `game/casino.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `casino.enabled` | `true` | Encender/apagar todo el casino (juegos de azar). |
| `casino.command` / `aliases` | `casino` / `[]` | El comando del menú. |
| `casino.allow-extra-currencies` | `false` | Se pueden apostar rubíes y otras monedas extra (`false` — solo la principal, diga lo que diga `currency`). |
| `casino.daily-loss-limit` | `0` | Cuánto puede perder un jugador al día en todos los juegos juntos; `0` — sin límite. |
| `casino.broadcast-win` | `10000` | Anunciar en el chat premios mayores que esto; `0` — nunca. |
| `casino.block-alts` | `true` | No se juega contra la propia multicuenta (misma IP). |
| `casino.disabled-maps` | `[hub]` | Mapas para los que nadie puede jugar, p. ej. `[hub]`. Un holograma, botón, NPC o tragaperras con mapa juega para su mapa incluso en el hub. |
| `casino.<juego>.enabled` | `true` | Encender/apagar un juego. |
| `casino.<juego>.command` / `aliases` | — | El comando del juego (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<juego>.currency` | `""` | Moneda; `""` — la principal. |
| `casino.<juego>.min` / `max` | `10` / `100000` · `50000` · `10000` | Límites de apuesta (juegos entre jugadores 100000, contra el servidor 50000, tragaperras 10000). |
| `casino.<juego>.daily-plays` | `10` · `0` | Partidas al día por jugador: contra el servidor `10`, entre jugadores `0`; `0` — sin límite. `ibeconomy.casino.unlimited` lo ignora. |
| `casino.<juego>.quick-bets` | `[100, 1000, 5000, 10000]` | Botones de apuesta en los menús del juego. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Comisión del bote de jugadores para el tesoro, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Apuestas abiertas por jugador en el tablero · cuánto esperan. |
| `casino.coinflip.expire-seconds` | `60` | Cuánto espera un desafío directo. |
| `casino.coinflip.broadcast-bet` | `10000` | Anunciar en el chat apuestas mayores que esto; `0` — nunca. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Duración de la ronda tras el segundo jugador · reembolso si nadie entra · jugadores por ronda. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Cuánto espera un desafío · tiempo para elegir. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Ventaja del servidor, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Tiempo de apuestas · velocidad del multiplicador · punto más alto. |
| `casino.roulette.round-seconds` | `30` | Tiempo entre giros. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Pagos (× la apuesta) por rojo, negro, verde. |
| `casino.mines.default-mines` | `3` | Minas cuando solo se da la cantidad. |
| `casino.tower.default-mode` | `medium` | `easy` (4 losas) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` abre las tragaperras en cualquier sitio (sin máquina). |
| `casino.slots.symbols` | 6 símbolos | Símbolos: `item`, `weight` (frecuencia), `pay3` (tres iguales, × apuesta), `pay2` (pareja). El menú muestra el % de retorno. |

Además: `treasury.collect.casino` (`true`) — la comisión del jackpot y PPT va al tesoro (para cara o cruz `treasury.collect.coinflip`). Tipos en el historial: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Las tragaperras se guardan en `casino-slots.yml`. Permisos: `ibeconomy.casino`, `ibeconomy.casino.<juego>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Subasta y correo

`/ah` y `/ibmail` — [cómo funcionan](GUIDE.es.md#auction). Cada mapa tiene su propia subasta.

Archivos: `shops/auction.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `auction.enabled` | `true` | Encendido/apagado. |
| `auction.command` / `aliases` | `ah` / `[auction]` | El comando de la subasta. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | El comando del correo. |
| `auction.disabled-maps` | `[hub]` | Aquí la subasta no se abre; el jugador ve dónde funciona. El correo funciona en todas partes. |
| `auction.currencies` | `[dollars]` | Monedas para vender; la primera si no se indica ninguna. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Cuánto dura un lote a precio fijo · una subasta con pujas. |
| `auction.bid-step-percent` | `5` | La siguiente puja es al menos tanto % mayor. |
| `auction.anti-snipe-seconds` | `60` | Una puja en los últimos segundos alarga la subasta ese tiempo. |
| `auction.listing-fee-percent` | `0` | Tarifa por publicar y cambiar el precio, % del precio, al tesoro. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Impuesto de venta % por permiso; cuenta el menor. Cualquier permiso o grupo. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Lotes a la vez por permiso; cuenta el mayor. |
| `auction.price-limits.<moneda>.min` / `max` | `1` / `0` | Límites de precio; `0` — sin límite. |
| `auction.blacklist` | bedrock, barrera, bloques de comandos, generador… | Lo que no se puede vender ni enviar. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | nuestro correo con nombre propio: CMI y EssentialsX suelen ocupar `/mail`, `/ibmail` es siempre nuestro; lo usan los mensajes del plugin. `""` — no hace falta (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Anunciar lotes nuevos desde este precio en su mapa. |

Además: `treasury.collect.auction` (`true`) — el impuesto y las tarifas van al tesoro del mapa. Lotes y correo se guardan en `auction-data.yml`. Historial: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Permisos: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Misiones

`/quests` — [cómo funcionan](GUIDE.es.md#quests).

Archivos: `game/quests.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `quests.enabled` | `true` | Encendido/apagado. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | El comando. |
| `quests.disabled-maps` | `[hub]` | Aquí las misiones no cuentan. |
| `quests.maps` | `[]` | Mapas con sus propias misiones y progreso; vacío — todos menos `disabled-maps`. |
| `quests.currency` | `""` | Moneda de las recompensas; `""` — la principal. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Misiones por día · por semana. |
| `quests.pool.<id>.period` | `daily` | `daily` o `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Material, mob, caja o juego (sirve parte del nombre: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Cuánto hace falta. |
| `quests.pool.<id>.name` / `icon` | — | Nombre (funciona `{t:clave}`) · icono. |
| `quests.pool.<id>.maps` | `[]` | Solo estos mapas; vacío — cualquiera. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (pase de temporada), `commands`. |

<a id="season-pass"></a>
## Pase de temporada

`/pass` — [cómo funciona](GUIDE.es.md#season-pass).

Archivos: `game/pass.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `pass.enabled` | `true` | Encendido/apagado. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | El comando. |
| `pass.reset` | `monthly` | Nueva temporada: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — pase propio en cada mapa; `server` — uno para el servidor, dinero al mapa elegido. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Mapas con pase (per-map); vacío — todos menos `disabled-maps`. |
| `pass.map-levels.<mapa>` | `{}` | Niveles y recompensas propios para un mapa (si no, `levels`). |
| `pass.xp-per-level` | `100` | XP por nivel. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Quién recibe la rama premium · cómo se llama en el menú. |
| `pass.levels.<n>.free` / `premium` | 10 niveles | Una recompensa: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Eventos económicos

[Cómo funcionan](GUIDE.es.md#economy-events).

Archivos: `economy/economy-events.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `economy-events.enabled` | `true` | Encendido/apagado de todos los eventos. |
| `economy-events.announce` | `true` | Anunciar inicio y fin en el chat. |
| `economy-events.click` | `chat` | `/events` y clic en el holograma: `chat` — lista en el chat, `menu` — menú. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | El comando de la lista de eventos. |
| `economy-events.list.<id>.enabled` | `false` (ejemplos) | Encendido/apagado de un evento. |
| `economy-events.list.<id>.name` | — | Nombre (funciona `{t:clave}`). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; vacío — cada día. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Hora (del servidor); puede pasar la medianoche. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Dinero por mobs y mineral ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | Precios de `/sell` ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | XP del pase por misiones ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Descuento en la tienda de donaciones, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Bajar la ventaja del casino tantos %. |
| `economy-events.list.<id>.maps` | `[]` | Solo estos mapas; vacío — todos. |

<a id="main-menu"></a>
## Menú principal

[Cómo se ve](GUIDE.es.md#main-menu).

Archivos: `interface/menu.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `menu.enabled` | `true` | Activar/desactivar. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Comando. |
| `menu.style` | `chest` | `auto` — una ventana de diálogo de Minecraft en servidor y cliente 1.21.6+, un cofre para los demás; `dialog` — siempre intentar la ventana; `chest` — siempre un cofre (por defecto desde 1.5.5, un cofre normal para todos). |
| `menu.columns` | `2` | Botones por fila en la ventana (1-4). |
| `menu.button-width` | `150` | Ancho del botón en la ventana. |
| `menu.hide-unavailable` | `true` | Ocultar botones de funciones desactivadas. |
| `menu.home-button` | `true` | «Atrás» abajo: a la ventana anterior; `false`: sin botón |
| `menu.home-menu` | `hub` | Tu propio menú «principal» de `menus/` (archivo sin `.yml`) para mapas sin menú propio (`hand-item: true`). `hub` — el menú del hub (por defecto), `""` — el menú de economía |
| `menu.one-world-preview` | `true` | Servidor nuevo con un solo mundo y mapas sin configurar: los menús, tiendas, kits, almacén y herrero de Anarquía y Supervivencia se abren para verlos, y el chat dice qué configurar. Se apaga solo cuando tu mundo está en `maps` de un menú de mapa. `false` — no abrir nunca |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Mundo para `[action] hub` si no hay comando `/hub` (sin importar mayúsculas). `hub-use-command: false` — siempre a este mundo. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` y otros sin palabras abren una [ventana con botones](GUIDE.es.md#windows). `false`: responden en el chat como antes. Los comandos con palabras funcionan siempre |
| `menu.dialog-screens` | `true` | Ventanas también para funciones (1.21.6+): banco, depósitos, cambio, lotería, seguro, recompensas, cuentas compartidas, metas, recompensa diaria, top. `false` — sus cofres y chat de antes. |
| `menu.clan-dialogs` | `true` | Clanes: cantidades, nombre, etiqueta y descripción se escriben en una ventana (1.21.6+). `false` — en el chat. Los menús del clan son siempre cofres. |
| `menu.extra-lines` | `[]` | Líneas propias bajo el saldo (colores `&`, PlaceholderAPI). |
| `menu.buttons.<id>.action` | el id | Una acción de clic como `click` de los hologramas: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<plantilla>`... |
| `menu.buttons.<id>.command` | — | Un comando del jugador en vez de una acción; `{player}`, `{amount}`, `{text}` salen de `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Campos de la ventana (`player`, `amount`, `text`). En el cofre el comando va a la línea del chat. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Objeto del cofre, color del nombre, nombre propio (vacío — de lang), permiso (sin permiso — sin botón). `symbol` — un símbolo antes del nombre (`""` — ninguno). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | La sección de administración (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Los mismos campos que los botones; cada uno con su permiso. |

<a id="custom-menus"></a>
## Menús propios (1.4.5)

[Cómo se ve](GUIDE.es.md#custom-menus).

Archivos: `interface/custom-menus.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `custom-menus.enabled` | `true` | Activar/desactivar. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | El comando: open, list, reload. |
| `custom-menus.folder` | `menus` | Carpeta de los menús dentro de plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Sonido tras comprar / vender. |
| `custom-menus.dynamic-prices.enabled` | `false` | Precios flotantes de los artículos shop:. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Cada step unidades compradas/vendidas el precio cambia un change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Límites del precio en % del base. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Velocidad de vuelta al precio normal. |
| `custom-menus.dynamic-prices.per-map` | `true` | Cada mapa con su precio. |

<a id="jobs"></a>
## Trabajos (1.4.5)

[Cómo se ve](GUIDE.es.md#jobs).

Archivos: `game/jobs.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Activar y el comando. |
| `jobs.currency` | `""` | Moneda del pago (vacío — la principal del mapa). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Trabajos a la vez; más por permiso. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Pausa tras dejarlo; se conserva el nivel. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Nivel máximo; +% de paga por nivel. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | Exp. al nivel = xp-base × nivel^xp-power; exp. por 1 de paga. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Paga sobre la barra; mapas sin paga. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | No pagar bloques colocados ni mobs de generador. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {CLAVE: paga}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Potenciadores (1.4.5)

[Cómo se ve](GUIDE.es.md#boosters).

Archivos: `game/boosters.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Activar y el comando. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Qué multiplican. |
| `boosters.stack` | `true` | Personal × global; false — el mayor. |
| `boosters.to-treasury` | `true` | El dinero va al tesoro. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (vacío — principal; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Estatuas del top (1.4.5)

[Cómo se ve](GUIDE.es.md#top-statues).

Archivos: `holograms/top-statues.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Activar y el comando. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand o head; armadura por puesto; sin hitbox. |
| `top-statues.check-seconds` | `5` | Cada cuánto se revisan. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Altura del rótulo, tamaño de cabeza, fondo. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Distancia entre estatuas del podio y altura. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Colores y líneas del rótulo ({color} {place} {name} {amount} {currency} {map}). |

Archivos: `game/daily.yml` · `shops/traders-settings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Día de racha → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Precios flotantes de comerciantes; false — fijos (1.4.5). |
| `traders.shop-floor` | `true` | `true`: el mercader de monedas nunca vende más barato que el `/shop` del mapa donde está |

<a id="menu-items"></a>
## Objetos de menú (1.4.5)

[Cómo se ve](GUIDE.es.md#menu-items).

Archivos: `interface/menu-items.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `menu-items.enabled` | `true` | Activar/desactivar. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Cuándo se dan. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Casilla a seleccionar (-1 — no); retraso. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | No se guarda en cofres; clic izq. también abre; clic derecho en el inventario abre. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Se mueve por el propio inventario; Q lo oculta y vuelve cada vez que se entra en un mapa (`join` — solo en la próxima conexión). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Reemplazar objetos viejos de ItemJoin; modos sin objetos. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — los demás), except-worlds, slot, material, name, lore, glow, model-data, open (menú) o action, permission. |

<a id="join-kits"></a>
## Kits: al entrar, por comando y por clic (1.4.6–1.4.7)

[Cómo se ve](GUIDE.es.md#join-kits). Los kits están en `plugins/IBEconomy/game/kits.yml`; cada opción se describe al inicio del archivo.

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `join-kits.enabled` | `true` | Activar/desactivar. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Comprobar también al cambiar de mundo; retraso tras entrar. |
| `join-kits.to-treasury` | `true` | El dinero de los kits de pago va al tesoro. |

<a id="promotions"></a>
## Promociones de la tienda y precios de /sell

Archivos: `shops/sell.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `sell.floating.per-map` | `true` | Cada mapa tiene su propio precio flotante de `/sell`: el trigo vendido en Anarquía se abarata solo en Anarquía. `false` — un precio para todos los mapas. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Un descuento en un artículo hasta una fecha (`"2026-12-31 23:59"`, vacío — sin fin); el precio viejo aparece tachado. |
| `shops/shop.yml`: `stock` | — | Cuántas unidades puede comprar todo el servidor; la descripción muestra lo que queda y luego «Agotado». |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Un artículo de la tienda al día (el mismo para todos) es el artículo del día con este descuento. |

Los descuentos no se suman: cuenta el mayor entre la oferta, el artículo del día, el descuento de rango y el del [evento](#economy-events). [Cómo se ve](GUIDE.es.md#donation-shop).

**Actualizar desde 1.3.x.** `config-version` ahora es `12` (1.4.0). En el primer inicio se añaden a `config.yml`, con comentarios, las secciones `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` y `treasury.collect.auction`; sus valores no se tocan. Las plantillas nuevas de hologramas (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) y de comerciantes se añaden a `holograms/holograms-templates.yml` y `shops/traders-templates.yml` al iniciar y con `/ibe reload`. Para la versión nueva de una plantilla que ya tiene, bórrela del archivo y use `/ibe reload`. **Desde 1.4.1** (`config-version: 13`) el primer inicio además repara los archivos una vez: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` y `cases/cases-templates.yml` reciben el orden y los comentarios de una instalación nueva, se añade cada ajuste que falte (sus propias listas — mapas, misiones, niveles, eventos, escaleras de rangos, tiendas — no se tocan), los valores vacíos donde debería haber `false` vuelven a `false` y se quita la vieja sección `coinflip:`. Sus valores se conservan; una copia de cada archivo cambiado queda como `*.before-1.4.1`.

<a id="v150"></a>
## Nuevo en 1.5.0: pedidos, bolsa, tiendas, cofre vendedor, comandos de pago, votos

[Asistente de configuración](GUIDE.es.md#setup-wizard) · [Editor en el juego](GUIDE.es.md#editor) · [Pedidos de compra](GUIDE.es.md#orders) · [Bolsa e historial de precios](GUIDE.es.md#market) · [Tiendas: escaparate y búsqueda](GUIDE.es.md#player-shops) · [Cofre vendedor y vara](GUIDE.es.md#sell-chests) · [Comandos de pago](GUIDE.es.md#command-costs) · [Recompensas por votos](GUIDE.es.md#votes) · [Autobalance](GUIDE.es.md#auto-balance) · [Detección de dupes](GUIDE.es.md#dupe-watch)

Archivos: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Encendido, el comando y sus alias. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Monedas de los pedidos; mapas sin pedidos. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Horas hasta que un pedido se cierra y vuelve el dinero; máximo de objetos por pedido. |
| `orders.tax / limits` | `5 / 5` | Impuesto del vendedor, % y cuántos pedidos a la vez: escalas de permisos. |
| `orders.announce / blacklist` | `false / []` | Anunciar pedidos nuevos en el mapa; objetos que no se pueden pedir. |
| `auction.price-history.enabled / days` | `true / 30` | Historial de precios en `/ah`; cuántos días se guarda. |
| `market.sell-price-multiplier` | `1.65` | Precio base de los artículos `auto` = precio de `/sell` × este número. Por debajo de 1.5 podrían revender con ganancia. |
| `market.shop-floor` | `true` | `true`: un objeto con precio propio en el `/shop` del mapa nunca se vende más barato en el mercado |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Cuánto puede alejarse el precio del base; diferencia entre compra y venta. |
| `market.step / move-percent` | `256 / 5` | Cuántas unidades mueven el precio y qué %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Con qué rapidez vuelve al precio base; movimiento aleatorio por hora. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Ganancia diaria por jugador en la bolsa (escala de permisos, 0 — sin límite); máximo de unidades por trato. |
| `market.per-map / disabled-maps` | `true / [hub]` | Precios propios en cada mapa; mapas sin bolsa. |
| `shops/exchange-market.yml`: `goods` | `auto` | Artículos: `auto`, un número o `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Escaparate sobre el cofre: encendido, etiqueta de precio, ocultar vacías, altura, tamaño, distancia. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teletransporte desde `/findshop` (también requiere el permiso); recarga. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordenadas en `/findshop`; el comando con tus tiendas. |
| `player-shops.server-signs` | `true` | Mostrar en `/findshop` los carteles `[Buy]` / `[Sell]` del servidor, marcados «Tienda del servidor». |
| `sell-chests.daily-limit` | `10000` | Límite diario estricto, común a todos los cofres y la vara del jugador. No existe «sin límite». |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Cada cuánto vende el cofre, % del precio de `/sell`, cofres por jugador, precio de `/sellchest buy` (0 — no se vende). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Objeto de la vara, usos (0 — infinitos), % del precio de `/sell`, precio de `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Dónde funciona la vara en zonas protegidas: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Si los potenciadores y eventos aumentan este ingreso (el límite sigue). |
| `command-costs.commands.<command>` | `0` | Precio de un comando: `0` — gratis, `50`, `"5 rubies"`; `"kit vip"` — solo con ese argumento. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Desde qué precio pedir repetir (0 — nunca); avisar del cobro; dinero al tesoro. |
| `votes.money / currency / commands` | `250 / "" / []` | Dinero y comandos de consola por cada voto. |
| `votes.streak / party` | `3, 7 / 50` | Regalos por días seguidos; meta común para todos los conectados. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sitios en `/vote`; mapa para los dólares del hub; cuántos votos esperan a un jugador desconectado. |
| `auto-balance.enabled / report-only` | `false / false` | Apagado por defecto; `report-only: true` — solo informe, nada cambia. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Meta de crecimiento, % al día; tolerancia; paso máximo diario; límites del cambio de ingresos. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Qué cambia; en cuántos días se mide; hora de la revisión. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Cuántas unidades «de la nada» causan alerta; cada cuánto revisar. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Congelar el dinero del jugador ante una alerta; números ocultos en objetos valiosos no apilables. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Ahora tributan también el sueldo de los trabajos y el cofre vendedor (se añade solo a tu lista). |

<a id="v151"></a>
## Nuevo en 1.5.1: logros, colecciones, contratos, subasta en vivo, regalos, wipe

[Logros](GUIDE.es.md#achievements) · [Colecciones](GUIDE.es.md#collections) · [Contratos del servidor](GUIDE.es.md#contracts) · [Subasta en vivo](GUIDE.es.md#live-auction) · [Mis estadísticas](GUIDE.es.md#my-stats) · [Regalos de la tienda de donaciones](GUIDE.es.md#gifts) · [Cajas con el ratón](GUIDE.es.md#case-editor) · [Revisar los ajustes](GUIDE.es.md#doctor) · [Tiendas de ShopGUI+ y EconomyShopGUI](GUIDE.es.md#shop-import) · [Gestión desde la web e informe de Discord](GUIDE.es.md#web-manage) · [Wipe de dinero programado](GUIDE.es.md#wipe-schedule) · [Archivos en carpetas, hologramas, placeholders](GUIDE.es.md#v151-files)

Archivos: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Encendido, el comando y sus alias. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Monedas de los pedidos; mapas sin pedidos. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Horas hasta que un pedido se cierra y vuelve el dinero; máximo de objetos por pedido. |
| `orders.tax / limits` | `5 / 5` | Impuesto del vendedor, % y cuántos pedidos a la vez: escalas de permisos. |
| `orders.announce / blacklist` | `false / []` | Anunciar pedidos nuevos en el mapa; objetos que no se pueden pedir. |
| `auction.price-history.enabled / days` | `true / 30` | Historial de precios en `/ah`; cuántos días se guarda. |
| `market.sell-price-multiplier` | `1.65` | Precio base de los artículos `auto` = precio de `/sell` × este número. Por debajo de 1.5 podrían revender con ganancia. |
| `market.shop-floor` | `true` | `true`: un objeto con precio propio en el `/shop` del mapa nunca se vende más barato en el mercado |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Cuánto puede alejarse el precio del base; diferencia entre compra y venta. |
| `market.step / move-percent` | `256 / 5` | Cuántas unidades mueven el precio y qué %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Con qué rapidez vuelve al precio base; movimiento aleatorio por hora. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Ganancia diaria por jugador en la bolsa (escala de permisos, 0 — sin límite); máximo de unidades por trato. |
| `market.per-map / disabled-maps` | `true / [hub]` | Precios propios en cada mapa; mapas sin bolsa. |
| `shops/exchange-market.yml`: `goods` | `auto` | Artículos: `auto`, un número o `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Escaparate sobre el cofre: encendido, etiqueta de precio, ocultar vacías, altura, tamaño, distancia. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teletransporte desde `/findshop` (también requiere el permiso); recarga. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordenadas en `/findshop`; el comando con tus tiendas. |
| `player-shops.server-signs` | `true` | Mostrar en `/findshop` los carteles `[Buy]` / `[Sell]` del servidor, marcados «Tienda del servidor». |
| `sell-chests.daily-limit` | `10000` | Límite diario estricto, común a todos los cofres y la vara del jugador. No existe «sin límite». |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Cada cuánto vende el cofre, % del precio de `/sell`, cofres por jugador, precio de `/sellchest buy` (0 — no se vende). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Objeto de la vara, usos (0 — infinitos), % del precio de `/sell`, precio de `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Dónde funciona la vara en zonas protegidas: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Si los potenciadores y eventos aumentan este ingreso (el límite sigue). |
| `command-costs.commands.<command>` | `0` | Precio de un comando: `0` — gratis, `50`, `"5 rubies"`; `"kit vip"` — solo con ese argumento. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Desde qué precio pedir repetir (0 — nunca); avisar del cobro; dinero al tesoro. |
| `votes.money / currency / commands` | `250 / "" / []` | Dinero y comandos de consola por cada voto. |
| `votes.streak / party` | `3, 7 / 50` | Regalos por días seguidos; meta común para todos los conectados. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sitios en `/vote`; mapa para los dólares del hub; cuántos votos esperan a un jugador desconectado. |
| `auto-balance.enabled / report-only` | `false / false` | Apagado por defecto; `report-only: true` — solo informe, nada cambia. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Meta de crecimiento, % al día; tolerancia; paso máximo diario; límites del cambio de ingresos. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Qué cambia; en cuántos días se mide; hora de la revisión. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Cuántas unidades «de la nada» causan alerta; cada cuánto revisar. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Congelar el dinero del jugador ante una alerta; números ocultos en objetos valiosos no apilables. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Ahora tributan también el sueldo de los trabajos y el cofre vendedor (se añade solo a tu lista). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Sí/no, comando, alias, mapas donde nada cuenta. La lista: `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Avisar a los jugadores del mapa; empezar de cero tras el wipe de dinero del mapa. |
| `collections.*` | `[hub]` | Lo mismo para colecciones. La lista: `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Sí/no, comando, mapas sin contratos, cuántos a la vez por mapa. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Iniciar plantillas al azar; pausa entre contratos; jugadores necesarios en el mapa. |
| `contracts.auto-reward-multiplier` | `1.5` | Recompensa `auto` = precio `/sell` × cantidad × este número. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Pagar lo entregado si se acaba el tiempo; desde qué %, se dan objetos y comandos. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Máximo % por jugador; mensajes en el chat; recordatorio antes del final. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Sí/no, comando para pujar, alias. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Dónde puede haber subasta en vivo; moneda (vacío — principal). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Cada cuánto; jugadores necesarios; duración. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Paso de la puja; cuánto alarga una puja tardía; avisar a otros mapas. |
| `auction.live.bids-from-hub` | `true` | La ventana se abre con `/bid` o con un clic en el holograma: botones de puja (mínima, +10%, +25%, +50%) y suma propia. También desde el hub (`auction.live.bids-from-hub`): el dinero sale del mapa de la subasta y el premio se entrega en cuanto el ganador entra en ese mapa. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Sí/no, comando, alias. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Regalos en la tienda; ids que no se pueden regalar. |
| `web-panel.manage.enabled` | `false` | Cambios desde el panel web. Desactivado por defecto. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Qué se puede cambiar desde la web; máximo por operación (0 — sin límite). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Informe de Discord: desactivado, hora, monedas (vacío — todas), cuántos ricos. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Desactivado; fecha: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; mapas. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Moneda (vacío — principal); cuánto conserva cada uno; avisos, minutos antes. |
| `wipe-schedule.rewards` | `1, 2, 3` | Premios por puesto: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Cada objeto una vez con ventana de todas sus ofertas (`true`) o todos los lotes mezclados (`false`). [→](GUIDE.es.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Mercado donante: on/off, comando, monedas, mapas cerrados, duración, tarifa, impuesto y límites por permiso, límites de precio, anuncios. [→](GUIDE.es.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Top de muertes y tiempo: on/off, comandos, mapas que no cuentan, puestos en el chat, minutos para la misma víctima, contar la misma IP, minutos AFK. [→](GUIDE.es.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Premios de estos tops: on/off, mínimo de muertes y minutos, y por período la moneda, del tesoro o no, premios para 1.º, 2.º y 3.º. [→](GUIDE.es.md#activity-rewards) |
| `traders.hologram` | `true` | Etiquetas de todos los comerciantes: `true` — la de cada uno, `name` — solo nombres, `none` — nada. [→](GUIDE.es.md#labels) |
| `quick-edit.enabled` | `true` | Shift+clic derecho en un holograma, aldeano, estatua o caja abre su ficha del editor (OP o `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Barra de progreso: símbolos, colores, largo, porcentaje. [→](GUIDE.es.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Antes de cualquier wipe devolver dinero de pedidos, pujas, depósitos y recompensas, anular cheques antiguos. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Novedades de 1.5.4: ajustes en archivos aparte

Cada archivo empieza con una explicación y ejemplos en inglés y ruso. En cada uno: `enabled`: encender o apagar, `command` y `aliases`: nombres de comandos, `maps`: [dónde funciona](GUIDE.es.md#v154-maps).

| | Ajuste | Por defecto | Qué hace |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | dirección de la web; dónde se muestra |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | constructor: un sitio paga una vez; cada bloque propio roto anula otro siguiente |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` abre la ventana |
| `shops/server-shops.yml` | `guard` | `1.4` | el precio de compra nunca baja de venta × este número |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | cuántas veces más cuesta comprar |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 en minas; Shift rompe uno; cuánto más duro puede ser el vecino |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | sueldo: activo, cada cuántos minutos de juego |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | largo y aspecto del prefijo |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | palabrotas, excepciones, palabras reservadas |
| `game/zones.yml` | `daily-limit` | `30000` | cuánto pagan al día la mina y el aserradero |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | golpes por árbol, pausa mínima, descanso del árbol en segundos |
| `game/zones.yml` | `forest.pay` | `3 … 5` | paga por tipo de árbol |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | premio: cada cuántos árboles (bloques), cuánto |
| `game/zones.yml` | `board.mode` | `own` | quién dibuja el panel: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | mejoras: de quién, niveles, % por nivel, primer precio, aumento |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | venta automática: mapas, cada cuánto, barra rápida también |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | precio de cada página; páginas de regalo; vaciar en el wipe |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | mapas donde no funciona |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | mapas donde no funciona |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | precio de reparación completa por material; recargo por nivel de encantamiento, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | precio del nivel 1; tope propio; lo que no se vende |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | bebidas y vapers; los vapers están apagados |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | precio, minutos por jugador, segundos entre dos, enlaces |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | pestañas; mapas ocultos |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: cada caso aparte |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | encargos al día, paga = precio `/sell` × esto, extra por nivel, %, confianza por nivel |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | El camino del novato: activado, comando, aviso en el hub, segundos tras entrar, cada cuánto recordar, si se pueden omitir pasos. [→](GUIDE.es.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Camino de un mapa: mapas, pasos (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) y el gran premio `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Trasladar objetos entre Anarquías (1.5.8). [→](GUIDE.es.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | precio de un traslado para los mapas sin precio propio; vacío — la moneda de donación (rubíes); o el nombre de otra, por ejemplo `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | cuántos traslados al día tiene un jugador, 0 — sin límite |
| `game/item-transfer.yml` | `new-map-days` | `0` | una Anarquía nueva está cerrada a los traslados estos días desde su apertura, para que los ricos no la dominen. 0 — abierta enseguida |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | tras un combate con un jugador no hay traslados durante estos segundos; cuántas pilas caben en un traslado, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | el botón «Llevar dinero»; comisión sobre el dinero, %; no más de esto por traslado, 0 — sin límite |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | lo que no se puede trasladar; `*` — cualquier letra: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — los bloques de protección se pueden trasladar. Al principio no: en el mapa nuevo se fabrican o se compran otra vez. Los bloques normales de hierro, oro y diamante no cuentan como protección y sí se trasladan |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | Arenas PvP; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | premio por muerte: dinero, otra moneda, objetos, comandos |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Dónde aparece: en un lugar al azar o en los puntos que usted marcó |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Protección al entrar, segundos: cuántos segundos no se puede pegar a un recién llegado; 0 — sin protección |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Los objetos se conservan al morir · Los niveles se conservan: `keep-items`: apagado, los objetos son para quien mató; encendido, siempre se quedan; `keep-levels`: lo mismo para los niveles |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Precio de entrada: 0 — gratis; el dinero va a la tesorería |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Qué se permite: perlas, manzanas, pociones, bebidas, tótems, escudos, arcos, cristales, tridentes, mazas, cañas de pescar. La fruta de chorus, los élitros y volar están prohibidos al principio |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Otros objetos prohibidos: cualquier objeto, por ejemplo `NETHERITE_*` o `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Solo por la entrada: a pie no se entra, solo por la entrada |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Comandos prohibidos en la arena: no funcionan en la arena ni sin combate: casa (`sethome`), llamar amigos (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, reparar. La lista se cambia; `sethome` cierra también `/cmi sethome`. En los ajustes comunes de las arenas |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Techo de la valla · Altura de la cúpula: el techo plano está a la altura de los muros. La cúpula empieza en lo alto de los muros y sube suavemente hacia el centro: muros hasta 85, altura de la cúpula 16 — 101 en el centro. 0 — la altura se calcula sola. Una valla ya puesta se rehace sola en unos segundos |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | protección contra trampas: la misma víctima cuenta 10 veces al día, los jugadores de una misma dirección no cuentan |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | El marcador de la arena y TAB. [→](GUIDE.es.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Duelos con apuesta; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Apuesta mínima; Apuesta máxima; Apuesta inicial; Paso de los botones; Al tesoro, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Tiempo para responder, segundos; Cuenta atrás, segundos; Combate más largo, minutos; Volver de la arena tras, segundos; Sin arena de duelos: usar la común; Permitir la misma dirección; Los demás no intervienen |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Nadie golpea: empate a los, minutos; Segundos para salir antes del combate |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Trampa: un cubo de obsidiana (1.6.0). [→](GUIDE.es.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Cuántos segundos dura; Se puede repetir en, segundos; Lado del cubo, bloques (5: 3×3 por dentro, 7: 5×5 por dentro) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Bloque del cubo; El objeto en la mano; Brilla |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | en el centro un fragmento de netherita, arriba y abajo bloques de diamante, a izquierda y derecha perlas de ender, obsidiana en las cuatro esquinas. Los jugadores ven la receta con `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Objetos de combate; `maps` — Dónde funciona; Donde no se puede pelear (1.6.0). [→](GUIDE.es.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Vender solo en la subasta |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | El objeto en la mano; Nombre; Brilla; Se puede repetir en, segundos; Radio, bloques |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Efectos; Arden, segundos; Congelados, segundos |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Los talismanes y esferas se llevan en la mano izquierda (tecla F) y funcionan mientras estén ahí; uno a la vez. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Se puede fabricar; Cuántas salen |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Modo combate; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | cuántos segundos dura un combate |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | prohibir comandos; cuáles se permiten |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | apagar el vuelo; prohibir los élitros |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | tiempo sobre la barra; tras tu golpe, `hit-seconds` segundos: nombre, corazones y daño, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Cuánto mostrarla, segundos |
| `pvp/combat.yml` | `top-bar` | `false` | la salud del rival también en una barra arriba; al principio apagado, arriba va el jefe |
| `pvp/combat.yml` | `quit-is-death` | `true` | salió en combate — muere |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | sus mensajes de muerte: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | a un novato no le pegan los primeros 30 minutos de juego; él quita la protección con `/pvpmode on`; 0 — apagado |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | pausa entre manzanas encantadas 20 segundos, entre doradas ninguna |
| `pvp/combat.yml` | `toggle.enabled` | `false` | un jugador apaga su PvP con `/pvpmode off`. Apagado; hace falta también el permiso `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | receta de la manzana dorada encantada: una manzana y 8 bloques de oro. El juego no la tiene, por eso está apagada al principio |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Eventos: airdrop; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | venir solo; `false` — solo con el botón y el comando del admin |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | cada cuántos minutos y cuánto añadir al azar para que nadie adivine la hora |
| `events/airdrop.yml` | `min-players` | `2` | cuántos jugadores debe haber en el mapa; si hay menos, el evento espera |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | días de la semana y horas del servidor; vacío — cada día |
| `events/airdrop.yml` | `worlds` | `[]` | en qué mundos del mapa; vacío — en el normal |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | a qué distancia del spawn del mundo cae, en bloques |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | cuándo se abre y cuánto tiempo queda abierto |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | escribir las coordenadas en el chat; rayo sobre la caja. Sin lo primero, los jugadores buscarán el rayo |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | en cada tipo: qué hay dentro, con qué probabilidad, cuántos objetos distintos (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | un jugador llama al airdrop por rubíes con un botón en `/mapevents`. Apagado al principio |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Eventos: comerciante secreto; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — lugar al azar, `spots` — uno de los suyos |
| `events/secret-trader.yml` | `spots` | `[]` | sus lugares: póngase allí y pulse el botón, las veces que quiera |
| `events/secret-trader.yml` | `hint` | `area` | qué dice el chat: `exact` — exacto, `area` — aproximado, `none` — nada |
| `events/secret-trader.yml` | `stay-minutes` | `15` | cuántos minutos se queda |
| `events/secret-trader.yml` | `goods-count` | `5` | cuántos artículos distintos trae de toda la lista |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — cuántos tiene en total, `per-player` — cuántos puede comprar un jugador, `weight` — cuanto mayor, más a menudo sale |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Eventos: concursos; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | peces pescados |
| `events/contests.yml` | `list.<id>.type: ore` | | mineral picado |
| `events/contests.yml` | `list.<id>.type: wood` | | madera talada |
| `events/contests.yml` | `list.<id>.type: mobs` | | criaturas eliminadas |
| `events/contests.yml` | `list.<id>.type: harvest` | | cosecha madura recogida |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Barra arriba; Premios de tres puestos |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Eventos: jefe; Jugadores en línea, mínimo. [→](GUIDE.es.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | en qué arenas: `[all]`: en todas; `[pvp-1, pvp-2]`: en esas; vacío: en ninguna |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | qué criatura, cuánta salud, cómo pega, a qué velocidad va y su tamaño |
| `events/boss.yml` | `list.<id>.money` | `20000` | dinero para todos, se reparte según el daño |
| `events/boss.yml` | `min-damage-percent` | `1` | quien hizo menos de este porcentaje no recibe premio |
| `events/boss.yml` | `start-on` | `all` | `all`: en todas las marcadas a la vez; `random`: cada vez en una de ellas |
| `events/boss.yml` | `no-pvp` | `false` | mientras el jefe vive, los jugadores de la arena no se pegan, para luchar juntos; `false` — pueden, como siempre |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | trucos: rayos, empujar, atraer, quemar, envenenar, llamar sirvientes, furia al final |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | cada cuántos segundos hace un truco |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Cofre de la muerte; En qué arenas (1.6.0). [→](GUIDE.es.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Cada cuántos minutos; Se abre a los, segundos; Se queda, minutos |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Mensajero; `maps` — Dónde funciona (1.6.0). [→](GUIDE.es.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` se paga siempre, `per-100-blocks` — por cada 100 bloques, `max` — nunca más que esto |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | a qué distancia puede estar el destinatario |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | cuánto tiempo se da: `base-seconds` más `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | cuántos paquetes al día; 0 — sin límite |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | perder el paquete al teletransportarse y al morir |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Su propio aspecto de las ventanas nuevas (1.6.0). [→](GUIDE.es.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | apagar y encender su PvP (1.6.0). [→](GUIDE.es.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | kit del clan: cada cuánto, horas previas en el clan, objetos por nivel |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml y shops/shop.yml

**shops/prices.yml** — `default:` precios en todos los mapas (`WHEAT: 2`); `maps: <mapa>:` precios propios de un mapa, `0` — ahí no se compra. Los objetos no listados no se compran. Nombres: materiales de Minecraft.

**shops/shop.yml** — `rows` del menú y luego `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (consola, `%player%`), `permission` (quién puede comprar), `once` (`true` — una compra por jugador). Textos en el idioma del jugador: `{t:clave}` — una línea de `lang/*.yml`, `{key:<plantilla>}` — el nombre de la llave de esa caja. Las llaves de cajas en la tienda son físicas (`... 1 item`). Desde 1.3.4 lo mismo se agrupa por mapa en `shops.<mapa>` (`hub`, `default`, propios), con `title`, `rows` y `delivery` (`map` / `now`) por tienda; un artículo puede cambiar `delivery`. Desde 1.3.5: tiendas con cualquier nombre (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) y los campos de artículo `permission-name`, `owned-permission`, `discounts` — ver la guía.
