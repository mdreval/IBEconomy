<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Guía</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <b>Español</b> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Cómo funciona cada función y cómo configurarla, paso a paso.<br>
Cada ajuste con su valor por defecto: <a href="CONFIG.es.md"><b>guía de configuración</b></a> · Resumen: <a href="README.es.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Contenido

| | | |
|---|---|---|
| **1. [Primeros pasos](#getting-started)** | **6. [Protecciones con bloque](#block-privates)** | **11. [Top, hologramas y pantallas](#tops-and-screens)** |
| [Instalación](#installation) · [Dónde están los ajustes](#settings-files) · [Migración](#moving-in) | **7. [Tienda de regiones](#region-shop)** | [Top](#top) · [Hologramas](#holograms) · [Bienvenida](#join-greeting) |
| [Quién guarda el dinero](#economy-provider) · [Red](#network) | **8. [Tesoro e impuestos](#treasury-and-taxes)** | [Top público](#public-top) · [Bedrock](#bedrock) · [Placeholders](#placeholders) |
| **2. [Monedas y mapas](#currencies-and-maps)** | [Tesoro](#treasury) · [Impuestos](#taxes) · [Pérdida al morir](#death-loss) | **12. [Protección y herramientas de admin](#protection-and-admin)** |
| [Monedas](#currencies) · [Mapas](#maps) · [Hub y mapas cerrados](#map-limits) · [Cambio](#exchange) | **9. [Juegos y comunidad](#games-and-community)** | [Anti-multicuentas](#alt-protection) · [Deshacer y estadísticas](#undo-and-stats) |
| [Dinero entre mapas](#map-transfer) · [Temporadas](#seasons) | [Recompensas](#bounties) · [Lotería](#lottery) · [Metas](#server-goals) | [Copias](#backups) · [Actualizaciones](#update-check) |
| **3. [Pagar y comerciar](#paying-and-trading)** | **10. [Tiendas y donaciones](#shops-and-donations)** | **13. [Discord y panel web](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Carteles](#signs) · [Cuentas](#shared-accounts) | [Tienda de donación](#donation-shop) · [Recarga](#website-top-up) | **14. [Idiomas, comandos, API](#languages-and-api)** |
| **4. [Banco y herramientas de dinero](#bank-and-money-tools)** | [Suscripciones](#subscriptions) | **15. [Comerciantes (NPC)](#traders)** |
| [Banco](#bank) · [Billetes](#banknotes) · [Préstamos](#loans) · [Seguro](#insurance) | | [Tienda](#trader-shop) · [Ventana de aldeano](#trader-merchant) · [Empleados](#trader-clerks) |
| **5. [Ganar dinero](#earning-money)** | | **16. [Cajas y tótems](#cases)** |
| [Por jugar](#playtime-reward) · [Diaria](#daily-reward) · [Mobs y mineral](#mobs-and-ore) | | [Llaves](#case-keys) · [Premios](#case-prizes) · [Tótems](#totems) |
| [Minas](#mines) · [/sell](#sell) · [Premios del top](#top-rewards) | | **17. [Casino](#casino)** · [Juegos](#casino-games) · [Límites](#casino-limits) · [Tragaperras](#casino-slots) |
| **18. [Subasta y correo](#auction)** · [Correo y paquetes](#mail) | **19. [Misiones](#quests)** · **20. [Pase de temporada](#season-pass)** | **21. [Eventos económicos](#economy-events)** |
| **22. [Menú principal](#main-menu)** · **23. [Menús propios (reemplazo de DeluxeMenus)](#custom-menus)** | **24. [Trabajos](#jobs)** · **25. [Potenciadores](#boosters)** | **26. [Estatuas del top](#top-statues)** · **27. [Objetos de menú](#menu-items)** · **28. [Kits: al entrar, por comando y por clic](#join-kits)** |
| **29. [Asistente de configuración](#setup-wizard)** · **30. [Editor en el juego](#editor)** | **31. [Pedidos de compra](#orders)** · **32. [Bolsa e historial de precios](#market)** | **33. [Tiendas: escaparate y búsqueda](#player-shops)** · **34. [Cofre vendedor y vara](#sell-chests)** |
| **35. [Comandos de pago](#command-costs)** · **36. [Recompensas por votos](#votes)** | **37. [Autobalance](#auto-balance)** | **38. [Detección de dupes](#dupe-watch)** |
| **39. [Logros](#achievements)** · **40. [Colecciones](#collections)** | **41. [Contratos del servidor](#contracts)** · **42. [Subasta en vivo](#live-auction)** | **43. [Mis estadísticas](#my-stats)** · **44. [Regalos de la tienda de donaciones](#gifts)** |
| **45. [Cajas con el ratón](#case-editor)** · **46. [Revisar los ajustes](#doctor)** | **47. [Tiendas de ShopGUI+ y EconomyShopGUI](#shop-import)** · **48. [Gestión desde la web e informe de Discord](#web-manage)** | **49. [Wipe de dinero programado](#wipe-schedule)** · **50. [Archivos en carpetas, hologramas, placeholders](#v151-files)** |
| **51. [Todos los comandos, permisos y placeholders](#all-lists)** | **52. [Mercado donante, top de muertes y tiempo, etiquetas](#v152)** | **53. [Clanes](#clan-system)** |
| **54. [Todos los hologramas y sus comandos](#all-holograms)** | **55. [Todos los comandos con ejemplos](#command-examples)** · **56. [Todos los permisos: quién tiene qué](#all-permissions)** | **57. [Placeholders y etiquetas: dónde ponerlos](#where-placeholders)** |
| **58. [Novedades de 1.5.4: tiendas, rangos, aserradero, comprador, almacén](#v154)** | **59. [TAB, CMI y LuckPerms: qué escribir y dónde](#tab-cmi-lp)** | **60. [1.5.4: todos los comandos, permisos, placeholders, acciones y aldeanos](#v154-lists)** |
| **61. [Camino del novato](#newbie-path)** | [Menús y el reloj de la casilla 9 con el ratón](#editor-menus) · [Ventanas en lugar de comandos](#windows) · [Tienda de donaciones y tienda de protección con el ratón](#editor-shops) · [Misiones, trabajos, rangos y premios con el ratón](#editor-rewards) | [Varios hubs iguales: copiar un mapa](#editor-copy) · [Buscar en los ajustes](#editor-search) · [Cambiar el tamaño de una casa, mina o aserradero](#editor-resize) |
| **62. [Trasladar objetos entre Anarquías](#item-transfer)** | [Ejemplo: 4 Anarquías de principio a fin](#item-transfer-example) · [El hacha dorada del plugin: cómo conseguirla](#golden-axe) | |
| **63. [Novedades de 1.6.0: por dónde empezar](#v160)** | [Primero marque los mapas](#work-maps) · [Editor, página 2](#editor-page-2) · [Su propio aspecto de las ventanas nuevas](#window-looks) | **73. [1.6.0: comandos, permisos, placeholders, hologramas y aldeanos](#v160-lists)** |
| **64. [Arenas PvP](#pvp-arena)** | [Crear una arena en un minuto](#arena-make) · [Todos los botones de una arena](#arena-settings) · [El marcador de la arena y TAB](#arena-board) · [Top, hologramas y estatuas](#arena-tops) | **65. [Duelos con apuesta](#duels)** · [Tres duelos](#duel-modes) · [Kits de duelo](#duel-kits) |
| **66. [Modo combate](#combat-mode)** | [Sustituir DeluxeCombat](#replace-deluxecombat) | **72. [Copia de seguridad completa](#full-backup)** |
| **67. [Eventos: airdrop](#airdrop)** · **68. [Eventos: comerciante secreto](#secret-trader)** | **69. [Eventos: concursos](#contests)** · **70. [Eventos: jefe](#boss)** · [Horario: igual para airdrop, comerciante, concursos y jefe](#event-schedule) | **71. [Mensajero](#courier)** |

> [!TIP]
> Cada función se activa y desactiva en `config.yml` (`enabled: true/false`). Desde 1.6.1 los ajustes de las funciones grandes están en sus propios archivos: [qué hay en cada sitio](#settings-files). Cambia un valor y luego `/ibe reload`. Una función desactivada no registra sus comandos.

---

<a id="getting-started"></a>
## 1. Primeros pasos

<a id="installation"></a>
### Instalación

1. Pon `IBEconomy-<versión>.jar` en `plugins/`.
2. Instala **Vault** o **VaultUnlocked** si tus tiendas y trabajos usan Vault (casi todos).
3. Inicia el servidor: aparece `plugins/IBEconomy/` con `config.yml`, `currencies/` y `lang/`.
4. Define los mapas en `world-groups` y el idioma en `language`, luego `/ibe reload`.

> [!NOTE]
> ¿Tienes otro plugin de economía (CMI, EssentialsX, EasyEco)? Lee primero [Quién guarda el dinero](#economy-provider).

<a id="settings-files"></a>
### Dónde están los ajustes

Desde 1.6.1 `config.yml` ocupa más o menos un tercio de lo que ocupaba. Contiene los ajustes comunes, las funciones pequeñas y los interruptores. Cada función grande tiene su archivo en una carpeta:

| Carpeta | Qué hay |
|---|---|
| `economy/` | banco, préstamos, depósitos, tesorería e impuestos, dinero entre mapas, comandos de pago, ganancias |
| `shops/` | `/sell`, bolsa, subasta, mercado de donación, pedidos, carteles, comerciantes, precios y artículos |
| `game/` | trabajos, misiones, pase de temporada, premio diario, potenciadores, minas, casino, votos, kits |
| `land/` | bloques de protección y casas |
| `interface/` | aspecto de los menús, botones de `/ibmenu`, objetos de menú |
| `holograms/` | hologramas, tops, estatuas, premios del top |
| `cases/` | cajas |
| `clans/` | clanes |
| `admin/` | panel web, vigilancia de duplicados, wipe programado, saludo, nombres de comandos |

La lista completa, archivo por archivo: [referencia de ajustes](CONFIG.es.md#config-files). La misma lista está junto al plugin en `FILES.txt`.

**Ejemplo: cambiar el interés del banco**

1. Abre `plugins/IBEconomy/config.yml` y busca `bank:`. Encima, tras la flecha, está la ruta: `→ economy/bank.yml`.
2. `enabled: true` o `false` ahí mismo activa o desactiva el banco.
3. Todo lo demás está en `plugins/IBEconomy/economy/bank.yml`. Cambia el número y guarda el archivo.
4. Ejecuta `/ibe reload`.

**Sin tocar archivos:** `/ibe editor` cambia los mismos ajustes con el ratón y `/ibe search bank` encuentra un ajuste y dice en qué archivo está.

- **¿Actualizas desde una versión anterior?** No hagas nada: en el primer arranque el plugin reparte tus ajustes por los archivos. Todos tus valores se conservan. El archivo antiguo completo queda en `backups/config/`.
- **¿Sueles escribirlo todo en `config.yml`?** Sigue funcionando: un ajuste escrito ahí tiene prioridad y pasa a su archivo en el próximo cambio o arranque.
- **¿Vuelves a 1.6.0?** Para el servidor, toma el `config-v53-<fecha>.yml` más reciente de `backups/config/` y ponlo en lugar de `config.yml`. La versión 1.6.0 no lee los archivos nuevos.

<a id="moving-in"></a>
### Migrar desde otro plugin

1. Instala IB Economy junto al plugin antiguo e inicia el servidor.
2. Ejecuta un comando de importación:

| Comando | De dónde toma los saldos |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — directamente de su base SQLite |
| `/ibe import easyeco` | EasyEco con sus mapas |
| `/ibe import essentials` | `userdata` de EssentialsX |
| `/ibe import playerpoints rubies` | PlayerPoints a la moneda rubies |
| `/ibe import vault <plugin>` | cualquier economía en Vault (también si el plugin antiguo guarda el dinero en MySQL) |

3. Revisa la vista previa y confirma con `/ibe confirm` en 30 segundos. Puedes indicar moneda y mapa: `/ibe import cmi dollars survival`.
4. Quita el plugin antiguo (o desactiva su economía) y reinicia.

<a id="economy-provider"></a>
### Quién guarda el dinero

Un solo ajuste, `economy-provider`, decide quién guarda la moneda **principal**:

| Valor | Qué pasa |
|---|---|
| `ibeconomy` | IB Economy guarda el dinero, se registra en Vault y se encarga de `/balance`, `/pay`, `/baltop`. **Recomendado.** |
| `CMI`, `Essentials`, `XConomy`... | Ese plugin guarda la moneda principal. IB Economy trabaja con ella a través de Vault, no registra su propio `/balance` ni `/pay` y aun así ofrece monedas extra, banco, billetes, recompensas y placeholders. |
| `auto` | Otro plugin de economía si lo encuentra; si no, IB Economy. |

<a id="network"></a>
### Red de servidores (BungeeCord, Velocity)

Un solo servidor no necesita nada aquí. Si tus mapas están en servidores distintos (el hub en uno, Anarquía en otro), el dinero, la subasta, `/ibmail`, los pedidos, los contratos, la subasta en vivo, los precios del mercado, los regalos y los premios pueden ser comunes con una sola base MySQL. Desde el hub los jugadores ven la subasta y los contratos de cualquier mapa, compran y pujan; el objeto espera en su mapa.

**[Guía detallada de la red, paso a paso](NETWORK.es.md)**: de dónde sacar MySQL, qué escribir en cada servidor (ejemplos listos para hub, Anarquía y Survival), cómo pasar los datos antiguos, cómo comprobar y qué significan los errores.

Compruébalo en el juego: `/ibe network` muestra todos los servidores, `/ibe doctor` encuentra errores. → [CONFIG](CONFIG.es.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Monedas y mapas

<a id="currencies"></a>
### Monedas

Cada archivo en `currencies/` es una moneda; el nombre del archivo es su id (`dollars`, `rubies`). Copia un archivo para añadir una moneda: de donación, fichas, gemas.

<details>
<summary><b>Ejemplo: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # un saldo para todo el servidor
starting-balance: 0
max-balance: -1            # -1 = sin límite
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # un wipe necesita --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Exactamente una moneda tiene `primary: true`: la usan Vault, las tiendas y los trabajos.
- `per-world-group: true` — un saldo propio en cada mapa; `false` — uno para todo el servidor.
- Admins: `/rubies give|take|set <jugador> <cantidad>` — cada moneda puede tener su propio comando. → [Todos los ajustes de moneda](CONFIG.es.md#currency-files)

<a id="maps"></a>
### Mapas

Los mundos se agrupan en mapas. Cada mapa tiene su propio saldo y su propio nombre:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Supervivencia"
  anarchy_group:          # un nombre por idioma
    en: "Anarchy"
    es: "Anarquía"
```

- Los jugadores ven `group-names` en el chat, menús, billetes y placeholders. Cámbialos cuando quieras.
- Los mundos no listados pertenecen al mapa `default`.
- **No renombres el id de un grupo** (`survival_group`) cuando ya tiene dinero: el dinero se guarda con ese id.

> [!IMPORTANT]
> **El dinero se queda en su mapa.** `/pay`, las solicitudes de pago, el banco y las cuentas compartidas funcionan en el mismo mapa, y un billete solo se cobra en el mapa donde se emitió. Lo ganado en anarquía no se gasta en supervivencia.

<a id="several-anarchies"></a>
### Varias Anarquías: dinero propio en cada una o común

Los servidores grandes abren Anarquía 1, 2 y 3 para repartir a los jugadores. La regla es simple: **una línea en `world-groups` es un mapa con su propio dinero.** A la izquierda está el nombre del mapa, entre corchetes sus mundos.

**Dinero propio en cada Anarquía: cada una en su línea**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**Dinero común en todas las Anarquías: todos los mundos en una línea**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Líneas separadas | Una línea |
|---|---|---|
| Dinero del jugador | propio en cada una | común |
| Banco, almacén y casa del clan | propios en cada una | comunes |
| Base del clan | una en cada una | una para todas |
| Asaltos, guerras y puntos en `clans/clans.yml` | `anarchy1`, `anarchy2` se reconocen por la palabra `anarchy` | basta `anarchy` |

Si los mapas se llaman `anarchy`, `anarchy2`, `anarchy3` (el primero sin número), escríbelos tú en `clans/clans.yml`, porque el nombre exacto va primero:

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Luego `/ibe reload`. Decídelo antes de que lleguen jugadores: el dinero ganado en mapas separados no se suma al unirlos, y un mapa renombrado empieza con saldos vacíos. No hay ajuste aparte para los clanes: siguen `world-groups`. Las monedas con `per-world-group: false` (rubíes) ya son comunes a todo el servidor.

**Objetos de una Anarquía a otra (1.5.8).** Los jugadores los trasladan por rubíes con un aldeano: [Traslado de objetos](#item-transfer) · [Ejemplo: 4 Anarquías de principio a fin](#item-transfer-example).

<a id="map-limits"></a>
### Hub y mapas cerrados: qué funciona dónde

Lo que funciona en un mapa lo deciden dos tipos de ajustes. En ambos un mapa puede escribirse como grupo (`survival_group`), nombre corto (`survival`) o nombre del mundo.

**1. `no-income-maps` — un ajuste para todo el plugin** (al principio de `config.yml`, `[hub]` por defecto). En esos mapas no se gana dinero del mapa (dólares) de ninguna forma: `/sell` y sell all, carteles de venta, comerciantes sin mapa propio, mobs y minerales, cambio a dólares, préstamos, cobro de cheques, códigos promo en dólares, el banco y los depósitos a plazo. Los rubíes y otras monedas globales no se limitan.

**2. `disabled-maps` — en la sección de cada función.** Decide si la función misma se abre en un mapa:

| Función | Ajuste | Por defecto | En un mapa de la lista |
|---|---|---|---|
| Subasta | `auction.disabled-maps` | `[hub]` | la subasta no se abre, el jugador recibe botones de mapas en el chat; el correo se abre, los objetos se recogen en su mapa |
| Misiones | `quests.disabled-maps` | `[hub]` | las misiones no cuentan; `/quests` ofrece botones de mapas |
| Pase de temporada | `pass.disabled-maps` | `[hub]` | no hay pase propio; botones de mapas (con `mode: server` el jugador elige adónde va el dinero) |
| Casino | `casino.disabled-maps` | `[hub]` | nadie puede jugar por el dinero de este mapa |
| Cajas | `cases.disabled-maps` | `[hub]` | las cajas no funcionan para este mapa; una caja puesta con mapa (`/ibcase create <id> <caja> <mapa>`) paga a ese mapa |
| Tienda de donaciones | `donation-shop.disabled-maps` | `[hub]` | no hay tienda propia: el jugador elige primero el mapa al que llega la compra |
| Recompensa por tiempo | `playtime-rewards.disabled-maps` | `[hub]` | el tiempo de juego no cuenta |
| Recompensas | `bounty.disabled-maps` | `[hub]` | no se pueden poner recompensas |
| Recompensa diaria | `daily.disabled-maps` | `[]` | funciona: en el hub el jugador elige el mapa con botones en el chat; los mapas de la lista nunca salen en los botones |
| /sell | `sell.disabled-maps` | `[]` | en el hub la venta ya la cierra `no-income-maps` |
| Mobs y minerales | `earnings.disabled-maps` | `[survival]` | otro sentido: los mobs y minerales nunca pagan en este mapa (un mapa normal sin ese ingreso) |
| Impuesto sobre ingresos | `income-tax.disabled-maps` | `[]` | sin impuesto sobre ingresos |

**Por qué dos ajustes.** `no-income-maps` es una red de seguridad: pase lo que pase, no aparecen dólares en el hub. `disabled-maps` es por comodidad y va por función, porque los mapas son distintos: en Survival los mobs pueden no pagar y la subasta seguir abierta; la tienda de donaciones puede estar abierta en el hub y el casino no.

**Si su hub o lobby tiene otro nombre** (por ejemplo `lobby`):

1. `no-income-maps: [lobby]` — allí no se gana dinero.
2. En cada función que deba estar cerrada allí, cambie `hub` por `lobby` en `disabled-maps`: `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> Si solo hace el paso 1, la subasta, las misiones, el pase y el casino se siguen abriendo en el lobby. Nadie recibe dinero allí, pero los jugadores ven menús y misiones que allí no cuentan.

<a id="exchange"></a>
### Cambio de moneda

`/exchange rubies dollars 5` a tus tasas, solo en las direcciones permitidas:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 rubí = 100 dólares, solo en esta dirección
```

No permitas el cambio en ambos sentidos entre una moneda por mapa y una de todo el servidor, o el dinero pasará entre mapas a través de ella.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — tasas de cambio</sub></p>

<a id="map-transfer"></a>
### Dinero entre mapas

Los jugadores mueven **su propio** dinero a otro mapa por rutas permitidas. La comisión va al tesoro.

| Comando | Qué hace |
|---|---|
| `/mapmoney` | muestra las rutas |
| `/mapmoney survival 5000` | del mapa actual a Supervivencia |
| `/mapmoney anarchy virus 5000` | desde cualquier mapa |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # tras Anarquía → Supervivencia nunca Supervivencia → Anarquía
  once: false         # true = cada ruta una sola vez
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = cualquier mapa
```

Sin ruta no hay transferencia. → [Ajustes](CONFIG.es.md#seasons-maps-realty)

<a id="seasons"></a>
### Temporadas y salón de la fama

Un wipe de mapa es un comando: `/ibe reset dollars anarchy 0` (o `all` para todos los mapas). Antes del wipe el plugin:

- guarda **todos** los saldos en `backups/` (`/ibe restore <archivo>` los devuelve);
- guarda el top del mapa como temporada: temporada 1, 2, 3...

Tops antiguos: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. En el marcador: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Pagar y comerciar

<a id="pay"></a>
### /pay, solicitudes y menú de cabezas

- `/pay <jugador> <cantidad> [moneda]`; `/pay * <cantidad>` — a todos los conectados.
- Las cantidades desde `pay.confirm-above` (10 000) requieren un clic en el menú de confirmación.
- `/pay` **sin argumentos** abre las cabezas de los jugadores conectados → botones de cantidad u «Otra cantidad» → confirmación. Un botón cambia la moneda.
- `/payrequest <jugador> <cantidad>` — pedir dinero con botones **Pagar / Rechazar**. `/paytoggle` — bloquear pagos entrantes.
- Al entrar, el jugador ve cuánto dinero llegó mientras no estaba.
- Límite diario de `/pay` por moneda: `pay-limit` (activado por defecto).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Confirmación de un pago grande · /history</sub>
</p>

<a id="trade"></a>
### /trade seguro

1. `/trade <jugador>` envía una solicitud con botones **[Aceptar] / [Rechazar]** (60 segundos).
2. En la ventana compartida cada uno tiene su mitad: clic en un objeto del inventario lo coloca, clic en tu mitad lo devuelve. Dinero: los botones `+cantidad` o una cantidad propia.
3. La lana roja/verde es tu confirmación; cualquier cambio reinicia ambas.
4. El intercambio ocurre solo cuando confirman **los dos**. Cerrar la ventana, salir o parar el servidor devuelve a cada uno lo suyo.

El dinero se vuelve a comprobar en el momento del intercambio; aplican las mismas protecciones que en `/pay`. `trade.max-distance: 32` (`0` — en cualquier lugar del mismo mapa).

`trade.same-map: true` — ambos jugadores deben estar en el mismo mapa. Si uno se va a otro mapa, el intercambio se cancela y los objetos vuelven en su propio mapa.

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Solicitud con botones, ambas mitades de la ventana, confirman los dos</sub></p>

<a id="signs"></a>
### Carteles de tienda

Se escriben como en EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- línea 1
1          16         4                          <- cantidad
diamond    wheat      hand                       <- id del objeto o hand = objeto en la mano
100        5          B 100 : S 60               <- precio
```

| Cartel | Quién lo crea | Qué hace |
|---|---|---|
| `[Buy]` / `[Sell]` | admins (`ibeconomy.sign.create.buy` / `.sell`) | comprar al servidor / vender al servidor, sin cofre |
| `[Trade]` | jugadores | una tienda sobre un cofre o barril: clic derecho compra, clic izquierdo vende; el dueño recibe o paga el dinero |
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | vende todo el inventario a precios de `shops/prices.yml`; línea 2 vacía = todo, o un objeto. Funciona incluso con `/sell` desactivado |

- Tras el precio puede ir una moneda: `100 rubies`.
- El dueño ve el stock con un clic y quita el cartel con **Shift + clic izquierdo**.
- Los carteles están encerados; nadie más puede abrir, romper, explotar ni vaciar con tolva un cofre de tienda.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Cartel [Buy] del servidor · tienda [Trade] de jugador sobre un cofre</sub></p>

<a id="shared-accounts"></a>
### Cuentas compartidas y bancos de clan

- `/account create <nombre>`, `add <jugador>`, `deposit`, `withdraw` — una cuenta de clan, ciudad o equipo con dueño y miembros (hasta `shared-accounts.max-per-player` por dueño).
- `/clanbank` — un banco de clan o ciudad para **cualquier** plugin de clanes mediante PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Solo los líderes retiran; impuesto de clan periódico opcional.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — cuentas compartidas</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Banco y herramientas de dinero

<a id="windows"></a>
### Ventanas en lugar de comandos (1.5.7)

Antes algunos comandos respondían en el chat: «ahora escribe este comando». Ahora un comando sin palabras abre una ventana y todo se elige con un clic. Los comandos siguen ahí: quien prefiera escribir, escribe como antes.

| Comando | En la ventana | Lo mismo en el chat |
|---|---|---|
| `/termdeposit` | plazos y tus depósitos, la cantidad, sacar antes | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | elegir monedas y cantidad, ver cuánto recibes | `/exchange rubies dollars 5` |
| `/loan` | pedir un préstamo, devolverlo | `/loan take 1000` · `/loan repay all` |
| `/lend` | prestar a un jugador, aceptar, devolver | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | el premio, comprar 1, 5 o 10 boletos | `/lottery buy 5` · `/lottery info` |
| `/insurance` | el precio de cada número de días | `/insurance buy 7` |
| `/account` | cuentas, miembros, ingresar, retirar | `/account create fam` · `/account deposit fam 100` |
| `/goal` | aportar; un admin también crea, reinicia y borra metas aquí | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | el botón «Poner recompensa»: cabeza → cantidad | `/bounty set Steve 500` |
| `/referral` | decir quién te invitó, ver tus premios | `/referral Steve` |
| `/mapmoney` | de dónde, a dónde y cuánto llega | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | temporadas pasadas; premios y el tiempo que falta | `/halloffame survival 2` |
| `/coins` · `/withdraw` | convertir dinero en monedas o en un billete y al revés | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | el jugador se elige con un clic en su cabeza | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | tus protecciones: ir a casa, amigos, comprar un bloque | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | el top con periodos y mapas | `/topkills week server` |
| `/treasury` · `/eco` | admins: pagar de la tesorería, jugadores y sus saldos | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | pide el código en el chat | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Ventanas: metas del servidor, invitar amigos, dinero entre mapas, tesorería, mis protecciones" width="700"></a><br><sub>Ventanas: metas del servidor, invitar amigos, dinero entre mapas, tesorería, mis protecciones</sub></p>

**Cómo elegir la cantidad.** Hay cantidades listas: la mínima, un cuarto, la mitad y todo. ¿Otra? «Otra cantidad», escribe el número en el chat. `-` cancela. El jugador no está conectado ni en la lista: «Escribir el nombre».

- **El mapa** se sigue eligiendo con botones en el chat, como en `/daily` y en `/exchange` desde el hub: ahí es más rápido.
- **Botones para tus menús.** `/ibe editor` → «Menús» → un botón → «Cualquier clic»: los nuevos son `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` y `privats` (mis protecciones).
- **Los amigos de una protección** también se añaden con un clic: `/privat` → clic derecho en la protección, o «Miembros» en su propio menú.
- **¿No quieres ventanas?** `menu.windows: false` en `interface/menu.yml` y `/ibe reload`: las respuestas vuelven al chat.

<a id="bank-or-deposit"></a>
### ¿Banco o depósito a plazo?

| | Banco `/bank` | Depósito a plazo `/termdeposit` |
|---|---|---|
| Para qué | guardar: no se pierde al morir | ganar más |
| Recuperarlo | cuando quieras | al final; antes se puede, pero sin el extra |
| Interés | pequeño, cada hora, mientras el jugador juega y no está AFK | grande, una vez, al final: +3 % por semana, +15 % por mes |
| Cuánto cabe | según el nivel: 10 000 · 50 000 · 250 000 | semana: hasta 100 000, mes: hasta 500 000; tres depósitos a la vez |

La ventana del banco muestra el interés y el próximo pago. **Un banco lleno no da nada**: no hay sitio para los intereses, así que mejóralo o saca algo. El reloj de abajo a la derecha lleva a los depósitos.

<a id="bank"></a>
### Banco con intereses

`/bank` — ahorros separados de la cartera. Las tiendas y `/pay` no pueden gastarlos.

- Intereses cada `interest-interval-minutes`: ahorros × `interest-percent`, pero no más de `max-interest`.
- Los jugadores AFK no reciben nada, así que las granjas AFK no funcionan. Con los valores por defecto el nivel 3 paga como máximo 400 por hora.
- `/bank upgrade` compra el siguiente nivel (más capacidad y más interés).

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — menú del banco</sub></p>

<a id="banknotes"></a>
### Billetes y monedas

| | Billete `/withdraw` | Monedas `/coins` |
|---|---|---|
| Qué es | un objeto de papel con una cantidad fija | dinero como objetos de oro apilables |
| Cobrar | clic derecho | `/coins deposit [hand\|all]` o clic derecho |
| Anti-duplicación | cada billete funciona una vez | el servidor cuenta las monedas emitidas y no acepta más |
| Por defecto | activado | desactivado |

- **Billete nominativo:** `/withdraw <cantidad> [moneda] <jugador>` — solo ese jugador puede cobrarlo.
- Ambos se cobran solo en el mapa donde se crearon.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Depósito a plazo: cuánto vuelve y cuándo · billete nominativo</sub></p>

<a id="loans"></a>
### Préstamos y depósitos

**Préstamos del servidor** — `/loan take <cantidad>`, `/loan repay [cantidad|all]`. Deuda = cantidad + `interest-percent`. Vencido: una multa, `/pay` y billetes bloqueados, la deuda se cobra sola de la cartera. Los niveles de banco más altos permiten préstamos mayores; `from-treasury: true` presta el dinero del tesoro.

**Depósitos a plazo** — `/termdeposit open week 5000`: el dinero queda bloqueado unos días y vuelve con intereses. `close <id>` antes de tiempo — sin intereses.

**Préstamos entre jugadores** — `/lend Steve 1000 10 7` ofrece a Steve 1000 al 10% por 7 días (devuelve 1100).

1. Steve responde con **[Aceptar] / [Rechazar]** o `/lend accept|deny` en 2 minutos.
2. `/lend` lista las deudas en ambos sentidos con un botón **[Devolver]**; `/lend repay <número> [cantidad]` paga por partes.
3. Tras el vencimiento la deuda se cobra sola; mientras tanto el prestatario no puede enviar dinero.

<a id="insurance"></a>
### Seguro

`/insurance buy 7` — asegurado, morir no cuesta dinero (ver [Pérdida al morir](#death-loss)) o cuesta menos con `cover-percent`. La prima va al tesoro.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · /lend entre jugadores</sub></p>

→ [Ajustes: préstamos, depósitos, seguro](CONFIG.es.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Ganar dinero

**Sin dólares en el hub.** `no-income-maps: [hub]` en `config.yml` — en esos mapas no se gana dinero por mapa: `/sell` y sell all, carteles de venta, comerciantes sin mapa propio, mobs y minerales, cambio a dólares, préstamos, cobro de cheques, códigos promo en dólares, el banco y los depósitos a plazo. Los rubíes (moneda global) no se limitan. `[]` — sin límite. En el hub `/exchange` ofrece botones de mapas en el chat (`exchange.credit-maps`). → [Hub y mapas cerrados](#map-limits)

<a id="playtime-reward"></a>
### Recompensa por jugar

Cada `interval-minutes` de juego **activo** el jugador recibe dinero. Estar inactivo más de `afk-minutes` no cuenta.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = solo la mayor recompensa; all = todas las que encajen
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Cada recompensa: permiso (vacío — todos), moneda, cantidad, comandos de consola (`%player%`) y mapas.

<a id="daily-reward"></a>
### Recompensa diaria

`/daily` — una recompensa con bonus por racha (+50 por cada día seguido, hasta 7 días) y multiplicadores por permiso (`ibeconomy.daily.vip: 1.5`).

- Con una moneda por mapa, la recompensa va al mapa donde está el jugador.
- **En el hub** no hay nada que gastar, así que `/daily` muestra un botón por mapa y el jugador elige. `/daily <mapa>` la envía directamente.
- `reward-maps` limita los mapas; `choose-map: false` dice «no disponible aquí» en su lugar.

**Bonus por racha (1.4.5).** `daily.milestones` — premios extra el día N de la racha, además del normal: por defecto 7 días — 1000, 14 días — 3000, 30 días — 50 rubíes y un anuncio. Cada día: `amount`, `currency` (vacío — la moneda de /daily), `commands` (`%player%`, `%streak%`), `broadcast: true`. Si pierdes más de `reset-after-hours`, la racha vuelve a 1 y los bonus se pueden ganar de nuevo. Placeholder `%ibeco_daily_next_milestone%` — el día del siguiente bonus.
```yaml
# plugins/IBEconomy/game/daily.yml
daily:
  milestones:
    7: {amount: 1000}
    30: {amount: 50, currency: rubies, commands: ["lp user %player% permission settemp kits.streak true 7d"], broadcast: true}
```

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>En el hub /daily pregunta el mapa · lotería, recompensa diaria y /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Dinero por mobs y mineral

Activado por defecto. Dinero por cada mob y cada mineral, pagado una vez por minuto como una línea de historial; la barra de acción muestra `+cantidad`.

- **Nunca paga:** modo creativo, mobs de generadores/huevos/cría, gólems, slimes divididos, mineral colocado por jugadores, toque de seda.
- `chunk-kill-limit: 30` por 10 minutos: las granjas de mobs y el farmeo AFK dejan de pagar.
- `hourly-cap: 2000`, `ores-only-in-mines`, mapas donde paga, un bonus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Minas que se regeneran

Una caja que se rellena sola de mineral, p. ej. en el hub de anarquía. Solo para admins (`ibeconomy.mine.admin`).

**Más fácil con el ratón (1.5.6):** `/ibe editor`, también dentro de un hub protegido. [Paso a paso](#editor-mines)

**1. Selecciona la zona** — como prefieras:

| Forma | Cómo |
|---|---|
| `/ibmine wand` | [el hacha dorada](#golden-axe) del plugin: clic izquierdo — esquina 1, clic derecho — esquina 2 |
| WorldEdit `//wand` | su selección se toma sola |
| `/ibmine pos1` / `pos2` | el bloque al que miras |

**2. Crea la mina** (la primera palabra tras `create` es su nombre):

```text
/ibmine create hub                      # mezcla estándar de mines.default-blocks
/ibmine create iron iron_ore            # solo hierro
/ibmine create ores iron_ore gold_ore   # mitad y mitad
/ibmine create mix stone:70 iron_ore:30 # proporciones propias
/ibmine create rubies modid:ruby_ore    # los minerales de mods también valen
/ibmine create hub copy                 # modo copia — una mina construida a mano
```

**3. Configura la regeneración:**

```text
/ibmine interval hub 15        # cada 15 minutos (0 = sin temporizador)
/ibmine percent hub 70         # o cuando se haya minado el 70%
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Modo copia** — construye la mina a mano (cualquier bloque, también de mods), selecciónala y ejecuta `/ibmine create hub copy`. Cada regeneración restaura la misma imagen. ¿Cambiaste el diseño? Reconstrúyela y `/ibmine copy hub`. El aire dentro de una mina copia sigue siendo aire y no cuenta como bloque.

- La mina se llena justo al crearla; los jugadores dentro suben arriba antes de cada regeneración.
- **Recogida automática:** lo que cae va directo al inventario de quien rompió el bloque; nadie cerca puede tomarlo, y lo que no cabe queda en el suelo solo para él.
- Placeholders: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Pon un [cartel](#signs) `[SellAll]` junto a la mina: un clic vende el mineral.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Mina mixta · mina de un solo bloque</sub>
</p>

→ [Ajustes: ganancias y minas](CONFIG.es.md#earnings-and-mines)

<a id="sell"></a>
### /sell y /worth

`/sell hand|all|<objeto>`, `/worth [objeto]` — vender objetos al servidor. Activado por defecto.

- Precios en `shops/prices.yml`: precios generales y propios de cada mapa (`0` — no se compra en ese mapa).
- **1.4.8: precios para todos los objetos de Minecraft.** `shops/prices.yml` tiene unos 1200 objetos: tablones, bloques, comida, herramientas, muebles. Los precios salen de las materias primas (tronco 0.5, hierro 4, oro 5, diamante 50): un objeto fabricado vale el 90 % de sus ingredientes, así que fabricar y vender más caro no es posible. Lo que las granjas dan fácilmente (piedra, bambú, hilo, huesos, perlas) paga muy poco. No se compran bloques de comandos, huevos de generación, pociones, libros encantados ni shulkers. Al actualizar, el `shops/prices.yml` antiguo se reemplaza por esta lista automáticamente (una vez); el archivo antiguo queda como `prices.yml.before-1.4.8`.
- **Objetos gastados** (1.4.8, `sell.damaged-items`): `scaled` — precio × durabilidad restante, `full` — como nuevo, `none` — no se compran. Una shulker o bolsa con objetos dentro no se compra.
- Los objetos con nombre o encantados no se compran; `daily-limit` limita el dinero por día.
- **Precios variables** (desactivados por defecto): cada `step` objetos vendidos bajan el precio un `drop-percent`, nunca por debajo de `min-percent`; los precios se recuperan cada hora.
- **Cada mapa tiene su propio precio flotante** (1.4.0, `floating.per-map: true`): el trigo vendido en Anarquía baja solo en Anarquía. Un [evento económico](#economy-events) puede subir los precios de `/sell` (`sell-multiplier`).

<a id="referrals"></a>
### Referidos y códigos promocionales

- **Referidos:** un jugador nuevo escribe `/referral <quien_invita>` en su primera hora. Tras 2 horas de juego ambos reciben una recompensa y se ejecutan tus comandos. Cuentas de la misma IP no pueden invitarse entre sí.
- **Códigos** (activados por defecto, sin códigos hasta que los añadas): `/promo START2027` — cantidad, usos, por jugador, caducidad, permiso, comandos. → [Ajustes](CONFIG.es.md#more-features)

<a id="top-rewards"></a>
### Premios del top semanal y mensual

> [!TIP]
> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Misiones, trabajos, premios» → Premios de los tops. [Paso a paso](#editor-rewards).

Cada 7 días los tres jugadores que más **ganaron** en un mapa reciben 5000 / 3000 / 1000; cada 30 días, 15000 / 9000 / 3000. Por separado en cada mapa.

- **Ganado** = ventas, mobs y mineral, recompensa diaria, recompensas, lotería, recompensas por cabeza, intereses, referidos. Los pagos de jugadores no cuentan, así que un puesto no se compra. `by: balance` ordena por el dinero al final del periodo.
- Los premios salen **del tesoro**; si no alcanza, el premio se reduce. Recárgalo: `/treasury add 20000 dollars anarchy`.
- Más puestos: `rewards: [10000, 5000, 3000, 1000, 500]`; un premio diario: `day: {days: 1, rewards: [500]}`; comandos por puesto dan rangos u objetos.
- `/toprewards` — periodos, premios y tiempo restante; `/toprewards payout week` paga ahora (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Ejemplo: top-rewards</b></summary>

```yaml
# plugins/IBEconomy/holograms/top-rewards.yml
top-rewards:
  by: earned              # earned | balance
  from-treasury: true
  skip-maps: [hub]
  periods:
    week:  {days: 7,  rewards: [5000, 3000, 1000]}
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:            # una lista por puesto: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Protecciones con bloque

> Necesita **WorldGuard 7**. Comandos: `/privat`, `/phome`.

Un jugador coloca un bloque de protección y a su alrededor aparece una región de WorldGuard con el jugador como dueño (prioridad 10). Cada mapa en `private-blocks.maps` tiene sus propios ajustes y mundos; en otros sitios el bloque es un bloque normal.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Protecciones de todo tipo: dueño, tamaño, durabilidad en corazones, estado anti-raid, número</sub></p>

### Anarquía y supervivencia

| | Anarquía | Supervivencia |
|---|---|---|
| Tamaño | un cubo: 5×5×5 ... 71×71×71 | toda la altura del mundo |
| Explosiones | la TNT rompe bloques dentro (raids) | dentro no se rompe nada |
| Durabilidad | corazones, cada explosión cercana quita 1 | ninguna — las protecciones son permanentes |
| Aviso de raid, escudo, protección oculta | activado | desactivado |
| Flags de WorldGuard | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Cada extra (`shield`, `hide`, `effects`, durabilidad) se activa o desactiva por mapa.

### Tamaño y altura

El bloque es el centro. `size` es el ancho y el largo: el bloque más `(size − 1) / 2` bloques hacia cada lado. `height` va igual hacia arriba y hacia abajo:

| Tipo | `size` | `height` | Abajo + bloque + arriba | Región |
|---|---|---|---|---|
| hierro | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| oro | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| diamante | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| esmeralda | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| netherita | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**Qué se vende.** En un servidor nuevo (1.5.7), en `/privat shop` el hierro cuesta 500, el oro 1500, el diamante 5000 y la esmeralda 15000 en el dinero del mapa; los fabricados y minados también valen. **Un servidor que se actualiza conserva sus precios**: allí estos bloques tienen precio 0 y salen grises en el editor hasta que pongas uno — [con el ratón](#editor-shops). El de netherita (71×71) solo se compra por 20 rubíes en `/privat shop`; el fabricado es un bloque normal. Los mapas se activan en `/ibe editor` → Funciones → Privados: Anarchy / Survival. Los nombres de los mundos están en `worlds`.

`height: 0` — de la roca madre al cielo (supervivencia). Añade tus propios tipos de bloque con sus tamaños y precios. Un tamaño nuevo se aplica a las protecciones nuevas.

### Colocar y jugar

- **Agachado** — coloca un bloque normal. Dentro de tu protección el bloque siempre es normal (para construir). `/privat toggle` — protecciones desactivadas para ti.
- Una protección nunca se superpone a otras ni a regiones con prioridad 10+ (da al spawn y al hub 10 o más). Cabe en zonas de menor prioridad.
- **Clic en el bloque** — el menú de la protección (en Bedrock, formularios).
- **Mensaje de entrada y salida** de tus protecciones — en el chat o en la barra de acción.

### Durabilidad y raids (anarquía)

- Una explosión de `damaged-by` dentro de `damage-radius` (4) del bloque quita 1. En cero el bloque desaparece (sin soltar nada) y se borra la región.
- El bloque nunca se rompe por la explosión, pistones, withers ni endermen.
- Un impacto inicia un **raid** de 2 minutos: dueño y miembros reciben título, sonido y un mensaje con coordenadas; hasta que termina no se puede quitar, reparar ni activar escudo.
- `/privat repair` y `/privat upgrade` — por dinero, al tesoro.

### Escudo, protecciones ocultas, efectos

| Comando | Qué da |
|---|---|
| `/privat shield 6` | escudo anti-raid: 6 horas en que las explosiones no hacen nada (de pago, con espera entre escudos) |
| `/privat hide` | protección oculta: solo los miembros ven el holograma y la información (por rubíes) |
| `/privat holo off` · `on` | Quitar o mostrar el texto sobre tu bloque. `/privat holo` — ventana para elegir las líneas (dueño, tamaño, corazones...) |
| `/privat effects` | invisibilidad, resistencia (rubíes), prisa, velocidad, regeneración, visión nocturna (dinero) — 1 hora dentro de la protección |
| `/privat add\|remove <jugador>` | miembros |
| `/phome [n]` · `/privat sethome` | teletransporte a tu protección (5 s sin moverte). Junto al bloque de protección, también bajo tierra: en la misma sala (1.5.7). `/privat sethome` — tu propio punto |
| `/privat shop` | comprar bloques de protección, p. ej. en el hub de anarquía. Desde el hub: elige un mapa, el bloque espera en su `/ibmail` |
| `/privat give <jugador> <tipo>` | admin: dar bloques de protección |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Tienda de privados · menú del privado · líneas del cartel · abrir al clan · anti-raid</sub></p>

> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Menús» → «Tienda de bloques de protección». [Paso a paso](#editor-shops).

### Líneas del holograma

`hologram.lines` por mapa: `type, owner, size, durability, shield, id`. La durabilidad y el escudo aparecen solo donde el mapa los tiene. Sin `lines` — automático.

<a id="privat-cleanup"></a>
### Limpieza de protecciones de jugadores inactivos (1.4.4)

El mapa es grande y las protecciones de jugadores que se fueron hace tiempo ocupan espacio. El admin no tiene que buscar los bloques: un comando los encuentra todos.

```text
/privat cleanup                 # protecciones de jugadores ausentes 180+ días (medio año) — solo una lista
/privat cleanup 90              # ausentes 90+ días — una lista
/privat cleanup 365 survival    # ausentes un año+, solo en Survival — una lista
/privat cleanup 180 confirm     # borrarlas de verdad
```

- **Primero una lista, luego el borrado.** Sin `confirm` no se borra nada: se ve cuántas protecciones hay, de quién, dónde (mundo y coordenadas) y cuántos días lleva ausente el dueño. Pulsa el comando al final de la lista para borrarlas.
- **Qué se borra:** el bloque, su región de WorldGuard y el registro — incluso en chunks sin cargar. Los jugadores conectados y los que el servidor nunca vio no se tocan.
- **Informe:** cada protección borrada se anota en `plugins/IBEconomy/cleanup/privates.log`.
- **Limpieza automática** — desactivada por defecto. `private-blocks.cleanup.auto: true` — una vez al día se borran solas las protecciones de jugadores ausentes `auto-days` días (365 = un año).
- Permiso: `ibeconomy.privat.admin`.

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup sin días = 180
    auto: false          # true — limpieza automática una vez al día
    auto-days: 365       # automática: protecciones de jugadores ausentes un año
```

→ [Todos los ajustes de protecciones](CONFIG.es.md#block-privates)

---

<a id="region-shop"></a>
## 7. Tienda de regiones

> Necesita **WorldGuard 7** (WorldEdit para seleccionar).

**Más fácil con el ratón (1.5.6):** marca la casa con [el hacha dorada del plugin](#golden-axe) y elige el precio en el editor, sin comandos de WorldGuard. [Paso a paso](#editor-realty)

Vende o alquila regiones preparadas (casas) por el dinero de su mapa:

```text
//wand                                    (selecciona la casa)
/rg define house1
/realty add house1 sale 50000             # venta para siempre
/realty add house2 rent 5000 7            # alquiler: 5000 por 7 días
/realty add house3 sale 300 rubies        # otra moneda
```

| Quién | Comandos |
|---|---|
| Jugadores | `/realty` — menú (verde — en venta, amarillo — en alquiler, lima — tuya); `/realty list`; `buy\|rent\|extend <región>`; `my`, `info`, `tp`, `sell` |
| Admins | `/realty free <región>` — desalojar; `/realty remove <región>` — retirar del mercado |

- El comprador pasa a ser el único dueño en WorldGuard; la protección normal de WG funciona.
- El alquiler termina solo; `warn-hours` antes llega un aviso. El dinero de ventas y alquileres va al tesoro.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>Menú /realty · /realty list e info</sub>
</p>


<a id="realty-cleanup"></a>
### Casas de dueños inactivos (1.4.4)

Una casa comprada es del dueño para siempre. Pero si el dueño lleva medio año o más sin entrar, el admin puede recuperarla y ponerla de nuevo en venta — el dueño recupera parte del precio.

```text
/realty cleanup                 # casas compradas de dueños ausentes 180+ días — solo una lista
/realty cleanup 365             # ausentes un año+ — una lista
/realty cleanup 200 virus       # 200+ días, solo en Virus — una lista
/realty cleanup 180 confirm     # recuperarlas de verdad
/realty cleanup 90              # rechazado: mínimo min-days (180)
```

- **No menos de medio año.** El comando rechaza menos de `min-days` (180) días.
- **Primero una lista, luego la recuperación.** Sin `confirm` se ve la región, el dueño, los días ausente y la devolución.
- **Qué pasa:** la casa vuelve a la venta a su precio, el dueño deja de ser dueño de la región de WorldGuard y **el `refund-percent` % del precio (75 por defecto)** va a su saldo del mapa de la casa. `refund-percent: 50`, `40`, `0` — cualquier número.
- **Las casas alquiladas no se tocan** — el alquiler termina solo.
- **Informe:** `plugins/IBEconomy/cleanup/realty.log`.
- **Limpieza automática** — desactivada por defecto. `realty.cleanup.auto: true` — una vez al día se recuperan las casas de dueños ausentes `auto-days` días (365 = un año).
- Permiso: `ibeconomy.realty.admin`.

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # /realty cleanup sin días = 180
    min-days: 180        # no se puede menos
    refund-percent: 75   # qué % del precio recupera el dueño (0 — nada)
    auto: false          # true — limpieza automática una vez al día
    auto-days: 365       # automática: casas de dueños ausentes un año
```

---

<a id="treasury-and-taxes"></a>
## 8. Tesoro e impuestos

<a id="treasury"></a>
### Tesoro

Impuestos, comisiones y pérdidas se reúnen en el tesoro en vez de desaparecer. Con él se pueden pagar premios y préstamos.

| Comando | Qué hace |
|---|---|
| `/treasury` | dinero del tesoro en cada mapa |
| `/treasury give <jugador> <cantidad>` | pagar un premio (admin) |
| `/treasury take <cantidad>` | sacar dinero (admin) |
| `/treasury add <cantidad> [moneda] [mapa]` | poner dinero (admin) |

`collect.<fuente>: false` — ese dinero simplemente sale de la economía. → [Ajustes](CONFIG.es.md#treasury-and-taxes)

<a id="taxes"></a>
### Impuestos

| Impuesto | Cómo funciona | Por defecto |
|---|---|---|
| **Sobre ingresos** | un porcentaje de ingresos elegidos (mobs, mineral, ventas...) | desactivado |
| **Sobre riqueza** | un porcentaje de la parte sobre un umbral (1 000 000 al 0.5% → saldo de 3 000 000 paga 10 000) | desactivado |
| **Por inactividad** | quien lleva 60 días sin entrar pierde un 5% al día, nunca por debajo de 1000 | desactivado |
| **Sobre transferencias** | por moneda, `pay.tax-percent` | 0% |

Sin impuestos: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Pérdida de dinero al morir

Desactivada por defecto, solo en los mapas indicados (¡anarquía!). El jugador pierde un `percent` de su cartera: para el **asesino**, como **billete** en el suelo, para el **tesoro** o para nadie. No pierden: `ibeconomy.deathloss.exempt` y los asegurados.

---

<a id="games-and-community"></a>
## 9. Juegos y comunidad

<a id="bounties"></a>
### Recompensas por cabeza

`/bounty set <jugador> <cantidad>` — quien mate al objetivo cobra la recompensa. Una comisión va al tesoro; las recompensas no cobradas vuelven a quien las puso tras 7 días. `/bounty list` — un menú.

<a id="lottery"></a>
### Lotería y cara o cruz

- **Lotería** — `/lottery buy [cantidad]`, un sorteo cada 24 horas, un bote por mapa, una parte al tesoro. Menos de 2 jugadores — el bote se acumula.
- **Cara o cruz** — desde 1.3.3 está en el [casino](#casino): un tablero de apuestas, desafíos y además jackpot, crash, ruleta y más.

<a id="server-goals"></a>
### Metas del servidor

Los jugadores aportan juntos: `/goal` muestra barras de progreso, `/goal give fountain 500` aporta. Al alcanzar la meta todos reciben un mensaje y se ejecutan tus comandos.

```text
/goal create fountain 100000 &bFuente en el spawn
/goal addcmd fountain broadcast ¡La fuente está construida! ¡Gracias!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Tiendas y donaciones

<a id="donation-shop"></a>
### Tienda de donación

> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Menús» → «Tienda de donaciones». [Paso a paso](#editor-shops).

`/donateshop` — un menú de `shops/shop.yml`. Cada artículo: hueco, icono, nombre, descripción (`%price%`), precio, moneda, comandos de consola (`%player%`, `%uuid%`), permiso y `once` (una compra por jugador). Textos en el idioma del jugador: `{t:clave}` — una línea de `lang/*.yml`, `{key:<plantilla>}` — el nombre de la llave de esa caja. Las llaves de cajas en la tienda son físicas (`... 1 item`).

**Una tienda por mapa (1.3.4).** `shops:` en `shops/shop.yml` guarda una tienda por mapa: `shops.default` — llaves y kits para cada mapa sin sección propia, con el nombre del mapa en el título; añade `shops.virus:` etc. para un mapa propio. El dinero se cobra en el mapa de la tienda. `/donateshop virus`, un botón `shop:virus` o `/ibholo create shop virus` abren la tienda de Virus desde cualquier lugar; lo comprado en el hub para otro mapa espera a que el jugador entre en él (`delivery: map`, rangos — `delivery: now`). `donation-shop.disabled-maps: [hub]` — ahí `shops.default` no se abre. Un `shops/shop.yml` antiguo (solo `items`) se convierte solo al iniciar: tus artículos pasan a `shops.default`, se añade la tienda del hub y el archivo viejo se guarda como `shop-old.yml`.

**Tiendas propias, artículos por rango y descuentos (1.3.5).** Además de las tiendas de mapa, `shops:` admite tiendas con cualquier nombre: `shops.vip:` con `map: anarchy` es una segunda tienda en Anarchy (sin `map:` — el mapa donde está el jugador). Se abre con `/donateshop vip`, un botón o NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, desde Citizens `ibe open %player% shop:vip`) o un holograma `/ibholo create shop vip`. Tab sugiere solo las tiendas que el jugador puede abrir.
- `permission` / `permission-name` en la tienda — quién puede abrirla; los demás ven «Esta tienda es solo para VIP».
- `permission` / `permission-name` en un artículo — se ve con «🔒 Solo para Legend» en la descripción y no se puede comprar. `hide-locked: true` en la tienda los oculta (desactivado por defecto).
- `owned-permission: "group.vip"` — quien ya lo tiene ve «✔ Ya lo tienes» y no paga dos veces (los rangos del hub lo usan).
- `once: true` — tras la compra el artículo muestra «✔ Comprado».
- `discounts: {"group.vip": 5, "group.legend": 15}` en tienda o artículo — cuenta el mayor descuento del jugador; el precio viejo aparece tachado. En el hub es un descuento al siguiente rango.
El nuevo `shops/shop.yml` trae ejemplos: `vip` (solo VIP, con un artículo solo para Legend), `legend` (artículos de una vez), `mixed` (para todos, mezcla de artículos para VIP, Premium, Legend y descuentos por rango). Los ejemplos se añaden solos una vez también a un `shops/shop.yml` existente (`vip` y `mixed` en `anarchy`, `legend` en `survival`; cambia `map:` a tus mapas o quítalo); tus tiendas no se tocan y los ejemplos borrados no vuelven. La tienda del hub recibe también una vez el descuento al siguiente rango y «Ya lo tienes», si vende los rangos estándar; tus precios no cambian.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Tienda de rangos: un artículo para cada rango</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Plantillas de holograma shop-vip, shop-legend y shop-mixed</sub></p>

**Tu propia tienda en 4 pasos (1.3.6).**
1. En `shops/shop.yml` copia cualquier tienda con nombre (por ejemplo `mixed`) dentro de `shops:` y ponle tu nombre, por ejemplo `prizes:`; define `map:`, `title: "&aPremios · %map%"` y tus artículos.
2. `/ibe reload` — el plugin crea solo la plantilla de holograma `shop-prizes` en `holograms/holograms-templates.yml` (el título sale de la tienda, el clic la abre). Cambia allí colores, icono y líneas como en cualquier plantilla.
3. Colócala: `/ibholo create shop-prizes`.
4. Una tienda sin su propio `map:` se abre en el mapa donde está el jugador. Para venderla desde el hub para un mapa elegido, añade el mapa: `/ibholo create shop-prizes anarchy` — el holograma muestra Anarquía y abre la tienda con dinero de Anarquía (lo comprado se entrega en Anarquía). Igual con `/donateshop prizes anarchy` o un botón `shop:prizes:anarchy`.
4. O conéctala de otra forma: botón `/ibholo create button shop:prizes` (muestra «Premios»), NPC `/ibtrader set <id> action shop:prizes`, Citizens y otros plugins de NPC — comando de consola `ibe open %player% shop:prizes`, o `/donateshop prizes`.
La plantilla se crea una vez: si la borras no vuelve (lista `shop-templates-made` al final de `holograms/holograms-templates.yml`; quita el nombre para crearla de nuevo).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Tienda de donación · préstamos</sub></p>

**Promociones (1.4.0).** En un artículo de `shops/shop.yml`:

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — una rebaja hasta esa hora (sin `until` — siempre); la descripción muestra «Rebaja -30% (termina en …)».
- `stock: 100` — solo 100 unidades para todo el servidor; la descripción muestra «Quedan: 37/100», luego «Agotado».

En una tienda: `daily-deal: {percent: 20}` — cada día un artículo de la tienda (el mismo para todos) es la **oferta del día** con 20% de descuento.

El jugador recibe el mayor de: su descuento de rango, una rebaja, la oferta del día, el `shop-discount` de un [evento económico](#economy-events).

```yaml
shops:
  anarchy:
    daily-deal:
      percent: 20
    items:
      kit:
        price: 300
        sale: {percent: 30, until: "2026-12-31 23:59"}
      legendary-key:
        price: 900
        stock: 50
```

<a id="website-top-up"></a>
### Recarga desde la web

Tu tienda (Tebex, EasyDonate, tu propia web) vende solo la moneda de donación; los rangos y kits se compran en el juego en `/donateshop`. Pon el comando de consola:

```text
ibtopup {player} {amount} {payment_id}
```

- Solo la consola o RCON pueden ejecutarlo; `ibeconomy.topup` no lo tiene nadie, ni los OP.
- El mismo id de pago **nunca se entrega dos veces**.
- `bonus: {1000: 10, 5000: 20}` — +10% desde 1000, +20% desde 5000.
- Alternativa: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Pagos periódicos

Cada `every-days` días los jugadores con `permission` (vacío — todos) pagan `amount` + `per-unit` × un número de un marcador — por ejemplo un **impuesto por cada protección de bloque** (`%ibeco_privat_count%`, funciona sin PlaceholderAPI) o una cuota VIP. Si no hay nada que pagar (0 protecciones), no se cobra nada ni hay mensaje. Sin dinero suficiente — el jugador recibe un mensaje en su idioma, se ejecutan los comandos `on-fail` (por ejemplo quitar un rango) y se reintenta tras `retry-hours`. `name: "{t:sub-name-privat-tax}"` — el nombre de lang en el idioma del jugador («Impuesto de protección»), o escribe el tuyo. `/subscriptions` muestra qué se cobrará. Las protecciones se compran para siempre — es un impuesto opcional, desactivado por defecto.

<details>
<summary><b>Ejemplo: impuesto sobre protecciones de bloque</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    privat-tax:
      name: "{t:sub-name-privat-tax}"
      permission: ""
      unit-placeholder: "%ibeco_privat_count%"
      per-unit: 50
      every-days: 7
```
50$ a la semana por cada protección de bloque del jugador; sin protecciones — nada que pagar.
</details>

**1.4.3: qué mapa paga.** En el hub (`no-income-maps`) no se cobra nada ni sale «no pagado» — el pago espera a que el jugador entre a un mapa. `maps: [survival]` — siempre cobrar del saldo de Survival, esté donde esté el jugador. Con dos mapas (`maps: [survival, anarchy]`) se cobra igualmente una vez: del mapa donde está el jugador, si no del primero. Protecciones distintas en mapas distintos con precios distintos — haz dos pagos, cada uno con su mapa:

<details>
<summary><b>Ejemplo: impuesto distinto en dos mapas</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Impuesto de protección (Survival)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Impuesto de protección (Anarchy)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
Cada 7 días se cobran 100$ del saldo de Survival y 50$ del de Anarchy, por separado.
</details>

---

<a id="tops-and-screens"></a>
## 11. Top, hologramas y pantallas

<a id="top"></a>
### Top

`/baltop [moneda] [mapa]` — un menú con cabezas (o `text` en el chat). Los mejores de la semana y del día están en [hologramas](#holograms).

> [!TIP]
> **Ocultar admins del top:** da `ibeconomy.top.exempt` — desaparecen de `/baltop`, los placeholders y el panel web; su dinero no se toca. `*` incluye este permiso, así que un dueño con `*` lo pone en `false` explícitamente para seguir en el top.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Hologramas

Integrados (TextDisplay, sin plugin de hologramas), los que quieras, en cualquier mapa. Colócate donde debe ir y elige una plantilla.

<a id="hologram-templates"></a>

➡ [Todos los hologramas y sus comandos](#all-holograms)
**Plantillas** — `/ibholo templates` las muestra todas:

| Plantilla | Muestra | Ejemplo |
|---|---|---|
| `top` · `week` · `day` | los más ricos · los que más ganaron en la semana · en el día | `/ibholo create top` |
| `tops` | pasa por los tres cada 8 segundos | `/ibholo create tops anarchy` |
| `mine` | mineral restante con barra, temporizador de recarga | `/ibholo create mine hub` |
| `goal` | una meta del servidor: barra, reunido, restante | `/ibholo create goal fountain` |
| `lottery` | bote y temporizador del sorteo; clic — comprar boleto | `/ibholo create lottery` |
| `casino` | top 3 de ganadores: sin mapa — todos los mapas, con mapa — ese mapa (`/ibholo create casino virus`); clic — menú del casino | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | juegos del casino: apuestas, bote, multiplicador, temporizador ([más](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | la tienda de donaciones; con mapa — la tienda de ese mapa desde cualquier sitio (también el hub), clic — abrir | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | las tiendas de ejemplo de `shops/shop.yml` en sus colores: VIP dorada, Legend morada, para todos azul; clic — esa tienda (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | premios de la semana y del mes, tiempo hasta el pago | `/ibholo create toprewards` |
| `halloffame` | top 3 de la última temporada | `/ibholo create halloffame anarchy` |
| `bounties` | las 5 recompensas más altas | `/ibholo create bounties` |
| `treasury` · `economy` | el tesoro · todo el dinero, el más rico, ganado hoy | `/ibholo create economy` |
| `exchange` · `realty` | tasas de cambio · casas en venta | `/ibholo create realty` |
| `event` | una cuenta atrás, luego «¡Ha empezado!» | `/ibholo create event 2026-12-31 20:00 Año Nuevo` |
| `info` | tus propias líneas: reglas, noticias | `/ibholo create rules info Reglas` |
| `custom` | holograma propio: solo su título y sus líneas, cualquier color, animación y fondo | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | carteles listos sobre portales: Supervivencia verde · Anarquía roja, textos en todos los idiomas | `/ibholo create surv world-survival` |
| `world-hub` | cartel **personal** del hub: saludo, jugadores en línea en total y por mapa | `/ibholo create hubinfo world-hub` |
| `market` | precios de la bolsa de 5 artículos: compra, venta y cambio del día; con un mapa, sus precios incluso en el hub; clic: la bolsa | `/ibholo create prices market anarchy` |
| `orders` | los 5 pedidos más valiosos de un mapa y cuántos hay; clic: los pedidos de ese mapa, también desde el hub | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **personales**: cada uno ve su dinero, su racha, su nombre | `/ibholo create balance` |
| `button` | un botón que abre un menú | `/ibholo create button shop` |

Todos los botones usan esta plantilla; el texto sale de la acción (`casino:jackpot` → «Jackpot», `shop:prizes` → el nombre de la tienda), el icono se elige solo (`icon: auto`). Cambia `button` en `holograms/holograms-templates.yml` y cambian todos; para un botón con otro estilo copia `button` con otro nombre (`button-gold`, `needs: action`) y colócalo con `/ibholo create button-gold casino:jackpot`.

Ejemplo — un botón dorado: añade esto a `templates:` en `holograms/holograms-templates.yml`, `/ibe reload`, luego `/ibholo create button-gold casino:jackpot` (o cualquier otra acción).

```yaml
  button-gold:
    needs: action
    icon: auto
    icon-motion: bob
    scale: 1.1
    background: "#B0403008"
    width: 200
    refresh-seconds: 60
    lines:
      - "{anim:shimmer,#FFD700,#FFF6C2,bold:★ {action-title} ★}"
      - "{line}"
      - "{anim:pulse,#FFB300,#FFFFFF:{t:ht-click}}"
```

**Tu propio texto en cualquier holograma (1.3.6).** Sin tocar la plantilla:
- `/ibholo text <nombre> title <texto>` — reemplaza la primera línea (funcionan los colores `&6`, `&#FFD700` y `{anim:...}`), p. ej. `/ibholo text button-12 title &6&lCaja legendaria &7· Anarchy`; `/ibholo text <nombre> title` sin texto — vuelve a la línea de la plantilla.
- `/ibholo text <nombre> add <texto>` — una línea bajo el título; `set <n> <texto>`, `remove <n>`, `clear` — cambiarlas o quitarlas.
Los botones de una caja o juego para un mapa añaden el mapa solos: `case:legendary:anarchy` → «Caja legendaria · Anarchy».

- Nombre propio primero: `/ibholo create spawn_top top dollars survival`. Un top puede mostrar cualquier mapa — incluso el top de Anarquía en el hub.
- Hora del evento: `2026-12-31 20:00`, `20:00` (la próxima), `+2h30m`, `+1d`.
- Líneas del tablón: `/ibholo text rules add &fNo hacer grief`, luego `set 2 <texto>`, `remove 2`, `clear`, `title <texto>`. Funcionan los colores y cualquier placeholder.
- Cambiar uno: `/ibholo set <nombre> map|currency|size|template|arg|time <valor>`; además `move <nombre>`, `delete <nombre>`, `list`, `refresh`. Un nombre ocupado no molesta: el nuevo holograma recibe uno libre (`top-3`), así que los mismos hologramas y botones pueden ir en cualquier cantidad de sitios y mapas.

<a id="hologram-look"></a>
**Aspecto y animaciones**

Cada plantilla tiene un título con degradado, un separador, un objeto que gira encima, un fondo y un tamaño. Animaciones: `shimmer` (un destello recorre el texto), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (máquina de escribir), `scroll`; `tops` pasa páginas, los temporizadores avanzan cada segundo, el objeto gira (`spin`), sube y baja (`bob`) u oscila (`swing`).

```text
/ibholo set mine-1 animation off            # este holograma sin animaciones
/ibholo set mine-1 scale 1.5                # más grande
/ibholo set mine-1 background #B0000000     # o none / default
/ibholo set mine-1 icon DIAMOND             # o none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # líneas más anchas
/ibholo set mine-1 box-width 300          # fondo fijo de 300 px: el texto salta de línea, el fondo no se mueve
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # alto fijo en líneas y margen interior
/ibholo set mine-1 icon-offset 0.3        # icono más arriba (-0.3 — más abajo)
/ibholo set mine-1 scale default            # volver a la plantilla
```

**Hologramas propios y fondos (1.4.1).** Sin CMI ni DecentHolograms:

```text
/ibholo create old custom                               # un holograma vacío para su texto
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # tantas líneas como quiera
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # jugadores en Supervivencia
/ibholo text old add &7Online: &a%ibeco_online%           # jugadores en línea en total
/ibholo set old background #A0202020                     # color (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — un fondo, lines — una franja por línea, none — sin fondo
/ibholo set old line-spacing 0.2                         # franja transparente entre líneas (modo lines); 0.1 — sin hueco
/ibholo set old hint off                                # sin la línea «Haz clic para abrir», el clic funciona (1.5.6)
/ibholo set old two-sided on                            # un holograma quieto legible por ambos lados (1.5.6)
/ibholo set old padding-top 0.5                          # admite fracciones: 0.3, 0.5, 1.5 (también padding-bottom)
```

`world-survival`, `world-anarchy` y `world-hub` son carteles listos sobre portales: título animado, fondo de color, textos en el idioma del servidor. `world-hub` es personal: saluda a cada jugador por su nombre y muestra quién está en línea en total y en cada mapa (`%ibeco_online_maps%`). Copie cualquiera en `holograms/holograms-templates.yml` con su propio nombre para su propio mundo. En el modo `lines` cada línea es una franja aparte; los hologramas personales siempre usan un fondo.

**Muchas líneas a la vez y un holograma fijo (1.4.2).** `/ibholo text virus add &f¡Explora un mundo nuevo!\n&eTrenes • Barcos • Transporte\n&a¡Tus aventuras empiezan aquí!` añade tres líneas con un comando (`\n` entre ellas). Varios ajustes en un comando: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Un mensaje de chat admite 256 caracteres — divida una lista larga en dos comandos. Por defecto un holograma gira hacia cada jugador; `/ibholo set <nombre> facing fixed` lo congela mirando al lugar donde está usted (póngase delante y escriba el comando), `facing north|south|east|west` o grados — por los puntos cardinales, `facing vertical` — gira solo a izquierda y derecha, `facing player` — vuelve a seguir.

**Holograma personal y la cabeza del jugador (1.4.5).** `/ibholo set <name> personal on` — cada jugador ve el holograma en su idioma (textos `{t:clave}`) y con sus propios valores de PlaceholderAPI. `off` — uno para todos, `default` — como en la plantilla. Con `icon PLAYER_HEAD` cada uno ve **su propia cabeza** encima. Un cartel de bienvenida en el spawn:
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — queda quieto mirando hacia donde estás al escribir el comando. Textos listos en `lang/<idioma>.yml`: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — cámbialos o añade tus claves.

Todas las animaciones fuera: `holograms.animations: false`. Textos, colores, iconos y tus propias plantillas están en `holograms/holograms-templates.yml` — cada línea puede usar `{anim:…}`, `{bar:…}`, `{if:…}` y `%placeholders%`; el archivo lo explica todo.

<a id="personal-holograms"></a>
**Hologramas personales**

`balance`, `daily`, `welcome` y cualquier plantilla con `personal: true` muestran a cada jugador sus propios números: un holograma, y cada uno ve su saldo, su racha y su nombre. Funciona cualquier placeholder de jugador, también los de PlaceholderAPI de otros plugins.

**1.4.5: cualquier holograma puede ser personal** — `/ibholo set <nombre> personal on` (`off` — uno para todos, `default` — como en la plantilla). Cada uno lo ve en su idioma y con sus placeholders. Con `icon PLAYER_HEAD` cada jugador ve **su propia cabeza** con su skin. El icono se mueve por `icon-motion` incluso con `animation: false`. Textos listos para el spawn en 10 idiomas: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Hologramas clicables y botones**

El clic derecho abre un menú: el holograma `top` abre el top, `lottery` — un boleto, `daily` — la recompensa. Cualquier holograma: `/ibholo set <nombre> click <acción>`; un botón aparte: `/ibholo create button <acción>`. Un top abre el top del mapa que muestra (el top de Anarquía en el hub abre el top de Anarquía). Los clics en cambio, meta, lotería, seguro y recompensas además envían botones al chat que ponen el comando en la línea del chat — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —; el jugador lo completa y pulsa Enter.

Acciones: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<comando del jugador>`, `console:<comando de consola con %player%>`. Las mismas acciones abren menús desde NPC de otros plugins: `ibe open %player% <acción>`.

> [!NOTE]
> Los jugadores de Bedrock (Geyser) quizá no puedan hacer clic en hologramas — pon un [comerciante](#traders) al lado como alternativa.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Plantillas de hologramas: saldo personal, economía, evento, cambio, meta, salón de la fama, tablón, lotería, mina, inmuebles, tops, tesoro, bienvenida</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Botones: invitar a un amigo, vender todo, tienda de donaciones, seguro, enviar dinero, bloques de protección, recompensas, historial, cuentas compartidas, banco</sub></p>

<a id="join-greeting"></a>
### Bienvenida al entrar

Al entrar (con AuthMe, tras `/login`) el jugador ve su cabeza dibujada con bloques y al lado: dinero en cada mapa, monedas globales, banco, puesto en el top, un préstamo pendiente, la recompensa del día y botones **[Banco] [Diaria] [Historial]**. `/ibe welcome [jugador]` la muestra sin reconectar.

> [!NOTE]
> **¿Usas CMI?** Deja una sola bienvenida. La nuestra: `Motd: none` en el `config.yml` de CMI y `/cmi reload`. La de CMI: `join-message.enabled: false` y `%ibeco_balances%` en el `welcomeMessage` de CMI.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Bienvenida al entrar</sub></p>

**Cabeza con la skin real en servidores offline (1.4.5).** La cabeza del saludo usa la skin del jugador en el servidor (CMI, SkinsRestorer) — se acabó Steve. El saludo espera la skin hasta `join-message.head.wait-seconds` (5) segundos; sin skin — la imagen de `join-message.head.url`, luego Steve.

<a id="public-top"></a>
### Top público y avisos

- **Top público** — `http://<ip-del-servidor>:8156/` para jugadores: top histórico, semanal y diario, pestañas de monedas y mapas, cabezas. Sin inicio de sesión, solo nombres y cantidades.
- **Avisos** — `+500$` sobre la barra rápida y un sonido cuando llega dinero.
- **NPC y botones** — `ibe open %player% bank|top|shop|daily` como comando de consola desde Citizens, FancyNpcs o DecentHolograms.
- **Cabezas en la página del top (1.4.5)** — `public-top.head-source: skin`: caras por las skins, servidas por la propia página (`/head/<uuid>.png`) y guardadas en `heads.yml`. `url` — solo `head-url`, como antes.

<a id="bedrock"></a>
### Menús para Bedrock

Con Geyser + Floodgate, los jugadores de móvil y consola ven cada menú — banco, `/pay`, top, historial, tiendas, `/realty`, protecciones, menú de admin — como un formulario con botones. No hay nada que configurar.

<a id="placeholders"></a>
### Placeholders

La lista completa está en el [README](README.es.md#placeholders). Reglas para todos:

- Cualquier placeholder de dinero acepta `_formatted` o `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<moneda>` — `dollars`, `rubies`; `<mapa>` — `survival_group`, `survival` o un mundo; `<n>` — un puesto del top.
- `%ibeco_balances%` — el dinero de todos los mapas en una línea: `Supervivencia: $12,450 · Anarquía: $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Jugadores en línea: total · cada mapa en una línea (sin `no-income-maps`) · en un mapa.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Placeholders en un marcador</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Protección y herramientas de admin

<a id="alt-protection"></a>
### Anti-multicuentas y anomalías

- **Umbral de tiempo de juego** — un jugador nuevo solo puede dar dinero tras `pay.min-playtime-minutes` (60) de juego. Las multicuentas no pueden juntar el dinero inicial en una cuenta principal.
- **Misma IP** — pagos, intercambios, préstamos y referidos entre cuentas de una IP avisan a los admins (`mode: notify`) o se rechazan (`block`). Exento: `ibeconomy.alts.bypass`.
- **Anomalías** — si alguien recibe más del límite en 10 minutos, salta una alerta; `freeze: true` lo congela hasta `/ibe unfreeze`.
- Todo se escribe en `admin-actions.log`.

<a id="undo-and-stats"></a>
### Deshacer y estadísticas

- `/history` (1.6.1): el dinero que entró sale en verde con + y el que salió en rojo con −. La tolva de abajo elige qué mostrar: transferencias, banco, tiendas, trabajos y premios, juegos, admin, impuestos. Lo mismo con un comando: `/history shop`.
- `/eco history <jugador>` muestra `#id` en cada línea — clic o `/eco undo <id>` la deshace (un pago vuelve al remitente).
- `/eco stats 7` — dinero creado y retirado por tipo; el panel web tiene gráficas por día, semana, mes y medio año.
- `/ibe players` — menú de admin: jugadores, saldos, historial, dar y quitar con un clic.

En el chat una operación ocupa una línea: fecha, suma con signo, tipo, con quién y saldo después. Apunta para ver lo demás: mapa, nota, número. Debajo: atrás, siguiente y qué mostrar.

**¿De dónde salió el dinero? `/eco audit` (1.6.2)**

`/eco history` muestra a un jugador, `/eco audit` a todos a la vez. Solo muestra, no cambia nada.

```
/eco audit                 # todo del último día
/eco audit 7d admin        # lo que dieron y quitaron los admins en una semana
/eco audit 24h >100000     # solo sumas grandes
/eco audit top 7d          # quién recibió más del servidor
/eco history Steve shop 2  # un jugador; tipo y página
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit: las últimas operaciones de todos los jugadores" width="640"></a><br><sub>/eco audit: las últimas operaciones de todos los jugadores</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="/eco history en el chat y sus filtros: tiendas, transferencias, banco, trabajos, juegos, admin, impuestos" width="800"></a><br><sub>/eco history en el chat y sus filtros: tiendas, transferencias, banco, trabajos, juegos, admin, impuestos</sub></p>

  - La cantidad por clic es `admin-menu.step` (100 por defecto): clic izquierdo — dar, clic derecho — quitar, con Shift — ×10.
  - Botón **Mapa** (abajo a la derecha, 1.4.4): en qué mapa se dan y quitan los dólares y otro dinero por mapa. Clic izquierdo — mapa siguiente, clic derecho — anterior; la descripción marca el elegido. Los saldos del menú son de ese mapa.
  - El hub (`no-income-maps`) nunca se ofrece: si el jugador está en el hub, se elige el primer mapa con dinero. Los rubíes y otras monedas globales son iguales en todos los mapas.
  - Ejemplo: el jugador está en el hub y necesita 1000$ en Anarchy → `/ibe players` → su cabeza → **Mapa** hasta «Anarchy» → Shift + clic izquierdo en los dólares.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — clic para deshacer · /ibe players</sub>
</p>

<a id="backups"></a>
### Copias de seguridad

> [!TIP]
> [Copia de seguridad completa](#full-backup) (1.6.0): toda la base de datos y todos los archivos en un solo archivo zip.

Los saldos se guardan en `backups/*.csv` cada 24 horas (se conservan las últimas 7) y antes de cada wipe de mapa.

| Comando | Qué hace |
|---|---|
| `/ibe backup` | hacer una copia ahora |
| `/ibe backups` | lista de copias |
| `/ibe restore <archivo>` | restaurar — primero se guarda el estado actual; confirma con `/ibe confirm` |

Una copia contiene los saldos. Lo demás (protecciones, minas, historial) está en `data.db`: para revertirlo todo, detén el servidor y reemplaza `data.db`.

<a id="update-check"></a>
### Búsqueda de actualizaciones

10 segundos tras arrancar y luego cada hora el plugin busca una versión nueva (Spigot, luego GitHub). Los admins reciben al entrar un mensaje con botón **[Descargar]**. `/ibe update` comprueba ahora. No se instala nada solo.

---

<a id="discord-and-web"></a>
## 13. Discord y panel web

**Webhook de Discord** — pagos grandes, acciones de admin, compras, recompensas por cabeza y ganadores de la lotería van a un canal. Ajustes del canal → Integraciones → Webhooks → copiar URL → `discord.webhook-url`. No hace falta bot.

**Bot de Discord** (necesita DiscordSRV) — `!balance`, `!balance <jugador>`, `!top`, `!top <moneda> <mapa>`. Usa un canal aparte.

**Panel web** — `web-panel.enabled: true`, reinicia, el token está en `web-token.txt`, abre `http://<servidor>:8765/`. Solo lectura: totales, top, búsqueda de jugadores, historial, gráficas. Para acceso desde internet, pon HTTPS delante o `bind: 127.0.0.1` con un túnel SSH.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Webhook de Discord · !balance y !top mediante DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Idiomas, comandos, API

- **Idiomas:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. Con `use-player-language: true` cada jugador ve el idioma de su cliente. Todos los textos están en `lang/*.yml`.
- **Comandos propios:** cualquier comando se puede renombrar, desactivar o recibir alias — la sección `commands` o `command` / `aliases` en la sección de una función. → [Nombres de comandos](CONFIG.es.md#command-names)
- **Para desarrolladores:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Eventos: `IBTransactionEvent` (cancelable) y `IBBalanceChangeEvent`.

**[Para desarrolladores: API](API.md)**


<a id="template-texts"></a>
### Textos de plantillas y claves `{t:…}`

Las plantillas de hologramas, comerciantes y cajas muestran textos mediante claves como `{t:ht-top-title}`. Una clave es una línea de `lang/<idioma>.yml` en el idioma del servidor (`language`; los hologramas personales, en el del jugador), así que al cambiar el idioma todo se traduce a la vez. En los archivos de plantillas cada clave tiene una pista con su texto: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Claves | Dónde |
|---|---|
| `ht-*` | hologramas (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | nombres de comerciantes, subtítulos y la línea «haz clic» (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | nombres de cajas, rarezas, tótems mágicos (`cases/cases-templates.yml`) |

- **Cambiar en todas partes:** busca la clave en `plugins/IBEconomy/lang/<idioma>.yml`, edita el texto, `/ibe reload`. Cambian todos los hologramas, comerciantes y cajas con esa clave.
- **Cambiar en un solo lugar:** escribe tu propio texto en la plantilla en lugar de la clave, por ejemplo `name: "&e&lMinero Juan"`. Un texto propio es igual en cualquier idioma.
- Las actualizaciones nunca sobrescriben tus textos: el plugin solo añade claves nuevas que faltan.

---

<a id="traders"></a>
## 15. Comerciantes (NPC)

Comerciantes propios, sin Citizens ni otros plugins: un mob — un aldeano de cualquier oficio y bioma, un vendedor ambulante, un piglin... — está quieto, se gira hacia los jugadores, es invulnerable y tiene un nombre animado encima. Un clic abre su ventana. Los jugadores de Bedrock hacen clic como siempre.

Los comerciantes aparecen incluso donde WorldGuard u otra protección prohíbe mobs (`mob-spawning deny` en el hub). No se pueden mover, empujar ni herir; si algo desplaza a uno, vuelve a su sitio. Cualquier mob puede ser comerciante (`/ibtrader create <id> <mob>`, Tab muestra la lista completa: zombie, witch, pig, panda...), salvo jefes y soportes de armadura. Un comerciante no arde al sol (zombis, esqueletos), no se convierte en otro mob (zombi en ahogado, piglin en zombi, aldeano en bruja) y no se teletransporta (endermans).

**El rótulo sobre un comerciante** (1.4.1) es una plantilla de holograma — `trader` en `holograms/holograms-templates.yml`, allí se explica cada ajuste. Cámbiela y cambian todos los comerciantes: líneas, colores, animaciones, ancho, fondo, tamaño, marco, incluso líneas personales con placeholders. Un aspecto propio para algunos: copie el bloque `trader`, renómbrelo (`trader-vip`), `/ibe reload` y `/ibtrader set <id> label trader-vip` (`label default` — volver, `label off` — el rótulo simple). En las líneas: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. La pista de abajo: `/ibtrader set <id> hint off` — ninguna, `hint <texto>` — propia, `hint on` — según el modo. La plantilla de todos — `traders.label-template` en `shops/traders-settings.yml`.

```text
/ibtrader create miner ore-buyer       # un comprador de mineral, ya con artículos
/ibtrader set miner name &b&lMinero Juan  # nombre propio
/ibtrader create shop1 VILLAGER        # un comerciante vacío sin artículos — luego additem / addcommand / addtrade / set
```

Plantillas (`/ibtrader presets`):

| Plantilla | Qué hace | Modo |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | compra mineral, cosecha, pescado, botín de mobs (con límites diarios) | shop |
| `lumberjack` · `blacksmith` | compra y vende madera · vende herramientas y armaduras | shop |
| `builder` · `home-goods` (1.4.8) | vende bloques de construcción · cosas para el hogar (muebles, luz, mesas); los recompra a precios de `/sell` | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | abre el banco, el cambio, `/realty`, bloques de protección, la lotería | action |
| `croupier` | abre el menú del [casino](#casino) (o un juego: `action casino:<juego>`) | action |
| `coin-merchant` | objetos por [monedas](#banknotes) en la ventana de aldeano | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | abre la [subasta](#auction), el [correo](#mail), las [misiones](#quests), el [pase de temporada](#season-pass), la [lista de eventos](#economy-events); con mapa: `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | abre la tienda del mapa (`/shop`); el nombre muestra el mapa: «Tienda · Anarchy» | action |
| `shop-clerk` · Tienda `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | abre la tienda de donaciones, una caja (`case:common` — cámbiala por la tuya), `/sell`, recompensas, el seguro, la recompensa diaria | action |

**Una plantilla sin NPC** — con un botón de menú, un holograma o tu propio NPC (1.4.8: constructor y hogar):

```text
[action] trader:builder                        # botón de un menú propio
/ibholo set shopsign click trader:home-goods   # holograma
/ibtrader create build builder                 # NPC constructor
```

Con un mapa al final, el empleado abre enseguida el menú de ese mapa: `/ibtrader create auk auctioneer anarchy` (también quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Tienda — compra y vende por dinero

Sostén un objeto: `/ibtrader additem <id> <precio de venta> <precio de compra> [cantidad] [existencias]` (`0` — no vende / no compra; el objeto se guarda entero, con nombre y encantamientos). `/ibtrader addcommand <id> <precio> <comando>` vende un comando — rango, kit; el icono es el objeto en la mano.

- Clic izquierdo compra un lote, Shift — 8 de una vez; clic derecho vende, Shift — todo. El botón de abajo cambia entre comprar / vender (útil en Bedrock).
- Un comprador (`ore-buyer`, `hunter`...) solo compra: el jugador vende su mineral o botín con clic derecho; un clic izquierdo en ese artículo lo avisa.
- Dinero del mapa donde está el comerciante. Las compras van al tesoro (`buy-to-treasury`); lo que compra es dinero nuevo o lo paga el tesoro (`sell-from-treasury`).
- Por artículo en `shops/traders.yml`: `stock` y `restock-minutes`, `daily-limit` por jugador, `permission`, precio de compra variable (`price-drop-percent` por cada `price-drop-step` vendidos, nunca bajo `price-min-percent`, se recupera cada hora).
- **1.4.5:** el precio de venta sube cuando se compra mucho: `price-rise-percent` por cada `price-rise-step` comprados, hasta `price-max-percent` (200 % por defecto), con recuperación cada hora. `traders.floating-prices: false` — todos los precios fijos.
- **1.4.8: una sola economía.** Los compradores pagan 1.3 × el precio de `/sell` de `shops/prices.yml`; la venta a jugadores nunca baja de `/sell` × 2. Al actualizar a 1.4.8 todas las plantillas y todos los comerciantes colocados se recalculan una vez (archivos antiguos: `*.before-1.4.8`).
- **1.4.8: una tienda, muchas puertas.** Un NPC creado desde una plantilla no copia los productos: enlaza con la plantilla. Todos los NPC, botones de menú y hologramas de esa plantilla abren la misma tienda: los mismos productos y precios, un límite diario común, un stock común. La tienda funciona aunque no haya ningún NPC; editar los productos de cualquiera de sus NPC la cambia para todos (se guarda en `shops/traders-templates.yml`). Los NPC colocados antes con los mismos productos se enlazan solos al actualizar (archivo antiguo: `traders.yml.before-shops`).
- **Desde un menú — para todos (1.5.4).** Cualquier jugador abre un comerciante con un botón de menú (`trader:ore-buyer`) sin ir al NPC. ¿Solo para rangos? Escribe en `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (una tienda: `ibeconomy.trader.remote.ore-buyer`) y dáselo al grupo. Clic izquierdo compra, derecho vende.
- **1.4.8: el menú Comerciantes** — `menus/traders.yml` (`/ibmenus open traders`, un botón en `/menu`): todos los comerciantes del servidor en un menú. Un comerciante abierto desde un menú tiene el botón **Atrás**; en `/ibmenu` el botón Comerciantes reemplazó a Premios del top (siguen en `/top`).

**Ejemplo: un comprador de minerales en todas partes.** Cada línea abre la misma tienda: productos, precios y límites diarios compartidos. Un NPC con skin de jugador (Citizens, FancyNpcs…) ejecuta el comando de consola al hacer clic; NPC y hologramas no necesitan permiso. Se paga en la moneda del mapa donde comercia el jugador.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 restablece una vez los menús de serie.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` y `shops/traders.yml` pasan a los valores de 1.4.8, igual que los botones de `/ibmenu` (`menu.buttons`, `menu.admin.buttons` en `config.yml`). Archivos antiguos: `menus/before-1.4.8/` y `config.yml.before-1.4.8`. Tus menús con otros nombres no se tocan; tras actualizar puedes editarlo todo de nuevo.

**Ejemplo: un NPC con productos propios (no una tienda compartida).** Crea el comerciante **sin plantilla**: `villager`, `zombie`, `piglin` o cualquier otro mob. Sus productos se guardan en `shops/traders.yml` y son solo de este NPC. Sujeta el objeto en la mano y añádelo; mantén el precio de recompra no más alto que `/sell` × 1.3 para que la economía siga justa. Límites diarios, reposición y precios flotantes se ajustan por producto en `shops/traders.yml`.

```text
/ibtrader create gems villager                 # stand where the NPC should be: a villager WITHOUT a preset = its own shop
/ibtrader set gems name &d&l▸ GEMS ◂
/ibtrader set gems profession CLERIC
/ibtrader set gems look off
# hold a diamond:
/ibtrader additem gems 120 0 1                 # sells 1 diamond for 120, buys nothing (0)
# hold iron ingots:
/ibtrader additem gems 200 83 16 64            # sells 16 for 200, buys 16 back for 83, stock 64
# hold any icon (a paper, a name tag…):
/ibtrader addcommand gems 5000 lp user %player% parent add vip   # sells a VIP rank for 5000
/ibtrader info gems                            # numbered list of its goods
/ibtrader removeitem gems 2                    # remove good #2
```

<a id="trader-merchant"></a>
### Ventana de aldeano — objeto por objeto

Sostén lo que recibirá el jugador: `/ibtrader addtrade <id> <precio> [precio2] [límite]`. Un precio es `DIAMOND:2`, `EMERALD:5` o monedas de IB Economy `coin:10x5` — 5 monedas de 10 del mapa del comerciante. **Las monedas solo valen en el mapa del comerciante** (1.4.1): un comerciante de monedas acepta las monedas del mapa (grupo de mapas) donde está, así que `/ibtrader create` no necesita mapa. En `no-income-maps` (el hub) y con `coins.enabled: false` los tratos por monedas no se abren, el jugador ve en qué mapas funciona; el admin recibe un aviso al ponerlo allí. Ponga los comerciantes de monedas en los mapas. Las monedas dadas a un comerciante se restan del recuento de monedas emitidas, así la protección contra duplicados sigue exacta.

<a id="trader-clerks"></a>
### Empleados — abren un menú

`/ibtrader set <id> action bank` — un clic abre el banco (cualquier [acción](#hologram-buttons)): banquero, cambista, agente inmobiliario, vendedor de lotería.


```text
/ibtrader create casedonate villager                # un NPC que abre la caja de donación
/ibtrader set casedonate action case:donate
```

### Aspecto y gestión

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Línea bajo el nombre
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [jugador]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Un holograma o botón puede abrir un comerciante: `/ibholo set <nombre> click trader:<id>`. Los comerciantes colocados se guardan en `shops/traders.yml`, las plantillas en `shops/traders-templates.yml`, las existencias en `traders-state.yml`. → [Ajustes](CONFIG.es.md#traders) · [Textos de plantillas](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Comerciantes de las plantillas: tiendas, empleados, comerciante de monedas — nombres en el idioma del jugador</sub></p>

---

<a id="cases"></a>
## 16. Cajas y tótems

Cajas propias, sin CrateReloaded ni otros plugins. Mira cualquier bloque — un cofre, un cofre de ender, un shulker, un barril — y conviértelo en caja. Encima aparecen el nombre y el precio, alrededor partículas. Un clic derecho abre un menú con **todos los premios y sus probabilidades** y botones «abrir con llave», «abrir por dinero», «abrir gratis».

```text
/ibcase create spawn1 donate          # el bloque que miras se vuelve una caja de donación
/ibcase create spawn2 common          # plantillas: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 llaves virtuales; con item al final — llaves como objeto
/ibcase delete spawn1   ·   list   ·   additem <plantilla> <rareza> <peso>   ·   givetotem <jugador> <tótem> [días]
```

| Plantilla | Se abre | Dentro |
|---|---|---|
| `daily` | gratis una vez al día | comida, dinero, mineral, a veces una llave |
| `common` · `rare` | llave o dinero del juego | mineral, dinero, tótem de la inmortalidad, Vip por 1–3 días, una llave de donación |
| `donate` | llave o rubíes | Vip, Vip+, Premium, Deluxe por 3–7 días, tótems mágicos, rubíes de vuelta |
| `legendary` | llave o rubíes | Premium, Deluxe, Legend, Ultra; Legend para siempre con poca probabilidad |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Cinco cajas incluidas: texto encima, partículas alrededor — cada una las suyas</sub></p>

**Qué mapa.** El precio y los premios en dinero de un cofre van al mapa donde está. Un cofre en el hub puede pagar a otro mapa: `/ibcase create spawn1 donate virus` — se abre en el hub, pero el precio y el dinero van a «Virus». `cases.disabled-maps: [hub]` — los cofres no funcionan para esos mapas: un cofre antiguo en el hub sin mapa lo avisa a los jugadores y el admin ve cómo volver a colocarlo (`/ibcase delete spawn1`, luego `/ibcase create spawn1 donate virus`). `/ibcase list` muestra el mapa de cada cofre. Un botón o NPC también abre un cofre para un mapa: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab sugiere los mapas). Los objetos, tótems, experiencia y comandos de esa caja esperan a que el jugador entre en ese mapa (los inventarios son distintos); el dinero llega allí al instante.

<a id="case-animations"></a>
### Animaciones

`cases/cases-settings.yml` guarda el valor **por defecto** para todas las cajas: `cases.animation` sobre un bloque, `cases.menu-animation` sin bloque (holograma, NPC, `/ibe open`). Cada caja puede tener **su propia** `animation:` en `cases/cases-templates.yml`: entonces se usa esa y las demás cajas mantienen el valor por defecto. Las cajas incluidas: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Sin bloque, `roulette`, `wheel`, `blind` y `quad` también funcionan; `circle`, `spin` y `beam` pasan a `menu-animation`. Los premios épicos y legendarios tienen fuegos artificiales y anuncio en el chat y en Discord.

| Animación | Qué ven los jugadores |
|---|---|
| `circle` (por defecto) | los premios giran sobre el bloque y desaparecen uno a uno; el que toca sube al centro |
| `spin` | el objeto sobre el bloque cambia rápido, se frena y se detiene en el premio |
| `beam` | de la caja sube una columna de luz, el premio sale volando con un destello |
| `quad` | aparecen 4 cofres alrededor de la caja y se abren uno tras otro; el premio está en el más cercano al jugador. Sin bloque: alrededor del jugador |
| `roulette` | un menú de ruleta como en CS:GO (por defecto para `menu-animation`) |
| `wheel` | los premios forman un círculo en el menú, una luz da vueltas y se detiene en el premio |
| `blind` | 7 cartas cerradas — el jugador elige una (a los 20 segundos se abre sola) |

Durante una animación sobre el bloque, la tapa del cofre, cofre de ender, shulker o barril se abre y se vuelve a cerrar.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menús de cajas, la rueda, elegir carta, apertura sobre el bloque, llaves físicas en la tienda y /ibcase keys</sub></p>

<a id="case-look"></a>
### Aspecto de una caja

Cada ajuste de abajo está en la sección `cases` de `config.yml` (por defecto para todas las cajas) y se puede fijar para una caja en `cases/cases-templates.yml`. La línea de la caja manda; sin línea — el valor de `config.yml`. Los dos archivos no se pisan de ninguna otra forma.

| Ajuste | Valores |
|---|---|
| `effect` | partículas alrededor de la caja: `helix` (espiral) · `ring` (anillo) · `vortex` (remolino) · `beacon` (columna) · `sparkle` (chispas) · `flame` · `none`. Por defecto `ring`; las incluidas: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | color de las partículas `"#RRGGBB"`; vacío — el color propio del efecto |
| `above` | qué flota sobre la caja: `none` (solo el texto, por defecto) · `key` (la llave) · `preview` (premios por turnos) |
| `hologram` | el texto sobre la caja: `true` (por defecto) / `false` |
| `animation` | la animación de apertura, ver la tabla de arriba |

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  legendary:
    animation: quad
    effect: beacon
    effect-color: "#FFC93C"
    above: none
    hologram: true
```

**El texto sobre una caja.** Cada caja nueva se coloca con su texto. Para quitarlo de una: Shift + clic derecho en la caja → el botón del texto. Para quitarlo de todas las de un tipo: `/ibe editor` → cajas → el tipo → el cartel de abajo a la derecha, Shift + clic.

<a id="case-buttons"></a>
### Una caja como botón-holograma o NPC

Una caja no necesita bloque: un botón-holograma, un comerciante o un NPC de otro plugin abre su menú. Una caja por dólares y otra por rubíes son simplemente dos plantillas:

```text
/ibholo create case-dollars button case:common      # un botón para la caja por dólares
/ibholo create case-donate button case:donate       # un botón para la caja de donación
/ibtrader create casedollars villager               # un NPC que abre la caja por dólares
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # un NPC que abre la caja de donación
/ibtrader set casedonate action case:donate
/ibe open <jugador> case:donate                     # para NPC de otros plugins (Citizens, ZNPCs…)
```

El botón y el NPC muestran el nombre de su caja («Caja común», «Caja de donación») en el idioma del servidor; uno propio con `/ibholo set <nombre> title …` o `/ibtrader set <id> name …`. El dinero del juego se toma del mapa donde está el jugador.

<a id="case-editing"></a>
### Editar cajas

- Todo el contenido está en `cases/cases-templates.yml`, sección `cases`: `price` y `currency` (`dollars` o `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` y la lista `rewards`. Después — `/ibe reload`.
- Una caja nueva — copia una plantilla con otro nombre (`vip-case:`), cámbiala y colócala: `/ibcase create spawn3 vip-case`.
- Añadir un objeto de la mano con nombre y encantamientos: `/ibcase additem <plantilla> <rareza> <peso>`; cuanto mayor el peso, más a menudo sale — los jugadores ven los porcentajes en el menú.
- Las cajas colocadas están en `cases/cases.yml` (mundo, bloque, plantilla); `/ibcase delete <id>` quita una caja, el bloque queda normal.

<a id="case-own"></a>
### Tu propia caja

1. Copia cualquier plantilla en `cases/cases-templates.yml` (sección `cases`) con un id nuevo, por ejemplo `vip-case:`. El id es lo que escribes en comandos y placeholders; `name` es lo que ven los jugadores.
2. Pon `name`, `icon`, cómo se abre (`key`, `price` + `currency`, `free-every-hours`) y, si quieres, su propia `animation`, `effect`, `above`. Luego `/ibe reload`.
3. Mira **cualquier bloque** a 6 bloques como máximo — un cofre, un shulker, un barril, un faro, un bloque decorativo — y escribe `/ibcase create vipspawn vip-case`.
4. Toma **cualquier objeto** en la mano — encantado, renombrado, con descripción, mejorado — y escribe `/ibcase additem vip-case epic 5`. El objeto se guarda entero; repite para cada premio. Dinero, rangos, llaves, tótems y comandos se escriben en `rewards` a mano. O con el comando `/ibcase addprize`, mira [el ejemplo](#case-maps).
5. Llaves: `/ibcase givekey <jugador> vip-case 1 item`, en la tienda — `ibcase givekey %player% vip-case 1 item`. Los placeholders usan el mismo id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

O crea la caja entera en el juego, sin abrir el archivo — todo se guarda al momento en `cases/cases-templates.yml`, sin recargar:

```text
/ibcase template create vip-case                                                               # una caja vacía
/ibcase template create vip-case donate                                                        # una copia de donate
/ibcase template set vip-case name &d&lVIP case                                                # lo que ven los jugadores
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # icono, precio, llave, animación, partículas...
/ibcase template set vip-case animation default                                                # volver al valor de cases/cases-settings.yml
/ibcase template info vip-case                                                                 # ajustes y premios numerados
/ibcase template removeitem vip-case 3                                                         # quitar el premio #3 (los admins también ven los números en el menú de la caja)
/ibcase template delete vip-case                                                               # borrar (solo si no está en ningún bloque)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: letras, cifras, - y _
    name: "&d&lVIP case"
    icon: AMETHYST_CLUSTER
    key: true
    price: 0
    animation: wheel
    effect: helix
    effect-color: "#FF55FF"
    rewards:
      - {rarity: rare, weight: 20, item: "DIAMOND:5"}
```

Los nombres `items` y `total` son de los placeholders: el comando los rechaza, y una caja con ese nombre escrita a mano en el archivo se renombra a `items1` / `total1` al arrancar (las cajas colocadas la siguen). Una caja puede estar en varios bloques: `/ibcase create vipspawn2 vip-case`. Una caja vacía no se puede abrir hasta que tenga premios.

<a id="case-maps"></a>
### Una caja, premios propios en cada mapa (1.5.0)

La caja y su llave son las mismas en todas partes, pero cada mapa puede tener sus propios premios. El jugador compra una llave de donación y decide dónde abrirla: en Survival sale una cosa y en Anarchy otra. No hace falta una segunda plantilla. Solo pueden hacerlo los administradores con `ibeconomy.case.admin` (operadores por defecto).

**Copia y prueba.** Primero en Survival:

```text
/ibcase template map donate here empty               # ve a Survival y dale su propia lista, de momento vacía
/ibcase addprize donate common 40 money 5000         # dinero del mapa
/ibcase addprize donate common 25 item DIAMOND:16    # un objeto
/ibcase addprize donate rare 15 money 50 rubies      # rubíes
/ibcase addprize donate rare 10 rank vip 7d          # un rango por 7 días
/ibcase addprize donate epic 6 totem keeper 7        # un tótem mágico por 7 días
/ibcase addprize donate epic 3 key legendary 1       # una llave de otra caja
/ibcase create survival1 donate                      # mira un cofre: se convierte en la caja (si ya está, omítelo)
```

Después en Anarchy:

```text
/ibcase template map donate here empty               # ve a Anarchy: la misma caja, otros premios
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # niveles de XP
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # un comando de consola; tras | va el nombre en el menú
/ibcase create anarchy1 donate
```

Comprueba:

```text
/ibcase givekey Steve donate 2                       # date dos llaves y abre los dos cofres
```

- Cuando un mapa tiene su lista, los comandos cambian la lista **del mapa en el que estás**. Para indicar el mapa, añade al final `@anarchy`, `@here` (este mapa) o `@all` (premios comunes). Así puedes configurarlo todo desde el hub.
- `/ibcase template map donate here copy` — empezar con una copia de los premios comunes en vez de una lista vacía; `reset` — quitar la lista del mapa y volver a los comunes.
- `/ibcase template info donate` — premios numerados de este mapa; `/ibcase template removeitem donate 3` — quitar el premio 3; `/ibcase additem donate epic 5` — añadir el objeto de tu mano con su nombre y encantamientos.
- Los mapas sin lista propia (o con la lista vacía) usan los premios comunes de `rewards`.
- El precio, la llave, el aspecto, la garantía y el límite diario son comunes a todos los mapas. Una caja en el hub puesta para un mapa (`/ibcase create hub1 donate anarchy`) da los premios de ese mapa; los objetos llegan cuando el jugador entra en él.
- Los cambios funcionan al instante, sin recargar.

**Lo mismo en el archivo** `cases/cases-templates.yml`. Los comandos escriben justo esto y puedes editarlo a mano, luego `/ibe reload`:

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  donate:
    maps:
      survival:
        rewards:
          - {rarity: common, weight: 40, money: 5000, currency: dollars}
          - {rarity: rare, weight: 15, money: 50, currency: rubies}
          - {rarity: rare, weight: 10, rank: vip, time: 7d}
      anarchy:
        rewards:
          - {rarity: common, weight: 25, item: "GOLDEN_APPLE:8"}
          - {rarity: epic, weight: 6, item: "NETHERITE_INGOT:2"}
    rewards:             # para los mapas que no están en maps
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

Al actualizar, cada caja recibe una sola vez la línea `maps: {}`. Vacío significa premios comunes en todas partes, igual que antes; tus premios y precios no cambian y el archivo antiguo queda como `cases-templates.yml.before-1.5.0`.

<a id="case-prize-types"></a>
### Qué se puede poner en una caja

Cualquier caja — por dólares o por rubíes — puede tener cualquiera de estas cosas. Una línea en `rewards` es un premio; `weight` es su probabilidad, `rarity` su color y anuncio:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # un objeto (o desde la mano: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # dinero de cualquier moneda
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # un rango por 7 días (sin time — para siempre)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # una llave de otra caja
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # un tótem mágico por 3 días
  - {rarity: rare, weight: 8, xp: 15}                              # niveles de XP
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # cualquier comando de consola con nombre e icono propios
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # varias cosas en un premio
```

Tus tótems mágicos van en la sección `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), tus rangos en `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Llaves

- Las llaves **virtuales** están en la base de datos: no se pierden ni se roban. Las llaves **objeto** se pueden dar, vender y guardar en un cofre; no se pueden colocar ni falsificar.
- `/ibcase keys` — tus llaves, `/ibcase history` — tus últimos premios. Un clic derecho en la caja con su llave en la mano la abre al instante.
- **La tienda de donaciones vende llaves físicas** de todas las cajas con llave: `ibcase givekey %player% <plantilla> 1 item` en `shops/shop.yml`. El nombre de la llave y los textos de la tienda siguen el idioma del jugador (`{key:donate}`, `{t:shop-price}`). Sin `item` el comando da una llave virtual — útil para admins, premios del top, códigos promocionales y recargas en la web.
- Una llave ganada en una caja es **virtual**: el chat dice «llave virtual» e indica dónde está (`/ibcase keys`, el menú de la caja).
- Un botón, holograma o NPC abre el menú de una caja: `/ibholo set <nombre> click case:donate`, `/ibe open <jugador> case:donate`.

<a id="case-prizes"></a>
### Premios, rangos y juego limpio

- Un premio es un objeto (guardado desde la mano con nombre y encantamientos), dinero de cualquier moneda, un rango por un tiempo (`{rank: vip, time: 7d}`), una llave de otra caja, un tótem mágico, niveles de XP o cualquier comando.
- Los rangos son grupos de LuckPerms en `cases/cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra con pesos 30–55. Renómbralos y añade los tuyos; un rango temporal usa `parent addtemp ... accumulate`, así alarga el que el jugador ya tiene.
- Si sale un rango **menor** que el del jugador, el premio se vuelve a sortear (`lower-rank: reroll`, por defecto). Con `lower-rank: compensate` el jugador recupera lo gastado — la llave o el dinero — y puede abrir otra vez.
- Desde 1.3.6 pasa lo mismo con un rango que el jugador **ya tiene**: nunca sale dos veces. En el menú de la caja ese rango muestra «✔ Ya lo tienes» (o «✔ Tienes un rango mayor») y «En su lugar sale otro premio» (con `compensate` — se devuelve la llave o el dinero).
- Garantía (`pity`): tras N aperturas seguidas sin premio épico, la siguiente es épica o mejor. `daily-limit` — aperturas por día, `free-every-hours` — una apertura gratis.
- El premio se guarda antes de la animación: si el jugador sale o el servidor se detiene, lo recibe al volver a entrar.

<a id="totems"></a>
### Tótems

El **tótem de la inmortalidad** normal es un premio corriente. Los **tótems mágicos** funcionan en la mano secundaria y desaparecen cuando se acaban sus días (`totems` en `cases/cases-templates.yml`):

| Tótem | Efecto |
|---|---|
| `luck` | Suerte y **+20 % de dinero** en `/sell` |
| `miner` | Prisa II |
| `night` | Visión nocturna |
| `speed` | Velocidad II y salto mejorado |
| `keeper` | en cualquier lugar del inventario: al morir conservas objetos y XP, el tótem se rompe |

Los tótems no se pueden lanzar ni colocar. Darlo a mano: `/ibcase givetotem <jugador> luck 3`.

Las cajas colocadas se guardan en `cases/cases.yml`; el contenido y los precios, en `cases/cases-templates.yml`. → [Ajustes](CONFIG.es.md#cases) · [Textos de plantillas](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Nueve juegos en un menú: `/casino` abre una ventana con un icono bonito para cada juego — un clic abre el juego. El casino está **activado por defecto** (`casino.enabled: true`): son juegos de azar, apágalo (`false`) donde tus reglas no lo permitan. Cada juego se puede apagar por separado y tiene su comando, alias, moneda, límites de apuesta y botones de apuesta rápida.

<a id="casino-games"></a>
### Los juegos

| Juego | Comando | Contra | Cómo funciona |
|---|---|---|---|
| **Cara o cruz** | `/coinflip` (`/cf`) | jugadores | Un tablero de apuestas abiertas: `/cf 1000 heads` pone una apuesta, cualquiera puede aceptarla en `/cf`. Desafío directo: `/cf <jugador> <cantidad>`, el otro recibe **[Aceptar] [Rechazar]**. 50/50, la moneda gira en un menú. |
| **Jackpot** | `/jackpot` (`/jp`) | jugadores | Todos ponen dinero en un bote de su mapa. Cuando entra el segundo jugador empieza un temporizador (`duration-seconds`, 60). Tu probabilidad = tu parte del bote: 750 de 1000 — 75%. Una rueda de cabezas elige al ganador. |
| **Piedra, papel, tijera** | `/rps <jugador> <cantidad>` | jugadores | Desafío → aceptar → ambos eligen en un menú (`pick-seconds`, si no, al azar). Un empate devuelve ambas apuestas. |
| **Crash** | `/crash` | servidor | Apuestas durante `betting-seconds` (10), luego el multiplicador sube ×1.00, ×1.20, ×2.50… Cobra con el botón o `/crash cashout` antes de que se estrelle. `/crash 1000 2` — cobro automático en ×2. |
| **Ruleta** | `/roulette` | servidor | Un giro cada `round-seconds` (30). 15 casillas: 7 rojas ×2, 7 negras ×2, 1 verde ×14. Apuesta en el menú o `/roulette red 500`. |
| **Minas** | `/mines` | servidor | Un campo 5×5, de 1 a 24 minas (`/mines 500 5`). Cada casilla segura sube el multiplicador; cobra cuando quieras. Una mina — la apuesta se pierde. Cerrar el menú cobra. |
| **Torre** | `/tower` | servidor | 5 pisos; en cada piso una losa es una trampa. Fácil — 4 losas, medio — 3, difícil — 2 (cima ×32 antes de la ventaja). Cobra tras cualquier piso. |
| **Tragaperras** | clic en una máquina | servidor | Tres rodillos, pagan tres iguales o una pareja (la tabla está en el menú). Las máquinas están en bloques: mira un bloque, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | servidor | Pedir, plantarse, doblar. El crupier pide hasta 17. Ganar paga ×2, blackjack 3:2, el empate devuelve la apuesta. |

Cada comando sin argumentos abre el menú del juego con botones de apuesta rápida (`quick-bets`) y «Tu cantidad…» — la cantidad se escribe en el chat.

<a id="casino-limits"></a>
### Límites, impuesto y equidad

- **Qué mapa.** Las apuestas y premios van al mapa donde está el jugador. Un holograma, botón, NPC o tragaperras con mapa juega para ese mapa incluso en el hub: `/ibholo create casino virus`, `/ibholo create jackpot virus`, acción de botón o NPC `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. El menú del casino muestra el mapa. `casino.disabled-maps: [hub]` cierra el casino para esos mapas.
- **Partidas por día.** Cada juego contra el servidor tiene `daily-plays: 10` — 10 rondas al día por jugador. `0` — sin límite. Los juegos entre jugadores tienen `0` por defecto. `ibeconomy.casino.unlimited` quita el límite a un jugador o grupo.
- **Límite diario de pérdidas.** `casino.daily-loss-limit` — cuánto puede perder un jugador al día en todos los juegos juntos. `0` (por defecto) — apagado.
- **Impuesto.** En juegos entre jugadores el ganador recibe el bote menos `fee-percent` (5%); la comisión va al [tesoro](#treasury) (`treasury.collect.coinflip` para cara o cruz, `treasury.collect.casino` para jackpot y PPT).
- **Ventaja del servidor.** `house-edge` (10%) en crash, minas y torre; la ruleta paga según `payout-red|black|green`; la tabla de tragaperras devuelve ≈ 94,8% a largo plazo (el número se ve en el menú). Cambia símbolos y pagos en `casino.slots.symbols`.
- **Monedas.** Solo la moneda principal por defecto. Rubíes y otras monedas extra solo con `casino.allow-extra-currencies: true` y la moneda en `currency` del juego.
- **Multicuentas.** `block-alts: true` — no se puede jugar contra tu propia segunda cuenta (misma IP).
- **Grandes premios.** Un premio mayor que `broadcast-win` (10 000) se anuncia en el chat.
- **Seguridad.** La apuesta se cobra antes de la ronda y el premio se paga al instante. Si el servidor se detiene a mitad de ronda, la apuesta vuelve en la próxima entrada. El dinero del casino aparece en el historial como `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (jugadores) y `HOUSE_BET`, `HOUSE_WIN` (servidor).

<a id="casino-slots"></a>
### Tragaperras

1. Coloca cualquier bloque donde irá la máquina: dispensador, bloque musical, vasija decorada.
2. Míralo y escribe `/slots create lucky1`. Los jugadores hacen clic derecho y juegan.
3. `/slots list` — todas las máquinas, `/slots delete lucky1` — quitar una. Mientras existe, el bloque no se puede romper. Se guardan en `casino-slots.yml`.

`play-by-command: true` — los jugadores abren las tragaperras con `/slots` en cualquier sitio.

<a id="casino-holograms"></a>
### Hologramas, botones y NPC

| Plantilla | Muestra | Ejemplo |
|---|---|---|
| `casino` | top 3 de ganadores: sin mapa — todos los mapas, con mapa — ese mapa (`/ibholo create casino virus`); clic — menú del casino | `/ibholo create casino` |
| `coinflip` | apuestas abiertas y la mayor; clic — tablero | `/ibholo create coinflip` |
| `jackpot` | bote, jugadores y temporizador de un mapa, último ganador; clic — unirse | `/ibholo create jackpot anarchy` |
| `crash` | multiplicador ahora y últimos resultados; clic — jugar | `/ibholo create crash survival` |
| `roulette` | tiempo hasta el giro y últimos colores; clic — apostar | `/ibholo create roulette survival` |

- **Un botón para cualquier juego:** `/ibholo create crashbtn button casino:crash` — el título será el nombre del juego en el idioma del jugador. `casino` sin juego — todo el menú.
- **Un NPC crupier:** `/ibtrader create dealer croupier` — la plantilla `croupier` abre el menú del casino. Para un juego: `/ibtrader set dealer action casino:blackjack` — el crupier toma el nombre del juego en el idioma del jugador (salvo que le hayas dado tu propio nombre).
- **Otros plugins** (Citizens, FancyNpcs, menús): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Comandos, permisos, placeholders

| Comando | Qué hace |
|---|---|
| `/casino` · `/casino <juego>` | Menú del casino · abrir un juego |
| `/casino stats [jugador]` | Jugadas, ganadas, perdidas, apostado, beneficio en cada juego |
| `/coinflip [<cantidad> [heads\|tails]] \| <jugador> <cantidad> [lado] \| accept\|deny <jugador> \| cancel \| toggle \| stats` | Cara o cruz; `cancel` — recuperar tus apuestas, `toggle` — rechazar desafíos |
| `/jackpot [cantidad]` · `/rps <jugador> <cantidad>` · `accept\|deny <jugador>` | Jackpot, piedra-papel-tijera |
| `/crash [cantidad [auto]] \| cashout` · `/roulette [<red\|black\|green> <cantidad>]` | Crash, ruleta |
| `/mines [cantidad [minas]]` · `/tower [cantidad [easy\|medium\|hard]]` · `/blackjack [cantidad]` | Minas, torre, blackjack |
| `/slots create <id> [mapa]` · `delete <id>` · `list` | Tragaperras (admin) |

Permisos: `ibeconomy.casino` — el menú; `ibeconomy.casino.<juego>` — un juego (todos `true` por defecto; para cara o cruz también vale el antiguo `ibeconomy.coinflip`); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (nadie) — sin límite diario.

Placeholders (`<juego>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Placeholder | Valor |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Todos los juegos: rondas, victorias, derrotas, % de victorias |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Todos los juegos: dinero apostado, beneficio (puede ser negativo) |
| `%ibeco_casino_<juego>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Lo mismo para un juego |
| `%ibeco_casino_<juego>_plays_left%` | Partidas restantes hoy (`∞` — sin límite) |
| `%ibeco_casino_loss_left%` | Cuánto más se puede perder hoy (`∞` — sin límite) |
| `%ibeco_casino_top_<juego\|all>_<n>_name%` · `_value` | Top por beneficio, puesto `n` |
| `%ibeco_casino_top_map_<mapa\|all>_<n>_name%` · `_value` | Top de un mapa por beneficio (todos los juegos); `all` — todos los mapas |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Apuestas abiertas en el tablero, la mayor |
| `%ibeco_jackpot_pot[_<mapa>]%` · `_players` · `_left` · `_chance` | Jackpot de un mapa (o del tuyo): bote, jugadores, segundos, tu probabilidad % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Último ganador y bote |
| `%ibeco_crash_multiplier[_<mapa>]%` · `_state` · `_players` · `_left` | Crash: multiplicador, estado, jugadores, segundos al inicio |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: últimos resultados, último punto de caída |
| `%ibeco_roulette_left[_<mapa>]%` · `_players` | Ruleta: segundos al giro, jugadores |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Ruleta: últimos números, último número y color |

Los placeholders de dinero aceptan `_formatted` y `_short`. → [Ajustes](CONFIG.es.md#casino)

> [!NOTE]
> **Desde 1.3.2.** La antigua sección `coinflip:` se mueve a `casino.coinflip` en el primer arranque (comando, moneda, límites, comisión, alias). Si cara o cruz estaba activado, el casino se activa solo con cara o cruz; activa los demás juegos tú mismo.

<a id="auction"></a>
## 18. Subasta y correo

`/ah` (también `/auction`) — el mercado de los jugadores, como GlobalMarketPlus, pero **cada mapa tiene su propia subasta**: los lotes de Anarquía se venden por dinero de Anarquía y solo en Anarquía, el impuesto va al [tesoro](#treasury) de ese mapa. En el hub (`auction.disabled-maps: [hub]`) la subasta no se abre — el jugador ve en qué mapas funciona.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>La subasta de un mapa: categorías, orden, mis lotes, correo</sub></p>

<a id="auction-selling"></a>
### Vender

Toma el objeto en la mano y escribe:

| Comando | Qué pasa |
|---|---|
| `/ah sell 500` | El objeto se publica por 500 de la primera moneda de `currencies` (dólares) durante `duration-hours` (48). |
| `/ah sell 500 32` | Solo 32 del montón de la mano. |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [Vender por rubíes el objeto en mano](#donation-market) |
| `/ah bid 1000` | Una subasta con pujas: precio inicial 1000, dura `bid-duration-hours` (24). |

- **El precio** va de `price-limits.<moneda>.min` a `max` (`0` — sin límite).
- **La tarifa de publicación** `listing-fee-percent` (0 por defecto) se paga al publicar y al cambiar el precio; va al tesoro.
- **El impuesto** se toma del dinero del vendedor según la [escalera de rangos](#auction-ranks).
- **Objetos prohibidos** — `blacklist` (bedrock, barreras, bloques de comandos, generadores, etc.). Tampoco se pueden enviar por correo.
- **Lotes grandes en el chat:** `announce: true` y `announce-from: 1000` — un lote desde 1000 se anuncia en su mapa.

<a id="auction-buying"></a>
### Comprar y pujar

`/ah` abre el mercado del mapa donde estás. Los lotes están en el centro, los botones alrededor:

| Dónde | Botón | Qué hace |
|---|---|---|
| arriba a la izquierda | libro | Cómo funciona, tu impuesto y tu límite |
| arriba al centro | categoría · orden · búsqueda | Categoría: todo, bloques, herramientas, armas, armadura, comida, pociones, encantado, otros (clic — siguiente, clic derecho — atrás). Orden: más nuevos, más baratos, más caros, terminan pronto. Búsqueda — escribe parte del nombre en el chat; clic derecho — borrar. |
| arriba a la derecha | barrera | Cerrar |
| abajo | flechas | Páginas; Shift+clic — primera o última |
| abajo | tu cabeza | Mis lotes |
| abajo al centro | papel | Página y número de lotes; clic — actualizar |
| abajo | vagoneta | Correo (vagoneta con cofre y marco verde si algo espera) |

- **Precio fijo:** clic en el lote → confirmar → se cobra el dinero, el objeto va al inventario (si está lleno — al correo). El vendedor recibe el dinero al momento, menos el impuesto, incluso desconectado.
- **Pujas:** clic en un lote con pujas — el menú ofrece la siguiente puja (`bid-step-percent`, un 5% más); clic derecho — tu propia puja en el chat. El dinero de la puja queda retenido; si te superan, vuelve al momento con un mensaje.
- **Anti-snipe:** una puja en los últimos `anti-snipe-seconds` (60) alarga la subasta ese tiempo.
- **Fin de la subasta:** el ganador recibe el objeto en el correo de ese mapa, el vendedor el dinero menos el impuesto. Sin pujas — el objeto vuelve al correo del vendedor.
- `/ah player <nombre>` — los lotes de un jugador, `/ah search <texto>` — búsqueda por nombre.

<a id="auction-my"></a>
### Mis lotes

`/ah my` (o el botón de la cabeza) — todos tus lotes en todos los mapas. Clic — retirar el lote (el objeto va al correo), Shift+clic — nuevo precio (solo precio fijo). Un lote con pujas no se puede retirar ni cambiar de precio.

<a id="auction-ranks"></a>
### Límites e impuesto por rango

`limits` (cuántos lotes a la vez) y `tax` (%) son escaleras de permisos. Funciona cualquier permiso o grupo, no solo los de serie: un jugador con varios recibe el límite **más alto** y el impuesto **más bajo**; `default` es para todos los demás.

```yaml
# plugins/IBEconomy/shops/auction.yml
auction:
  limits:
    default: 5
    "group.vip": 7
    "group.vipplus": 9
    "group.premium": 11
    "group.deluxe": 13
    "group.legend": 16
    "group.ultra": 20
    "group.mycustom": 30     # tu propio grupo
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Las claves con punto van entre comillas. `group.<nombre>` es el permiso de grupo de LuckPerms; cualquier otro permiso también sirve (`"myserver.trader": 10`).

<a id="mail"></a>
### Correo y paquetes

`/ibmail` (también `/mail`, `/parcels`) — el buzón. Aquí llegan las compras que no cupieron, lotes retirados y caducados, subastas ganadas y paquetes. Cada objeto pertenece a un mapa: solo se puede tomar allí (en el hub ves dónde espera). Clic — tomar, la tolva — tomar todo, una nota se tira con clic derecho. Al entrar, el jugador ve cuántos objetos esperan.

`/ibmail send <jugador> [nota]` — enviar el objeto de tu mano a un jugador (también desconectado) en el mapa donde estás. `parcels: false` desactiva los paquetes.

<a id="auction-admin"></a>
### Admin, hologramas y NPCs

| Comando | Qué hace |
|---|---|
| `/ah admin list [jugador]` | Lotes (con números) |
| `/ah admin remove <id>` | Retirar un lote: el objeto vuelve al correo del vendedor, las pujas se devuelven |
| `/ah admin clear <jugador>` | Retirar todos los lotes de un jugador |

- **Holograma:** `/ibholo create auction` — lotes en el mapa, tus lotes y límite, correo; clic — `/ah`.
- **Botón / NPC / otros plugins:** acción `auction` (mercado) o `mail` (buzón): `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- Lotes y correo se guardan en `auction-data.yml`; el dinero va al historial como `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`.

Permisos: `ibeconomy.auction` (todos) — `/ah` y `/ibmail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Placeholder | Valor |
|---|---|
| `%ibeco_auction_lots%` | Tus lotes ahora |
| `%ibeco_auction_limit%` | Tu límite de lotes |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Objetos en tu correo · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lotes en tu mapa · en todos los mapas |

**La subasta de otro mapa desde el hub.** `/ah anarchy`, un holograma `/ibholo create auction anarchy`, una acción de botón o NPC `auction:anarchy` abren la subasta de Anarquía desde cualquier lugar: ver, comprar y pujar con dinero de Anarquía; lo comprado llega al correo de Anarquía. Solo se publica en el propio mapa. En el hub `/ah` muestra botones de mapas en el chat. El holograma con mapa muestra sus lotes (`%ibeco_auction_total_anarchy%`), sin mapa — todos.

**Holograma de mejores vendedores:** `/ibholo create auction-top anarchy` — los mejores vendedores de Anarquía este mes (lotes vendidos), clic — la subasta de Anarquía. En tus plantillas: `{stats:auction-month:5}` o `{stats:auction-all:10}` (todo el tiempo).

→ [Ajustes](CONFIG.es.md#auction)

<a id="quests"></a>
## 19. Misiones

> [!TIP]
> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Misiones, trabajos, premios» → Misiones. [Paso a paso](#editor-rewards).

`/quests` (también `/tasks`) — cada día un jugador recibe `daily-count` (3) misiones y cada semana `weekly-count` (2) del grupo en `game/quests.yml`. Cada jugador tiene las suyas; no cambian en todo el día o la semana. Una misión completada paga al momento: dinero en el mapa donde se hizo, comandos y XP del pase de temporada.

| Tipo | Cuenta | `filter` |
|---|---|---|
| `sell-money` | dinero ganado con `/sell` | — |
| `sell-items` | objetos vendidos con `/sell` | — |
| `mine` | mineral extraído (bloques que pagan) | material, p. ej. `DIAMOND` (cualquier mena de diamante) |
| `kill` | mobs matados (que pagan) | mob, p. ej. `ZOMBIE` |
| `case-open` | cajas abiertas | id de la caja |
| `auction-sell` · `auction-buy` | vendido · comprado en la subasta | — |
| `casino-play` · `casino-win` | rondas de casino jugadas · ganadas | juego: `crash`, `mines`… |
| `daily` | recompensa diaria reclamada | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [Qué hacer](#newbie-path) | — |

```yaml
# plugins/IBEconomy/game/quests.yml
quests:
  daily-count: 3
  weekly-count: 2
  disabled-maps: [hub]
  pool:
    diamonds-daily:
      period: daily          # daily | weekly
      type: mine
      filter: DIAMOND
      target: 8
      name: "Extrae 8 diamantes"  # o {t:clave} de lang
      icon: DIAMOND
      maps: [anarchy, survival] # vacío — cualquier mapa
      reward:
        money: 400            # en el mapa donde se hizo
        currency: ""          # "" — quests.currency o la principal
        xp: 25                # XP del pase de temporada
        commands: ["ibcase givekey %player% rare 1"]
```

- Las misiones no cuentan en `disabled-maps` (hub) ni fuera de sus `maps`.
- El menú muestra barras de progreso, recompensas y cuándo llegan nuevas; el botón de estrella abre el [pase de temporada](#season-pass).
- Holograma `/ibholo create quests`, acción de botón o NPC `quests`.
- El dinero va al historial como `QUEST`. Permiso `ibeconomy.quests` (todos).

| Placeholder | Valor |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Diarias hechas · dadas |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Semanales hechas · dadas |

**Cada mapa tiene sus propias misiones.** Un jugador tiene un conjunto y progreso propio en cada mapa: las misiones de Anarquía cuentan solo en Anarquía, el dinero se paga en Anarquía. `quests.maps` — mapas con misiones (vacío — todos), `disabled-maps` — sin ellas (hub). Una misión con `maps:` solo se da en esos mapas. `/quests anarchy`, un holograma `/ibholo create quests anarchy` o la acción `quests:anarchy` abren las misiones del mapa desde el hub; en el hub `/quests` ofrece botones de mapas. Los placeholders aceptan un mapa al final: `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — el nombre del mapa.

**Holograma de mejores en misiones:** `/ibholo create quests-top anarchy` — quién hizo más misiones de Anarquía este mes, clic — las misiones de Anarquía. En tus plantillas: `{stats:quests-month:5}` o `{stats:quests-all:10}` (todo el tiempo). Sin mapa el holograma muestra el mapa donde está.

→ [Ajustes](CONFIG.es.md#quests)

<a id="season-pass"></a>
## 20. Pase de temporada

`/pass` (también `/battlepass`) — la XP de las misiones sube el nivel del pase: cada `xp-per-level` (100) XP es un nivel. Cada nivel tiene dos recompensas: la **gratis** para todos y la **premium** para jugadores con `premium-permission` (`group.vip` — VIP y todo rango que lo herede). Una temporada dura un mes (`reset: monthly`, también `weekly` o `never`); luego la XP y las recompensas reclamadas empiezan de cero.

**Cómo sube un jugador el pase, paso a paso:**
1. Hace misiones en el mapa (`/quests`): cada misión da XP del pase (`reward.xp`); un evento con `quest-xp-multiplier` da más.
2. Cada `xp-per-level` XP es un nivel nuevo; el menú y el holograma muestran el nivel y la XP.
3. Abre `/pass` (o la estrella del menú de misiones) y hace clic en una recompensa alcanzada. La gratuita es para todos, la premium solo con `premium-permission`: los demás la ven bloqueada y pueden tomarla más tarde, tras comprar el rango, mientras dure la temporada.
4. Cada recompensa se toma una vez por temporada. Con una temporada nueva, la XP y las recompensas empiezan de cero.

```yaml
# plugins/IBEconomy/game/pass.yml
pass:
  reset: monthly
  xp-per-level: 100
  premium-permission: "group.vip"
  premium-name: "VIP"
  levels:
    1:
      free: {money: 200}
      premium: {money: 10, currency: rubies, icon: EMERALD}
    5:
      free: {commands: ["ibcase givekey %player% rare 1"], text: "{key:rare}", icon: TRIPWIRE_HOOK}
      premium: {commands: ["ibcase givekey %player% rare 2"], text: "2 × {key:rare}", icon: TRIPWIRE_HOOK}
```

- Una recompensa: `money` + `currency` (`""` — la principal), `commands` (consola, `%player%`), `text` (cómo se muestra en el menú, funcionan `{t:clave}` y `{key:<caja>}`), `icon`.
- Las recompensas se reclaman con un clic en el menú. Adónde va el dinero depende de `pass.mode` (abajo).
- `/pass addxp <jugador> <xp>` — dar XP (admin; p. ej., desde un artículo de la tienda o un plugin de votos).
- Holograma `/ibholo create pass`, acción de botón o NPC `pass`. El dinero va al historial como `PASS`.

Permisos: `ibeconomy.pass` (todos), `ibeconomy.pass.admin` (op).

| Placeholder | Valor |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Nivel · último nivel |
| `%ibeco_pass_xp%` | XP de la temporada |
| `%ibeco_pass_season%` | Temporada (`2026-12`) |

**Por mapa o uno para el servidor** (`pass.mode`):

- `per-map` (por defecto) — cada mapa de `pass.maps` (vacío — todos menos `disabled-maps`) tiene su propio pase: su XP (solo de misiones de ese mapa), sus recompensas tomadas, dinero de ese mapa. Solo en Anarquía — `maps: [anarchy]`. Recompensas propias para un mapa: `map-levels.anarchy.<nivel>.free/premium` (si no, los `levels` comunes).
- `server` — un pase: XP de misiones de cualquier mapa; el dinero va al mapa donde el jugador pulsa la recompensa, en el hub elige el mapa con un botón del chat.

`/pass anarchy`, un holograma `/ibholo create pass anarchy` o la acción `pass:anarchy` abren el pase del mapa desde el hub. `/pass addxp <jugador> <xp> [mapa]` — sin mapa, el mapa actual del jugador. Los placeholders aceptan un mapa al final: `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Misiones y pase de temporada de un mapa · la lista de eventos en menú y en el chat</sub></p>

→ [Ajustes](CONFIG.es.md#season-pass)

<a id="economy-events"></a>
## 21. Eventos económicos

Eventos por horario: en días y horas dados funcionan multiplicadores. El inicio y el fin se anuncian en el chat. Los ejemplos de `economy/economy-events.yml` están apagados — activa los que quieras.

| Ajuste de un evento | Qué hace |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… vacío — cada día |
| `from` · `to` | `"18:00"` · `"22:00"` (hora del servidor; `"22:00"`–`"02:00"` pasa la medianoche) |
| `earnings-multiplier` | dinero por mobs y mineral ×N |
| `sell-multiplier` | precios de `/sell` ×N |
| `quest-xp-multiplier` | XP del pase por misiones ×N |
| `shop-discount` | descuento % en la tienda de donaciones (cuenta el mayor descuento del jugador) |
| `casino-edge-minus` | la ventaja de la casa del casino baja tantos % («hora feliz») |
| `maps` | solo estos mapas; vacío — todos |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Fin de semana doble"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Rebajas del viernes"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Holograma `/ibholo create eco-event` — el evento en curso y su tiempo, o el siguiente.

| Placeholder | Valor |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | El evento en curso (vacío si no hay) · `true`/`false` |
| `%ibeco_event_left%` | Tiempo hasta su fin |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | El siguiente evento · tiempo hasta él |

**La lista de eventos:** `/events` (`/ecoevents`, permiso `ibeconomy.events`), un clic en el holograma `eco-event` o la acción `events` muestran todos los eventos: cuál está en curso y cuánto queda, días, horas, mapas y bonos. `economy-events.click: chat` — en el chat, `menu` — un menú con iconos.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Hologramas: la subasta de dos mapas, el pase de temporada, misiones, un evento económico, los mejores en misiones y los vendedores del mes</sub></p>

→ [Ajustes](CONFIG.es.md#economy-events)

<a id="main-menu"></a>
## 22. Menú principal

`/ibmenu` abre todas las funciones en una ventana: banco, depósitos a plazo, transferencia, historial, tienda, subasta, misiones, pase de temporada, casino, top, recompensa diaria, correo, inmuebles, cambio, recompensas por cabeza, lotería. Arriba se ven el saldo y el mapa; los botones de funciones desactivadas se ocultan. También en el menú: seguro, cuentas compartidas, metas, /sell, eventos, dinero entre mapas, referidos, premios del top, salón de la fama.

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="El menú /ibmenu, las dos páginas" width="800"></a><br><sub>El menú <code>/ibmenu</code>, las dos páginas</sub></p>

**Qué ven los jugadores**
- **Servidor y cliente 1.21.6 o más nuevos** — una ventana real de Minecraft (diálogo) con botones en columnas. **Transferir dinero** abre un formulario con los campos «Nombre del jugador» y «Cantidad» y el botón **Confirmar**. No hace falta paquete de recursos.
- **Los demás** — servidor por debajo de 1.21.6, cliente antiguo por ViaVersion, jugador de Bedrock — reciben un menú de cofre con los mismos botones. Un botón con campos pone el comando en la línea del chat.
- Funciona en Paper, Purpur, Folia, Spigot e híbridos (Youer, Mohist, Arclight): la ventana se abre con el comando vanilla `/dialog`.

**Ventanas de funciones.** En 1.21.6+ los botones también abren ventanas: **banco** (nivel, ahorro, interés, depositar / retirar con campo de cantidad, todo, subir nivel), **depósitos** (planes, abrir — plan de una lista y cantidad, cerrar), **cambio** (par de una lista y cantidad), **lotería**, **seguro**, **recompensas**, **cuentas compartidas**, **metas**, **recompensa diaria**, **top**. `/bank` también abre la ventana del banco. Las pantallas con objetos siguen siendo cofres. `menu.dialog-screens: false` — menús antiguos.

**Sección de administración** — `/ibmenu admin` o el botón **Administrar** abajo (permiso `ibeconomy.menu.admin`, los OP lo tienen): jugadores, dar / quitar / fijar dinero (formulario), historial del jugador, tesorería, hologramas, comerciantes, copia de seguridad, actualizaciones, recarga. Cada botón necesita además su propio permiso.

**El botón «Atrás» (1.5.4).** Abajo en cada ventana hay un solo botón: volver a la ventana anterior, paso a paso. Abierta por comando o NPC: al menú principal del mapa o, si no hay, al de economía. Desde ventanas de administración, a la sección de administración. Desactivar: `menu.home-button: false`.

**Orden de botones y páginas (1.4.5).** No hay números de casilla: los botones siguen el orden de `menu.buttons` (y `menu.admin.buttons`), los ocultos no ocupan sitio. ¿Quieres tu botón el tercero? Ponlo tercero en la lista. La ventana de diálogo muestra todos los botones y se desplaza. El cofre muestra 28 botones por página (4 filas de 7); si hay más, aparecen páginas: «← Página anterior» abajo a la izquierda, «Página siguiente →» abajo a la derecha, el número de página en el título. Con 28 o menos no hay flechas. Ejemplo: 25 botones estándar + 5 propios = 30 → la página 1 tiene 28, la 2 tiene 2.

**Botones de admin y permisos.** Primero el jugador necesita `ibeconomy.menu.admin` (si no, no hay botón **Administrar** y `/ibmenu admin` no se abre), luego cada botón tiene su permiso — sin permiso, sin botón. `ibeconomy.admin` los incluye todos (como un OP).

| Botón | Permiso |
|---|---|
| Jugadores, Copia de seguridad, Buscar actualizaciones, Recargar config | `ibeconomy.admin` |
| Dar, Quitar, Fijar saldo | `ibeconomy.eco` |
| Historial del jugador | `ibeconomy.eco.history` |
| Tesorería | `ibeconomy.treasury` |
| Hologramas | `ibeconomy.holo` |
| Comerciantes | `ibeconomy.trader.admin` |

Ejemplo: un moderador que solo puede dar dinero y ver el historial (LuckPerms):
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
Verá **Administrar** y dentro solo Dar / Quitar / Fijar saldo e Historial del jugador. Para probarlo, quítate el OP (`deop <nombre>` en la consola) y date los permisos. El permiso de un botón se cambia en `menu.admin.buttons.<botón>.permission`.

**Botones propios** — en `interface/menu.yml` → `menu.buttons` (y `menu.admin.buttons`):
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&aAl spawn"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dRegalar dinero"
```

**Botones solo para VIP** — añade `permission` al botón (por ejemplo `permission: "group.vip"` y dalo con LuckPerms: `/lp group vip permission set group.vip true`): sin el permiso el botón no se ve ni en la ventana ni en el cofre. Los NPC de otros plugins (Citizens, ZNPCs...) abren el menú con el comando de consola `ibe open %player% menu`.
`action` — cualquier acción de clic (como en hologramas), `command` — un comando del jugador, `inputs` — campos de la ventana. `style: chest` — cofre para todos. Hologramas, comerciantes o NPC abren el menú con la acción `menu`. El paquete de recursos es opcional.

**¿Ventanas o cofres?** Desde 1.5.5 todos los menús son cofres normales: `menu.style: chest`. Si quieres las ventanas de diálogo de Minecraft (1.21.6+): `menu.style: auto` o `/ibe editor` → «Ventanas de diálogo».

**Servidor nuevo con un solo mundo.** Acabas de instalar el plugin y solo tienes `world`: el reloj de la casilla 9 y `/ibm` abren el menú del hub, ANARCHY y SURVIVAL abren los menús de esos mapas, y `/shop`, `/ibkit`, `/storage`, `/smith` funcionan también en tu mundo para que lo veas todo. El chat avisa de que el mapa aún no existe. Cuando estés listo:

1. Crea los mundos, p. ej. `/mv create survival normal` (plugin Multiverse).
2. Escríbelos en `world-groups` de `config.yml`: `survival: [survival, survival_nether, survival_the_end]`.
3. Si tus mapas se llaman de otra forma, ponlos en la línea `maps:` de `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml`.
4. `/ibe reload`. Desde ahora todo funciona solo en sus mapas.

¿Habrá siempre un solo mundo? Ponlo en `maps` de `menus/survival.yml` y de la tienda de supervivencia: `maps: [world]`. Si no quieres la vista previa: `menu.one-world-preview: false`.

¿Más corto? `menu.command: menu` o `menu.aliases: [menu, m]` — entonces también funciona `/menu` (si otro plugin no lo usa).

→ [Ajustes](CONFIG.es.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Menús propios (reemplazo de DeluxeMenus)

> [!TIP]
> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Menús». [Paso a paso](#editor-menus).

Los menús propios son ventanas de cofre que diseñas tú: qué objeto en qué casilla, qué dice y qué hace un clic. Ya no necesitas DeluxeMenus — **sus archivos funcionan aquí tal cual**.

**Dónde están.** En la carpeta `plugins/IBEconomy/menus/`. Un archivo = un menú, nombre del menú = nombre del archivo: `menus/donate.yml` → menú `donate`. Se permiten subcarpetas: `menus/shop/ores.yml` → menú `ores`. En el primer arranque de 1.4.5 aparecen cuatro menús listos:

| Archivo | Qué es | Cómo abrirlo |
|---|---|---|
| `hub.yml` | Menú del hub: VIRUS, OLD y PARTY GAMES son un ejemplo: cambia nombres y mundos o borra los bloques; ANARCHY y SURVIVAL abren la [elección de servidor](#map-menus). Lo abre el reloj del hub. | `/hubmenu` |
| `shop-example.yml` | Ejemplo de tienda en 2 páginas: minerales, comida, un artículo por rubíes. | `/ibmenus open shop-example` |
| `example.yml` | **Un tutorial**: cada opción con comentarios en inglés y ruso. Empieza aquí. | `/ibexample` |

**Los menús listos son tus plantillas.** El plugin los pone en `menus/` una vez; después son archivos normales: cámbialos como quieras. Tras cada cambio — `/ibmenus reload`.
- **Quitar un botón** — borra su bloque entero: la línea con su nombre (p. ej. `lottery:`) y todas las líneas sangradas debajo.
- **Moverlo** — cambia `slot:` (0–53, fila superior 0–8).
- **Cambiar un texto** — escribe el tuyo en lugar de `{t:clave}` o cambia la clave en `lang/<idioma>.yml`.
- **Cambiar el icono** — `material: DIAMOND` o una cabeza `basehead-...`.
- **Añadir un botón** — copia uno, dale nombre nuevo y un `slot` libre.
- **Menú propio** — archivo nuevo en `menus/` (pasos abajo) o copia de `example.yml`.

**Cómo sigue el plugin los menús listos (archivo `menus/.installed`).** Lista de servicio, no la toques. Un menú **sin cambios** se actualiza solo con el plugin; uno **cambiado** no se vuelve a tocar; uno **borrado** no vuelve. Recuperar el de fábrica: borra el archivo y su línea en `.installed`, luego `/ibmenus reload`.

**Permisos en menús y botones (LuckPerms o cualquier plugin de permisos).**
- **Todo el menú** — `permission: menu.vip` en el archivo: solo quien tenga el permiso puede abrirlo (`/lp group vip permission set menu.vip true`). `permission-message` — tu texto de rechazo.
- **Un botón** — `permission:` en el botón: solo lo ven con el permiso. Con `!` — al revés, solo **sin** el permiso.
- **Requisitos** — mostrar el botón, permitir el clic o abrir el menú por dinero, objetos, XP, placeholders.
- Los admins abren cualquier menú con `/ibmenus open <menú> [jugador]` (`ibeconomy.menus.admin`).
```yaml
# menus/vip.yml — the whole menu only for VIPs
command: vipmenu
title: "&d&lVIP"
rows: 3
permission: menu.vip                 # /lp group vip permission set menu.vip true
permission-message: "&cVIP only: /donate"
items:
  fly:
    slot: 11
    material: FEATHER
    name: "&bFly"
    permission: group.vip            # the button is seen only with this permission
    actions:
      any: ["[player] fly", "[close]"]
  buy-vip:
    slot: 13
    material: DIAMOND
    name: "&eBuy VIP"
    permission: "!group.vip"         # "!" — seen only WITHOUT the permission
    actions:
      any: ["[open] donate"]
```

**Comandos**

| Comando | Qué hace | Permiso |
|---|---|---|
| `/ibmenus open <menú>` | abrir un menú para ti | el `permission:` del menú |
| `/ibmenus open <menú> <jugador>` | abrir un menú a un jugador (consola, NPC de otros plugins) | `ibeconomy.menus.admin` |
| `/ibmenus list` | los menús y sus comandos | `ibeconomy.menus.admin` |
| `/ibmenus reload` | recargar los archivos tras editarlos (y registrar comandos nuevos) | `ibeconomy.menus.admin` |

Holograma, NPC comerciante, botón de `/ibmenu`: la acción `open:<menú>` — p. ej. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. NPC de Citizens: el comando de consola `ibmenus open donate %player%`.

**Paso 1. Un menú vacío.** Crea `menus/donate.yml`:
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
Escribe `/ibmenus reload` y luego `/donate` — se abre una ventana vacía con marco.

**Paso 2. Un botón.** Las casillas se cuentan desde cero: fila de arriba 0–8, segunda 9–17, tercera 18–26 y así hasta 53.
```yaml
items:
  vip:
    slot: 13
    material: DIAMOND
    name: "&b&lVIP for 30 days"
    lore:
      - "&7Prefix, /fly, /kit vip"
      - ""
      - "&ePrice: &f300 rubies"
    glow: true
    price: "300 rubies"          # taken before the actions; "500" — the primary currency
    actions:
      any:
        - "[console] lp user %player% parent addtemp vip 30d"
        - "[message] &aYou bought VIP!"
        - "[sound] ENTITY_PLAYER_LEVELUP"
        - "[close]"
```
Si no hay rubíes suficientes, el jugador recibe un mensaje y no se ejecuta nada.

**Clics distintos.** En `actions:` puedes usar `left`, `right`, `shift-left`, `shift-right`, `middle` (rueda) y `any` (todo lo demás):
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Todas las acciones**

| Acción | Qué hace |
|---|---|
| `[player] comando` | un comando como el jugador |
| `[console] comando` | un comando como consola (`%player%` — el nombre) |
| `[message] texto` · `[broadcast] texto` | mensaje al jugador · a todos |
| `[actionbar] texto` · `[title] título;subtítulo` | texto sobre la barra · en pantalla |
| `[sound] SONIDO [volumen] [tono]` | un sonido (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] menú` | abrir otro menú (igual que `[openguimenu]` en DeluxeMenus) |
| `[back]` | volver al menú anterior |
| `[next-page]` · `[prev-page]` | página siguiente · anterior |
| `[close]` · `[refresh]` | cerrar · redibujar (actualizar saldos) |
| `[action] acción` | cualquier acción de IB Economy: `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<trabajo>`, `menu`... |
| `[takemoney] 500 [moneda] [mapa]` · `[givemoney] 500 [moneda] [mapa]` | quitar · dar dinero (sin moneda — la principal, sin mapa — el mapa del jugador) |
| `[giveexp] 100` · `[takeexp] 5L` | experiencia (`L` — niveles) |
| `[chat] texto` | el jugador lo escribe en el chat |

Antes de una acción puedes poner `<delay=20>` (esperar 20 ticks = 1 segundo) y `<chance=50>` (se ejecuta con un 50 % de probabilidad): `"<delay=40><chance=10>[givemoney] 1000"`.

**Placeholders.** En nombres, descripciones y acciones funcionan `%player%` y cualquier placeholder de PlaceholderAPI. Los nuestros `%ibeco_…%` funcionan **incluso sin PlaceholderAPI**: `%ibeco_balances%`, `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... Los textos `{t:clave}` vienen de `lang/<idioma>.yml` en el idioma del jugador — un menú en 10 idiomas a la vez. `update-interval: 10` — redibujar cada 10 segundos.

**Objetos y cabezas**
- `material: DIAMOND` — cualquier objeto; `amount: 16` — la cantidad.
- `head-self` — la cabeza del propio jugador **con su skin** (también en servidores offline), `head-Notch` — por nombre, `basehead-<base64>` — de una web de cabezas (minecraft-heads.com, campo «Value»), `texture-<id>` — por id de textura.
- `enchantments: ["sharpness;5"]`, `glow: true`, `hide-attributes: true`, `hide-flags: true`, `model-data: 1001` (CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — un icono en muchas casillas (marcos, franjas).

**Quién ve un botón**
- `permission: group.vip` — solo con el permiso; `permission: "!group.vip"` — solo **sin** él (p. ej. «Comprar VIP», que desaparece tras comprarlo).
- `feature: jobs` — solo si esa función de IB Economy está activada en config.yml.
- Dos iconos en una casilla — se muestra el primero que cumple, `priority` marca el orden (menor — antes). Mira `daily-ready` y `daily-wait` en `example.yml`.

**Requisitos (como en DeluxeMenus).** `view-requirement` — mostrar el icono o no, `click-requirement` (o `left-click-requirement`...) — si se puede pulsar, `open-requirement` — si se puede abrir el menú:
```yaml
  trade:
    slot: 15
    material: EMERALD
    name: "&a10 emeralds → 1000$"
    click-requirement:
      requirements:
        emeralds:
          type: has item
          material: EMERALD
          amount: 10
          deny-commands: ["[message] &cYou need 10 emeralds"]
    actions:
      any: ["[console] clear %player% emerald 10", "[givemoney] 1000"]
```
Tipos: `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, comparaciones `>=` `<=` `==` `!=` `>` `<` (campos `input` y `output`). `!` delante invierte: `"!has permission"`. `deny-commands` — al fallar, `success-commands` — al acertar, `optional: true`, `minimum-requirements: 2`.

**Artículos de tienda.** Un icono con `shop:` se convierte solo en artículo — las líneas de precio se añaden solas:
```yaml
  diamond:
    slot: 22
    material: DIAMOND
    shop: {buy: 500, sell: 350}           # buy for 500, sell back for 350
  totem:
    slot: 31
    material: TOTEM_OF_UNDYING
    shop: {buy: 25, sell: 0, currency: rubies, stack: 1}   # only sold, for rubies, one at a time
```
Clic izquierdo — comprar 1, Shift+izq. — comprar un stack (`stack`, 64 por defecto), clic derecho — vender 1, Shift+der. — vender un stack, clic central — vender **todo** lo que haya en el inventario. `buy: 0` — no se vende, `sell: 0` — no se compra. El dinero es el del mapa del jugador o el saldo común (rubíes). Los objetos con nombre o encantados no se compran.

**Precios flotantes** (`custom-menus.dynamic-prices.enabled: true`): cada `step` (64) unidades compradas el precio sube un `change-percent` (5 %), hasta `max-percent` (200 %); cada 64 vendidas baja, hasta `min-percent` (50 %). Cada hora vuelve un `recover-percent-per-hour` (10 %). La descripción muestra «▲ Precio +10% (muy comprado)». `per-map: true` — cada mapa con su precio.

**Páginas.** Un icono con `page: 2` está en la página 2, `page: 0` — en todas. Los botones de página usan `[prev-page]` y `[next-page]`. `{page}` y `{pages}` en el título. Ejemplo listo — `shop-example.yml`.

**Migrar desde DeluxeMenus — 3 pasos**
1. Copia los archivos de `plugins/DeluxeMenus/gui_menus/` a `plugins/IBEconomy/menus/`.
2. Quita DeluxeMenus (si no, ambos quieren los mismos comandos) y reinicia (o `/ibmenus reload`).
3. Abre los menús con sus comandos de siempre (`open_command`). Soportado: `menu_title`, `open_command`, `size`, `items`, `material` (y `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. Desde 1.4.6 también funcionan `args` y `[connect]`. No soportado: solo los requisitos `javascript` — cámbialos por requisitos normales. Consejo: cambia los «compradores» hechos con `[takemoney]`/`[console] give`/`checkitem` por `shop: {buy, sell}` — 1 línea en vez de 60.

**Compradores sin NPC.** La acción `trader:<plantilla>` abre la tienda de una plantilla de comerciante desde un menú, sin NPC, en el mapa del jugador: `[action] trader:ore-buyer`, `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Precios y artículos de `shops/traders-templates.yml`.

**Atrás, comprobación de comandos y actualización de los menús listos.** `[back]` vuelve al menú de donde viniste, también tras pasar páginas; si se abrió con un comando — al Menú principal (`menu.home-menu`). El requisito `type: has command` + `command: hub` muestra un botón solo si el servidor tiene ese comando — por ejemplo, mostrar un botón de warps solo si existe `/warp`.

**Spawn, hub y mundos sin otros plugins.** `[action] spawn` — el comando `/spawn` si existe (CMI, EssentialsX), si no el punto de aparición del mundo actual (`/setworldspawn`). `[action] hub` — `/hub` si existe, si no teletransporte al mundo de `menu.hub-world` (por defecto `hub`, sin importar mayúsculas). `[action] world:survival` — a cualquier mundo; así funcionan los botones de `hub.yml`. Si falta un comando, los admins ven un aviso en el chat. Los menús listos que no editaste se actualizan con el plugin; los editados y borrados no se tocan. `example` y `shop-example` solo se abren para admins (`ibeconomy.menus.admin`).

**Argumentos de menú (1.4.6) — un menú en vez de diez.** Un argumento es una palabra que el jugador escribe tras el comando del menú. Entra en el menú en lugar de `{nombre}`: título, nombres y descripción de botones, acciones y requisitos. Un archivo para muchos menús iguales: `/shop ore-buyer`, `/shop farmer`.
- `args: [category]` — lista de nombres. `/shop farmer` → `{category}` = `farmer`.
- Varios: `args: [target, amount]` → `/gift Steve 100`. El último toma el resto de la línea.
- Faltan palabras — el jugador ve el uso correcto; `args-usage-message` — tu mensaje.
- Abrir con argumentos: `[open] shop farmer`, `open:shop farmer` en holograma o NPC, `open: shop farmer` en un objeto de menú, `/ibmenus open shop <jugador|-> farmer`.
- Las páginas y `[back]` recuerdan los argumentos. No llames `player` a un argumento — `{player}` ya es el nombre del jugador.
- **Cuidado:** el jugador puede escribir cualquier cosa. Usa argumentos en `[console]` solo en menús de admin o compruébalos con un requisito (`regex matches`).

Ejemplo 1 — una tienda para todos los compradores:
```yaml
# menus/shop.yml — /shop ore-buyer, /shop farmer, /shop fisher
command: shop
args: [category]                          # the word after /shop
args-usage-message: "&c/shop <ore-buyer|farmer|fisher|hunter>"
title: "&a&lShop: {category}"
rows: 3
items:
  open:
    slot: 13
    material: CHEST
    name: "&eOpen: {category}"
    actions:
      any: ["[action] trader:{category}"]
  back:
    slot: 22
    material: ARROW
    name: "&7Back"
    actions:
      any: ["[back]"]
```

Ejemplo 2 — un menú con dos argumentos (solo admins):
```yaml
# menus/gift.yml — /gift Steve 100  ({target} = Steve, {amount} = 100)
command: gift
args: [target, amount]
permission: ibeconomy.admin
title: "&6Gift {amount}$ to {target}?"
rows: 3
items:
  yes:
    slot: 11
    material: LIME_WOOL
    name: "&aYes"
    actions:
      any: ["[console] eco give {target} {amount}", "[close]"]
  no:
    slot: 15
    material: RED_WOOL
    name: "&cNo"
    actions:
      any: ["[close]"]
```

**A otro servidor de la red (1.4.6).** `[connect] lobby` en un menú (o la acción `connect:lobby` en holograma, NPC, objeto de menú) envía al jugador al servidor `lobby` de tu red BungeeCord o Velocity. No hay nada que configurar.

**Ejemplo: NPC en el spawn que abren menús.** Tres NPC alrededor del spawn: un zombi abre el menú de warps (`menus/warps.yml`), un creeper el menú principal (`main`), un aldeano la tienda (`menus/shop.yml`).
```
# stand on the spot and face the centre of the spawn (an exact angle: /tp @s ~ ~ ~ 45 0), then:
/ibtrader create warps zombie
/ibtrader set warps name &c&l▸ SERVER WARPS ◂
/ibtrader set warps subtitle &f&lCLICK
/ibtrader set warps action open:warps
/ibtrader set warps look off

/ibtrader create servermenu creeper
/ibtrader set servermenu name &c&l▸ SERVER MENU ◂
/ibtrader set servermenu subtitle &f&lCLICK
/ibtrader set servermenu action open:hub
/ibtrader set servermenu look off

/ibtrader create servershop villager
/ibtrader set servershop name &c&l▸ SERVER SHOP ◂
/ibtrader set servershop subtitle &f&lCLICK
/ibtrader set servershop action open:shop
/ibtrader set servershop look off
/ibtrader set servershop profession NONE
```
- Ponte en el sitio y mira al centro del spawn: el NPC mira igual. `look off` — no gira la cabeza.
- Mover: `/ibtrader move <id>`. Pista sobrante — `/ibtrader set <id> hint off`.
- NPC con skin de jugador — Citizens o FancyNpcs con el comando de clic `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- Holograma en lugar de NPC: `/ibholo set <nombre> click open:shop`; kit por clic: `action kit:daily`.

**Bedrock.** Los jugadores de Bedrock (Geyser) reciben los mismos menús como formulario con botones.

**Un menú para la economía y uno por mapa.** Desde 1.5.4 no hay «Menú principal» común (`menus/main.yml`). `/ibmenu`: todas las funciones de economía. `/ibm`: el menú del mapa donde estás (Anarquía, Supervivencia o el tuyo con `hand-item: true`); si no hay, el del hub. Tu antiguo `main.yml` está en `menus/before-1.5.4/`: para recuperarlo, muévelo a `menus/` con otro nombre, por ejemplo `my.yml`, y escribe `home-menu: my` en `config.yml`. Los botones con `[open] main` siguen funcionando: abren el menú del mapa o el del hub.

**Un botón solo en algunos mundos.** `worlds: [anarchy, anarchy_nether]` en un botón: solo se ve allí; `if-world: anarchy_hub`: solo si existe ese mundo. Dos botones pueden compartir casilla: gana el de menor `priority`. `[action] world:anarchy_hub 5`: teletransporte tras 5 segundos quieto; moverse o recibir daño lo cancela.

**Hub y dinero.** En mapas sin ganancias (`no-income-maps`, normalmente el hub) los menús no pagan dinero de ese mapa: `[givemoney]` sin mapa y vender artículos `shop:` avisan «aquí no se puede ganar». Para un mapa concreto: `[givemoney] 100 dollars virus`.

**Nombres en el idioma del jugador.** Escribe `{t:clave}` en el menú — el texto viene de `lang/<idioma>.yml`. Claves listas: `cmx-main`, `cmx-classic`, `cmx-title-modes`, `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map`, `cmx-title-warps`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-go-world`, `cmx-click-go`, `cmx-back`, `cmx-close`... (lista completa al final de `lang/es.yml`, líneas `cmx-`).

→ [Ajustes](CONFIG.es.md#custom-menus)

<a id="jobs"></a>
## 24. Trabajos

> [!TIP]
> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Misiones, trabajos, premios» → Trabajos. [Paso a paso](#editor-rewards).

El jugador consigue un trabajo y gana dinero y experiencia de oficio jugando normal: talando, minando, cosechando, cazando, pescando. Con el nivel sube la paga.

**Trabajos incluidos**

| Trabajo | Se paga por | Ejemplo |
|---|---|---|
| Leñador (`woodcutter`) | romper troncos, tallos, madera | roble 1.5$ |
| Minero (`miner`) | piedra, pizarra profunda, todos los minerales | mena de diamante 20$, profunda 25$, escombros 50$ |
| Granjero (`farmer`) | cosechar cultivos **maduros**: trigo, zanahorias, patatas, remolachas, verrugas, cacao, calabaza, sandía, caña | calabaza 1.5$ |
| Cazador (`hunter`) | matar mobs hostiles | enderman 8$, invocador 25$, otros 1$ |
| Pescador (`fisher`) | pescar con caña | pez tropical 12$ |
| Constructor (`builder`) (1.5.4) | Construye con tablones, ladrillo, cristal y hormigón. El mismo sitio paga una sola vez. | `BRICKS` 0.3$ |
| Excavador (`terraformer`) (1.5.4) | Cava tierra, arena, grava y arcilla. | `CLAY` 0.6$ |
| Armero (`weaponsmith`) (1.5.4) | Fabrica espadas, arcos, herramientas y armaduras. | `DIAMOND_SWORD` 12$ |
| Encantador (`enchanter`) (1.5.4) | Encanta objetos en la mesa de encantamientos. Cuantos más niveles pide, más se paga. | 1 nivel 0.4$ |

**Cómo consigue trabajo un jugador**
- `/jobs` — el menú de trabajos: cuánto paga, tu nivel. **Clic izquierdo** — empezar, **clic derecho** en el tuyo — dejarlo.
- `/jobs join miner`, `/jobs quit miner`.
- **En un NPC.** El admin coloca un empleador (de pie en el sitio): `/ibtrader create forester job-woodcutter` (también `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). El jugador hace clic en el NPC — contratado. Otro clic — ve su nivel y «haz clic otra vez en 6 segundos para dejarlo». `/ibtrader create jobs job-center` — una «Oficina de empleo» que abre el menú de todos los trabajos. Tu propio NPC: `/ibtrader set <id> action job:farmer`.

**Dinero y niveles**
- El dinero es la moneda `jobs.currency` (vacío — la principal) del mapa donde se trabaja. Se paga una vez por minuto en una línea del historial (y al salir); sobre la barra se ve `Minero +20$ | exp. 120/300`.
- Experiencia: cada 1$ de paga da `xp-per-money`. El nivel 2 pide `xp-base` (100), luego `xp-base × nivel^xp-power`. Máximo `max-level` (50).
- Cada nivel da **+5 %** de paga (`level-bonus-percent`): en el nivel 11 un minero gana un 50 % más.
- Las recompensas por nivel son comandos:
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Los potenciadores (`applies-to: jobs`) y los eventos «dinero ×2» también multiplican los trabajos.

**Límites y protección**
- `max-jobs: 1` — trabajos a la vez; más por permiso: `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — tras dejar un trabajo, el siguiente en 30 minutos.
- `keep-level: true` — si vuelves, conservas el nivel.
- No se paga: bloques colocados por jugadores, cultivos verdes, mobs de generadores y huevos, creativo, mapas de `disabled-maps` (hub).

**Tu propio trabajo** — añádelo en `jobs.list`:
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
Tipos de trabajo: `break`, `harvest`, `kill`, `fish`, `place`. La clave es un objeto/bloque/mob; `*_LOG` — una máscara, `*` — todo lo demás.

Placeholders: `%ibeco_jobs%`, `%ibeco_job_miner_level%`, `%ibeco_job_miner%` (true/false).

→ [Ajustes](CONFIG.es.md#jobs)

<a id="boosters"></a>
## 25. Potenciadores

Un potenciador es «ganancias ×2 durante 30 minutos». Afecta al dinero de mobs y minerales, `/sell` y trabajos (`applies-to: [earnings, sell, jobs]`).

**Jugadores:** `/booster` — un menú: qué está activo, todos los potenciadores con precio y duración, clic para comprar. `/booster buy x2`.

**Potenciadores listos:**

| id | Multiplicador | Tiempo | Precio |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 min | 5000 de dinero normal |
| `x2` | ×2 | 30 min | 15000 de dinero normal |
| `x2-rubies` | ×2 | 60 min | 30 rubíes |

**Tu propio potenciador** — en `boosters.list`:
```yaml
# plugins/IBEconomy/game/boosters.yml
boosters:
  list:
    x5-global:
      name: "&6&lBooster ×5 for everyone"
      multiplier: 5           # any: 1.5, 2, 3, 5, 10
      minutes: 15
      price: 500
      currency: rubies        # empty — the primary currency (the money of the player's map)
      global: true            # for the whole server: every player, announced in chat
      icon: NETHER_STAR
      permission: ""          # needed to buy (empty — everyone)
```
**Reglas:** el mismo multiplicador otra vez — se suma el tiempo; uno mayor — reemplaza; uno menor no se puede comprar mientras haya uno mayor. `stack: true` — personal y global se multiplican (×2 × ×2 = ×4), `false` — gana el mayor. `to-treasury: true` — el dinero va al tesoro.

**Admins:** `/booster give <jugador> <id> [minutos]` — dar (premio por voto, donación), `/booster clear <jugador>` — quitar.

Placeholders: `%ibeco_booster%`, `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Holograma, NPC, botón: la acción `boosters`.

→ [Ajustes](CONFIG.es.md#boosters)

<a id="top-statues"></a>
## 26. Estatuas del top

Soportes de armadura con los skins de los jugadores más ricos y un rótulo: puesto, nombre, cantidad. Se actualizan solos cuando cambia el top.

**Colocar un podio de tres estatuas**
1. Ponte donde irá el **1.er puesto** y **mira hacia donde llegan los jugadores** (las estatuas mirarán igual).
2. Escribe `/ibstatue podium spawn`.
3. Aparecen tres estatuas: 1.º donde estás (armadura de oro), 2.º a su izquierda (hierro), 3.º a su derecha (bronce), vistas de frente. Distancia — `podium-spacing` (2 bloques), altura de cada una — `podium-heights: [0.5, 0.25, 0]`.

**Otros comandos** (permiso `ibeconomy.statues.admin`)

| Comando | Qué hace |
|---|---|
| `/ibstatue podium <nombre> [moneda] [mapa\|-] [stand\|head]` | tres estatuas a la vez (`<nombre>-1`, `-2`, `-3`) |
| `/ibstatue set <nombre> <puesto> [moneda] [mapa\|-] [stand\|head]` | una estatua de cualquier puesto: `/ibstatue set fourth 4` |
| `/ibstatue move <nombre>` | mover la estatua a donde estás |
| `/ibstatue remove <nombre>` | quitar la estatua (un podio — las tres) |
| `/ibstatue list` · `/ibstatue update` | la lista · actualizar ya |

Ejemplos: `/ibstatue podium rich rubies` — top de rubíes; `/ibstatue podium anarchy dollars anarchy` — top de dólares de la anarquía aunque las estatuas estén en el hub; `/ibstatue podium heads - - head` — cabezas grandes en lugar de soportes.

**Aspecto** (`top-statues` en holograms/top-statues.yml): `style: stand` o `head` (`head-scale`), `armor: false` — sin armadura, `lines` — rótulo (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — color de cada puesto. Los skins salen de `heads.yml` — el plugin recuerda el skin al entrar el jugador, así que también hay caras reales en servidores offline. Un puesto vacío muestra una calavera y «nadie aún».

**Una estatua en el hub.** En un mapa sin dinero propio (hub) indica qué top mostrar: `/ibstatue podium spawn dollars virus`. Sin mapa, el comando muestra la lista de mapas.

**Tantos podios como quieras, en cualquier mapa.** Cada trío tiene su nombre; los nuevos nunca quitan los viejos (como los hologramas). Lo más fácil, sin nombre: `/ibstatue podium` — nombre y dinero del mapa donde estás. En el hub indica qué mapa mostrar y pon `-` en lugar del nombre: `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`. Nombre ocupado — las nuevas reciben un número (`virus_2`), las viejas se quedan; el plugin dice el nombre nuevo. Mover: `/ibstatue move <nombre>`; quitar: `/ibstatue remove <nombre>`; lista: `/ibstatue list`.

<a id="whole-server"></a>
**Estatuas y tops de todos los mapas a la vez (1.5.7).** El botón del mapa, arriba en las ventanas «Poner estatuas del top» y «Poner un holograma o botón», cambia: donde estás → **todo el servidor** → cada mapa. En el hub «todo el servidor» sale elegido desde el principio.

- **Todo el servidor:** los dólares se suman de todos los mapas; las muertes, el tiempo de juego y los clanes, también. Lo que solo puede mostrar un mapa (su tesoro, los precios del mercado, el jackpot…) se pone gris: elige un mapa para eso.
- **Donde estás**, en el hub: gris es lo que allí no existe, como los dólares.
- **Los rubíes** y cualquier moneda con un solo saldo para el servidor (`per-world-group: false`) siempre muestran todo el servidor, esté donde esté la estatua.
- **Si la estatua ya está puesta:** `/ibe editor` → «Estatuas del top» → clic en ella → mapa. Cambia todo el podio de una vez.
- Con un comando: `/ibstatue podium rich dollars all`.

→ [Ajustes](CONFIG.es.md#top-statues)


---

<a id="menu-items"></a>
## 27. Objetos de menú (reemplazo de ItemJoin)

> [!TIP]
> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Menús» → «El objeto del menú en la mano». [Paso a paso](#editor-menus).

IB Economy da a los jugadores un objeto en la barra que abre un menú, como el plugin ItemJoin. Cada mapa puede tener el suyo: en el hub un reloj abre el menú del hub, en survival el de survival, en anarquía el de anarquía. Clic derecho, izquierdo o en el inventario abre el menú. Después puedes quitar ItemJoin.

**Lo que funciona al instante, sin configurar**
- En los mundos `hub`, `lobby`, `spawn` el jugador tiene en la última casilla (la 9) un reloj **«Menú del hub»**, que abre `menus/hub.yml` (`/hubmenu`).
- En los mapas de Anarquía, un reloj **«Anarquía»**; en los de Supervivencia, **«Supervivencia»** (1.5.4): abren `menus/anarchy.yml` y `menus/survival.yml`. Al actualizar se añaden o cambian solos; los objetos de tus otros mapas no se tocan.
- En los demás mundos: un reloj que abre el menú del hub.
- **Se da** al entrar, al cambiar de mundo y al reaparecer. Si el jugador ya lo tiene, no se da otro: se queda donde lo puso, en cualquier mapa y también tras morir.
- **Se puede mover** por el propio inventario. No cabe en cofres, mesas de crafteo ni marcos, y no se coloca. En el inventario, el clic derecho abre el menú.
- **Q lo oculta**, en la mano o en el inventario: el objeto desaparece, la casilla queda libre y nada cae al suelo. El menú sigue abriéndose con `/ibm` y el objeto vuelve solo cada vez que entras en un mapa (1.5.6).
- **¿La casilla 9 está ocupada?** Va a cualquier casilla libre. Si no hay, las cosas del jugador no se tocan: solo él recibe un mensaje en el chat y el objeto aparece solo en cuanto se libera una casilla (1.5.6).
- Nombres y descripciones en el idioma del jugador (`{t:clave}`).

Así está en `interface/menu-items.yml` (la sección `menu-items` se añade sola al actualizar a 1.4.5):
```yaml
# plugins/IBEconomy/interface/menu-items.yml
menu-items:
  enabled: true
  items:
    hub:
      worlds: [hub, lobby, spawn]
      slot: 8
      material: CLOCK
      name: "&b&l{t:cmx-title-hub}"
      lore: ["{t:mi-lore-hub}", "", "{t:mi-click}"]
      open: hub
    anarchy:
      worlds: [anarchy]
      slot: 8
      material: CLOCK
      name: "{t:cmx-title-anarchy}"
      lore: ["{t:mi-lore-anarchy}", "", "{t:mi-click}"]
      open: anarchy
    survival:
      worlds: [survival, survival1]
      slot: 8
      material: CLOCK
      name: "{t:cmx-title-survival}"
      lore: ["{t:mi-lore-survival}", "", "{t:mi-click}"]
      open: survival
    main:
      worlds: ["*"]
      slot: 8
      material: COMPASS
      name: "&e&l{t:cmx-main}"
      lore: ["{t:mi-lore-main}", "", "{t:mi-click}"]
      action: menu
```

**Paso 1. Averigua los nombres de los mundos.** Los objetos van ligados a **mundos**, no a mapas de IB Economy. El nombre del mundo es el de su carpeta (`hub`, `world`, `survival_nether`...). Para verlos: `/mv list` (Multiverse), las carpetas del servidor, o pulsa un botón de un mundo que no existe: el plugin lista todos. Un mapa suele tener 3 mundos: normal, `_nether` y `_the_end`; escribe los tres. Desde 1.5.4 basta el nombre del mapa: `worlds: [anarchy]` incluye su Nether, End y hub.

**Paso 2. Un objeto propio para cada mapa.** Ejemplo para un servidor con hub, survival y anarquía. Cada objeto es un bloque en `items:`; el nombre del bloque es libre. Los menús `survival` y `anarchy` son archivos listos en `menus/`.
```yaml
# plugins/IBEconomy/interface/menu-items.yml
menu-items:
  enabled: true
  items:
    hub:
      worlds: [hub]
      slot: 8
      material: CLOCK
      name: "&b&lHub"
      open: hub
    survival:
      worlds: [survival, survival_nether, survival_the_end]
      slot: 8
      material: CLOCK
      name: "&a&lSurvival"
      lore: ["&7Shop, jobs, warps"]
      open: survival        # menus/survival.yml
    anarchy:
      worlds: [anarchy, anarchy_nether, anarchy_the_end]
      slot: 8
      material: CLOCK
      name: "&c&lAnarchy"
      open: anarchy         # menus/anarchy.yml
    main:
      worlds: ["*"]              # every other world
      slot: 8
      material: COMPASS
      name: "&e&lMain menu"
      action: menu
```
Guarda y escribe `/ibe reload` (o reinicia): los jugadores reciben los objetos nuevos al instante.

**Cómo elige el plugin el objeto**
- Para cada casilla busca primero un objeto cuyo `worlds` nombra el mundo del jugador.
- Si no hay, toma el objeto con `worlds: ["*"]` de la misma casilla. `"*"` significa «todos los demás mundos».
- `except-worlds`: ahí nunca se da.
- Objetos en casillas distintas no se estorban.
- Al cambiar de mundo se quita el viejo y se da el del mundo nuevo.

**Ajustes de un objeto (`menu-items.items.<nombre>`)**

| Ajuste | Qué hace |
|---|---|
| `worlds` | mundos; `"*"` — los demás |
| `except-worlds` | mundos sin objeto |
| `slot` | 0–8 — barra (8 — la última), 9–35 — inventario |
| `material` | `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | nombre y descripción: colores `&`, `&#FF8800`, `{t:clave}`, placeholders |
| `glow` · `model-data` | brillo · CustomModelData |
| `open` | qué menú abrir: nombre de archivo de `menus/` sin `.yml` |
| `action` | en lugar de `open`, cualquier acción: `menu`, `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | solo con este permiso |
| `enabled` | `false` — apagarlo por ahora |

**Ajustes generales (`menu-items`)**

| Ajuste | Por defecto | Qué hace |
|---|---|---|
| `enabled` | `true` | activar/desactivar |
| `give-on` | `[join, world-change, respawn]` | cuándo dar |
| `delay-ticks` | `4` | retraso tras entrar (20 = 1 s) |
| `held-slot` | `-1` | casilla a seleccionar (`-1` — no) |
| `protect` | `true` | no se guarda en cofres ni se coloca; no se pierde al morir |
| `movable` | `true` | se puede mover por el propio inventario; `false` — siempre en su casilla |
| `hide-on-drop` | `true` | la tecla Q oculta el objeto, nada cae al suelo; `false` — no se puede tirar |
| `hidden-until` | `world-change` | cuándo vuelve el objeto oculto: `world-change` — cada vez que se entra en un mapa, `join` — solo en la próxima conexión (1.5.6) |
| `left-click` | `true` | el clic izquierdo también abre |
| `open-from-inventory` | `true` | clic derecho en el objeto del inventario abre el menú (`movable: false` — cualquier clic) |
| `replace-old-items` | `true` | reemplaza el objeto viejo de ItemJoin en esa casilla |
| `disabled-gamemodes` | `[SPECTATOR]` | modos sin objetos |

**Más ejemplos (añádelos a `items:`).** Una brújula con comando de warps, un cofre solo para VIP, un lingote de oro con el menú de economía en todas partes menos en el mundo de eventos:
```yaml
    # a compass in slot 1 that runs a command, in every world
    warps:
      worlds: ["*"]
      slot: 0
      material: COMPASS
      name: "&6Warps"
      action: "command: warp"
    # an item only VIPs get
    vip-kit:
      worlds: ["*"]
      slot: 7
      material: CHEST
      name: "&d&lVIP kit"
      permission: group.vip
      glow: true
      action: "command: kit vip"
    # the IB Economy menu (/ibmenu) in the hub, but not in the event world
    economy:
      worlds: ["*"]
      except-worlds: [event]
      slot: 4
      material: GOLD_INGOT
      name: "&6&lIB Economy"
      action: menu
```

**Qué de ItemJoin se reemplaza.** Los objetos de menú por completo (esta sección). Los objetos normales que el jugador conserva (kits al primer ingreso, regalos diarios) — desde 1.4.6 en los [kits al entrar](#join-kits). **No se reemplaza:** enfriamientos y funciones raras de ItemJoin.

**Migrar desde ItemJoin, paso a paso**
1. Abre `plugins/ItemJoin/items.yml` y crea un bloque en `menu-items.items` por cada objeto (tabla abajo).
2. Copia los menús que abría ItemJoin (DeluxeMenus) a `plugins/IBEconomy/menus/`; funcionan tal cual.
3. Quita ItemJoin y reinicia. Las estrellas viejas se reemplazan solas (`replace-old-items`).

Qué va dónde: `id` → `material`; `slot` → `slot`; `name` → `name`; `lore` → `lore`; `enabled-worlds` → `worlds`; `interact` con comando de abrir menú → `open: <menú>`; otro comando → `action: "command: <comando>"`; `permission-node` → `permission`; `itemflags` — ya activos (`protect: true`).

Antes en ItemJoin → ahora en IB Economy:
```yaml
# plugins/ItemJoin/items.yml (before)
items:
  hub-star:
    id: NETHER_STAR
    slot: 8
    name: '&b&lHub menu'
    lore: ['&7Right click']
    enabled-worlds: hub
    interact:
      player: 'dm open hub_menu'
    itemflags: inventory-modify, death-keep
```
```yaml
# plugins/IBEconomy/interface/menu-items.yml (after)
menu-items:
  items:
    hub-star:
      worlds: [hub]
      slot: 8
      material: NETHER_STAR
      name: '&b&lHub menu'
      lore: ['&7Right click']
      open: hub_menu           # the DeluxeMenus file copied to menus/hub_menu.yml
```

**Preguntas frecuentes**
- **No aparece el objeto.** Revisa el nombre del mundo en `worlds`, que `menu-items.enabled: true`, y escribe `/ibe reload`. Los espectadores no reciben objeto.
- **La casilla ya tiene algo.** No se toca; el objeto va a la primera casilla libre.
- **El menú no abre.** El nombre en `open` debe coincidir con un archivo de `menus/`. Lista: `/ibmenus list`.
- **Dos objetos en un mundo.** Distintos `slot`.
- **Quitarlo en un mundo.** Añade el mundo a `except-worlds`.
- **Apagar todo.** `menu-items.enabled: false`.

→ [Ajustes](CONFIG.es.md#menu-items)


---

<a id="join-kits"></a>
## 28. Kits: al entrar, por comando y por clic

Objetos normales que **el jugador conserva**: kit de inicio, diario, VIP, de pago. Los kits están en un archivo aparte `plugins/IBEconomy/game/kits.yml` (cada opción descrita, 4 ejemplos apagados). En `config.yml` (`join-kits`) solo lo general. Tras editar — `/ibkits reload`.

**Tres formas de obtener un kit**
- **Solo al entrar** — `on-join: true`.
- **Por comando** `/ibkit <kit>`; `/ibkit` — lista y espera. Permiso `ibeconomy.kit`.
- **Por clic** en holograma, NPC o botón de menú — acción `kit:<kit>` (`/ibholo set welcome click kit:daily`).

**Ajustes del kit**
- `repeat-hours` — enfriamiento: `0` — una vez, `24` — diario, `-1` — sin límite.
- `per-map` — aparte en cada mapa.
- `price` + `currency` — precio (dinero del mapa, al tesoro).
- `permission`, `worlds`, `except-worlds`, `on-join`, `claim`.
- `items` — como botones de menú, más `color` para armadura de cuero y `unbreakable`.
- `actions`, `message`. La marca se guarda en la base del plugin.

**Ejemplo `game/kits.yml`**
```yaml
# plugins/IBEconomy/game/kits.yml
daily:                       # /ibkit daily, kit:daily — once every 24 hours
  name: "&eDaily kit"
  on-join: false
  claim: true
  repeat-hours: 24
  permission: ""             # group.vip — VIPs only
  worlds: ["*"]
  except-worlds: [hub]
  items:
    pickaxe: {material: STONE_PICKAXE}
    boots: {material: LEATHER_BOOTS, color: 10511680}
    sword:
      material: DIAMOND_SWORD
      enchantments: ["sharpness;5"]
    beef: {material: COOKED_BEEF, amount: 64}
  actions: ["[message] &aEnjoy!"]
daily-pay:                   # the same for 1000$, no waiting
  claim: true
  repeat-hours: -1           # -1 — no limit
  price: 1000
  items:
    beef: {material: COOKED_BEEF, amount: 64}
starter:                     # given by itself once on every map
  on-join: true
  claim: false
  per-map: true
  repeat-hours: 0
  except-worlds: [hub]
  items:
    food: {material: BREAD, amount: 16}
```

**Placeholder de cuenta atrás.** `%ibeco_kit_<kit>%` — tiempo restante, «Listo» u «Obtenido»; `%ibeco_kit_<kit>_ready%` — true/false. Ejemplo de holograma:
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**Migrar desde los kits de CMI**
1. `/ibkits import cmi` — encuentra `plugins/CMI/Kits` solo (o `/ibkits import cmi <ruta>`).
2. Cada kit de CMI pasa a ser un kit: objetos, encantamientos, colores, `Delay` → `repeat-hours`, `MoneyCost` → `price`, permiso, comandos → acciones.
3. Los existentes no se sobrescriben; reemplazar — `overwrite`.
4. En hologramas: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Comandos de admin (`ibeconomy.kits.admin`)**
- `/ibkits list`, `/ibkits reload`.
- `/ibkits give <jugador> <kit>`.
- `/ibkits reset <jugador> <kit>`.
- `/ibkits import cmi [archivo] [overwrite]`.

**Actualizar desde 1.4.6.** Los kits de `config.yml` (`join-kits.kits`) pasan solos a `game/kits.yml` al primer inicio de 1.4.7.

→ [Ajustes](CONFIG.es.md#join-kits)

<a id="setup-wizard"></a>
## 29. Asistente de configuración: `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Asistente de configuración, editor en el juego, interruptores, kits, comandos de pago (1.5.0)" width="800"></p>

El plugin tiene muchos ajustes, pero para empezar no hace falta leerlos todos. **El asistente hace siete preguntas en una ventana** y respondes con el ratón.

| N.º | Pregunta | Respuestas | Qué se escribe |
|---|---|---|---|
| 1 | Moneda | $ dólares, € euros, ₽, ₴, monedas o la tuya (clic derecho) | nombre y símbolo en `currencies/dollars.yml` |
| 2 | Dinero para novatos | 0, 100, 500, 1000, 5000 o tu número | `starting-balance` |
| 3 | Saldo | uno para el servidor / propio en cada mapa | `per-world-group`; los mundos se agrupan solos en mapas |
| 4 | Impuestos | ninguno / suaves (2% en transferencias) / estrictos (5% + renta y patrimonio) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | qué mundo es el hub, o ninguno | `no-income-maps`: allí no se gana dinero |
| 6 | Idioma | cada uno el suyo (como en su Minecraft) / uno de 10 para todos | `use-player-language`, `language` |
| 7 | Funciones | lista de más de 60 funciones, cada una explicada: clic para activar o desactivar. Casino, subasta, trabajos, dinero al morir… | `enabled` de las funciones elegidas; si no existe ningún mapa de `death-loss.maps`, la pérdida vale en todos |

**Es seguro:**
- hasta pulsar **«Listo»** no cambia nada; **«Cancelar»** no cambia nada en absoluto;
- la lista de funciones se abre en su propia ventana: la elección se recuerda, **«Atrás»** vuelve a las preguntas y solo se guarda tras **«Listo»** (en `/ibe editor` el interruptor actúa al instante);
- cada pregunta empieza en **«Dejar como está»**: la que saltes conserva su ajuste;
- antes de escribir, `config.yml` y el archivo de la moneda se copian a `backups/setup-<fecha>/`;
- si los jugadores ya tienen dinero, la pregunta 3 está bloqueada: al cambiarla los saldos parecerían perdidos.

**Ejemplo.** Un servidor nuevo con los mundos `hub`, `survival`, `survival_nether`, `survival_the_end`. Respuestas: 3 — propio en cada mapa, 5 — `hub`. Tras «Listo» la config tendrá:

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**Cómo funciona el dinero propio en cada mapa.** El servidor tiene Survival y Anarchy, cada uno con su nether y su end. Eliges «propio en cada mapa» y pulsas «Listo»: el plugin mira los mundos y escribe:

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

Ahora el mundo normal, el nether y el end de Anarchy comparten cartera y Survival tiene otra. Quien tiene 5000 en Survival llega a Anarchy con el dinero inicial, no con 5000.

- El plugin **no crea mundos**, solo agrupa los que existen y están cargados. Si no hay `anarchy_nether`, no saldrá en la lista.
- El nether y el end se reconocen **por el nombre**: `_nether`, `_the_end`, `_end`. Si el nether de Anarchy se llama `hell`, será un mapa aparte, `hell_group`; ponlo a mano en `anarchy_group` y ejecuta `/ibe reload`.
- El hub será un mapa propio, `hub_group`. Para que allí no se gane dinero, elígelo en la pregunta 5.
- Elige exactamente **«propio en cada mapa»**. Con «Dejar como está» no se escriben grupos y todos los mundos cuentan como un mapa.
- Si `world-groups` ya está rellenado, el asistente no lo toca.

Tras la primera instalación los admins ven un aviso del asistente al entrar. Puedes abrirlo de nuevo cuando quieras. Permiso: `ibeconomy.admin`.

<a id="editor"></a>
## 30. Editor en el juego: `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="El editor y Deshacer: los últimos pasos, un clic anula el último" width="800"></a><br><sub>El editor y Deshacer: los últimos pasos, un clic anula el último</sub></p>

Precios, artículos y kits **con el ratón, sin archivos yml**. Los cambios funcionan al instante y los comentarios se conservan. El botón está también en `/ibmenu admin`. Permiso: `ibeconomy.admin`.

**La forma rápida** (1.5.6). Mira un holograma, un aldeano, una estatua o una caja, mantén **Shift** y haz clic derecho: su ficha se abre al momento. Siempre el botón derecho, con cualquier cosa en la mano: hologramas, botones, aldeanos, estatuas, cajas y rótulos de casas. Si eliminas algo así, la ventana simplemente se cierra. Solo lo pueden hacer OP y quien tenga `ibeconomy.quickedit`; para los jugadores no cambia nada. Para apagarlo: `config.yml` → `quick-edit.enabled: false`.

| Sección | Qué puedes hacer |
|---|---|
| Precios de venta | Todos los objetos del juego con búsqueda. Clic — nuevo precio, clic derecho — no comprar, Shift+clic derecho — quitar la línea. El botón del mapa alterna entre «todos los mapas» y los precios de uno |
| Artículos de los comerciantes | Tiendas plantilla y comerciantes con artículos propios: precios, unidades, stock, reposición, límite, permiso. «Añadir el objeto de tu mano» pone ya el doble del precio de `/sell`. Los aldeanos están en «Todos los comerciantes» |
| Todos los comerciantes (1.5.6) | Todos los comerciantes y ayudantes puestos: mapa, coordenadas y distancia, los más cercanos primero. Clic — la ficha: teletransporte, mover aquí, nombre, mob, tienda, eliminar. El botón lima de arriba pone uno nuevo. Permiso `ibeconomy.trader.admin` |
| Hologramas (1.5.6) | Todos los hologramas con mapa, coordenadas y distancia, los más cercanos primero. Clic — abrir: ir hasta él, Shift+clic — traerlo aquí o borrarlo. La misma lista: `/ibholo menu`; en `/ibholo list` cada línea tiene el botón [✖ borrar]. Permiso `ibeconomy.holo` |
| Estatuas del top (1.5.6) | Todas las estatuas con puesto, mapa, coordenadas y distancia. Clic — abrir: ir hasta ella, Shift+clic — borrar una o todo el podio. Permiso `ibeconomy.statues.admin`. También se pueden mover aquí: Shift+clic izquierdo — todo el podio, Shift+clic derecho — una estatua |
| Poner un holograma o botón (1.5.6) | Todos los hologramas listos y luego todos los botones (marco de otro color, icono de botón). Ponte en el sitio y pulsa Shift+clic izquierdo: aparece sobre ti y el nombre se pone solo: `top-1`, `top-2`. Están por secciones, cada una en una fila nueva con un icono a la izquierda: dinero, muertes y tiempo de juego, clanes, misiones, minas, tiendas, subasta, economía, casino, carteles y RTP. El botón del mapa, arriba, elige qué mapa mostrar: clic izquierdo — siguiente, derecho — anterior. Pasa el cursor para leer qué hace cada uno |
| Poner un comerciante (1.5.6) | Todos los comerciantes y ayudantes listos. Ponte en el sitio, mira hacia donde debe mirar el aldeano y pulsa Shift+clic izquierdo. El nombre se pone solo: `farmer-1`, `farmer-2`. Pasa el cursor para leer qué hace cada uno |
| Poner estatuas del top (1.5.6) | Un podio de tres (1.º, 2.º, 3.er puesto): los jugadores más ricos de cada moneda, clanes por nivel, dinero, bajas y guerras ganadas. Ponte en el sitio y mira hacia donde deben mirar: Shift+clic izquierdo — figuras, Shift+clic derecho — cabezas grandes. El botón del mapa, arriba, elige qué top mostrar |
| Cambiar un holograma (1.5.6) | Todos los botones en orden: [la ficha del holograma](#editor-holo), [líneas propias y estilos](#editor-lines), [recetas listas](#editor-recipes) |
| Cambiar un aldeano (1.5.6) | Todos los botones en orden: [la ficha del aldeano](#editor-villager) |
| Cajas en el mapa y Poner una caja (1.5.6) | Mira un cofre o cualquier bloque, abre «Poner una caja», Shift+clic izquierdo: el bloque será la caja y el nombre se pone solo: `donate-1`. En la lista: teletransporte, otra caja, el mapa cuyo dinero usa, mover a otro bloque, quitar. Permiso `ibeconomy.case.admin` |
| Minas y aserraderos (1.5.6) | Toma [el hacha dorada del plugin](#golden-axe), marca dos esquinas, «Nueva mina» → mezcla lista, copia de tu construcción o aserradero, Shift+clic izquierdo. Después, con clics: rellenar ahora, el temporizador, el porcentaje picado, las menas y sus partes (haz clic en un bloque de tu inventario para añadirlo), eliminar. Permiso `ibeconomy.mine.admin` |
| Propiedades (1.5.6) | Marca dos esquinas con [el hacha dorada del plugin](#golden-axe), elige venta o alquiler, precio y moneda. Lista de todas las casas con teletransporte, dueño, precio y prioridad: [paso a paso](#editor-realty) |
| Copiar un mapa aquí (1.5.7) | Varios hubs iguales: todo lo que hay en uno aparece en otro con un clic, también en otro servidor — [paso a paso](#editor-copy) |
| Traslado de objetos (1.5.8) | Los jugadores se llevan sus objetos a otra Anarquía por rubíes. Aquí se añaden los mapas, los precios y el aldeano — [paso a paso](#item-transfer) |
| Menús (1.5.7) | Menús de los mapas y el reloj de la casilla 9: mover un botón, cambiar icono, nombre y acción, añadir el tuyo — [paso a paso](#editor-menus) |
| Misiones, trabajos, premios (1.5.7) | Misiones, trabajos, rangos, premios de los tops y el camino del novato — [paso a paso](#editor-rewards) |
| Buscar en los ajustes (1.5.7) | Escribe una palabra y ves todos los ajustes sobre ella; se cambian con un clic — [detalles](#editor-search) |
| Cambiar el tamaño (1.5.7) | Esquinas nuevas con [el hacha dorada del plugin](#golden-axe) para una casa, mina o aserradero ya hechos — [paso a paso](#editor-resize) |
| Qué hay cerca (1.5.6) | Todo lo que está a 15, 30, 60 o 120 bloques de ti en una lista: hologramas, comerciantes, estatuas, cajas, minas. Un clic abre lo que necesitas |
| Deshacer (1.5.6) | El reloj de arriba recupera lo eliminado, movido, cambiado o colocado, con el ratón o con comandos. Hasta 30 últimas acciones, cada administrador tiene su lista, se recuerda hasta reiniciar el servidor. Tras eliminar también hay un botón [↩ Recuperar] en el chat, igual que `/ibe editor undo`. No recupera los bloques reemplazados por una mina nueva ni los cambios en los artículos de una tienda. Donde el clic derecho quita algo (subtítulo, precio, permiso, objeto sobre el holograma), otro clic derecho lo devuelve |
| Kits | Haz clic en un objeto de tu inventario: se añade al kit con encantamientos y nombre, y te lo quedas. Sobre un objeto del kit: clic +1, clic derecho −1, Shift+clic — número, Shift+clic derecho — quitar. O copia todo el inventario con armadura. Precio, recarga, permiso, «al entrar», «por separado en cada mapa» |
| Cajas | Premios, probabilidades y rareza, premios propios por mapa, precio y llave — [botón por botón](#case-editor) |
| Contratos | Crear, empezar ya, guardar como plantilla, parar — [detalles](#contracts) |
| Colecciones | Conjuntos propios y los ya hechos — [detalles](#collections) |
| Artículos de la bolsa | Añadir, quitar, poner el precio base |
| Comandos de pago | Precio de cualquier comando: `50` o `5 rubies` |
| Funciones: sí / no | Todas las funciones del plugin con interruptor |
| Idioma del plugin | Cada uno el suyo (como en su Minecraft) o uno de 10 para todos, con un clic. Por comando: `/ibe language es`, volver: `/ibe language auto` |
| Revisar ajustes | `/ibe doctor`: encuentra errores, no cambia nada |
| Página siguiente (1.6.0) | pase, eventos, logros, clanes, casino y todo lo nuevo: [Editor, página 2](#editor-page-2) |

**Ejemplo: un kit VIP en un minuto.** Ponte la armadura y coge los objetos → `/ibe editor` → Kits → Nuevo kit → escribe `vip` → Shift+clic en «Copiar todo mi inventario» → permiso `group.vip` → recarga `24`. Los jugadores lo piden con `/ibkit vip`. Se conservan encantamientos y nombres.

Cuando el plugin pida un número, escríbelo en el chat; `cancel` deja todo como estaba.

**Atrás y adelante (1.5.7).** En el botón «Deshacer», el clic izquierdo da un paso atrás y el derecho un paso adelante: vuelve a hacer lo que acabas de deshacer. El texto de ayuda muestra ambos. Una acción nueva borra el camino adelante. En el chat: `/ibe editor undo` y `/ibe editor redo`.

<a id="editor-place"></a>
### Colocar: paso a paso (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Hologramas, comerciantes, estatuas del top y cajas, por secciones" width="800"></a><br><sub>Hologramas, comerciantes, estatuas del top y cajas, por secciones</sub></p>

1. Escribe `/ibe editor` y elige qué colocar: un holograma o un botón, un comerciante, una estatua del top, una caja.
2. Pasa el cursor sobre un icono y lee qué hace. El botón del mapa de arriba elige de qué mapa son el dinero y los tops; útil en el hub.
3. Ponte donde deba estar. El aldeano y la estatua miran hacia donde miras tú; para una caja, mira antes un cofre o cualquier bloque.
4. **Shift+clic izquierdo** en el icono. Aparece al momento y el nombre se crea solo: `top-1`, `farmer-1`.
5. Ahora míralo, mantén **Shift** y haz clic derecho: se abre su ficha. ¿No es el sitio? En la ficha están «Traer aquí» y «Teletransportarse».
6. ¿Te equivocaste? «Deshacer», el reloj de arriba del editor, lo devuelve todo.

> **Todo el servidor (1.5.7):** En el hub elige «todo el servidor» con el botón del mapa: los tops cuentan todos los mapas juntos. [→](#whole-server)

> **Lo que aquí no sirve está en gris (1.5.7).** En el hub se ve enseguida qué aldeanos y botones no hacen nada allí: no hay dólares, ni subasta, ni cajas. Elige un mapa con el botón de arriba (por ejemplo, Anarquía) y se activan la subasta, las misiones, el pase, las cajas, el casino y la lotería: un clic en el hub abre los de Anarquía. Comerciantes, banquero, almacén y herrero siguen en gris: trabajan con el dinero y los objetos del mapa donde están, así que colócalos en ese mapa.

<a id="editor-lists"></a>
### Cómo están ordenadas las listas (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="Todos los comerciantes y «Qué hay cerca»" width="800"></a><br><sub>Todos los comerciantes y «Qué hay cerca»</sub></p>

- Cada sección empieza en una fila nueva. El icono del borde izquierdo es su nombre: apunta a él. Una sección larga sigue en la fila siguiente con el mismo icono; las flechas de abajo pasan la página.
- Los tops del día, de la semana y de todo el tiempo están juntos.
- Arriba, en «Hologramas: poner»: la etiqueta muestra los hologramas, el botón de madera muestra los botones y el mapa elige de quién son el dinero y los tops del nuevo holograma.
- «Hologramas» son los que ya están colocados. La tolva de arriba cambia el orden: «los más cercanos primero» o «por secciones».
- «Estatuas del top»: el 1.º, 2.º y 3.º puesto de un mismo podio van juntos y se indica qué top es.
- «Todos los comerciantes» y «Qué hay cerca» muestran primero lo más cercano. La brújula de «Qué hay cerca» cambia la distancia: 15, 30, 60 o 120 bloques.
- Apunta a cualquier icono y lee qué hace y su nombre corto para los comandos, por ejemplo `online-top-week`.

**Hologramas**

| Sección | Qué contiene |
|---|---|
| Tops de dinero | Los más ricos `top` · Ganado hoy `day` · Ganado esta semana `week` · Top de dinero: 3 páginas `tops` · Premios del top de dinero `toprewards` · Salón de la fama `halloffame` · Salón de la fama del servidor `halloffame-server` |
| Muertes y tiempo de juego | Top de muertes: 3 páginas `kills-top` · Top de muertes: hoy `kills-top-day` · Top de muertes: semana `kills-top-week` · Top de muertes: total `kills-top-all` · Recompensas por cabezas `bounties` · Premios de los tops `awards` · Top de tiempo de juego: 3 páginas `online-top` · Top de tiempo de juego: hoy `online-top-day` · Top de tiempo de juego: semana `online-top-week` · Top de tiempo de juego: total `online-top-all` |
| Clanes | Clanes: por nivel `clans-top` · Clanes: los más ricos `clans-money` · Clanes: por muertes `clans-kills` · Clanes: por guerras ganadas `clans-wins` · Guerras de clanes en curso `clan-wars` · Clanes: mejores de la temporada pasada `clans-fame` |
| Misiones y recompensas | Recompensa diaria `daily` · Misiones `quests` · Mejores en misiones `quests-top` · Pase de temporada `pass` · Contratos `contracts` · Top de logros `achievements` |
| Minas y aserraderos | Mina `mine` · Mina con nivel del jugador `mine-level` · Aserradero `sawmill` |
| Tiendas de donaciones | Tienda de donaciones `shop` · Tienda VIP `shop-vip` · Tienda Legend `shop-legend` · Tienda para todos `shop-mixed` · Objetos de combate `shop-battle` |
| Subasta y bolsa | Subasta `auction` · Mejores vendedores de la subasta `auction-top` · Subasta en vivo `liveauction` · Precios de la bolsa `market` · Órdenes de compra `orders` · Mercado de donaciones `dmarket` |
| Economía y casas | Tu dinero `balance` · Economía del mapa `economy` · Tesorería `treasury` · Tipos de cambio `exchange` · Casas en venta `realty` · Meta del servidor `goal` · Evento económico `eco-event` |
| Casino y lotería | Casino: mejores jugadores `casino` · Cara o cruz `coinflip` · Jackpot `jackpot` · Crash `crash` · Ruleta `roulette` · Lotería `lottery` |
| Carteles, portales, RTP | Teletransporte aleatorio (RTP) `rtp` · Cartel del hub `world-hub` · Portal: Supervivencia `world-survival` · Portal: Anarquía `world-anarchy` · Bienvenida `welcome` · Tablón informativo `info` · Cuenta atrás del evento `event` |
| Propios | Tu propio holograma `custom` |

**Botones**

| Sección | Qué contiene |
|---|---|
| Dinero y banco | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Tiendas | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Subasta y bolsa | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Tops y estadísticas | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Misiones y recompensas | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Trabajos | `jobs` · `job` |
| Cajas | `case` |
| Casino y lotería | `casino` · `lottery` |
| Menús y teletransportes | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Tiendas de comerciantes | `trader` |
| Propios | `command` · `console` |

**Comerciantes**

| Sección | Qué contiene |
|---|---|
| Tiendas con artículos | Comprador de mineral `ore-buyer` · Granjero `farmer` · Pescador `fisher` · Cazador `hunter` · Leñador `lumberjack` · Herrero `blacksmith` · Constructor `builder` · Todo para el hogar `home-goods` |
| Abren un menú | Banquero `banker` · Cambista `exchanger` · Agente inmobiliario `realtor` · Bloques de protección `privat-seller` · Lotería `lottery` · Crupier `croupier` · Mercader de monedas `coin-merchant` · Subastador `auctioneer` · Cartero `postman` · Guía `guide` · Clanes `clan-keeper` · Privilegios `rank-seller` · Traslado de objetos `item-mover` (1.5.8) · Misiones `quest-giver` · Pase de temporada `pass-keeper` · Pregonero `event-herald` · Tienda de donaciones `shop-clerk` · Tienda `store-seller` · Guardián de cajas `case-keeper` · Comprador `buyer` · Comprador de recursos `resource-buyer` · Almacenero `storekeeper` · Herrero `enchanter-smith` · Camarero `bartender` · Cazarrecompensas `bounty-hunter` · Aseguradora `insurance-agent` · Regalo diario `daily-gift` · Arena PvP `arena-keeper` · Salida `arena-exit` · Duelos `duelist` · Eventos `event-keeper` · Mensajero `courier` (1.6.0) |
| Dan misiones | Minero Gleb `quest-miner` · Guardabosques Yefim `quest-forester` · Granjera Marfa `quest-farmer` · Pescador Nazar `quest-fisher` · Cazador Zajar `quest-hunter` |
| Dan trabajo | Oficina de empleo `job-center` · Guardabosques `job-woodcutter` · Capataz de mina `job-miner` · Dueño de la granja `job-farmer` · Guarda de caza `job-hunter` · Viejo pescador `job-fisher` · Capataz `job-builder` · Maestro excavador `job-terraformer` · Maestro de la forja `job-weaponsmith` · Viejo mago `job-enchanter` |

<a id="editor-holo"></a>
### La ficha del holograma: todos los botones (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="La ficha del holograma y la del aldeano" width="800"></a><br><sub>La ficha del holograma y la del aldeano</sub></p>

Los botones también son hologramas y tienen la misma ficha. Un clic cambia el valor hacia delante; el clic derecho, hacia atrás.

| Botón | Qué hace |
|---|---|
| Texto | Cambiar el título, añadir, editar, mover y borrar líneas. En un top van bajo el título. Clic — abrir |
| Filas del top | Cuántos puestos mostrar, de 1 a 30. Solo para tops y listas. Clic — más, clic derecho — menos |
| Tamaño | Todo el holograma más grande o pequeño, de 0.3 a 5. Normal: 1. Clic — más, clic derecho — menos |
| Mapa | Qué dinero y tops mostrar. Clic — siguiente, clic derecho — anterior |
| Moneda | Para tops de dinero: qué moneda mostrar. Clic — siguiente, clic derecho — anterior |
| Objeto encima | Haz clic en un objeto de tu inventario: flotará sobre el texto. Clic — como en la plantilla; Clic derecho — sin objeto; Otro clic derecho — recuperarlo |
| Al hacer clic | Qué se abre al hacer clic en el holograma. Clic — elegir de una lista; Clic derecho — como en la plantilla; Shift+clic derecho — nada; Otro clic derecho — recuperarlo |
| El botón abre | Qué pasa cuando un jugador hace clic. Clic — elegir de una lista |
| Mira | Gira hacia el jugador, queda quieto o mira al norte, sur, este u oeste. Fijo — mira hacia donde estás ahora. Clic — siguiente, clic derecho — anterior; Shift+clic — quieto al instante |
| Texto por ambos lados | Un holograma quieto no se ve por detrás. Actívalo y el texto también se leerá bien desde atrás. Clic — cambiar |
| Estilo del título | Destello, degradado, onda, arcoíris o nada. Para el título listo y para el tuyo. Clic — elegir de una lista |
| Color del fondo | Oscuro, azul, rojo, verde, morado o ninguno. Clic — siguiente, clic derecho — anterior |
| Tipo de fondo | Entero — un fondo bajo todo el texto. Por líneas — cada línea con su franja, del ancho de su texto. Los hologramas personales solo entero. Clic — siguiente, clic derecho — anterior |
| Hueco entre líneas | Una franja transparente entre las líneas, en partes de línea. Lo mejor: 0.1–0.2. Clic — siguiente, clic derecho — anterior |
| Margen a los lados | Fondo vacío a la izquierda y a la derecha del texto, en píxeles. Clic — siguiente, clic derecho — anterior |
| Margen arriba | Sube el fondo sobre el texto, en líneas. 0.3 cubre las tildes de las letras altas: Á, É, Ñ. Clic — siguiente, clic derecho — anterior |
| Margen abajo | Alarga el fondo bajo el texto, en líneas. Clic — siguiente, clic derecho — anterior |
| Movimiento del objeto | Qué hace el objeto sobre el texto. Clic — siguiente, clic derecho — anterior |
| Colores en movimiento | Títulos brillantes y otra animación del texto. Clic — cambiar |
| Aviso «haz clic» | La línea «Haz clic para abrir» de abajo. El clic sigue funcionando. Clic — cambiar |
| Hora del evento | Hasta cuándo va la cuenta atrás. Clic — escribir en el chat |
| Muestra | Qué mina o meta del servidor. Clic — siguiente, clic derecho — anterior |
| Traer aquí | Quedará donde estás ahora. Shift+clic — mover |
| Borrar el holograma | Desaparece del mapa. Se recupera con «Deshacer». Shift+clic — eliminar |
| Deshacer | Hologramas, comerciantes, estatuas, cajas, minas. Se recuerda hasta reiniciar el servidor. Clic — deshacer lo último |

<a id="editor-lines"></a>
### Líneas propias, colores y estilos (1.5.6)

- Abre la ficha → «Texto». «Añadir línea» añade una línea: escríbela en el chat. La línea añadida se puede cambiar, subir y borrar; su ayuda dice cómo.
- **Los colores** se escriben en el texto: `&aVerde`, `&c&lRojo negrita`, `&#FF8800Naranja`. El formato va después del color: `&e&l`, no `&l&e`.
- **Varias líneas a la vez:** `Primera línea\nSegunda línea`.
- **Un estilo para una línea:** clic derecho en ella y elige: blanco simple, oro, hielo, fuego, arcoíris, el parpadeo rojo de Anarquía y otros. Cada línea tiene el suyo.
- Una línea muestra tus colores o un estilo. Si escribes un texto nuevo con colores, quedan los colores.
- El título es la primera línea; su estilo se cambia con «Estilo del título».

<a id="editor-villager"></a>
### La ficha del aldeano: todos los botones (1.5.6)

Los botones de fondo, márgenes, tamaño y dirección funcionan igual que en la ficha del holograma.

| Botón | Qué hace |
|---|---|
| Nombre | El nombre listo se traduce a cada jugador, el tuyo es igual en todos los idiomas. Clic — escribir en el chat |
| Bajo el nombre | La línea bajo el nombre, sobre la cabeza. Clic — escribir en el chat; Clic derecho — quitar; Otro clic derecho — recuperarlo |
| Mob | Aldeano, piglin, zorro: cualquier mob. Clic — elegir de una lista |
| Profesión | Solo la ropa, los artículos no cambian. Clic — elegir de una lista |
| Ropa del bioma | Llanura, desierto, jungla, nieve y más. Clic — siguiente, clic derecho — anterior |
| Bebé | Un aldeano o mob pequeño. Clic — cambiar |
| Mira a los jugadores | Gira la cabeza hacia el jugador más cercano. Clic — cambiar |
| Sobre la cabeza | Todo el rótulo; solo el nombre con brillo y fondo; la etiqueta del juego (un color, sin fondo) o nada. Clic — siguiente, clic derecho — anterior |
| Pista «haz clic» | La última línea sobre la cabeza. Clic — cambiar |
| Estilo del nombre | Brillo, degradado, onda, arcoíris o nada. Sirve para un nombre listo y para el tuyo. Clic — elegir de una lista |
| Abre | Qué pasa al hacer clic en el aldeano. Clic — elegir de una lista |
| Traer aquí | Quedará donde estás ahora. Shift+clic — mover |
| Deshacer | Hologramas, comerciantes, estatuas, cajas, minas. Se recuerda hasta reiniciar el servidor. Clic — deshacer lo último |

<a id="editor-recipes"></a>
### Recetas listas (1.5.6)

- **Un cartel en medio de la plaza que se lee por ambos lados.** «Mira» → al norte → «Texto por ambos lados» → sí.
- **Un tablón de reglas.** Coloca el holograma `info` → «Texto» → escribe el título y las líneas, por ejemplo `&eNo destruyas\n&eSé amable` → clic derecho en una línea para darle estilo.
- **Solo un nombre bonito sobre el aldeano.** Ficha del aldeano → «Sobre la cabeza» → haz clic hasta ver «solo el nombre, con estilo» → «Estilo del nombre».
- **Una franja por línea con hueco entre ellas.** «Tipo de fondo» → por líneas → «Hueco entre líneas» → 0.1 o 0.2 → «Margen a los lados» → 4.
- **Las letras se salen del fondo o el texto toca el borde.** «Margen arriba» → 0.3, «Margen a los lados» → 8.
- **Sin la línea «Haz clic para abrir».** «Aviso «haz clic»» → no. El clic sigue funcionando.
- **Tres tops de tiempo de juego juntos.** Coloca `online-top-day`, `online-top-week` y `online-top-all`.
- **Tres tops de bajas juntos (1.5.7).** Coloca `kills-top-day`, `kills-top-week` y `kills-top-all`.
- **Un segundo hub igual (1.5.7).** Entra en él → «Copiar un mapa aquí» → el primer hub → Shift+clic. [Detalles](#editor-copy).
- **Una mina con un comprador al lado.** [El hacha dorada](#golden-axe) → dos esquinas → [Mina o aserradero] → una mezcla, Shift+clic izquierdo. Ponte donde quieras el cartel: la ficha de la mina → «Poner un holograma». Luego ponte junto a la mina: «Poner un comerciante» → «Comprador de recursos». Los jugadores pican y venden allí mismo.
- **Una plaza con tops.** Coloca `top`, `kills-top`, `online-top` y, entre ellos, `awards`: muestra qué reciben los primeros puestos. En cada ficha «Mira» → el lado que quieras. Después «Poner estatuas del top»: un podio delante de cada panel.
- **Una zona de teletransporte aleatorio (RTP).** Ponte sobre el foso o junto al portal y coloca `rtp`. Es solo un cartel: el teletransporte lo hace tu plugin de RTP.
- **El top de otro mapa en el hub.** «Poner un holograma o botón» → el mapa de arriba → elige el mapa → Shift+clic izquierdo. El holograma está en el hub y muestra el dinero y los tops del mapa elegido.
- **Encontrar un holograma perdido.** «Hologramas» → la tolva → «por secciones» → clic en él → «Teletransportarse».

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="Podios de los más ricos y de los clanes; tops y sus premios" width="800"></a><br><sub>Podios de los más ricos y de los clanes; tops y sus premios</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="El cartel del hub, un comerciante en su puesto, la zona RTP" width="800"></a><br><sub>El cartel del hub, un comerciante en su puesto, la zona RTP</sub></p>

<a id="editor-mines"></a>
### Minas y aserraderos: paso a paso (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="Una mina con un comprador; hologramas de la mina y del aserradero con el nivel de cada jugador" width="800"></a><br><sub>Una mina con un comprador; hologramas de la mina y del aserradero con el nivel de cada jugador</sub></p>

<a id="golden-axe"></a>
> **El hacha dorada del plugin: cómo conseguirla.** Dos maneras, el hacha es la misma:
>
> - la más rápida: escribe `/ibmine wand`;
> - o con el ratón: `/ibe editor` → «Minas y aserraderos» o «Propiedades» → «Tomar el hacha dorada del plugin».
>
> Se llama «Hacha de marcar · IB Economy». Un hacha normal de madera o de oro sacada de un cofre no marca nada: solo esta pone esquinas. **Clic izquierdo** en un bloque: esquina 1, **clic derecho**: esquina 2. También sirve la selección de WorldEdit. Quién puede tomarla: los operadores, o da el permiso `ibeconomy.mine.admin` para el comando y `ibeconomy.admin` para el editor. Otro aspecto: `mines.wand-item` en `game/mines-settings.yml`.

1. `/ibe editor` → Toma [el hacha dorada del plugin](#golden-axe): con el comando `/ibmine wand` o aquí en «Minas y aserraderos» → «Tomar el hacha dorada del plugin». El clic izquierdo en un bloque marca una esquina y el derecho la opuesta. Las dos esquinas forman una caja: todo lo que hay dentro será la mina.
2. Con las dos esquinas marcadas, el chat pregunta qué poner: pulsa [Mina o aserradero]. La misma ventana está en el editor: «Nueva mina».
3. Apunta a una mezcla y lee qué lleva. **Shift+clic izquierdo** crea la mina, el nombre se elige solo: `mine-1`.
4. ¿Construiste la mina a mano? Elige la copia: se recuerda cada bloque y se repone exactamente igual.
5. Para un aserradero marca el sitio **donde ya hay árboles** y elige el bosque. El plugin encuentra los árboles solo.
6. La lista muestra todas las minas y aserraderos, a qué distancia están y cuánto queda. El botón «Mostrar» deja solo minas o solo aserraderos. Un clic abre la ficha.
7. El teletransporte te deja en suelo firme, 2 bloques al lado y mirando hacia ella.

**¿El hub o el spawn está protegido con WorldGuard?** No hay que configurar nada a mano. Una mina dentro de otra región solo se abre a sí misma: los jugadores pueden romper bloques en la mina, pero no colocar, y lo de alrededor sigue protegido. El plugin crea la región `ibe-mine-<nombre>` con más prioridad que la de alrededor. Si ya había una mina que no funcionaba, abre su ficha y activa «Funciona dentro de una zona protegida». El aserradero funciona solo en cualquier zona protegida. Si no lo quieres: `mines.open-in-regions: false` en `game/mines-settings.yml`.

| Botón | Qué hace |
|---|---|
| Rellenar ahora | Repone todas las menas, los jugadores dentro suben arriba. |
| Poner un holograma (1.5.6) | Shift+clic izquierdo — un holograma de esta mina aparece donde estás: mineral restante, temporizador y nivel propio del jugador. Shift+clic derecho — lo mismo sin el nivel. La ficha de un aserradero también lo tiene |
| Se rellena cada, min | 0 — nunca por tiempo. Clic — +5, clic derecho — −5; Con Shift — de 1 en 1 |
| Se rellena al picar | Junto al temporizador: lo que pase antes. 0 — solo por tiempo. Clic — +5, clic derecho — −5; Con Shift — de 1 en 1 |
| Menas y bloques | De qué está hecha la mina y cuánto de cada cosa. Clic — abrir |
| Recordar de nuevo | Cambiaste la mina a mano: el plugin la recordará como está ahora. Shift+clic |
| Funciona dentro de una zona protegida | Sí: los jugadores rompen bloques en esta mina aunque el hub o el spawn estén protegidos. No se puede colocar, alrededor todo igual. Clic — cambiar |
| Prioridad | Debe ser mayor que la región de alrededor. Clic — +5, clic derecho — −5; Con Shift — de 1 en 1 |
| Eliminar la mina | Los bloques quedan, solo deja de rellenarse. Se recupera con «Deshacer». Shift+clic — eliminar |

<a id="editor-realty"></a>
### Propiedades: venta y alquiler con el ratón (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="Una casa nueva en venta y el cartel en su fachada" width="800"></a><br><sub>Una casa nueva en venta y el cartel en su fachada</sub></p>

1. Hace falta el plugin WorldGuard 7: protege la casa y solo deja construir al comprador.
2. Toma [el hacha dorada del plugin](#golden-axe) (`/ibmine wand`) y marca dos esquinas opuestas de la casa. Un piso, del suelo al techo; para una parcela bastan dos esquinas en el suelo y luego pon «Altura» en «del fondo al cielo».
3. En el chat pulsa [Propiedad], o `/ibe editor` → «Crear propiedad».
4. Elige venta o alquiler. Para el alquiler indica también los días: el precio es por todos ellos.
5. Elige la moneda: dólares, rubíes u otra tuya. Cada moneda tiene aquí su propio precio, así que 10 000 dólares nunca se vuelven 10 000 rubíes.
6. Cambia el precio con los botones rojo y verde. «Paso del precio» es cuánto cambia un clic: 1, 5, 10, 50, 100, 500, 1000 y más. Shift+clic son diez pasos. O haz clic en el precio y escribe un número.
7. Pulsa el bloque verde para crearla. Los jugadores la ven al momento en `/realty` y la compran allí.
8. Para cambiarla después: `/ibe editor` → «Propiedades» → la casa. Hasta que pulses «Guardar», los jugadores ven el precio anterior.

- **«Se vende» en cada lado.** Una casa nueva recibe sola cuatro carteles: en medio de cada lado, hacia fuera, a la altura del segundo bloque, con el nombre y el precio. Si estorba la pared del vecino, el cartel se desplaza. El clic de un jugador compra o alquila, Shift+clic derecho de un admin abre la ficha. Con la casa ocupada no hay carteles. Una casa: «Carteles en los lados» en su ficha; todas: el cartel de arriba en la lista. Las casas anteriores a 1.5.6 no los tienen hasta que los actives. Lados, altura y aspecto: `land/realty.yml` → `realty.label`, plantilla `house` en `holograms-templates.yml`.
- **Dentro de otra zona protegida** (el hub, una ciudad, la parcela de alguien). Con prioridad 0 no se coloca: la ventana muestra qué región estorba y qué número basta. Sube «Prioridad» y quedará dentro. Un clic son 5, con Shift 1.
- **Pisos en un edificio.** El edificio puede seguir siendo una región protegida normal con prioridad 25, sin venderse. Marca un piso del suelo al techo, pon prioridad 30 y créalo; luego el siguiente: el precio, la moneda y la prioridad se conservan. El comprador construye solo en su piso.
- **Ya la compraron.** El precio de una casa comprada para siempre ya no cambia. «Quitar a» la deja libre; el dinero no se devuelve solo.
- **Borrar** también quita la región de WorldGuard que hizo el editor. Los bloques y tus propias regiones quedan. «Deshacer» lo devuelve todo.

| Botón | Qué hace |
|---|---|
| Venta o alquiler | Venta: se compra una vez, para siempre. Alquiler: se paga por unos días y luego queda libre. Clic — cambiar |
| Moneda | Cada moneda tiene aquí su propio precio. Clic — siguiente, clic derecho — anterior |
| Precio | Cámbialo con los botones de los lados o escribe tu número. Clic — escribir en el chat |
| Paso del precio | Cuánto cambia un clic: 1, 5, 10, 50, 100, 500, 1000, 5000… Clic — más, clic derecho — menos |
| Alquiler por | El precio es por todos estos días. El jugador puede prolongar. Clic — +1, clic derecho — −1; Con Shift — de 7 en 7 |
| Prioridad | Qué región manda si se solapan: la del número mayor. Clic — +5, clic derecho — −5; Con Shift — de 1 en 1 |
| Altura | Como está marcado: para un piso. Del fondo al cielo: para una parcela, bastan dos esquinas en el suelo. Clic — cambiar |
| Nombre | Los jugadores lo ven en la lista. Se elige solo, o escribe el tuyo. Clic — escribir en el chat |
| Carteles en los lados | «Se vende» y el precio en medio de cada lado, mirando hacia fuera. Un clic compra. Ocupada: se quitan; libre: vuelven. Clic — cambiar |
| Quitar a | La casa vuelve a estar libre. El dinero no se devuelve: si hace falta, dalo tú — /eco give. Shift+clic |
| Guardar | Hasta pulsarlo, los jugadores ven el precio anterior. |
| Borrar | Se van el anuncio y su región de WorldGuard, los bloques quedan. Se puede deshacer. Shift+clic — eliminar |

<a id="editor-resize"></a>
### Cambiar el tamaño de una casa, mina o aserradero (1.5.7)

¿Hiciste la casa más alta o la mina más ancha? No hace falta borrar y empezar de nuevo.

1. `/ibe editor` → «Propiedades» o «Minas y aserraderos» → la casa o mina que quieras → «Cambiar el tamaño». El hacha dorada del plugin ya está en tu mano.
2. Marca dos esquinas opuestas **nuevas**: clic izquierdo, la primera; clic derecho, la segunda.
3. En el chat aparece el botón **[Cambiar el tamaño: …]**. Púlsalo y el tamaño cambia. Lo mismo desde la ficha: Shift+clic izquierdo en «Cambiar el tamaño».

| Qué | Qué queda y qué cambia |
|---|---|
| Casa | Quedan el nombre, el precio, el dueño, el plazo del alquiler y las flags de WorldGuard. Los carteles «En venta» pasan solos a las paredes nuevas. Si la casa está ocupada, también cambia el terreno del dueño |
| Mina de una mezcla lista | Todo lo que hay dentro de las esquinas nuevas se vuelve mineral. Lo de fuera no se toca |
| Mina que copia tu construcción | Recuerda los bloques de dentro tal como están ahora |
| Aserradero | Vuelve a buscar los árboles dentro de las esquinas nuevas |

- ¿Dice que estorba otra región? Sube «Prioridad» de la casa por encima de la suya, pulsa «Guardar» y repite.
- ¿Cambiaste de idea? «Deshacer», el reloj de arriba del editor.
- Al deshacer el tamaño de una mina vuelven también los bloques: todo queda como antes.

<a id="editor-copy"></a>
### Varios hubs iguales: copiar un mapa (1.5.7)

¿Un hub ya está decorado y al lado hay otros dos iguales y vacíos? Hologramas, botones, mercaderes, estatuas, cajas, minas y aserraderos aparecen allí con un clic.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Qué hub copiar · Qué y dónde" width="700"></a><br><sub>Qué hub copiar · Qué y dónde</sub></p>

**En un mismo servidor**

1. Entra en el hub **vacío**, donde hay que ponerlo todo.
2. `/ibe editor` → «Copiar un mapa aquí». Elige el hub de origen: debajo de cada uno pone cuánto hay.
3. ¿No necesitas algo? Haz clic en su icono y se apaga.
4. «Dónde»: elige cómo coinciden las construcciones (tabla de abajo).
5. **Shift+clic** en «Pegar en …». Listo.

| Adónde | Cuándo elegirlo |
|---|---|
| «las mismas coordenadas» | El mundo del segundo hub se copió como carpeta: todo tiene las mismas coordenadas |
| «de spawn a spawn» | La construcción es la misma, pero pegada en otro sitio, y el spawn está en el mismo punto de ella |
| «desde donde estás» | El spawn es distinto. Ponte donde está el spawn del primer hub, pero en la construcción nueva, y abre la ventana |

**Los nombres se adaptan solos.** Copias `Anarchy_Hub` a `Anarchy_Hub3`: un holograma ligado a `Anarchy_Hub` queda ligado a `Anarchy_Hub3`, y un botón «ir al mundo» también. Los tops y el dinero comunes de Anarquía siguen siendo comunes: ahí pone un grupo de mapas, no el hub. Para los comandos el plugin toma el siguiente nombre libre: `top-1` → `top-2`.

- Lo que ya está en el mismo sitio del hub nuevo no se pone dos veces. Si añades algo al primer hub, pulsa otra vez sin miedo.
- Las casas no se copian: tienen dueños.
- Un aserradero no pone árboles: encuentra los que ya hay en el hub nuevo. Si no hay, el plugin lo dice y no crea el aserradero.
- «Deshacer» quita toda la copia de golpe. Donde estaban las minas vuelven los bloques de antes, incluso los cofres con sus objetos. Funciona hasta que se reinicie el servidor.
- Hacen falta los cinco permisos: `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Hubs en servidores distintos** (red con Velocity o BungeeCord)

1. En el servidor del hub terminado, ponte en él, abre la misma ventana y haz **Shift+clic** en «Guardar una copia de … en un archivo». Aparece el archivo `plugins/IBEconomy/copies/<mundo>.yml`.
2. Lleva ese archivo a la carpeta `plugins/IBEconomy/copies` del segundo servidor. Si no existe, créala. No hace falta reiniciar.
3. En el segundo servidor entra en el hub nuevo y abre «Copiar un mapa aquí». El archivo está en la lista, después de los mundos.
4. Lo demás es igual: elígelo, qué copiar, adónde y pegar.

- Los dos servidores necesitan la versión 1.5.7 o posterior.
- ¿Tienes cajas o plantillas de hologramas **propias**? Lleva también `cases/cases-templates.yml` y `holograms/holograms-templates.yml`; si no, el plugin dirá en el chat qué no encontró y omitirá solo eso.
- Los tops y el dinero son comunes si los servidores usan una misma base de datos: [cómo hacerlo](NETWORK.es.md).

<a id="editor-menus"></a>
### Menús y el reloj de la casilla 9 con el ratón (1.5.7)

Ya no hace falta abrir los archivos de la carpeta `menus/`.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="El menú del hub en el editor, sus ajustes, el color del título y el relleno de casillas vacías" width="700"></a><br><sub>El menú del hub en el editor, sus ajustes, el color del título y el relleno de casillas vacías</sub></p>

1. `/ibe editor` → «Menús». Aquí están todos: `hub`, `anarchy`, `survival`, la elección de servidor y los tuyos. Clic: editar; clic derecho: abrir como jugador.
2. El menú se abre **tal como lo ven los jugadores**. Cámbialo ahí mismo:

| Acción | Qué pasa |
|---|---|
| Clic en un botón | Su ficha |
| Clic en una casilla vacía | Botón nuevo en ese sitio |
| Shift+clic en un botón y luego clic en otra casilla | Moverlo. Si ya hay un botón, se intercambian |
| Shift+clic derecho | Quitar el botón de esa casilla |
| «El menú en sí» | Título, Filas, [Dónde se abre este menú](#menu-maps), Marco, Relleno de casillas vacías |
| «Ver como jugador» | El menú real, para comprobar |

3. En la ficha del botón: «Nombre», «Líneas bajo el nombre», «Icono», «Cualquier clic», «Permiso», «Cantidad», «Brilla». Para cambiar el icono **haz clic en un objeto de tu inventario**, debajo de la ventana.
4. «Cualquier clic» es lo que hace el botón: una lista de todas las acciones del plugin con su descripción. La primera es «Un comando propio»: ahí va un comando de cualquier plugin. El icono, el nombre y la descripción vienen con la acción: [en detalle](#menu-buttons).
5. «Un menú nuevo»: escribe un nombre corto en letras latinas y tendrás un menú vacío. Se abre con `/ibmenus open <nombre>`, o con cualquier botón, holograma o aldeano con la acción `open:<nombre>`.

**Ejemplo: un botón de warp.** Clic en una casilla vacía → clic en una espada de diamante de tu inventario → «Nombre»: `&cArena` → «Cualquier clic» → «Un comando propio» → `warp pvp`. El menú se cierra solo cuando el jugador hace clic.

**El reloj de la casilla 9.** «Menús» → «El objeto del menú en la mano»: cada mapa tiene su objeto. Se cambian el icono, la casilla, el nombre, en qué mapas se da y qué menú abre. «Ajustes generales»: si se oculta con Q, si se puede mover y abrir con clic izquierdo.

- Todo funciona un segundo después del último clic, los comentarios de los archivos quedan y «Deshacer» deshace cualquier paso.
- Un menú de seis filas no cabe entero: el botón «Las filas de abajo» enseña el resto.
- En una casilla puede haber varios botones para permisos y mapas distintos: un clic muestra la lista. Línea roja: ahora no ves ese botón.
- Los artículos con precio dentro de tus menús (`shop:`) y las condiciones (`requirement`) se editan solo en el archivo. Permiso: `ibeconomy.menus.admin`.
- **Copia de un menú listo.** Tras el nombre de un menú nuevo elige «Menú vacío» o cualquier menú de la lista. Dentro de un menú está también el botón «Copiar de otro menú»: botones, título, filas y marco quedan como allí; los mapas, el comando y el objeto de la mano siguen siendo los suyos.
- **Borrar un menú.** Shift+clic derecho en la lista borra un menú que has añadido tú. Los del plugin (`hub`, `anarchy`, `survival`, la elección de servidor, `traders`, los ejemplos) solo se editan.
- **Mapas con un clic.** La línea «Dónde se abre este menú» muestra todos los mapas del servidor: un clic elige, otro quita. ¿No está en la lista? «Valor propio».

<a id="menu-buttons"></a>
#### Un botón del plugin se nombra solo: icono, nombre y descripción (1.5.8)

1. `/ibe editor` → «Menús» → tu menú → clic en una casilla vacía.
2. «Cualquier clic» → elige qué abre el botón, por ejemplo «Potenciadores».
3. Listo: el botón tiene un frasco de experiencia, el nombre «Potenciadores» y una descripción. No hay que escribir nada.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="Un botón nuevo, las líneas que traduce el plugin y «Aspecto como en el plugin»" width="700"></a><br><sub>Un botón nuevo, las líneas que traduce el plugin y «Aspecto como en el plugin»</sub></p>

**El nombre y la descripción están en 10 idiomas.** Quien juega en español ve `Potenciadores`, en inglés `Boosters`, en ruso `Бустеры`. La tarjeta marca esa línea con «✔ Texto del plugin». Una línea sin marca es tuya, y todos la ven tal como la escribiste.

**¿Lo quieres a tu manera?** Cambia lo que quieras en la misma tarjeta:

| Qué cambiar | Cómo |
|---|---|
| Icono | Clic en cualquier objeto de tu inventario, debajo de la ventana |
| Nombre | «Nombre» → escribirlo en el chat |
| Descripción | «Líneas bajo el nombre» → clic en una línea → escribirla en el chat. Un texto largo se divide solo en líneas |

- Tu propio texto lo ven igual todos los jugadores, en el idioma en que lo escribiste. ¿Quieres traducirlo también? Añade tu clave en `lang/es.yml` (`my-pyramid: "Estación Pirámide"`), en `lang/en.yml` (`my-pyramid: "Pyramid station"`) y en otros idiomas, ejecuta `/ibe reload` y pon `{t:my-pyramid}` en la línea del botón.
- Si eliges otra acción para el botón, cambia solo lo que puso el plugin. Tu nombre, tu descripción y tu icono se quedan.
- **«Aspecto como en el plugin»**, abajo en la tarjeta, vuelve a poner el icono, el nombre y la descripción del plugin. Sirve también para botones que nombraste a mano: abre el botón, haz clic y hablará todos los idiomas. El reloj (deshacer) devuelve lo anterior.
- Un botón del plugin que antes abría otra cosa (copiaste el menú de Anarquía y cambiaste los trabajos por los potenciadores) cambia por completo: el icono y el texto.
- Para «Un comando propio» el plugin no conoce ningún nombre: pon tú el icono y el nombre.

**En el archivo del menú** son dos etiquetas. También puedes escribirlas a mano, con cualquier acción de la lista: `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:acción}` es el nombre, `{action-about:acción}` es la descripción.

<a id="menu-maps"></a>
#### En qué mapas se abre un menú

Menú → «El menú en sí» → «Dónde se abre este menú». Este ajuste evita que el menú de un mapa se abra en otro. En el menú de Anarquía están el RTP de Anarquía y el mercado de donaciones, que en Survival no pintan nada.

| Elegido | Dónde se abre |
|---|---|
| Ningún mapa | En todas partes. Déjalo así si no quieres limitar nada |
| Anarquía | Solo en Anarquía |
| Anarquía y el hub | En los dos |

- En los demás mapas nada abre el menú: ni comando, ni reloj, ni botón, ni holograma, ni aldeano. El jugador lee en el chat en qué mapas funciona.
- **Un icono es todo un grupo de mapas** de `world-groups` en `config.yml`: el hub de ese mapa, el propio mapa, su Nether y su End. Un mundo suelto se elige solo si no está en ningún grupo.
- Un clic elige el mapa (se pone verde), otro lo quita.
- **Ejemplo.** Tienes un menú `old` para el mapa Old: elige Old. Si también lo abre un botón del hub general, elige además el hub.
- Qué menú abre el reloj de la mano se ajusta en otro sitio: «Menús» → «El objeto del menú en la mano».

<a id="menu-frame"></a>
#### El marco, el relleno y sus textos (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="La tienda de donaciones, los rangos y la elección de mapa, decorados en el editor. Es un ejemplo, deja los tuyos a tu gusto" width="700"></a><br><sub>La tienda de donaciones, los rangos y la elección de mapa, decorados en el editor. Es un ejemplo, deja los tuyos a tu gusto</sub></p>

No hace falta poner cristal casilla por casilla. Menú → «El menú en sí»:

| Botón | Clic | Shift+clic derecho |
|---|---|---|
| «Color del título» | Elegir uno de 16 colores o uno propio | Volver al anterior |
| «Marco»: cristal en los bordes de la ventana | Elegir uno de 16 colores | Quitar |
| «Relleno de casillas vacías»: cristal en las casillas sin botón | Elegir uno de 16 colores | Quitar |
| «Texto del marco» | Líneas una a una | — |
| «Texto de las casillas vacías» | Líneas una a una | — |

**Ejemplo: un marco rojo con texto.** «Marco» → «Rojo». Luego «Texto del marco» → «Una línea nueva» → en el chat `&6&lMi servidor`, otra vez «Una línea nueva» → `&7Ofertas cada viernes`. Al apuntar al marco se ve el título y debajo el texto.

- **«Color del título»** cambia solo el color: las palabras y las 10 traducciones se quedan. El nombre es «Título»: haz clic y escribe en el chat, por ejemplo `&4Mi menú`. Un nombre propio lo ven todos igual.
- La primera línea es el título, las demás van debajo, todas las que quieras. Un texto largo se divide solo en líneas.
- Los botones se quedan en su sitio: el marco y el relleno ocupan solo casillas vacías. Un botón nuevo se pone directamente sobre el cristal.
- En vez de cristal sirve cualquier objeto: en la lista de colores haz clic en algo de tu inventario.
- Cada menú tiene su marco. Lo mismo hay en la tienda de donaciones, en la de bloques de protección y en las ventanas «¿qué mapa?» del hub: el botón «Ventana donde se elige el mapa» arriba de la lista de tiendas y de la lista de mapas. En la ventana de rangos es el botón «Decoración», abajo; un clic en una casilla rellena añade allí un rango al instante.
- En los menús de Anarquía y Survival las esquinas de color son un botón normal, no un marco. Haz clic en una para cambiar el icono o el texto; Shift+clic derecho la quita.
- En el archivo: `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lMi servidor", "&7Texto"]`, `fill-lore: []`. Vacío: sin cristal y sin texto.

<a id="editor-shops"></a>
### Tienda de donaciones y tienda de protección con el ratón (1.5.7)

Las dos tiendas son las primeras de la lista `/ibe editor` → «Menús». Permiso: `ibeconomy.admin`.

**Tienda de donaciones.** «Menús» → «Tienda de donaciones». En la lista están la común (para mapas sin tienda propia), las de los mapas y las que tienen nombre (`vip`, `legend`…). Haz clic y se abrirá tal como la ven los jugadores.

| Acción | Qué pasa |
|---|---|
| Clic en un artículo | Su ficha: qué llave, precio, moneda, nombre, líneas, icono, comando, rebaja |
| Clic en una casilla vacía | Artículo nuevo: la llave de cualquier caja de la lista o «Artículo propio con un comando» |
| Shift+clic en un artículo y luego en otra casilla | Moverlo. Si allí hay algo, intercambian el sitio |
| Shift+clic derecho | Quitar de la tienda |
| «La tienda en sí» | Título, filas, descuento del día, quién puede abrirla |

- **Otra llave:** ficha → «Qué llave» → elige la caja. El comando y el nombre cambian solos. Shift+clic en el mismo sitio: dos o tres llaves de una vez.
- **Precio:** clic +10, clic derecho −10, Shift+clic para escribir el número. Al lado, «Moneda»: rubíes, dólares o cualquiera tuya.
- **Icono:** abre la ficha y haz clic en cualquier objeto de tu inventario, abajo.
- **Tienda propia para un mapa:** «Tienda propia para un mapa» en la lista de tiendas. Empieza como copia de la común y después la cambias aparte.

**Tienda de bloques de protección.** «Menús» → «Tienda de bloques de protección» → elige el mapa. Aquí están todos los bloques. **Gris significa precio 0: no se vende.**

1. Haz clic en un bloque gris, por ejemplo el de hierro.
2. «Precio»: Shift+clic y escribe `500`. Vuelve atrás: el bloque ya tiene color y los jugadores lo ven en `/privat shop`.
3. «Moneda»: si no la cambias, es el dinero normal del mapa (dólares). La netherita se vende por rubíes.
4. «Qué sirve de protección»: «cualquier bloque» — valen el comprado y el fabricado; «solo comprado» — solo el de la tienda.

Para retirar un bloque de la venta, pon el precio a 0. Cada mapa tiene sus precios: Anarquía y Supervivencia se cambian por separado.

- El tamaño y los corazones valen para las protecciones nuevas; las que ya existen quedan igual. El bloque en sí solo se cambia en `config.yml`: las protecciones con el bloque anterior dejarían de funcionar.
- Cualquier paso se deshace con «Deshacer».

**Más sobre los bloques de protección:**

- **Tu propio bloque.** «Bloque de protección propio», arriba en la lista: elige uno listo o haz clic en cualquier bloque entero de tu inventario (de mods también), escribe el nombre y pon el precio. Solo protege si se compró en la tienda, así que los ladrillos de piedra de un muro siguen siendo normales. Shift+clic derecho borra un tipo mientras no haya protecciones suyas en el mapa.
- **Una protección gratis que se fabrica.** Haz clic en tu bloque y cambia «Qué sirve de protección» a «cualquier bloque», precio 0: no está en la tienda, pero quien fabrique o consiga ese bloque y lo coloque tendrá una protección. Para construir mantén Shift y se coloca un bloque normal. Mejor uno con el que nadie construye, como un fardo de heno o una esponja.
- **La ventana donde se elige el mapa** se configura aparte: el botón «Ventana donde se elige el mapa» arriba en la lista de mapas, con título, marco y relleno. Los colores de un mapa quedan solo en su ventana. El botón del centro abajo es «Cerrar» si abrió la tienda un aldeano o un holograma, y «Atrás» si el jugador vino de un menú.
- **Los mismos precios en otro mapa.** Abre el mapa que quieras cambiar → «Como en otro mapa» → elige el que ya configuraste. Clic: solo precios, y se añaden los bloques que falten. Shift+clic: todo, también tamaños, altura, corazones y la ventana.
- **La ventana de la tienda.** «La ventana de la tienda»: Shift+clic en un bloque y luego en una casilla para moverlo. «Filas, marco, título»: de 1 a 6 filas, marco de cristal, relleno y título propio.
- **¿Falta un mapa?** Los mapas sin protecciones salen en gris: haz clic y elige de qué mapa copiar los ajustes. Para apagar un mapa: «Ajustes generales» → «Protecciones en este mapa».
- **Muchos mapas iguales** (anarchy1, anarchy2…) van bajo un solo botón, para ti y para los jugadores en el hub; los demás tienen el suyo. Grupo propio: «Junto con los mapas» en «Ajustes generales».

**Un botón del editor en un menú.** Ficha del botón → «Cualquier clic» → «Editor de IB Economy»: el permiso `ibeconomy.menu.admin`, el nombre y el icono se ponen solos, y los jugadores no lo ven.

**La tienda de donación y los rangos son cosas distintas (1.5.7).** «Tienda de donación»: llaves de todas las cajas y sets; el inicial es gratis y una sola vez, los de minero, constructor, granjero y guerrero cuestan rubíes. «Privilegios»: la ventana de todos los rangos (`game/ranks.yml`, `/ranks`). Cada una tiene su botón, holograma (`shop` y `ranks`), aldeano (`shop-clerk` y `rank-seller`) y su entrada en `/ibe editor` → «Menús».

**En el hub** no hay dólares, así que la tienda pregunta primero a qué mapa llega la compra; allí esperará al jugador. Con un solo mapa se abre enseguida.

**Editar rangos.** Shift+clic mueve uno; un clic en una casilla vacía añade el tuyo: escribe el nombre, crea el grupo de LuckPerms con los comandos del chat y pon el precio y lo que da.

**Qué tienda está dónde.** La común se abre en cada mapa sin tienda propia. `vip`, `legend` y `mixed` son ejemplos adicionales: no están en ningún sitio por sí solos y se abren con un holograma, botón o aldeano con la acción `shop:vip`, o con `/donateshop vip`. ¿No hacen falta? Bórralos con Shift+clic derecho. Al añadir un artículo, en la lista también están tus kits de `game/kits.yml`.

**Tras actualizar.** Los menús del hub, Anarquía y Supervivencia son nuevos para todos; los tuyos quedan en `menus/before-1.5.7/` y se conservan las líneas `maps`, `command` y `hand-item`. La tienda del hub con los rangos de fábrica desaparece, tus precios se quedan (copia: `shops/shop-before-1.5.7.yml`).

**Tienda no en todos los mapas.** «Menús» → «Tienda de donación» → «En qué mapas está la tienda»: un clic apaga un mapa. Allí ya no hay tienda y el hub no lo ofrece. En el archivo: `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Misiones, trabajos, rangos y premios con el ratón (1.5.7)

`/ibe editor` → «Misiones, trabajos, premios».

| Sección | Qué se cambia |
|---|---|
| Misiones | Qué hacer, cuántas veces, cada día o semana, en qué mapas y el premio: dinero, moneda, comandos, XP del pase. «Ajustes generales»: cuántas misiones al día y a la semana |
| Trabajos | Nombre, descripción, icono y la paga por cada bloque, mob, cosecha y pez. «Ajustes generales»: trabajos a la vez, nivel máximo, extra por nivel |
| Rangos | Precio, moneda, días, sueldo, cuántas protecciones, lotes, casas y trabajos, impuesto de subasta, descuento del herrero, las líneas «qué da», comandos de compra |
| Premios de los tops | Cuánto recibe cada puesto: los más ricos de la semana y del mes, bajas y tiempo del día, la semana y el wipe |
| Camino del novato | Primeros pasos para jugadores nuevos — [su capítulo](#newbie-path) |

**Cómo funciona una ficha.** Número: clic, más; clic derecho, menos; Shift+clic, escribir el tuyo. El texto se escribe en el chat y el antiguo se inserta con un botón. Icono: clic en un objeto de tu inventario. Las listas (comandos, mapas, líneas) se abren línea por línea: reescribir, subir, quitar, añadir. «Añadir» crea una entrada, Shift+clic derecho en la lista la borra.

- **Tu misión «Tala 20 árboles».** Misiones → «Añadir» → `wood-20` → «Qué hacer»: «Talar en el aserradero» → «Cuántos»: 20 → «Premio: dinero»: 500 → «Nombre».
- **Pagar más al minero por los diamantes.** Trabajos → el minero → «Paga por romper» → clic en la mena de diamante. ¿Falta el bloque? Haz clic en él en tu inventario. Para un mob, en su huevo generador.
- **Un rango de 60 días en vez de 30.** Cambia «Días» **y** el plazo del comando de compra: `… addtemp vip 60d`.
- **Premios por bajas.** Premios de los tops → el periodo → «Por bajas, por puesto» → escribe con espacios `5000 3000 1000`: primer, segundo y tercer puesto. Tantos números, tantos puestos.
- Quién tiene un rango lo decide el grupo de LuckPerms: el grupo debe existir.

Permiso: `ibeconomy.admin`.

<a id="editor-search"></a>
### Buscar en los ajustes (1.5.7)

Hay muchos ajustes y encontrar uno en el archivo lleva tiempo. `/ibe editor` → «Buscar en los ajustes» o directamente `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax: ajustes de impuestos" width="560"></a><br><sub>/ibe search tax: ajustes de impuestos</sub></p>

1. Escribe una palabra en inglés o ruso: `tax`, `auction`, `hologram`. También valen dos: `auction tax`.
2. Se abre una lista: nombre del ajuste, qué hace, valor actual y por defecto, en qué archivo está.
3. Un clic lo activa o apaga, o pide un valor nuevo. Un clic derecho devuelve el valor por defecto. Funciona al momento.

- Las contraseñas, enlaces y webhooks salen con puntos y se cambian solo en el archivo.
- La base de datos y la red también solo en el archivo: necesitan reinicio.
- ¿Un error? «Deshacer». Más corto: `/ibe find`. Permiso: `ibeconomy.admin`; los jugadores no ven la búsqueda.

<a id="orders"></a>
## 31. Pedidos de compra: `/orders`

Una subasta al revés: un jugador escribe **qué necesita y a qué precio**, y otros lo traen. Útil para constructores («necesito 2000 ladrillos de piedra») y para novatos, que ven con qué ganar.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. La primera línea: «compro 64 diamantes a 60 cada uno». El plugin pide confirmar y **congela 3840**, así el vendedor siempre cobra.
2. Alguien abre `/orders`, hace clic en el pedido y entrega 10 diamantes. Recibe al momento 600 menos el impuesto, aunque el comprador no esté en línea.
3. Los 10 diamantes llegan al `/ibmail` del comprador. Faltan 54.
4. Shift+clic en tu propio pedido lo cierra: vuelve el dinero de lo no entregado. Lo mismo ocurre solo tras `duration-hours` (7 días).

- `hand` pide exactamente el objeto de tu mano, con sus encantamientos y nombre.
- Cada mapa tiene sus pedidos. Desde el hub se abren con `/orders anarchy`: puedes verlos y crear uno, pero entregar objetos solo en el propio mapa. El menú tiene orden, búsqueda y «Mis pedidos»; hay un botón también en `/ah`.
- `orders.tax` y `orders.limits` son [escalas de permisos](#auction-ranks) como en la subasta. El impuesto va al tesoro.
- Un admin (`ibeconomy.orders.admin`) cierra cualquier pedido con Shift+clic; el dinero vuelve al comprador.

**Holograma de pedidos (1.5.0):** `/ibholo create pedidos orders` en un mapa o `/ibholo create pedidos orders anarchy` en el hub. Cinco pedidos con la mayor suma, por ejemplo «Steve compra 64 × Diamante a 60$», y el total. Un clic abre la lista. En tus plantillas: `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Hologramas: precios de la bolsa y pedidos de un mapa, también desde el hub (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Bolsa e historial de precios: `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Bolsa, pedidos de compra, búsqueda de tiendas, historial de precios y vitrina (1.5.0)" width="800"></p>

**La bolsa**: el servidor compra y vende objetos a un precio vivo. Si muchos compran, sube; si muchos venden, baja; luego vuelve poco a poco a lo normal. El menú muestra el precio, el cambio en un día y un gráfico; haz clic en un artículo para comprar o vender 1, 16, 64 o todo.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto`: el precio base es el de `/sell` × `market.sell-price-multiplier` (1.65). Un número es tu propio precio base.
- Un objeto con precio propio en el `/shop` del mapa nunca es más barato en el mercado (1.6.0): si 16 perlas cuestan 2 200 en la tienda, una cuesta 137.50 en el mercado. Vender al mercado sigue al precio de antes, si no las granjas de mobs imprimirían dinero. Interruptor: `market.shop-floor` o el botón en `/ibe editor` → «Artículos de la bolsa».
- `step`: cuántas unidades mueven el precio un `market.move-percent` (5%). `min-percent` / `max-percent`: cuánto puede alejarse del base.

**Por qué no imprime dinero:** los precios de compra y venta difieren en `spread-percent`, así que comprar y vender al momento siempre da pérdida. Nunca vende por debajo del precio `/sell` del propio jugador, ni con potenciador. `daily-sell-limit` limita lo que un jugador gana al día. Con los ajustes por defecto vende más caro de lo que pagan los comerciantes y compra más barato de lo que ellos venden. Si pones tus precios, compáralos con tus comerciantes.

**Ejemplo.** El hierro vale 4 en `/sell`, así que su base es 6.60. Los jugadores compran 512 lingotes para una gran obra: el precio sube a unos 7.28 y quien guardó hierro lo vende más caro. Unos días después vuelve a rondar 6.60.

**El historial de precios** está en la subasta: el botón del reloj en `/ah` o `/ah prices diamond`. Muestra por cuánto se vendieron de verdad los objetos en 1, 7 y 30 días, y cada lote indica el precio habitual por unidad. Solo cuentan objetos simples, sin nombre ni encantamientos.

**Holograma de la bolsa (1.5.0):** `/ibholo create prices market` en un mapa o `/ibholo create prices market anarchy` en el hub. Muestra el precio de compra y venta y la flecha del día. Tus artículos, en la plantilla `market`: `{market:DIAMOND,EMERALD,COAL}` o `{market:5}`, los cinco que más cambiaron. Un clic abre la bolsa de ese mapa **incluso desde el hub**: pagas con el dinero de ese mapa y los objetos llegan a su `/ibmail`. Vender solo se puede en el propio mapa, para que los objetos de un mapa no se conviertan en dinero de otro. Sin holograma: `/market anarchy`, acción `market:anarchy`.

<a id="player-shops"></a>
## 33. Tiendas de jugadores: escaparate y búsqueda

Una tienda sigue siendo un cartel `[Trade]` en un cofre ([carteles de tienda](#signs)):

```text
[Trade]
64
diamond
B 500 : S 400
```

`B`: el dueño vende 64 diamantes por 500; `S`: compra 64 por 400. Nuevo en 1.5.0:

- **Escaparate**: el artículo flota sobre el cofre con su precio. Una tienda vacía no se muestra. Varios carteles en un cofre se turnan.
- `/findshop diamond`: dónde venden diamantes en este mapa; primero las baratas y con stock, con existencias, coordenadas y distancia. `/findshop hand`: para el objeto de la mano.
- `/myshops`: tus tiendas y cuánto queda; las vacías primero.
- **Carteles del servidor**: los `[Buy]` y `[Sell]` de los admins también salen en `/findshop`, marcados como **Tienda del servidor**, con mapa y coordenadas. Apagar: `player-shops.server-signs: false`. Un cartel anterior a la actualización entra tras un clic.

Las tiendas anteriores a la actualización entran en la lista cuando alguien hace clic en su cartel por primera vez. El teletransporte viene apagado: en mapas PvP sería una vía de escape.

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Da también `ibeconomy.findshop.teleport` a los jugadores. El plugin busca un lugar seguro junto a la tienda.

<a id="sell-chests"></a>
## 34. Cofre vendedor y vara de venta

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="La sección de admin y la ventana del cofre vendedor (1.5.0)" width="800"></p>

**El cofre vendedor** vende su contenido una vez por minuto a precios de `/sell`. Mete los objetos a mano o con tolvas. **La vara de venta** vende con clic derecho el contenido de cualquier cofre que puedas abrir. Ambos funcionan solo con el dueño en línea.

`/sellchest` (o el botón de `/ibmenu`) abre una ventana: cómo funciona, cuánto puedes ganar aún hoy, y el cofre y la vara para comprar con un clic. `/sellchest info` escribe el límite en el chat.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` es para admins (`ibeconomy.sellchest.admin`); el número son cofres o usos de la vara, `0` — vara infinita.

**El límite diario es estricto.** Lo comparten todos los cofres y la vara del jugador, y a propósito no existe «sin límite»: si no, una granja de hierro devaluaría el dinero en una noche. Lo que supera el límite se queda en el cofre hasta mañana.

```yaml
# plugins/IBEconomy/shops/sell-chests.yml
sell-chests:
  daily-limit:
    default: 10000
    "group.vip": 15000
  chest:
    interval-seconds: 60
    price-percent: 100
    max-per-player: {default: 3, "group.vip": 5}
    price: 25000
```

**Ejemplo.** Una granja da 3000 lingotes al día, a 4 cada uno: 12000. Con un límite de 10000 el cofre vende 2500 lingotes y 500 esperan al día siguiente. Un VIP lo vende todo.

- Solo el dueño puede abrir y romper el cofre; las explosiones no lo dañan. Al romperlo vuelve a caer como cofre vendedor.
- **Con la vara no se puede robar un cofre ajeno.** En zonas protegidas (bloques privados y regiones de WorldGuard) solo funciona para su dueño: `wand.claims: owner`. Otros valores: `members`, también miembros; `never`, en ninguna zona; `any`, decide solo el plugin de protección. Tampoco funciona en cofres que no puedes abrir, tiendas o cofres vendedores ajenos; en un cofre doble se revisan ambas mitades. Vale también para admins.
- **La vara necesita el permiso** `ibeconomy.sellwand.use`, para comprarla y usarla; por defecto solo operadores. Ejemplo para donantes: `/lp group vip permission set ibeconomy.sellwand.use true`.
- Los potenciadores no aumentan estos ingresos (`use-boosters: false`); aunque los permitas, el límite sigue.
- Los precios se cambian en [el editor](#editor) o en `shops/prices.yml`.

<a id="command-costs"></a>
## 35. Comandos de pago

Cobra por comandos de **cualquier plugin**: `/home`, `/rtp`, `/fly`, `/repair`... Unos 60 comandos populares ya están en la lista con precio 0, es decir, gratis. Pon una suma y el comando será de pago.

```yaml
# plugins/IBEconomy/economy/command-costs.yml
command-costs:
  confirm-from: 1000
  commands:
    home: 0
    rtp: 100
    fly: "5 rubies"
    "kit vip": 1000
```

- `100`: moneda principal; `"5 rubies"`: otra, por el nombre de su archivo en `currencies/`.
- `"kit vip"` cobra solo por `/kit vip`; los demás kits siguen gratis.
- Se reconocen otros nombres del mismo comando: el precio de `tpa` vale para sus alias.
- Sin dinero suficiente, el comando no se ejecuta. Sin permiso para el comando, no se cobra nada.
- `confirm-from: 1000`: para un comando caro primero muestra el precio y pide repetirlo.
- El plugin del comando puede negarse tras el pago (por una recarga, por ejemplo); ese dinero no vuelve, así que no pongas precios altos a comandos con recarga larga.
- Los botones de menú que ejecutan un comando como jugador no se cobran: pon el precio en el propio menú.
- Gratis para algunos: `ibeconomy.commandcost.bypass` — todo, `ibeconomy.commandcost.free.home` — un comando.

Los jugadores ven la lista con `/cmdprices`. Lo más fácil es cambiar los precios en [el editor](#editor).

<a id="votes"></a>
## 36. Recompensas por votos

Los jugadores votan por tu servidor en listas de servidores y reciben regalos. Necesitas **Votifier** o **NuVotifier**, que recibe los votos de los sitios. Instálalo, pon su clave y puerto en el sitio, e IB Economy se conecta solo.

```yaml
# plugins/IBEconomy/game/votes.yml
votes:
  money: 250
  commands: ["ibcase givekey %player% common 1"]
  streak:
    "7": {money: 1500}
    "30": {money: 5, currency: rubies, commands: ["ibcase givekey %player% donate 1"]}
  party: {enabled: true, votes: 50, money: 1000}
  sites:
    - {name: "TopServers", url: "https://example.com/vote/my-server"}
```

- `money` y `commands`: por cada voto. `streak`: un regalo extra por días seguidos. `party`: una meta común; con 50 votos entre todos, reciben regalo todos los conectados.
- Si el jugador no está en línea, la recompensa le espera.
- `/vote`: sitios con clic, tus votos y tu racha; `/vote top`: los mejores.
- **Prueba sin sitio:** `/vote test <nombre>` (permiso `ibeconomy.vote.admin`).
- Con VotingPlugin instalado, `/vote` sigue siendo suyo.

<a id="auto-balance"></a>
## 37. Autobalance (apagado por defecto)

En un servidor viejo el dinero se acumula y los precios crecen. El autobalance mira una vez al día lo rápido que crece el dinero y cambia un poco los **ingresos**: precios de `/sell`, trabajos, dinero por criaturas y minerales. Nunca toca los saldos.

```yaml
# plugins/IBEconomy/economy/auto-balance.yml
auto-balance:
  enabled: true
  report-only: true
  target-growth-percent: 1
  max-step-percent: 5
  min-percent: 60
  max-percent: 130
```

**Ejemplo.** La meta es crecer un 1% al día, pero el dinero creció un 4%. Mañana los ingresos son del 95%, pasado del 90.3%, y así hasta que el crecimiento vuelva a lo normal, nunca por debajo del 60%. Si falta dinero, suben hasta el 130%.

Empieza con `report-only: true`: unos días solo habrá informe (`/autobalance`) y nada cambia. Si las cifras son razonables, pon `false`. `/autobalance run` — calcular ya, `/autobalance reset` — volver al 100%.

<a id="dupe-watch"></a>
## 38. Detección de dupes

Los diamantes duplicados matan una economía en un día. Cada dos minutos el plugin cuenta los objetos valiosos: inventario, cofre de ender, shulkers y sacos de dentro. Si un jugador ganó más de lo que pudo llegar del suelo, cofres, subasta, comerciantes y tiendas, el equipo ve una alerta con coordenadas.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

El número es cuántas unidades «de la nada» ya son sospechosas. Un bloque de diamante cuenta como 9 diamantes.

- `/dupecheck`: últimas alertas; `/dupecheck <nombre>`: cuántos objetos valiosos tiene un jugador.
- **Una alerta es motivo para mirar, no una prueba.** Los objetos de tiendas y kits de otros plugins también pueden causarla. El plugin no quita nada por sí mismo.
- Las ven los jugadores con `ibeconomy.protection.alerts`. `freeze: true` además congela el dinero hasta `/ibe unfreeze`.
- No lo ve todo: objetos duplicados en el suelo y luego recogidos parecen una recogida normal.
- `mark-items` pone un número oculto a élitros, tridentes y equipo de netherita; dos objetos con el mismo número son un dupe seguro. Viene apagado: otro plugin que compare objetos enteros podría dejar de reconocer uno marcado.

<a id="v150-actions"></a>
### Botones, hologramas y NPC para las novedades

```text
[action] orders
[action] orders:anarchy
[action] market
[action] market:anarchy
[action] findshop:diamond
[action] myshops
[action] sellchest
[action] vote
/ibholo set market1 click market
/npc command add ibeconomy open <p> orders
```

Las ocho primeras líneas son para [menús propios](#custom-menus); después, un holograma y un NPC de Citizens. Los menús estándar `/ibm` e `/ibmenu` reciben los botones nuevos solos; tus versiones anteriores quedan en `menus/before-1.5.0/` y `config.yml.before-1.5.0`.

<a id="v150-placeholders"></a>
### Placeholders de las nuevas funciones

| Placeholder | Qué muestra |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Tus pedidos · pedidos del mapa · todos |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Precio de un objeto, cambio en un día, compra y venta |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Tus tiendas · vacías · todas |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Cofre vendedor: queda hoy, límite, vendido (también `_formatted`, `_short`), número de cofres |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votos · días seguidos · meta común: ahora, meta, faltan |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Precio de un comando · ingresos tras el autobalance, % |

Para TAB, el marcador, hologramas y menús. Ejemplo:

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Logros: `/achievements` (1.5.1)

Metas de una sola vez con recompensa, **separadas en cada mapa**: lo hecho en Anarquía no cuenta en Supervivencia y en el hub no cuenta nada. Diez vienen listas y activadas; el premio llega al instante. La lista está en `game/achievements.yml`:

```yaml
achievements:
  diamonds:
    type: mine
    filter: DIAMOND
    target: 100
    icon: DIAMOND
    name: "&bDiamond hunter &7— %target%"
    maps: [survival]
    title: "&b[Miner]"
    reward:
      money: 1500
      items: ["GOLDEN_APPLE:3"]
      commands: ["ibcase givekey %player% rare 1"]
      text: "{key:rare}"
```

- `type` — qué cuenta: `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Transferencias, comercio entre jugadores y casino no son ganancias. `filter: DIAMOND` cuenta solo esa mena, mob o caja.
- `reward` — dinero de este mapa, `currency`, `items: ["DIAMOND:5"]` y comandos de consola `commands` (`%player%`, `%map%`); `text` es su nombre en el menú. Si el jugador no está o está en otro mapa, el dinero llega al instante, y los objetos y comandos cuando entra en este mapa.
- `title` — un título: el jugador lo activa en el menú y `%ibeco_title%` lo muestra en el chat, el tab o sobre la cabeza con tu plugin de chat.
- Solo cuenta lo hecho tras la actualización. `/achievements reset Steve anarchy` reinicia a un jugador; `reset-on-wipe: true` reinicia a todos tras el wipe de dinero del mapa.

<a id="collections"></a>
## 40. Colecciones: `/collections` (1.5.1)

Reúne un conjunto de objetos, entrégalo (también por partes) y recibe dinero y una llave de caja. Hay cinco listas para Anarquía (saqueador, menas, Nether, monstruos, End) y cinco para Supervivencia (peces, cosecha, flores, menas, madera). La tuya, en `game/collections.yml`:

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **Cómo se cuenta:** no lo hace sola. El jugador abre la colección y pulsa «Entregar todo» (o un objeto): los objetos salen del inventario y cuentan, los sobrantes se quedan. El progreso se guarda: hoy 20, mañana 44. Al completarla llegan el dinero y la llave. Una recompensa por mapa. (Los logros son al revés: cuentan solos y no quitan nada.)
- **Con el ratón:** `/ibe editor` → Colecciones → Nueva colección. Haz clic en objetos de tu inventario: se añaden con su cantidad (te los quedas); sobre un objeto: clic +1, clic derecho −1, Shift+clic — número, Shift+clic derecho — quitar. Arriba: nombre, mapa, icono, dinero y llave. Guardar — visible al instante. Allí también se cambian, apagan y borran las listas.
- Un clic en un objeto entrega solo ese; «Entregar todo» toma todo lo que falta. Solo se aceptan objetos normales: nada encantado o renombrado se va por error.
- Desde el hub `/collections survival` muestra las colecciones de ese mapa, pero se entrega en el propio mapa.
- ¿No tienes mapas `anarchy` y `survival`? En el primer inicio las colecciones de Supervivencia se activan en todos los mapas.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Logros y colecciones (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Contratos del servidor: `/contracts` (1.5.1)

«Entregar 5000 de hierro en 24 horas»: todo el mapa colabora y la recompensa se reparte por aporte. Ejemplo: recompensa 30000, Alex trae 3000 de hierro y Steve 2000: Alex recibe 18000 y Steve 12000. Desde el 5 % se recibe además el bono, una llave.

```yaml
# plugins/IBEconomy/game/contracts-settings.yml
contracts:
  iron:
    item: IRON_INGOT
    amount: 5000
    hours: 24
    maps: []
    auto: true
    reward: {money: auto, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

```text
/contracts
/contracts start iron anarchy
/contracts start random
/contracts stop 3
```

- **Con el ratón:** `/ibe editor` → Contratos → Nuevo contrato. Haz clic en un objeto de tu inventario, pon cantidad, horas, recompensa y mapa, y luego «Iniciar ahora» o «Guardar como plantilla».
- **Solos:** una hora después de acabar un contrato, el plugin toma una plantilla al azar de `game/contracts.yml` para ese mapa. Desactivar: `contracts.auto.enabled: false`.
- `money: auto` — precio `/sell` × cantidad × 1,5: entregar aquí siempre conviene más que vender.
- ¿Se acabó el tiempo? Se paga lo entregado (`pay-partial`). Un contrato detenido por un admin se paga igual.
- Jugadores: clic — entregar 64, Shift+clic — todo. `max-share-percent: 40` impide que uno haga todo el contrato solo.

**Ejemplo: el primero se lleva la recompensa.** Un admin quiere un libro encantado con Filo V y ofrece 50 000:

1. Pon en tu inventario un libro exactamente igual: es la muestra, te lo quedas.
2. `/ibe editor` → Contratos → Nuevo contrato → clic en el libro de tu inventario.
3. Cantidad — Shift+clic → `1`. Indica las horas, el mapa y la recompensa `50000`.
4. «Iniciar ahora». El primero que entregue el libro en `/contracts` recibe toda la recompensa.

El objeto debe coincidir exactamente: un libro con Filo V y otro encantamiento más no sirve. El objeto entregado desaparece. No se puede guardar como plantilla, solo empezar ahora.

**¿Quieres el objeto para ti o pagar con rubíes?** Eso es un [pedido de compra](#orders): toma la muestra en la mano y escribe `/orders create hand 1 100 rubies`. Se te descuentan 100 rubíes y quedan en espera; el primero que traiga el mismo objeto los recibe, y el objeto llega a tu `/ibmail`. Los jugadores normales también pueden crear pedidos.

<a id="live-auction"></a>
## 42. Subasta en vivo: `/bid` (1.5.1)

Una vez por hora el propio servidor pone un lote raro en un mapa al azar con al menos dos jugadores. Las pujas se ven en el chat; el `/ah` normal no cambia. Los lotes están en `shops/live-auction.yml`:

```yaml
lots:
  netherite:
    items: ["NETHERITE_INGOT:2"]
    start: 800
    weight: 8
  rare-key:
    commands: ["ibcase givekey %player% rare 1"]
    name: "{key:rare}"
    icon: TRIPWIRE_HOOK
    start: 1500
    maps: [survival, anarchy]
```

```text
/bid
/bid 1200
/bid start random
/bid start netherite anarchy
/bid stop
```

- La ventana se abre con `/bid` o con un clic en el holograma: botones de puja (mínima, +10%, +25%, +50%) y suma propia. También desde el hub (`auction.live.bids-from-hub`): el dinero sale del mapa de la subasta y el premio se entrega en cuanto el ganador entra en ese mapa.
- La puja descuenta el dinero al momento; en cuanto alguien puja más, vuelve. El dinero del ganador va al tesoro, así que la subasta retira dinero de la circulación.
- Una puja en los últimos 10 segundos alarga la subasta: nadie gana con un clic de última hora.
- `weight` — frecuencia del lote (`0` — solo a mano), `maps` — dónde. Un lote pueden ser objetos o comandos: llave, rango, mascota.
- ¿El servidor cayó a mitad? La puja se devuelve en el siguiente inicio.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Contratos, subasta en vivo, regalos (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. Mis estadísticas: `/mystats` (1.5.1)

De dónde vino y a dónde fue el dinero: hoy, 7 o 30 días, con barras y las mayores fuentes y gastos. Los botones cambian moneda y mapa. Cada operación sigue en `/history`.

- Las devoluciones no son ingresos: una puja superada o un pedido cerrado solo reduce el gasto.
- Los admins ven a cualquiera: `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="Mis estadísticas: día, semana y mes (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Regalos de la tienda de donaciones (1.5.1)

Clic derecho en un artículo de `/donateshop` o «Regalar a un amigo» en la ventana de compra; luego elige una cabeza o escribe el nombre. Pagas tú, lo recibe tu amigo.

- Amigo desconectado: el regalo llega al entrar. Artículo ligado a un mapa: espera allí.
- Si ya tiene el rango o no es para su rango, el dinero vuelve a quien regala.
- Lo que no se puede regalar: `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Cajas con el ratón: `/ibe editor` → Cajas (1.5.1)

Todas tus cajas se abren al momento; escribe en el mismo `cases/cases-templates.yml` que los comandos. **Ejemplo:** abre la caja → botón del mapa arriba → Anarquía → «Premios propios: empezar vacío» → clic en un lingote de netherita de tu inventario → botón «+ Dinero» → `5000`. Anarquía ya tiene sus dos premios; la llave y el precio son comunes.

- Un clic en un objeto de tu inventario lo añade con encantamientos y nombre; tú lo conservas.
- En un premio: clic +1, clic derecho −1 al peso, Shift+clic — otra rareza, Shift+clic derecho — número exacto o borrar. La probabilidad real en % se ve al momento.
- Botones de arriba: dinero, rango, llave, tótem, niveles, comando. Abajo: precio sin llave y si hace falta llave.
- Las cajas nuevas se crean ahí; para ponerla en un bloque: `/ibcase create spawn1 event`.

**El botón del mapa, en palabras sencillas.** Imagina que la caja tiene una hoja con sus premios. Normalmente hay una sola para todo el servidor: en la ventana se llama **«todos los mapas»**. Si la cambias, cambian los premios en todas partes. Si no necesitas premios distintos por mapa, no toques este botón.

Pero un mapa puede tener su propia hoja. **Ejemplo:** la caja tiene un diamante y unos élitros, y en Anarquía quieres TNT.

1. Abre la caja y pulsa el botón del mapa hasta ver «Anarquía». El marco se vuelve gris: aún no tiene hoja, sale lo mismo que en todas partes.
2. Pulsa abajo «Premios propios para Anarquía: empezar vacío». El marco se vuelve morado: esta hoja es solo para Anarquía.
3. Haz clic en la TNT de tu inventario. Listo.

| Dónde se abre la caja | Qué sale |
|---|---|
| Anarquía | TNT |
| Supervivencia, Virus y los demás | el diamante o los élitros |

La llave y el precio son iguales en todos los mapas.

**Quitar un premio solo en un mapa.** Por ejemplo, que la manzana dorada no salga en Virus pero siga en los demás mapas:

1. Abre la caja y pulsa el botón del mapa hasta ver «Virus».
2. Pulsa abajo el botón verde «Premios propios para Virus: tomar una copia». Virus tiene ahora los mismos premios, pero se cambian aparte; el marco se vuelve morado.
3. Shift+clic derecho en la manzana → «Borrar» (Shift+clic).
4. Ya está, cierra la ventana. **No hay que guardar: cada clic se escribe al instante.** Comprueba: en Virus no hay manzana, en «todos los mapas» sigue.

Qué botón elegir: el **verde «tomar una copia»** — para cambiar o quitar unos pocos premios; **«empezar vacío»** — cuando el mapa necesita premios totalmente distintos.

**Todos los botones de la ventana de la caja**

| Botón | Qué hace |
|---|---|
| **Mapa** | De quién es la hoja abierta. **Todos los mapas** — los mismos premios en todas partes; un mapa por su nombre — solo allí. Clic — el siguiente; tras el último, otra vez «todos los mapas» |
| **Premios propios: tomar una copia / empezar vacío** (marco gris) | Da al mapa su propia hoja: con los mismos premios, para cambiar algunos, o vacía. Mientras esté vacía sale lo mismo que en todas partes |
| **Otra vez los mismos premios que en todas partes** | Shift+clic borra la hoja propia del mapa |
| **+ Dinero, + Rango, + Llave, + Tótem, + Niveles, + Comando** | Añade un premio que no es objeto; el valor se escribe en el chat: `500`, `25 rubies`, `7d`. Un comando puede llevar nombre tras la barra: `give %player% diamond 5 \| &b5 diamantes` |
| **Un premio** | El peso y la probabilidad real: 60 + 30 + 10 dan 60%, 30% y 10% |
| **Precio sin llave** | Lo que cuesta abrir sin llave. `0` — no se abre con dinero |
| **Se abre con llave: sí** | Una llave abre la caja, y también dinero si hay precio |
| **Se abre con llave: no** | Las llaves no sirven: solo dinero o gratis por temporizador (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="El editor y las cajas con el ratón (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Revisar los ajustes: `/ibe doctor` (1.5.1)

Lee tus ajustes y dice qué está mal y cómo arreglarlo. **No cambia nada.** También es un botón del editor.

- Bucles de dinero: un objeto cuesta menos de lo que se vende, en cada mapa, entre comerciantes, menús y `/sell`, también mediante crafteo.
- Mundos sin mapa, nombres de mapa erróneos en listas, archivos yml rotos con número de línea.
- Premios y recompensas que no funcionan: falta la llave, rango, moneda, objeto o comando.

<a id="shop-import"></a>
## 47. Tiendas de ShopGUI+ y EconomyShopGUI (1.5.1)

Pon su carpeta en `plugins/` (el plugin puede quitarse) y ejecuta el comando: primero una vista previa, nada se escribe sin confirmar. Cada sección será un menú con páginas en `menus/`, más un menú con todas.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Los precios se calculan por unidad y se redondean en contra del jugador. Lo que se vende más caro de lo que cuesta sale en rojo: corrígelo antes de abrir.
- Objetos encantados o con nombre, pociones, generadores y comandos se omiten y se listan.
- Tu `prices.yml`, comerciantes y menús no cambian. Para abrirla con `/shop`, añade `command: shop` en `menus/shopgui.yml`.

<a id="web-manage"></a>
## 48. Gestión desde la web e informe de Discord (1.5.1)

**Ambos vienen desactivados.** `web-panel.manage.enabled: true` añade al panel la página «Gestionar»: dar o quitar dinero, cambiar precios `/sell`, activar funciones.

- Quien conozca el token podría cambiar la economía: usa HTTPS o cortafuegos. `max-amount` limita cada operación.
- Cada acción queda en `admin-actions.log` con la IP y en el `/history` del jugador.

**Informe diario** (`daily-report.enabled: true`, requiere el webhook de Discord): una vez al día — cuánto dinero hay, cuánto se creó y destruyó, fuentes principales y los más ricos. `/ibe report` lo muestra ya, `/ibe report discord` lo envía.

<a id="wipe-schedule"></a>
## 49. Wipe de dinero programado (1.5.1)

**Desactivado por defecto. Reinicia saldos, no mundos ni objetos.** Es el mismo wipe que `/ibe reset`: copia, temporada guardada en el salón de la fama (el holograma de temporadas pasadas sigue), reinicio y después los premios.

```yaml
# plugins/IBEconomy/admin/wipe-schedule.yml
wipe-schedule:
  enabled: true
  when: "monthly 1 18:00"
  maps: [anarchy]
  warn-minutes: [1440, 60, 10, 1]
  rewards:
    1: {money: 5000, commands: ["ibcase givekey %player% donate 1"], text: "{key:donate}"}
    2: {money: 3000}
    3: {money: 1500}
```

- Se avisa un día, una hora, 10 minutos y un minuto antes (`warn-minutes`).
- No se puede pasar dinero: pedidos, pujas, depósitos y recompensas por cabeza se devuelven primero y se reinician con el resto, y los cheques antiguos del mapa dejan de valer (`seasons.clear-frozen`). También vale para `/ibe reset` manual.
- Si el servidor estaba apagado a esa hora, el wipe se hace si pasaron menos de 6 horas; si no, espera a la próxima fecha.
- Pruébalo antes en una copia del servidor. La fecha sale en `%ibeco_wipe_date%` y `%ibeco_wipe_time%`.

<a id="v151-files"></a>
## 50. Archivos en carpetas, hologramas, placeholders

Desde 1.5.1 los archivos están en carpetas. **Se mueven solos** en el primer inicio y su contenido no cambia; `FILES.txt` indica qué hay en cada sitio.

**No hay que hacer nada a mano y no se pierde nada.** Cambias el jar y arrancas el servidor; el plugin crea las carpetas y coloca cada archivo. Tus precios, comerciantes, cajas, kits, hologramas y las líneas que editaste quedan tal cual: solo cambia el lugar. Los saldos (`data.db`), `config.yml`, `currencies/`, `lang/` y `menus/` no se mueven. Desde ahora edita los archivos en su nuevo sitio.

```text
plugins/IBEconomy/
  config.yml  currencies/  lang/  menus/
  shops/      prices.yml  shop.yml  traders.yml  traders-templates.yml  exchange-market.yml  live-auction.yml
  cases/      cases.yml  cases-templates.yml
  holograms/  holograms.yml  holograms-templates.yml  statues.yml
  game/       kits.yml  achievements.yml  collections.yml  contracts.yml  goals.yml  mines.yml
  events/     airdrop.yml  secret-trader.yml  contests.yml  boss.yml  courier.yml   (1.6.0)
  pvp/        arenas.yml  duels.yml  combat.yml   (1.6.0)
  data/
  backups/
```

Un archivo puesto en el sitio antiguo también se mueve. Si está en los dos, vale el nuevo y la consola lo avisa. Para volver a 1.5.0, restaura una copia de la carpeta.

Nuevos hologramas y botones. En el hub añade un mapa: el holograma muestra y abre ese mapa:

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Hologramas: contratos, logros, subasta en vivo (1.5.1)" width="800"></p>

| Placeholder | Qué muestra |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Logros conseguidos y total; con un mapa al final, los de ese mapa |
| `%ibeco_title%` · `%ibeco_title_<map>%` | El título elegido |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | El primer contrato en curso: objeto, entregado, cantidad, porcentaje, tiempo, recompensa, tu parte (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Subasta en vivo: lote, puja, líder, tiempo, mapa, tiempo hasta la próxima |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Dinero del día, semana o mes: `in`, `out`, `net` (también `_formatted`, `_short`) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Fecha del próximo wipe programado y tiempo restante |

<a id="all-lists"></a>
## 51. Todos los comandos, permisos y placeholders

Las listas completas del plugin en un solo lugar.

<details>
<summary><b>Comandos de jugadores</b></summary>

| Comando | Alias | Qué hace | Permiso |
|---|---|---|---|
| `/balance [jugador] [moneda]` | `bal`, `money` | Saldo en el mapa actual; con moneda, en todos los mapas | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <jugador> <cantidad> [moneda]` | | Transferencia. Las cantidades grandes piden confirmación | `ibeconomy.pay` |
| `/pay * <cantidad>` | | Pagar a todos los jugadores en línea | `ibeconomy.pay.all` |
| `/baltop [moneda] [mapa] [página] [text]` | `balancetop`, `moneytop` | Jugadores más ricos (menú o chat). En cualquier orden: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — en el chat en vez del menú | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Aceptar o rechazar transferencias | `ibeconomy.paytoggle` |
| `/withdraw <cantidad> [moneda]` | `banknote` | Emitir un cheque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <cantidad\|all>\|upgrade\|info]` | | Banco; sin argumentos abre el menú | `ibeconomy.bank` |
| `/exchange <de> <a> <cantidad> [mapa]` | `convert` | Cambiar monedas | `ibeconomy.exchange` |
| `/payrequest <jugador> <cantidad> [moneda]` | `requestmoney` | Pedir un pago (botones Pagar / Rechazar) | `ibeconomy.payrequest` |
| `/history [moneda] [página] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Tu historial en un menú | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Cuentas compartidas: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Comando de una moneda extra (definido en su archivo) | `ibeconomy.balance` |
| `/withdraw <cantidad> [moneda] <jugador>` | | Cheque nominativo: solo ese jugador puede cobrarlo | `ibeconomy.banknote.personal` |
| `/loan [take <cantidad>\|repay [cantidad\|all]]` | `credit` | Préstamo | `ibeconomy.loan` |
| `/termdeposit [open <plan> <cantidad>\|close <n.º>]` | `term` | Depósitos a plazo | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Menú principal con todas las funciones (ventana en 1.21.6+, si no cofre) · Sección de admin del menú principal | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | Menús propios de `menus/`: open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Trabajos: menú, empezar, dejar | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Potenciadores: menú, comprar; admin give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Estatuas del top: podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Tomar un kit; sin nombre — tus kits | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Kits: list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Recompensa diaria | `ibeconomy.daily` |
| `/lottery [buy [cantidad] [mapa]]` | `lotto` | Lotería | `ibeconomy.lottery` |
| `/bounty [list\|set <jugador> <cantidad>\|<jugador>]` | `hunt` | Recompensas por cabezas | `ibeconomy.bounty` |
| `/casino [<juego>\|stats [jugador]]` | | El menú del casino: nueve juegos, un clic abre uno; `stats` — tus resultados | `ibeconomy.casino` |
| `/coinflip [<cantidad> [heads\|tails]]` · `<jugador> <cantidad>` · `accept\|deny <jugador>` · `cancel` · `toggle` · `stats` | `cf` | Cara o cruz: tablero de apuestas y desafíos | `ibeconomy.casino.coinflip` |
| `/jackpot [cantidad]` · `/rps <jugador> <cantidad>` · `accept\|deny <jugador>` | `jp` | Jackpot (bote común), piedra-papel-tijera | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [cantidad [auto]]` · `cashout` · `/roulette [<red\|black\|green> <cantidad>]` | | Crash, ruleta | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [cantidad [minas]]` · `/tower [cantidad [easy\|medium\|hard]]` · `/blackjack [cantidad]` | `bj` | Minas, torre, blackjack contra el servidor | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<objeto>]` · `/worth [objeto]` | | Vender objetos al servidor, ver precios | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [mapa|tienda [mapa]]` | `dshop` | Tienda de donación | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Tus pagos periódicos | `ibeconomy.subscriptions` |
| `/coins withdraw <cantidad>` · `deposit [hand\|all]` | `coin` | Monedas físicas | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <cantidad>]` | `cbank` | Banco del clan (retirar: solo el líder) | `ibeconomy.clanbank` |
| `/pay` |  | Sin argumentos: menú con las cabezas de los jugadores en línea → cantidad → confirmación | `ibeconomy.pay` |
| `/trade <jugador>` · `accept` · `deny` | `ibtrade` | Intercambio seguro de objetos y dinero | `ibeconomy.trade` |
| `/halloffame <mapa> [temporada]` · `/baltop <mapa> season [n]` | `hof`, `seasons` | Tops de temporadas pasadas | `ibeconomy.halloffame` |
| `/mapmoney [<origen>] <destino> <cantidad>` | `movemoney` | Mover tu dinero a otro mapa (comisión, un sentido) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <región>` | `estate`, `houses` | Comprar o alquilar regiones de WorldGuard | `ibeconomy.realty` |
| `/goal` · `give <meta> <cantidad>` | `goals`, `crowdfund` | Metas del servidor | `ibeconomy.goal` |
| `/referral <jugador>` | `ref`, `invitedby` | Indicar quién te invitó | `ibeconomy.referral` |
| `/insurance [buy <días>]` | `insure` | Seguro contra la pérdida al morir | `ibeconomy.insurance` |
| `/lend <jugador> <cantidad> <porcentaje> <días>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Préstamos entre jugadores | `ibeconomy.lend` |
| `/promo <código>` | `promocode` | Canjear un código promocional | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Tus llaves de cajas y últimos premios | `ibeconomy.case.use` |
| `/ah` | `auction` | La subasta de tu mapa (menú) | `ibeconomy.auction` |
| `/ah sell <precio> [cantidad] [moneda]` · `/ah bid <inicio> [moneda]` | | Publicar el objeto de tu mano · subasta con pujas | `ibeconomy.auction` |
| `/ah player <nombre>` · `/ah search <texto>` · `/ah my` · `/ah help` | | Lotes de un jugador · búsqueda · tus lotes · ayuda | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <jugador> [nota]` | `mail`, `parcels` | Buzón · enviar el objeto de tu mano | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Pedidos de compra: menú · crear · tuyos · buscar | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Bolsa con gráficos · comprar · vender | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Clanes: menú, crear, entrar, roles, banco, almacén, hogar, etiqueta, tops | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Chat del clan | `ibeconomy.clan` |
| `/ac <text>` | — | Mensaje al clan y sus aliados | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Mercado donante: objetos por rubíes | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | Vender por rubíes el objeto en mano | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | Top de muertes · top de tiempo | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Historial de precios de la subasta | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Buscar tienda en tu mapa · tus tiendas | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Tu límite y cofres · comprar cofre o vara | `ibeconomy.sellchest` |
| `/cmdprices` |  | Comandos de pago y sus precios | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Sitios de voto, tus votos · los mejores | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Metas con recompensa en tu mapa | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Colecciones de tu mapa: entregar objetos | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Contratos del servidor en tu mapa | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | Subasta en vivo: abrir, pujar | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Tus ingresos y gastos con barras | `ibeconomy.mystats` |
| `/quests` | `tasks` | Misiones diarias y semanales | `ibeconomy.quests` |
| `/path [mapa]` (1.5.7) | `newbie` | El camino del novato: pasos y premios | `ibeconomy.path` |
| `/moveitems [mapa]` (1.5.8) | `itemmove` | Trasladar objetos entre Anarquías | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | ventana de arenas; `/arena pvp-1` — directo a esta | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | salir de la arena | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | top de luchadores de la arena | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | lo mismo que `/arena`: ventana de arenas; `/pvp pvp-1` — directo a esta, `/pvp leave` — salir | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | duelos: la ventana o el reto directo | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | duelo con kit del servidor: las cosas propias se guardan y vuelven | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | duelo por dinero con cosas propias, ambos conservan el inventario | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | duelo a todo: la apuesta y todo el inventario del perdedor | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | aceptar el reto, rechazarlo | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | un admin prueba solo la arena de duelos: puntos y panel, sin apuestas; salir: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | si está en combate, protección de novato | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | apagar y encender su PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | eventos del mapa: qué hay ahora y cuándo el siguiente | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | iniciar o detener un evento | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | teletransporte al lugar, a unos 10 bloques de él | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | concurso en marcha y sus puntos | `ibeconomy.contest` |
| `/courier` (1.6.0) | | tomar un paquete | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | la lista de objetos de combate y sus recetas | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | dar un objeto a un jugador | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | la receta y cómo usar la trampa | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | dar la trampa a un jugador | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | recuperar una copia completa; cancelar | `ibeconomy.admin` |
| `/ibe restore mysql [nombre]` (1.6.0) | | recuperar los archivos de la copia en MySQL; sin nombre, la lista | `ibeconomy.admin` |
| `/pass` | `battlepass` | Pase de temporada | `ibeconomy.pass` |
| `/events` | `ecoevents` | Eventos económicos: en curso, horario, bonos | `ibeconomy.events` |
| `/ah <mapa>` · `/quests <mapa>` · `/pass <mapa>` | | Abrir la subasta, misiones, pase de ese mapa (también desde el hub) | |

</details>

<details>
<summary><b>Comandos de admins</b></summary>

| Comando | Qué hace |
|---|---|
| `/eco give\|take\|set <jugador> <cantidad> [moneda] [mapa]` | Cambiar un saldo. Añade `order:<id>` para tiendas de donaciones: el mismo pedido nunca se entrega dos veces |
| `/eco reset <jugador> [moneda] [mapa]` | Volver al saldo inicial |
| `/eco history <jugador> [pay\|bank\|shop\|earn\|game\|admin] [página] [moneda]` | Historial |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | Las últimas operaciones de **todos los jugadores**: por tiempo, de un tipo (`pay` `bank` `shop` `earn` `game` `admin` `other`), desde una suma. Un clic abre el historial del jugador |
| `/eco audit top [24h] [currency]` (1.6.2) | Quién recibió más dinero del servidor |
| `/rubies give\|take\|set <jugador> <cantidad>` | Lo mismo para una moneda extra |
| `/ibeconomy reload` | Recargar configuración, monedas y textos |
| `/ibeconomy info` · `currencies` · `groups` | Estado, lista de monedas, lista de mapas |
| `/ibeconomy network` | La red: qué servidores funcionan |
| `/ibeconomy reset <moneda> <mapa\|all> <cantidad> [--force]` | Wipe de una moneda en un mapa. Las monedas protegidas necesitan `--force` |
| `/ibeconomy startbalance <moneda> <mapa> <cantidad\|default>` | Saldo inicial de los jugadores nuevos en un mapa |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Importar saldos (CMI, XConomy y TNE desde su base SQLite) |
| `/ibeconomy import sqlite` | Pasar todo de `data.db` a MySQL |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Iniciar o detener un contrato o subasta; reiniciar logros |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Revisar ajustes; informe de economía; importar tiendas |
| `/ibeconomy hide\|unhide <jugador>` | Ocultar a un jugador del top |
| `/ibeconomy players` | Menú de admin: jugadores → saldos, clic para dar o quitar; «← Atrás» vuelve a la lista de jugadores; el botón de mapa elige dónde van los dólares (nunca al hub) |
| `/ibeconomy menu` (1.6.2) | Abrir el menú del mapa donde estás, igual que `/ibm` |
| `/ibeconomy update` | Buscar una nueva versión ahora mismo |
| `/ibeconomy welcome [jugador]` | Mostrar el saludo al entrar |
| `/ibeconomy backup` · `backups` · `restore <archivo>` | Copias de seguridad |
| `/ibeconomy freeze\|unfreeze <jugador>` · `frozen` | Protección: congelar el dinero de un jugador |
| `/ibeconomy confirm` · `cancel` | Confirmar o cancelar un wipe, importación o restauración |
| `/eco undo <n.º>` | Deshacer una operación (`#n.º` de `/eco history`); una transferencia vuelve al remitente. `/eco undo <jugador>` muestra sus últimas operaciones; las líneas de `/eco history` son clicables |
| `/eco stats [días]` | Estadísticas de la economía: totales, dinero creado y retirado por tipo |
| `/treasury` · `give <jugador> <cantidad> [moneda] [mapa]` · `take <cantidad> [moneda] [mapa]` · `add <cantidad> [moneda] [mapa]` | Tesoro del servidor |
| `/toprewards` | Premios del top: periodos, premios, tiempo restante |
| `/toprewards payout <periodo>` | Pagar los premios del top ahora y empezar un periodo nuevo |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | Etiqueta sobre un NPC, caja o estatua ya puestos |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Gestionar cualquier clan |
| `/privat` · `info` · `add\|remove <jugador>` · `list` · `view` · `menu` · `toggle` | Protecciones con bloques |
| `/privat repair` · `upgrade` · `shield <horas>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Protección: reparar, escudo, oculta, efectos, tienda |
| `/phome [n]` · `/privat home [n]` | Teletransporte a tu protección |
| `/privat give <jugador> <tipo> [cantidad]` · `delete` · `list <jugador>` · `cleanup [180] [map] [confirm]` | Admin: protecciones |
| `/lottery draw` | Sortear la lotería ahora |
| `/loan info <jugador>` · `forgive <jugador>` | Ver o perdonar el préstamo de un jugador |
| `/ibeconomy open <jugador> <acción>` | Abrir un menú a un jugador: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<juego>`, `command:...` y más (NPC de otros plugins, botones) |
| `/ibholo create [nombre] <plantilla> [argumento]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | Hologramas de 67 plantillas: tops, mina, meta, lotería, tesoro, evento, tablón, saldo personal, botones; animaciones, tamaño, fondo, acción al clic (también `/ibe holo`) |
| `/ibtrader create <id> [plantilla\|mob] [mapa]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | Comerciantes NPC: tienda por dinero, ventana de aldeano, empleados que abren menús |
| `/ibcase create <id> <template> [mapa]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Cajas: colocar en un bloque, dar llaves y tótems, añadir premios |
| `/slots create <id>` · `delete <id>` · `list` | Tragaperras: el bloque que miras se vuelve una máquina |
| `ibtopup <jugador> <cantidad> [id-pago]` | Recarga de donación desde la consola o la web; el mismo id de pago nunca se entrega dos veces |
| `/ibeconomy reset ...` (1.2.0) | Antes del reinicio: copia de todos los saldos y el top del mapa guardado como temporada |
| `/realty add <región> sale <precio> [moneda] [mundo]` · `add <región> rent <precio> <días> ...` · `remove\|free <región>` · `cleanup [180] [map] [confirm]` | Poner regiones de WorldGuard en el mercado, retirarlas, desalojar |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Minas que se rellenan |
| `/goal create <id> <cantidad> [nombre]` · `addcmd <id> <comando>` · `clearcmd` · `delete` · `reset <meta>` | Iniciar una meta desde el juego (game/goals.yml), añadir comandos, borrar, reiniciar |
| `/ah admin list [jugador]` · `/ah admin remove <id>` · `/ah admin clear <jugador>` | Lotes de la subasta: lista · retirar uno · retirar todos de un jugador |
| `/pass addxp <jugador> <xp>` | Dar XP del pase de temporada |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Asistente de configuración · editor |
| `/ibe search <palabra>` · `/ibe find` (1.5.7) | Buscar en los ajustes |
| `/path start\|stop [jugador]` (1.5.7) | Empezar el camino de nuevo o quitarlo |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Dar un cofre vendedor · una vara (0 — infinita) |
| `/vote test <player>` | Voto de prueba |
| `/autobalance` · `run` · `reset` | Autobalance: informe · calcular ya · volver al 100% |
| `/dupecheck` · `/dupecheck <player>` | Alertas de dupe · objetos valiosos de un jugador |

`/ibeconomy` también se puede escribir `/ibe` o `/ibeco`. Cada acción de admin se guarda en `admin-actions.log`.

</details>

<details>
<summary><b>Todos los permisos</b></summary>

| Permiso | Por defecto | Significado |
|---|---|---|
| `ibeconomy.balance` | todos | `/balance` |
| `ibeconomy.balance.others` | todos | Ver saldos ajenos |
| `ibeconomy.pay` | todos | `/pay` |
| `ibeconomy.baltop` | todos | `/baltop` |
| `ibeconomy.paytoggle` | todos | `/paytoggle` |
| `ibeconomy.banknote` | todos | `/withdraw` |
| `ibeconomy.bank` | todos | `/bank` |
| `ibeconomy.exchange` | todos | `/exchange` |
| `ibeconomy.payrequest` | todos | `/payrequest` |
| `ibeconomy.history` | todos | `/history` |
| `ibeconomy.account` | todos | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` y subcomandos de admin de los comandos de moneda |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` y todo lo anterior |
| `ibeconomy.protection.alerts` | op | Recibir avisos de protección |
| `ibeconomy.protection.bypass` | nadie | Nunca se congela automáticamente |
| `ibeconomy.bypass.tax` | nadie | Sin impuesto de transferencia |
| `ibeconomy.bypass.cooldown` | nadie | Sin espera entre transferencias |
| `ibeconomy.bypass.playtime` | op | Puede enviar dinero antes de `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | nadie | Nunca aparece en el top |
| `ibeconomy.banknote.personal` | todos | Cheques nominativos |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | todos | Comandos de jugador 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | todos | Comandos de jugador 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Ver y gestionar el tesoro |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | nadie | Sin impuesto a la riqueza |
| `ibeconomy.deathloss.exempt` | nadie | Sin pérdida de dinero al morir |
| `ibeconomy.bounty.exempt` | nadie | No se le puede poner recompensa |
| `ibeconomy.bypass.paylimit` | nadie | Sin límite diario de transferencias |
| `ibeconomy.daily.vip` · `daily.premium` | nadie | Multiplicadores de la recompensa diaria (`daily.multipliers`, se puede añadir cualquier permiso) |
| `ibeconomy.trade` | todos | `/trade` |
| `ibeconomy.sign.use` | todos | Usar carteles de tienda |
| `ibeconomy.sign.create.trade` | todos | Crear tu propio cartel `[Trade]` |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Crear carteles de servidor `[Buy]` y `[Sell]` |
| `ibeconomy.sign.create.sellall` | op | Crear carteles `[SellAll]` (vender todo con un clic) |
| `ibeconomy.sign.admin` | op | Abrir y romper cofres y carteles de tienda ajenos |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8: abrir comerciantes con botones de menú sin ir al NPC (`…remote.<tienda>` — una tienda) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | todos | Comerciar con comerciantes NPC |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | todos | Abrir cajas |
| `ibeconomy.casino` · `casino.<juego>` | todos | El menú del casino y cada juego (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`); el antiguo `ibeconomy.coinflip` sigue valiendo |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | nadie | Sin límite diario en el casino |
| `ibeconomy.jobs.vip` | nadie | Más trabajos a la vez |
| `ibeconomy.dupewatch.bypass` | nadie | La vigilancia de duplicados no lo revisa |
| `ibeconomy.update.notify` | op | Aviso al entrar de una nueva versión de IB Economy |
| `ibeconomy.topup` | nadie | `ibtopup` desde un jugador (solo con `donations.console-only: false`); la consola nunca lo necesita |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | todos | Comandos de jugador de 1.2.0 y ganancias |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | todos | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | todos | `/clan`, `/cc` — clanes y chat del clan |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — gestionar cualquier clan, leer los chats |
| `ibeconomy.dmarket` | todos | `/dmarket` — mercado donante |
| `ibeconomy.playertops` | todos | `/topkills`, `/toponline` — top de muertes y de tiempo jugado |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | todos | protecciones, `/phome` |
| `ibeconomy.privat.admin` | op | dar, borrar, abrir y romper cualquier protección |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | nadie | más protecciones: `privat.limit.5` — 5 por mapa |
| Cualquier permiso de `playtime-rewards.rewards.<nombre>.permission` (ejemplo `ibeconomy.reward.vip`) | nadie | Esa recompensa por tiempo de juego (con `mode: best` gana la mayor) |
| `ibeconomy.earn.vip` | nadie | Bonus al dinero por mobs y minerales (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | nadie | La protección contra multicuentas no lo comprueba |
| `ibeconomy.realty.unlimited` | nadie | Sin límite de regiones |
| `ibeconomy.referral.late` | nadie | `/referral` después de `claim-within-minutes` |
| `ibeconomy.auction` | todos | `/ah` y `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Cerrar pedidos de otros |
| `ibeconomy.findshop.teleport` | op | Teletransporte a una tienda desde `/findshop` |
| `ibeconomy.sellchest` | todos | Comprar y usar el cofre vendedor y la vara |
| `ibeconomy.sellwand.use` | operadores | Comprar y usar la vara de venta |
| `ibeconomy.sellchest.admin` | op | Dar, abrir y romper cualquier cofre vendedor |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | Todos los comandos gratis · un comando gratis |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Votos de prueba · autobalance · detección de dupes |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | todos | Comandos de 1.5.1 para jugadores |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Contratos, reiniciar logros, estadísticas ajenas |
| `ibeconomy.quests` | todos | `/quests` |
| `ibeconomy.path` | todos | `/path` |
| `ibeconomy.moveitems` | todos | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | nadie | `/moveitems`: sin límite diario, no lo tiene nadie |
| `ibeconomy.arena` | todos | arenas: entrar, salir, top |
| `ibeconomy.arena.bypass` | nadie | entrar en una arena cerrada sin la entrada |
| `ibeconomy.duel` | todos | duelos con apuesta |
| `ibeconomy.pvp` | todos | `/pvpmode`: combate y protección de novato |
| `ibeconomy.pvp.toggle` | nadie | `/pvpmode on` y `/pvpmode off`, hace falta también `toggle.enabled` |
| `ibeconomy.combat.bypass` | admins | los comandos funcionan en combate |
| `ibeconomy.mapevents` | todos | ventana de eventos |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` y `tp`, el botón de teletransporte en el chat |
| `ibeconomy.contest` | todos | ventana del concurso |
| `ibeconomy.courier` | todos | tomar paquetes |
| `ibeconomy.battleitems` | todos | fabricar, ver y usar objetos de combate |
| `ibeconomy.battleitems.admin` | admins | dar objetos de combate |
| `ibeconomy.trap` | todos | fabricar, ver y usar la trampa |
| `ibeconomy.trap.admin` | admins | dar la trampa |
| `ibeconomy.pass` | todos | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | todos | `/events` |

`ibeconomy.protection.alerts` (op) también recibe avisos de multicuentas; `ibeconomy.tax.exempt` también libra del impuesto sobre la renta.

Todos los permisos de administración de 1.1 están incluidos en `ibeconomy.admin`. Ejemplos para LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (desactivar un comando para jugadores), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Los jugadores normales no pueden cambiar saldos ajenos: todo comando que lo hace necesita `ibeconomy.eco` o `ibeconomy.admin`.

**Ocultar a los admins del top.** Da a un jugador o grupo `ibeconomy.top.exempt` y desaparecerá de todos los tops: `/baltop`, el menú del top, los placeholders del top y el panel web. Su dinero no se toca y sus propios comandos de saldo funcionan igual. Ejemplo para LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Si quitas el permiso (o lo pones en `false`), el jugador vuelve al top en cuanto entra o abre `/baltop`. Ojo: `*` también incluye este permiso, así que un owner con `*` queda oculto; para seguir en el top, ponlo de forma explícita: `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>Todos los placeholders</b></summary>

| Placeholder | Valor | Ejemplo |
|---|---|---|
| `%ibeco_balance%` | Moneda principal en el mapa actual | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<moneda>%` | Otra moneda, p. ej. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<moneda>_<mapa>%` | Saldo en un mapa concreto | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<moneda>_<n>_name%` · `_value` · `_value_formatted` | Puesto `n` del top | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<moneda>_position%` | Puesto del jugador | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<moneda>_symbol%` · `_name` · `_plural` | Nombres de la moneda | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Mapa actual | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<moneda>%` | Todo el dinero de una moneda en el servidor | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Si acepta transferencias | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<moneda>[_<mapa>]%` | Dinero del tesoro | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<periodo>_left%` | Tiempo hasta el pago de los premios del top (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Protecciones: cantidad, límite, raid ahora | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | La protección donde está el jugador | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Préstamo: deuda, tiempo restante, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Depósitos a plazo: cantidad y total | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Recompensa por el jugador | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Recompensa diaria | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Lotería | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banco del clan | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<moneda>]%` | Cuánto se puede enviar todavía hoy | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<moneda>%` | Dinero en cada mapa en una línea (sin `join-message.hide-maps`) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Jugadores en línea: total · cada mapa en una línea (sin `no-income-maps`) · en un mapa | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Ahorro en el banco | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<mapa>%` · `%ibeco_hof_<mapa>_<puesto>_name%` · `_value` | Temporadas: último número; top de la última temporada | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<mina>_reset%` · `%ibeco_mine_<mina>_left%` | Mina: tiempo hasta rellenar, % que queda | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | Ganado con mobs y minerales esta hora | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<meta>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Meta del servidor | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Invitados, contados | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | Todas las llaves virtuales / llaves físicas en el inventario / ambas; `_<plantilla>` al final — una caja: `%ibeco_case_keys_legendary%`. Cajas abiertas | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Seguro: tiempo restante, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Lo que debes a jugadores, lo que te deben | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Regiones propias, ofertas libres | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Casino, todos los juegos: rondas, victorias, derrotas, % de victorias, apostado, beneficio | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<juego>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Lo mismo para un juego | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<juego>_plays_left%` · `%ibeco_casino_loss_left%` | Partidas restantes hoy · cuánto más se puede perder hoy (`∞` — sin límite) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<juego\|all>_<n>_name%` · `_value` | Top del casino por beneficio | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<mapa\|all>_<n>_name%` · `_value` | Top de un mapa por beneficio (todos los juegos); `all` — todos los mapas | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Apuestas abiertas de cara o cruz, la mayor | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<mapa>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot: bote, jugadores, segundos al sorteo, tu probabilidad %; último ganador y bote | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<mapa>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: multiplicador, estado, jugadores, segundos al inicio; últimos resultados | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<mapa>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Ruleta: segundos al giro, jugadores; últimos números, último número y color | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | Tus lotes · tu límite | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Etiqueta en el estilo elegido; con un espacio detrás; sin colores | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Nombre, rol, nivel, miembros, en línea, XP, puesto, muertes y rubíes del clan | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | Guerras ganadas y perdidas, aliados, enemigo actual, marcador, potenciador, nivel y resistencia de la base, puntos | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | puesto 1 de un top: `level`, `money`, `kills`, `wins`; al final un mapa o `all` | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Tus lotes en el mercado donante · tu límite · lotes del mapa (con un mapa al final, ese; `all`, todos) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Tus muertes causadas y tiempo: `day`, `week`, `wipe`, `all` (al final puede ir un mapa) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | Un puesto del top: nombre o valor (al final puede ir un mapa) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Objetos en tu correo · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lotes en tu mapa · en todos los mapas | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Misiones hechas · dadas (día, semana) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Pase de temporada: nivel · último nivel · XP · temporada | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Evento económico: en curso · `true`/`false` · tiempo restante · siguiente · tiempo hasta él | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<mapa>%` · `%ibeco_auction_map_<mapa>%` · `%ibeco_quests_daily_done_<mapa>%` · `%ibeco_pass_level_<mapa>%` (también `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | Lo mismo para un mapa dado; el nombre del mapa | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Tus pedidos · pedidos del mapa · todos | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Precio de un objeto, cambio en un día, compra y venta | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Tus tiendas · vacías · todas | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Cofre vendedor: queda hoy, límite, vendido (también `_formatted`, `_short`), número de cofres | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votos · días seguidos · meta común: ahora, meta, faltan | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Precio de un comando · ingresos tras el autobalance, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Tus trabajos · nivel en un trabajo · `true` si lo tienes | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Tu potenciador, tiempo restante · el del servidor · multiplicador total | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Tiempo hasta poder tomar el kit · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | El próximo día con premio por racha | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Logros conseguidos y total; con un mapa al final, los de ese mapa | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | El título elegido | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | El primer contrato en curso: objeto, entregado, cantidad, porcentaje, tiempo, recompensa, tu parte (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Subasta en vivo: lote, puja, líder, tiempo, mapa, tiempo hasta la próxima | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Dinero del día, semana o mes: `in`, `out`, `net` (también `_formatted`, `_short`) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Fecha del próximo wipe programado y tiempo restante | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Los placeholders de dinero aceptan también `_formatted` y `_short` al final.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Mercado donante, top de muertes y tiempo, etiquetas (1.5.2)

<a id="donation-market"></a>
### Mercado donante: `/dmarket`

Los jugadores se venden objetos por la moneda donante (rubíes). La subasta `/ah` queda para el dinero del juego, los precios no se mezclan.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Solo precio fijo, sin pujas. Cada mapa tiene su mercado: los objetos no cruzan mapas. Lo comprado y lo no vendido espera en `/ibmail`. Los lotes en rubíes de la subasta pasan aquí solos. Para volver a vender por rubíes en la subasta: `donation-market.enabled: false` y `rubies` en `auction.currencies`.

**Los objetos iguales no se amontonan.** Cada objeto aparece una vez con el número de lotes y los precios por unidad. Un clic abre una ventana con todas las ofertas de ese objeto de distintos jugadores; Atrás vuelve a la misma página. `group-items: false` en `auction` o `donation-market` muestra todos los lotes mezclados, y un clic en un objeto repetido abre la misma ventana. El jugador puede cambiar su vista con un botón del menú.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="El mercado de donación: menú, holograma y botón" width="800"></a><br><sub>El mercado de donación: menú, holograma y botón</sub></p>

<a id="player-tops"></a>
### Top de muertes y top de tiempo jugado

Cada mapa cuenta lo suyo: hoy, esta semana, desde el último wipe y de siempre. Se cuenta desde que instalas 1.5.2.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

No cuentan: la misma víctima durante 30 minutos, jugadores con la misma IP, más de 5 minutos AFK, el hub. Todo se ajusta en `player-tops`.

**Todo el servidor.** Escribe `all` en vez de un mapa y el holograma une todos los mapas: las muertes y el tiempo de siempre no se borran con los wipes; el dinero es la suma actual de todos los mapas, y un mapa reiniciado sale de ella. El salón de la fama de todo el servidor cuenta cuántas veces un jugador fue 1.º, 2.º y 3.º en todas las temporadas de todos los mapas. Los premios siguen siendo por mapa. Placeholders: `server` en vez del mapa (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Hologramas de todo el servidor (all)](#holo-all)**

<a id="activity-rewards"></a>
### Premios de estos tops

Por el día (a medianoche), la semana (noche del domingo al lunes) y al final del wipe de un mapa: programado o con `/ibe reset`. Ganan los tres primeros; el holograma tablero muestra el primer premio y sigue la configuración.

```yaml
# plugins/IBEconomy/holograms/top-rewards.yml
top-rewards:
  activity:
    enabled: true
    day:
      currency: ""
      kills: [10000, 5000, 2500]
      online: [15000, 7500, 3500]
    week:
      currency: rubies
      kills: [40, 20, 10]
      online: [45, 25, 15]
    wipe:
      currency: rubies
      kills: [1000, 500, 250]
      online: [1500, 750, 350]
```

```
/ibholo create awards
/toprewards
/toprewards payout activity-day
```

**¿Actualizas desde una versión anterior?** Estos premios empiezan apagados, para que el plugin no regale rubíes sin ti. Revisa las cantidades, pon `top-rewards.activity.enabled: true` y usa `/ibe reload` (o `/ibe editor` → Funciones).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Tablero de premios, top de tiempo, salón de la fama, tops de clanes" width="800"></a><br><sub>Tablero de premios, top de tiempo, salón de la fama, tops de clanes</sub></p>

<a id="labels"></a>
### Etiquetas sobre NPC, cajas y estatuas

Cualquier etiqueta se puede cambiar u ocultar, incluso sobre un NPC puesto hace tiempo. Todo funciona sin ella. Nombres: `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # nada sobre el NPC
/ibtrader holo miner title                    # solo el nombre, con brillo y fondo (1.5.6)
/ibtrader holo miner name                     # la etiqueta normal del juego (un color)
/ibtrader holo miner height 0.5               # más arriba (con menos, más abajo)
/ibtrader holo miner scale 1.3                # más grande
/ibtrader holo miner background #A0103010     # fondo propio; none — sin fondo
/ibtrader holo miner text &6&lORE\n&7SELL ME  # texto propio, \n — línea nueva
/ibtrader holo miner default                  # aspecto normal otra vez
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

Todos a la vez: `all` en vez del nombre. Cajas y estatuas tienen los mismos ajustes (menos `name`): `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. En el editor de cajas hay un botón con un cartel. A los comerciantes les sirve también todo `/ibholo set`: `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### Barra de progreso

`▰▰▰▰▰▰▱▱▱▱ 60%` — Una para todo: misiones, logros, contratos, colecciones, pase, metas y hologramas. Símbolos, colores y largo están en `progress-bar`.

<a id="clan-system"></a>
## 53. Clanes (1.5.2 → 1.5.3)

Los jugadores se unen en clanes. Un clan es único para todo el servidor: miembros, roles, nivel y rubíes son comunes. El banco, el almacén y los hogares son de cada mapa, así que el dinero y los objetos nunca cambian de mapa.

Los clanes se activan o desactivan por completo: `clan-system.enabled` en `config.yml`, o `/ibe editor` → Funciones → Clanes. Todo lo demás (precios, roles, niveles, etiquetas, wipe) está en `clans/clans.yml`; después usa `/ibe reload`.

> [!NOTE]
> **¿Otro plugin de clanes en el servidor?** Con SimpleClans, UltimateClans, Towny, Factions, Lands y otros los clanes propios quedan apagados solos, y `/clanbank` funciona con ese plugin como antes. Para usar los propios igualmente: `clan-system.provider: own`.

### Cómo empezar

```
/clan create Wolves WOLF                # crear un clan: nombre y luego etiqueta corta
/clan list                              # buscar un clan y entrar
/clan invite Steve                      # invitar a un jugador
/clan accept                            # quién quiere entrar
/clan                                   # el menú: aquí está todo
/cc Hello!                              # un mensaje al clan; solo `/cc`: todos los mensajes van allí
/clan home · /clan sethome              # ir al hogar del clan / ponerlo
/clan transfer · leave · disband        # entregar el clan / salir / disolver
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="Menú del clan, almacén y banco" width="800"></a><br><sub>Menú del clan, almacén y banco</sub></p>

<a id="clan-first-steps"></a>
### Tu primer clan, paso a paso

1. Ve a un mapa de juego (no al hub) y escribe `/clan create Wolves WOLF`. Primero el nombre, después la etiqueta corta. Cuesta 10 000 $ de ese mapa.
2. Invita a un amigo: `/clan invite Steve`. Él escribe `/clan join Wolves`. Los demás os encuentran en `/clan list` y envían una solicitud, visible en `/clan` → Solicitudes.
3. Ingresa dinero en el banco: `/clan bank deposit 1000`. Se queda en este mapa.
4. Ponte donde quieras el hogar del clan y escribe `/clan sethome`. Ahora todos pueden usar `/clan home`.
5. Abre el almacén con `/clan chest` y mete objetos como en un cofre normal.
6. Ingresa rubíes con `/clan bank rubies 100` y elige un color en `/clan tag`. Listo, la etiqueta ya sirve para TAB y el chat.

<a id="clan-menu"></a>
### Todos los botones del menú `/clan`

| | |
|---|---|
| **Clan (icono de arriba)** | Líder, tu rol, nivel, XP y puesto en el top |
| **Miembros** | Quién está en el clan y conectado. El líder pulsa un jugador: cambiar el rol, hacer líder, expulsar |
| **Banco del clan** | Ingresar, retirar, cuota semanal, porcentaje de ingresos, registro |
| **Almacén del clan** | El cofre común de este mapa |
| **Hogar del clan** | Clic izquierdo: teletransporte. Derecho: ponerlo aquí. Con Shift: el segundo hogar |
| **Niveles del clan** | Qué da cada nivel y por qué se gana XP |
| **Etiqueta y adornos** | Estilo de etiqueta, icono, nuevo nombre, segundo hogar, todo por rubíes |
| **Tops de clanes** | Por nivel, dinero y muertes |
| **Chat del clan** | Cambia tu chat al clan y de vuelta, igual que `/cc` |
| **Solicitudes** | Clic izquierdo: quién quiere entrar. Derecho: invitar a un jugador |
| **Ajustes del clan** | Cómo se entra, descripción, daño entre miembros, roles y permisos, registro |
| **Base** | tierra protegida del clan en un mapa. [→](#clan-base) |
| **Tareas** | 3 tareas por semana para todo el clan. [→](#clan-tasks) |
| **Potenciadores** | más dinero para todos durante una hora. [→](#clan-boost) |
| **Alianzas** | hasta 3 clanes amigos y un chat común. [→](#clan-allies) |
| **Guerras** | una guerra con dinero en juego. [→](#clan-war) |

### Roles

| | Sublíder | Oficial | Miembro | Novato |
|---|:---:|:---:|:---:|:---:|
| Mover objetos del almacén | ✔ | ✔ | ✔ | — |
| Invitar y aceptar | ✔ | ✔ | — | — |
| Expulsar roles menores | ✔ | ✔ | — | — |
| Sacar dinero del banco | ✔ | ✔ | — | — |
| Poner el hogar del clan | ✔ | — | — | — |
| Ajustes del clan | ✔ | — | — | — |
| Cambiar roles menores | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

El líder puede renombrar roles y cambiar permisos y límites diarios de su clan: `/clan settings` → Roles. Un novato pasa a miembro en 3 días.

```
/clan role Steve officer
/clan kick Steve
```

### Niveles

| Nivel | XP necesaria | Miembros | Almacén | Tope del banco por mapa |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

La XP viene de misiones, muertes, ventas, minerales, mobs y tiempo de juego, como máximo 100 al día por jugador. Varios jugadores con una IP cuentan como uno. Un wipe nunca reinicia el nivel.

<a id="clan-bank"></a>
### Banco

El dinero se ingresa y se saca en el mapa donde estás. Cada rol tiene un límite diario y todo queda en el registro. Lo sacado cuenta para el límite de `/pay`.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

El líder puede poner una cuota semanal en un mapa y un porcentaje de las ganancias (0–10%). El porcentaje se ve antes de entrar.

### Rubíes del clan

Cualquier miembro puede ingresar rubíes, pero **nadie puede sacarlos**, ni el líder. Pagan estilos de etiqueta, el icono, un nombre nuevo y un segundo hogar. Si el clan se disuelve, el resto vuelve a quienes lo dieron.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Almacén

Un cofre común por mapa. Mientras uno mueve objetos, los demás solo miran, así nada se duplica. El registro muestra quién puso y sacó qué. No se admiten billetes ni llaves de cajas.

```
/clan chest
```

<a id="clan-privat"></a>
### Abrir tu privado al clan

Ponte en tu privado, abre su menú y pulsa el botón del clan. Se abre una tabla: arriba los roles del clan con los nombres de los jugadores, a la izquierda las acciones — puertas, cofres, construir. Verde es permitido, rojo prohibido; un clic lo cambia. Un clic en un rol cambia toda su columna, un clic en una acción toda la fila. Si los cofres están prohibidos, ese rol tampoco puede romperlos. Quien sale del clan pierde el acceso al instante. El privado sigue siendo tuyo. Funciona donde está tu bloque de privado, no en el hogar del clan.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Verde: permitido, rojo: prohibido, para cada rol por separado" width="480"></a><br><sub>Verde: permitido, rojo: prohibido, para cada rol por separado</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — solo puertas / también cofres / todo / cerrar

<a id="clan-tags"></a>
### Etiquetas del clan

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Estilos de etiqueta, icono del clan y el top en el chat" width="800"></a><br><sub>Estilos de etiqueta, icono del clan y el top en el chat</sub></p>

El líder elige el estilo en `/clan tag`. Un estilo comprado queda para siempre.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Simple | `&8[&f%tag%&8]` | 0 |
| `green` | Verde | `&8[&a%tag%&8]` | 0 |
| `blue` | Azul | `&8[&b%tag%&8]` | 0 |
| `red` | Rojo | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Amarillo | `&8[&e%tag%&8]` | 0 |
| `orange` | Naranja | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Rosa | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Morado | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Lima | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Azul oscuro | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Oro | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Fuego | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Océano | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Esmeralda | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Amatista | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Rubí | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Atardecer | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Caramelo | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Hielo | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Tóxico | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Plata | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Arcoíris (en movimiento) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Brillo (en movimiento) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Rojo (en movimiento) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lava (en movimiento) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Ola del mar (en movimiento) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Veneno (en movimiento) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Neón (en movimiento) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galaxia (en movimiento) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Tu propio estilo.** Abre `clans/clans.yml`, sección `tag-styles`, copia una línea, cambia id, `name`, `format` y `price`, luego `/ibe reload`. `%tag%` es la etiqueta.

`&a` y `&#FF8800`: un color; `{gradient:#FFE29A,#FFB300}`: de un color a otro; `{wave:#FF5A5A,#38BDF8}`: el color se mueve (en TAB y hologramas). En el chat una línea enviada no se mueve, pero cada mensaje nuevo sale con otros colores.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**Placeholders para TAB, chat y hologramas**

| | |
|---|---|
| `%ibeco_clan_tag%` | la etiqueta en el estilo elegido, vacía sin clan |
| `%ibeco_clan_tag_%` | la etiqueta con un espacio detrás: ponla justo antes del nick |
| `%ibeco_clan_tag_plain%` | la etiqueta sin colores |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | nombre del clan y rol del jugador |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | nivel, XP, puesto entre clanes |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | miembros, en línea, jugadores muertos |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | banco del mapa donde está el jugador; rubíes del clan |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | puesto 1 de un top: `level`, `money`, `kills`; al final un mapa o `all` |

<a id="clan-tab-chat"></a>
### Etiqueta en TAB y en el chat, paso a paso

1. Instala PlaceholderAPI. No hay que descargar nada más: IB Economy añade sus placeholders por sí mismo.
2. **TAB:** abre `plugins/TAB/groups.yml`, escribe las líneas de abajo y ejecuta `/tab reload`. Si tus rangos tienen prefijos de LuckPerms, deja los dos: primero el rango, después el clan.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI:** abre `plugins/CMI/Settings/Chat.yml`. Pon `%ibeco_clan_tag_%` justo antes de `{displayName}` en `GeneralFormat` y en cada línea de `GroupFormat`, y ejecuta `/cmi reload`. Añade solo la etiqueta, el resto de tu línea no cambia:

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   Si la etiqueta está solo en `GeneralFormat`, los jugadores de los grupos de `GroupFormat` no la tendrán. Es el error más común.
4. **Sin plugin de chat:** pon `tag.in-chat: true` en `clans/clans.yml` y ejecuta `/ibe reload`. Con CMI u otro plugin de chat deja `false`, o la etiqueta puede salir dos veces.
5. **Comprobar:** `/papi parse me %ibeco_clan_tag_%` debe mostrar tu etiqueta. Sin clan queda vacío, sin espacio de más.

### Tops de clanes

Por nivel, banco y muertes. `all` en vez de un mapa: todo el servidor.

```
/clan top level
/clan top money anarchy
/clan top kills all
/clan top wins all
/ibholo create clans-top
/ibholo create clans-money anarchy
/ibholo create clans-kills all
/ibholo create button clan
```

### Qué hace un wipe

El wipe de un mapa (`/ibe reset` o programado) vacía el banco, el almacén y los hogares del clan en ese mapa. Queda una copia del almacén en `backups/clans`. El clan, el nivel, los rubíes y las compras se conservan, y otros mapas no se tocan. Todo se ajusta en `wipe`.

<a id="clan-153"></a>
### Base, tareas, guerras y alianzas (1.5.3)

Todo se abre desde `/clan`, segunda fila de botones. Cada parte tiene su interruptor: `/ibe editor` → Funciones → «Clanes: …» o `clan-system.<parte>.enabled` en `clans/clan-system.yml`. Precios y tiempos están en `clans/clans.yml`.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Menú del clan, roles, tareas de la semana y potenciadores" width="800"></a><br><sub>Menú del clan, roles, tareas de la semana y potenciadores</sub></p>

| | | |
|---|---|---|
| **Base** | `/clan base` | tierra protegida del clan en un mapa |
| **Tareas** | `/clan tasks` | 3 tareas por semana para todo el clan |
| **Potenciadores** | `/clan boost` | más dinero para todos durante una hora |
| **Salarios y primas** | `/clan salary` · `/clan bonus 500` | pagos desde el banco del clan |
| **Alianzas** | `/clan ally FOX` · `/ac Hi!` | hasta 3 clanes amigos y un chat común |
| **Guerras** | `/clan war FOX 20000` | una guerra con dinero en juego |
| **Puntos de captura** | `/clanadmin point create` | mantén un lugar y gana para el clan |
| **Salón de la fama de clanes** | `/clan fame` | los mejores clanes de temporadas pasadas |

<a id="clan-windows"></a>
### Ventanas de entrada en Minecraft 1.21.6+

En 1.21.6+ (servidor y cliente) las cantidades y los nombres se escriben en una ventana de Minecraft y no en el chat. El valor actual ya está en el campo, **Atrás** vuelve al menú del clan.

| | |
|---|---|
| **Se abre una ventana para** | crear y renombrar el clan (nombre y etiqueta a la vez), descripción, nombre y límite diario de un rol, ingresar, retirar, cuota, porcentaje, rubíes, salario, bono, apuesta de guerra |
| **Siempre un cofre, con cualquier ajuste** | menú del clan, almacén, etiquetas, permisos de los roles, base, tareas, potenciadores, tops, elegir jugador o clan |

En versiones antiguas, en Bedrock y con un cliente antiguo todo sigue igual: cofre y chat. Para escribir siempre en el chat, ponlo en `interface/menu.yml` y ejecuta `/ibe reload`:

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### La base: el Corazón del clan

El Corazón es un bloque de magnetita con tierra protegida alrededor, del fondo al cielo. Un clan puede tener una base en cada mapa. Hace falta WorldGuard 7.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="El Corazón con su texto, compra de la base y el escudo" width="800"></a><br><sub>El Corazón con su texto, compra de la base y el escudo</sub></p>

1. Reunid 250 000 $ en el banco de este mapa: `/clan bank deposit 250000`. El dinero de otro mapa no cuenta.
2. Ponte en suelo llano donde irá el Corazón. No debe haber regiones ajenas en 15 bloques.
3. Escribe `/clan base`, pulsa «Colocar el Corazón aquí» y confirma. Solo pueden el líder y los suplentes.
4. Listo: los extraños no construyen ni abren cofres. Si el clan no tenía casa, también queda aquí.

| Nivel | Tierra | Precio | Mantenimiento diario | Resistencia |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Mantenimiento**: se cobra del banco una vez al día. Si está vacío, la protección dura 7 días más y el clan recibe avisos. Después la tierra queda abierta hasta que haya dinero.
- **Asaltos**: solo en los mapas de `raid-maps` (Anarquía por defecto). TNT, creepers, cristales y withers a menos de 4 bloques quitan 1 punto al Corazón. Si nadie del clan está conectado, medio punto. En otros mapas la base es indestructible. Allí no aparecen los botones de escudo y reparación. Los mapas `anarchy1`, `anarchy2` se reconocen por la palabra. [→](#several-anarchies)
- **Reparar** cuesta 10 000 $ y devuelve toda la resistencia. No se puede durante un asalto.
- **Escudo**: 5 000 $ por hora. Las explosiones no hacen nada y un muro impide entrar a los extraños; cerca de él se ven partículas. Por defecto el clan tiene 12 horas de escudo al día y puede tomarlas por partes. [Dos modos y ejemplos](#clan-shield)
- **Corazón destruido**: la tierra deja de estar protegida y no se puede poner otra base en este mapa durante 24 horas. Las construcciones quedan.
- **Quién puede qué**: el botón abre una tabla de roles × puertas, cofres, construir. Verde permitido, rojo prohibido. También hay botones de PvP, entrada solo para el clan y derechos de aliados. La entrada solo para el clan funciona en mapas pacíficos; en los de asaltos entra cualquiera. Allí el PvP está siempre activo, para que el clan pueda defenderse.
- **Texto animado** sobre la base: 150 rubíes del clan, una sola vez en `/clan tag`.

<a id="clan-shield"></a>
**El rótulo sobre la base** (1.5.6). Abre el menú con un clic en el Corazón o `/clan base`; la fila de abajo configura el rótulo. Solo la ven quienes pueden gestionar la base.

1. Haz clic en el cartel: pasa por las líneas, «Línea 2 de 4». Clic derecho — atrás.
2. El tinte de al lado muestra u oculta esa línea.
3. El tinte magenta cambia su estilo: normal, blanco o 13 con brillo.
4. La esmeralda añade una línea propia: escribe el texto en el chat. El libro lo cambia, Shift+clic derecho borra la línea.
5. La brújula gira el rótulo: al jugador, al norte, sur, este u oeste. El mapa de la derecha muestra el texto por ambos lados: también se lee bien desde atrás.

La primera línea, la etiqueta y el nombre, siempre se ve. Solo se pueden apagar sus colores en movimiento, si el clan los compró. Los límites los pone el admin en `clans/clans.yml` → `base.label`: `own-lines` (cuántas líneas propias), `line-length` (longitud), `can-hide` (qué se puede ocultar), `styles` (estilos), `can-turn`.

### Escudo: por partes o estricto

El escudo se compra en `/clan base` con dinero del banco: clic izquierdo 1 hora, derecho 6, Shift+clic todo lo que queda. No se puede durante un asalto. El admin elige el modo en `clans/clans.yml`:

| | `mode: parts` — Por partes | `mode: strict` — Estricto |
|---|---|---|
| Cuánto | 12 horas al día en cualquier parte: ahora 1 hora, luego 6 | una compra, hasta 12 horas |
| Alargar un escudo activo | sí, mientras queden horas | no |
| Cuándo se puede comprar de nuevo | 24 horas tras la primera compra vuelven a ser 12 horas | tras una pausa de 24 horas desde el final del escudo |
| Escudo más largo sin pausa | 12 horas, luego al menos 3 horas de pausa | 12 horas, luego al menos 3 horas de pausa |

La pausa de 3 horas evita un escudo de 24 horas entre dos días: 12 horas antes de medianoche y otras 12 justo después.

**Ajustes listos.** Por defecto, 12 horas al día por partes:

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 horas de escudo, 8 de pausa y otra vez 12:

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Luego `/ibe reload`. `refill-hours` solo vale en `parts`, `cooldown-hours` solo en `strict`, `min-pause-hours` en ambos.

<a id="clan-tasks"></a>
### Tareas

Cada lunes hay 3 tareas nuevas en cada mapa: vender, minar, matar mobs, hacer misiones, jugar juntos y más. El progreso es común: cuenta todo lo que hacen los miembros en este mapa. El premio va al banco de este mapa y el clan gana XP. La lista y los premios: `tasks.list`.

<a id="clan-own-tasks"></a>
**Tareas propias.** Abre `clans/clans.yml`, sección `tasks`. Hay ocho tareas listas: cámbialas, bórralas o añade tu línea y luego `/ibe reload`. Cada lunes el plugin elige `per-week` tareas de la lista para cada mapa.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` es lo que hace todo el clan junto, `money` va al banco de ese mapa, `xp` al clan. `maps` es opcional: sin él la tarea puede salir en cualquier mapa.

| `type` | Qué debe hacer el clan (`amount: 100`) |
|---|---|
| `sell-money` | Vender por 100 |
| `sell-items` | Vender objetos: 100 |
| `mine` | Minar menas: 100 |
| `kill` | Matar mobs: 100 |
| `player-kill` | Matar jugadores: 100 |
| `quest` | Completar misiones: 100 |
| `online` | Minutos de juego en total: 100 |
| `case-open` | Abrir cajas: 100 |
| `auction-sell` | Vender en la subasta: 100 |
| `auction-buy` | Comprar en la subasta: 100 |
| `casino-play` | Jugar en el casino: 100 |
| `daily` | Recoger premios diarios: 100 |

<a id="clan-boost"></a>
### Potenciadores

Todos los miembros ganan más en este mapa: mobs, menas, `/sell` y trabajos. Se suma al `/booster` normal. Con dinero del banco compran el líder y los suplentes; con rubíes, solo el líder.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 rubíes |

<a id="clan-salary"></a>
### Salarios y primas

El líder pone un salario a cada rol: `/clan bank` → Salarios. Se paga cada 7 días del banco de este mapa. Quien lleva 7 días sin jugar no cobra. Si falta dinero, el plugin lo intenta al día siguiente.

```
/clan salary                            # menú de salarios
/clan salary officer 5000               # los oficiales cobran 5 000 $ cada uno; 0 lo quita
/clan bonus 500                         # 500 $ a cada miembro ahora mismo
```

<a id="clan-allies"></a>
### Alianzas

Los aliados no se hacen daño y hablan en `/ac`. El líder puede dejarles entrar en la base: puertas, cofres o todo. Hasta 3 aliados; ambos clanes deben aceptar.

```
/clan ally FOX                          # proponer alianza; el otro clan escribe lo mismo con tu etiqueta
/clan unally FOX                        # romper la alianza
/ac Hi!                                 # mensaje a tu clan y a todos los aliados
```

<a id="clan-war"></a>
### Guerras

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Guerras, alianzas, top y salón de la fama" width="800"></a><br><sub>Guerras, alianzas, top y salón de la fama</sub></p>

1. Ve a Anarquía y desafía a un clan: `/clan war FOX 20000`. 20 000 $ es la apuesta y debe estar en el banco de este mapa.
2. El otro clan tiene 24 horas para aceptar o rechazar en `/clan war`. Después ambas apuestas quedan congeladas y nadie puede sacarlas.
3. 24 horas de preparación y 3 días de combate. Un enemigo abatido es 1 punto, pero la misma víctima cuenta una vez cada 10 minutos. Solo cuentan quienes estaban en los clanes al aceptar.
4. Quien llegue antes a 50 puntos, o tenga más al final, se lleva ambas apuestas menos el 5% de impuesto. En empate el dinero vuelve.

```
/clan war                               # guerras y desafíos actuales
/clan war FOX 20000                     # desafiar al clan FOX, apuesta 20 000 $
/clan war surrender                     # rendirse, el enemigo se lleva ambas apuestas
```

No se puede desafiar a un clan de menos de 3 días. La siguiente guerra con el mismo clan es posible tras 3 días. Si el mapa se reinicia, las apuestas vuelven.

<a id="clan-points"></a>
### Puntos de captura

Un admin coloca un punto en Anarquía. Un clan pasa 5 minutos en el círculo y lo toma. Mientras sea suyo y haya alguien del clan conectado, el banco recibe 1 000 $ por hora. Con dos clanes en el círculo, la captura se detiene.

```
/clanadmin point create Center 6        # ponte en el centro; 6 es el radio en bloques
/clanadmin point list
/clanadmin point delete Center
```

Permiso: `ibeconomy.clan.admin`. Un clan puede tener 1 punto (`points.per-clan`).

<a id="clan-fame"></a>
### Salón de la fama de clanes

Cuando acaba la temporada de un mapa (reinicio), los tres clanes más ricos quedan aquí para siempre y reciben dinero en su nuevo banco: 50 000, 25 000 y 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Hologramas clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Hologramas <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Carteles y estatuas de líderes

**Cartel:** escribe `[Clan]` en la primera línea. Mostrará la etiqueta, el nombre, el nivel y el líder de tu clan.

**Estatuas:** `/ibstatue podium clans clans` coloca tres: los líderes de los 3 mejores clanes. En lugar del último `clans`: `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### Qué puedes cambiar en `clans/clans.yml`

| | | |
|---|---|---|
| `create.price` | `10000` | precio de un clan nuevo (0 es gratis) |
| `rejoin-hours` | `24` | horas hasta que quien salió puede entrar en otro clan |
| `novice-days` | `3` | días hasta que un novato pasa a miembro |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | cuánto puede retirar un rol del banco al día |
| `levels` | `6` | XP, plazas, casillas del almacén y tope del banco de cada nivel |
| `xp.daily-limit-per-player` | `100` | cuánta XP aporta como máximo un jugador al día |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | la cuota semanal y el porcentaje más altos que puede poner un líder |
| `friendly-fire.protect` | `true` | `true`: los miembros no se hacen daño entre sí |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | precios en rubíes: nuevo nombre, icono, segundo hogar |

`/ibe reload`

<a id="clan-help"></a>
### Si algo no funciona

| | |
|---|---|
| El almacén es «Solo ver» | Estás en creativo, tu rol solo puede mirar u otro miembro lo tiene abierto ahora |
| La etiqueta está en TAB pero no en el chat | Añádela a cada línea de `GroupFormat`, ver arriba |
| En el chat sale el texto `%ibeco_clan_tag_%` | PlaceholderAPI no está instalado |
| La etiqueta animada no se mueve en el chat | Minecraft es así: una línea enviada no cambia. Se mueve en TAB, menús y hologramas |
| «Ponte en tu privado» | Ponte donde está tu bloque de privado. El hogar del clan es solo un punto de teletransporte |

### Para administradores

`/clanadmin` funciona con cualquier clan: ver banco, almacén y registro, renombrar, cambiar el líder, congelar (no se puede sacar nada), borrar.

```
/clanadmin list
/clanadmin info WOLF
/clanadmin vault WOLF anarchy
/clanadmin bank WOLF add 1000 anarchy
/clanadmin rename WOLF Wolves WLF
/clanadmin leader WOLF Steve
/clanadmin xp WOLF 500
/clanadmin freeze WOLF
/clanadmin delete WOLF
/clanadmin spy
/clanadmin base WOLF
/clanadmin base WOLF remove anarchy
```

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — datos de clanes; edita solo `clans.yml`.

---

<a id="all-holograms"></a>
## 54. Todos los hologramas y sus comandos

Copia el comando, ponte donde quieras el holograma y envíalo. Hace falta `ibeconomy.holo`. En el juego: `/ibholo templates`.

**Cómo elegir el mapa.** Un ejemplo para todos, el top de muertes:

```
/ibholo create kills-top                # estás en el propio mapa: muestra ese mapa
/ibholo create kills-top anarchy        # estás en el hub: añade el nombre del mapa al final
/ibholo create kills-top all            # todo el servidor a la vez, todos estos hologramas están abajo
```

**[→ Hologramas de todo el servidor (all)](#holo-all)**

Cambia las palabras en `<...>` por las tuyas.

| Comando | Qué muestra |
|---|---|
| `/ibholo create top` | los más ricos (clic — menú del top) |
| `/ibholo create week` | los que más ganaron esta semana |
| `/ibholo create day` | los que más ganaron hoy |
| `/ibholo create tops` | pasa por el top histórico, semanal y diario |
| `/ibholo create mine <nombre de la mina>` | una mina: mineral restante, temporizador de recarga |
| `/ibholo create goal <id de la meta>` | una meta del servidor: barra, reunido y restante |
| `/ibholo create lottery` | bote de la lotería y temporizador del sorteo (clic — comprar boleto) |
| `/ibholo create casino` | mejores ganadores del casino (clic — menú del casino) |
| `/ibholo create coinflip` | apuestas abiertas de cara o cruz y la mayor (clic — tablero) |
| `/ibholo create jackpot` | bote del jackpot, jugadores y temporizador de un mapa (clic — unirse) |
| `/ibholo create crash` | multiplicador actual de crash y últimos resultados (clic — jugar) |
| `/ibholo create roulette` | temporizador de la ruleta y últimos colores (clic — apostar) |
| `/ibholo create toprewards` | premios del top semanal y mensual, tiempo hasta el pago |
| `/ibholo create halloffame` | top 3 de la última temporada de un mapa |
| `/ibholo create clans-top` | clanes por nivel, todo el servidor (clic: top de clanes) |
| `/ibholo create clans-money` | los clanes más ricos de un mapa o del servidor (all) |
| `/ibholo create clans-kills` | clanes por muertes en un mapa o en el servidor (all) |
| `/ibholo create clans-wins` | clanes por guerras ganadas, mapa o servidor (all) |
| `/ibholo create clans-fame` | los tres mejores clanes de la última temporada |
| `/ibholo create clan-wars` | guerras en curso con marcador y tiempo |
| `/ibholo create arena-top` (1.6.0) | mejores luchadores: páginas del día, la semana y de siempre |
| `/ibholo create arena-top-day` (1.6.0) | mejores luchadores del día; igual `arena-top-week`, `arena-top-all` |
| `/ibholo create duels-top` (1.6.0) | mejores duelistas: páginas; también `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | entrada a la arena: cuántos luchadores, clic — `/arena` |
| `/ibholo create map-events` (1.6.0) | todos los eventos del mapa y cuándo el siguiente |
| `/ibholo create airdrop` (1.6.0) | airdrop: dónde y cuándo |
| `/ibholo create secret-trader` (1.6.0) | comerciante secreto: aquí o en cuánto tiempo |
| `/ibholo create contest` (1.6.0) | concurso: tiempo y los tres primeros |
| `/ibholo create boss` (1.6.0) | jefe: salud y daño |
| `/ibholo create courier` (1.6.0) | mensajero: clic — tomar un paquete |
| `/ibholo create halloffame-server` | salón de la fama de todo el servidor: más veces 1.º, 2.º, 3.º |
| `/ibholo create bounties` | las recompensas más altas |
| `/ibholo create treasury` | dinero en el tesoro del servidor |
| `/ibholo create economy` | economía del mapa: todo el dinero, el más rico, ganado hoy |
| `/ibholo create exchange` | tasas de cambio |
| `/ibholo create realty` | casas en venta (clic — elegir casa) |
| `/ibholo create event <fecha y hora> <título>` | cuenta atrás para un evento |
| `/ibholo create info <título>` | un tablón con tus propias líneas |
| `/ibholo create balance` | tu dinero en cada mapa y en el banco — *personal: cada jugador ve sus cifras* |
| `/ibholo create daily` | tu racha de recompensa diaria (clic — reclamar) — *personal: cada jugador ve sus cifras* |
| `/ibholo create welcome` | un saludo con el nombre y el dinero del jugador — *personal: cada jugador ve sus cifras* |
| `/ibholo create shop` | la tienda de donaciones (con mapa — la tienda de ese mapa) |
| `/ibholo create shop-vip` | la tienda VIP de shops/shop.yml (clic — shop:vip) |
| `/ibholo create shop-legend` | la tienda Legend de shops/shop.yml (clic — shop:legend) |
| `/ibholo create shop-mixed` | la tienda para todos de shops/shop.yml, algunos artículos para rangos (clic — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | objetos de combate: precios y recetas (clic — shop:battle) |
| `/ibholo create auction` | la subasta (con mapa — la de ese mapa, incluso en el hub; clic — /ah) — *personal: cada jugador ve sus cifras* |
| `/ibholo create quests` | misiones del mapa del jugador o del mapa indicado (clic — /quests) — *personal: cada jugador ve sus cifras* |
| `/ibholo create pass` | pase de temporada del mapa del jugador o del indicado (clic — /pass) — *personal: cada jugador ve sus cifras* |
| `/ibholo create quests-top` | los mejores del mapa en misiones este mes (con mapa — ese mapa; clic — sus misiones) |
| `/ibholo create auction-top` | los mejores vendedores de la subasta del mapa este mes (con mapa — ese mapa; clic — su subasta) |
| `/ibholo create eco-event` | el evento económico actual o el siguiente (clic — lista de eventos) |
| `/ibholo create kills-top` | top de muertes del mapa: siempre, semana, día (en el hub indica un mapa) |
| `/ibholo create kills-top-day` (1.5.7) | top de muertes del mapa solo de hoy, sin cambiar |
| `/ibholo create kills-top-week` (1.5.7) | top de muertes del mapa solo de esta semana, sin cambiar |
| `/ibholo create kills-top-all` (1.5.7) | top de muertes del mapa solo de siempre, sin cambiar |
| `/ibholo create online-top` | top de tiempo del mapa: siempre, semana, día (en el hub indica un mapa) |
| `/ibholo create sawmill` (1.5.6) | un aserradero: cada uno ve su nivel, árboles talados y ganancias |
| `/ibholo create mine-level dig` (1.5.6) | una mina con el nivel del jugador (`dig` — nombre de la mina) |
| `/ibholo create rtp` (1.5.6) | un cartel para una zona RTP: foso, portal |
| `/ibholo create online-top-day` (1.5.6) | top de tiempo del mapa solo de hoy, sin cambiar |
| `/ibholo create online-top-week` (1.5.6) | top de tiempo del mapa solo de esta semana, sin cambiar |
| `/ibholo create online-top-all` (1.5.6) | top de tiempo del mapa solo de siempre, sin cambiar |
| `/ibholo create awards` | tablero de premios: día, semana, fin del wipe (sin clic) |
| `/ibholo create dmarket` | mercado donante: cuántos lotes (clic: /dmarket) |
| `/ibholo create market` | precios de la bolsa con flechas; en el hub indica un mapa (clic — /market) — *personal: cada jugador ve sus cifras* |
| `/ibholo create orders` | los pedidos más valiosos del mapa; en el hub indica un mapa (clic — /orders) — *personal: cada jugador ve sus cifras* |
| `/ibholo create contracts` | contratos del servidor en un mapa: qué entregar y cuánto va (clic: /contracts) — *personal: cada jugador ve sus cifras* |
| `/ibholo create achievements` | quién tiene más logros en un mapa (clic: /achievements) — *personal: cada jugador ve sus cifras* |
| `/ibholo create liveauction` | la subasta en vivo: lote, puja y tiempo restante (clic: pujar) — *personal: cada jugador ve sus cifras* |
| `/ibholo create custom` | holograma propio: /ibholo text <nombre> title\|add, cualquier color y animación |
| `/ibholo create world-survival` | cartel sobre el portal de Supervivencia (verde) |
| `/ibholo create world-anarchy` | cartel sobre el portal de Anarquía (rojo) |
| `/ibholo create world-hub` | cartel del hub: saludo, jugadores por mapa (personal) |

Las plantillas `shop-<nombre>` aparecen solas para cada tienda con nombre de `shops/shop.yml`.

<a id="holo-all"></a>
### Hologramas de todo el servidor (all)

Escribe `all` en lugar del nombre del mapa y el holograma une todos los mapas. Estos son todos los que pueden hacerlo:

**Dinero**

```
/ibholo create top all                  # los más ricos: suma del dinero en todos los mapas
/ibholo create week all                 # quién ganó más esta semana
/ibholo create day all                  # quién ganó más hoy
/ibholo create tops all                 # pasa páginas: siempre, semana, día
/ibholo create top rubies               # los rubíes ya son comunes a todo el servidor, no hace falta all
```

**Muertes y tiempo de juego**

```
/ibholo create kills-top all            # muertes: siempre, semana, día
/ibholo create online-top all           # tiempo de juego: siempre, semana, día
/ibholo create online-top-week anarchy  # tiempo de un solo periodo: hoy, semana, siempre (online-top-day, online-top-week, online-top-all)
```

**Salón de la fama**

```
/ibholo create halloffame all           # quién fue más veces 1.º, 2.º y 3.º en todas las temporadas
```

**Clanes**

```
/ibholo create clans-top                # clanes por nivel, siempre todo el servidor, no hace falta all
/ibholo create clans-money all          # los clanes más ricos
/ibholo create clans-kills all          # clanes por muertes
/ibholo create clans-wins all           # clanes por guerras ganadas
/ibholo create clans-fame all           # los mejores clanes de la última temporada terminada, en cualquier mapa
/ibholo create clan-wars all            # guerras en curso en todos los mapas
```

Los demás hologramas (tesoro, lotería, mina, misiones, subasta, mercado) pertenecen a un mapa: ponles el nombre del mapa, no `all`.

### Botones

Un botón abre un menú. Al final puede ir un mapa, por ejemplo `/ibholo create button auction:anarchy`.

| Comando | Abre |
|---|---|
| `/ibholo create button bank` | Banco |
| `/ibholo create button top` | Top de jugadores |
| `/ibholo create button history` | Historial |
| `/ibholo create button shop` | Tienda de donación |
| `/ibholo create button pay` | Enviar dinero |
| `/ibholo create button daily` | Recompensa diaria |
| `/ibholo create button lottery` | Lotería |
| `/ibholo create button goals` | Metas del servidor |
| `/ibholo create button realty` | Inmuebles |
| `/ibholo create button privat-shop` | Bloques de protección |
| `/ibholo create button exchange` | Cambio |
| `/ibholo create button toprewards` | Premios del top |
| `/ibholo create button bounty` | Recompensas |
| `/ibholo create button sell` | Vender todo |
| `/ibholo create button halloffame` | Salón de la fama |
| `/ibholo create button mapmoney` | Dinero entre mapas |
| `/ibholo create button account` | Cuentas compartidas |
| `/ibholo create button insurance` | Seguro |
| `/ibholo create button referral` | Invitar a un amigo |
| `/ibholo create button auction` | Subasta |
| `/ibholo create button mail` | Correo |
| `/ibholo create button quests` | Misiones |
| `/ibholo create button pass` | Pase de temporada |
| `/ibholo create button events` | Eventos económicos |
| `/ibholo create button menu` | Menú principal |
| `/ibholo create button deposits` | Depósitos a plazo |
| `/ibholo create button boosters` | Potenciadores |
| `/ibholo create button jobs` | Trabajos |
| `/ibholo create button orders` | Pedidos |
| `/ibholo create button market` | Bolsa |
| `/ibholo create button dmarket` | Mercado donante |
| `/ibholo create button findshop` | Buscar tiendas |
| `/ibholo create button myshops` | Mis tiendas |
| `/ibholo create button vote` | Votos |
| `/ibholo create button sellchest` | Cofre vendedor |
| `/ibholo create button achievements` | Logros |
| `/ibholo create button collections` | Colecciones |
| `/ibholo create button contracts` | Contratos |
| `/ibholo create button liveauction` | Subasta en vivo |
| `/ibholo create button mystats` | Mis estadísticas |
| `/ibholo create button topkills` | Top de muertes |
| `/ibholo create button toponline` | Top de tiempo jugado |
| `/ibholo create button clan` | Clan |
| `/ibholo create button clantop` | Top de clanes |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | caja, juego de casino, tienda NPC, menú propio, cualquier comando |

### Mover, cambiar, quitar

```
/ibholo list                            # los nombres de todos los hologramas
/ibholo menu                            # la misma lista en ventana: ir, mover, borrar
/ibholo move kills-top-1                # moverlo a donde estás
/ibholo delete kills-top-1              # quitarlo
/ibholo text kills-top-1 title &6TOP    # título propio
/ibholo set kills-top-1 map anarchy     # cambiar el mapa
/ibholo text kills-top-1 clear          # volver al aspecto de la plantilla
```

---

<a id="command-examples"></a>
## 55. Todos los comandos con ejemplos

Copia un comando y cambia el nombre y los números. Los comandos de administrador necesitan OP o el permiso de la sección siguiente.

<a id="player-commands"></a>
### Comandos para jugadores

**No hay que dar nada a nadie:** todos estos comandos funcionan enseguida para cualquier jugador. Si una función está apagada en `config.yml`, su comando tampoco existe.

**Dinero**

```
/balance                      # cuánto dinero tienes
/balance Steve                # cuánto tiene otro jugador
/pay Steve 100                # enviar 100
/pay Steve 10 rubies          # enviar otra moneda
/pay                          # elegir un jugador en un menú
/payrequest Steve 500         # pedir dinero a un jugador
/paytoggle                    # bloquear o permitir transferencias hacia ti
/history                      # de dónde vino y adónde fue tu dinero
/mystats week                 # ingresos y gastos de una semana
/baltop anarchy               # los más ricos de un mapa
/withdraw 1000                # convertir dinero en un billete
/coins withdraw 100           # convertir dinero en monedas
/exchange rubies dollars 10   # cambiar de moneda
/mapmoney anarchy 500         # mover dinero a otro mapa
/moveitems                    # trasladar objetos entre anarquías
/arena                        # ventana de arenas; /arena pvp-1 — directo a esta
/arena leave                  # salir de la arena
/arena top week               # top de luchadores de la arena
/duel Steve 5000              # duelos: la ventana o el reto directo
/duel accept                  # aceptar el reto, rechazarlo
/pvp                          # lo mismo que /arena: ventana de arenas; /pvp pvp-1 — directo a esta, /pvp leave — salir
/pvpmode                      # si está en combate, protección de novato
/mapevents                    # eventos del mapa: qué hay ahora y cuándo el siguiente
/mapevents start boss all     # iniciar o detener un evento
/contest                      # concurso en marcha y sus puntos
/courier                      # tomar un paquete
```

**Banco y préstamos**

```
/bank                         # abrir el banco
/bank deposit 5000            # ingresar dinero, genera intereses
/bank withdraw all            # sacarlo todo
/bank upgrade                 # siguiente nivel del banco
/loan take 1000               # pedir un préstamo
/loan repay all               # devolver el préstamo
/termdeposit open week 5000   # depósito a 7 días con más interés
/insurance buy 7              # asegurar tu dinero 7 días
/lend Steve 1000 10 7         # prestar 1000 al 10 % por 7 días
/account create home          # una cuenta compartida llamada home
/account deposit home 500     # ingresar 500 en ella
```

**Comercio y tiendas**

```
/trade Steve                   # intercambio seguro de objetos y dinero
/sell hand                     # vender lo que tienes en la mano
/sell all                      # vender todo lo que se pueda
/worth diamond                 # cuánto cuesta un objeto
/ah                            # abrir la subasta
/ah sell 500                   # poner el objeto de la mano a 500
/ah bid 100                    # pujas desde 100
/ah search diamond             # buscar lotes
/ibmail                          # recoger objetos y compras
/ibmail send Steve Hi!           # enviar el objeto de la mano
/orders create diamond 64 60   # comprar 64 diamantes a 60 cada uno
/market buy diamond 10         # comprar en el mercado
/dmarket sell 50               # poner el objeto de la mano a 50 rubíes
/findshop diamond              # dónde venden diamantes los jugadores
/myshops                       # tus tiendas y sus existencias
/donateshop                    # la tienda de donaciones
/sellchest buy                 # un cofre que vende su contenido
/sellwand buy                  # una vara que vende el contenido de un cofre
```

**Recompensas y tareas**

```
/daily                    # la recompensa diaria
/quests                   # misiones diarias y semanales
/pass                     # el pase de temporada
/achievements             # logros y títulos
/collections              # entregar conjuntos de objetos
/contracts                # tareas para todo el servidor
/jobs join miner          # hacerse minero
/booster                  # potenciadores de ganancias
/ibkit starter            # coger un kit
/ibcase keys              # tus llaves de cajas
/vote                     # votar por el servidor
/referral Steve           # decir quién te invitó
/promo CODE               # introducir un código promocional
/goal give fountain 100   # aportar a una meta del servidor
/events                   # qué eventos hay en curso
/toprewards               # premios para quienes más ganan
```

**Juegos**

```
/casino                  # todos los juegos en un menú
/coinflip 100 heads      # apostar 100 a cara
/coinflip Steve 100      # retar a un jugador
/jackpot 500             # entrar en el bote común
/rps Steve 100           # piedra, papel o tijera
/crash 100 2             # apostar 100 y retirar en x2
/roulette red 100        # 100 al rojo
/mines 100 5             # un campo con 5 minas
/tower 100 easy          # subir la torre
/blackjack 100           # cartas contra el crupier
/lottery buy 5           # 5 boletos de lotería
/bid 1000                # puja en la subasta en vivo
/bounty set Steve 1000   # recompensa por la cabeza de un jugador
```

**Terreno propio**

```
/privat               # tu zona privada en un menú
/privat add Steve     # dejar entrar a un amigo
/privat shield 2      # escudo contra explosiones de 2 horas
/privat clan chests   # abrir los cofres a tu clan
/phome 1              # teletransporte a la zona número 1
/realty               # casas en venta y alquiler
```

**Tops y menús**

```
/ibmenu                  # todas las funciones en un menú
/topkills week           # quién mató más esta semana
/toponline day anarchy   # quién jugó más hoy en Anarchy
/halloffame all          # los mejores de todas las temporadas
/cmdprices               # qué comandos cuestan dinero
/subscriptions           # tus pagos periódicos
```

**Clan**

```
/clan create Wolves WOLF    # crear un clan: nombre y etiqueta
/clan invite Steve          # invitar a un jugador
/clan join Wolves           # unirse a un clan
/clan role Steve officer    # cambiar un rol
/clan bank deposit 1000     # ingresar dinero en el banco del clan
/clan chest                 # el almacén común
/clan sethome               # poner aquí la casa del clan
/clan home                  # ir a la casa del clan
/clan tag                   # el aspecto de la etiqueta
/clan base                  # la base del clan
/clan tasks                 # tareas de la semana
/clan boost                 # más dinero para todos durante una hora
/clan salary officer 5000   # salario semanal para los oficiales
/clan bonus 500             # 500 a cada miembro ahora
/clan ally FOX              # proponer una alianza
/clan war FOX 20000         # una guerra con apuesta
/clan top wins all          # clanes por guerras ganadas
/clan fame                  # el salón de la fama de clanes
/cc Hi!                     # un mensaje al clan
/ac Hi!                     # un mensaje al clan y los aliados
/clan leave                 # salir del clan
/clan info WOLF             # sobre cualquier clan
/clan shop                  # la tienda del clan
/clan help                  # todos los comandos del clan
/clanbank info              # dinero en el banco del clan
/helpers miner              # directo al ayudante minero
/buyer farm                 # directo a la sección granja del comprador
/sellchest info             # qué hace el cofre de venta y su precio
/sellwand info              # qué hace la varita de venta y su precio
```

<a id="admin-commands"></a>
### Comandos para administradores

**Primera configuración**

```
/ibe setup               # configuración con el ratón, siete preguntas
/ibe editor              # precios, tiendas e interruptores en un menú
/ibe language en         # idioma del plugin; auto: cada jugador el suyo
/ibe reload              # aplicar los cambios de los archivos
/ibe doctor              # encontrar errores en los ajustes
/ibe info                # versión, base de datos, estado
/ibe backup              # hacer una copia de los saldos
/ibe backups             # la lista de copias
/ibe update              # buscar una versión nueva
/ibe network             # qué servidores de la red funcionan
/ibe import essentials   # traer saldos de otro plugin
/ibe confirm             # confirmar un reinicio, importación o restauración
```

**Dinero de los jugadores**

```
/ibe players                             # jugadores y saldos con el ratón
/eco give Steve 1000                    # dar dinero
/eco give Steve 50 rubies               # dar otra moneda
/eco give Steve 1000 dollars anarchy    # dar dinero en un mapa concreto
/eco take Steve 500                     # quitar dinero
/eco set Steve 0                        # poner un saldo exacto
/eco reset Steve                        # volver al saldo inicial
/eco history Steve                      # todas las operaciones de un jugador
/eco undo 125                           # deshacer la operación número 125
/eco stats 7                            # la economía de 7 días
/ibe freeze Steve                       # congelar el dinero de un sospechoso
/ibe unfreeze Steve                     # descongelarlo
/ibe hide Steve                         # ocultar a un jugador de los tops
/ibe startbalance dollars anarchy 500   # dinero inicial de los nuevos en un mapa
/ibe reset dollars anarchy 0            # reiniciar el dinero de un mapa
/treasury                               # el tesoro del servidor
/treasury give Steve 1000               # pagar desde el tesoro
/dupecheck Steve                        # contar los objetos valiosos de un jugador
ibtopup Steve 100 order-1               # recarga desde la web o la consola
```

**Colocar en el mundo**

```
/ibholo create top                 # un holograma con los más ricos
/ibholo templates                  # todos los tipos de hologramas
/ibholo delete top-1               # quitar un holograma
/ibtrader presets                  # comerciantes listos
/ibtrader create ore ore-buyer     # un comerciante que compra minerales
/ibtrader holo all height 0.5      # subir los rótulos de todos los comerciantes
/ibcase create box1 common         # una caja en el bloque que miras
/ibcase givekey Steve common 3     # dar 3 llaves
/ibstatue podium                   # estatuas de los tres más ricos
/slots create slot1                # una tragaperras en el bloque que miras
/ibmine wand                       # El hacha dorada del plugin
/ibmine create iron                # una mina en la zona marcada
/ibmine interval iron 30           # rellenarla cada 30 minutos
/realty add house1 sale 50000      # poner una región en venta
/clanadmin point create Center 6   # un punto de captura, radio 6
```

**Eventos y regalos**

```
/ibe open Steve bank           # abrir un menú a un jugador
/ibkits give Steve starter     # dar un kit
/booster give Steve x2 60      # potenciador x2 durante 60 minutos
/goal create fountain 100000   # empezar una recaudación
/contracts start random        # iniciar un contrato al azar
/bid start random              # iniciar la subasta en vivo
/lottery draw                  # sortear la lotería ahora
/toprewards payout week        # pagar ahora los premios semanales
/pass addxp Steve 100          # experiencia del pase de temporada
/achievements reset Steve      # reiniciar los logros de un jugador
/sellchest give Steve          # dar un cofre vendedor
/sellwand give Steve 0         # una vara sin límite
/vote test Steve               # probar la recompensa por voto
/autobalance                   # el informe del autoequilibrio
```

**Orden en el servidor**

```
/privat list Steve            # las zonas de un jugador
/privat delete                # borrar la zona en la que estás
/privat cleanup 180           # zonas de ausentes desde hace 180 días
/realty free house1           # desalojar al dueño
/ah admin list Steve          # los lotes de un jugador
/ah admin remove 15           # quitar el lote número 15
/loan forgive Steve           # perdonar un préstamo
/clanadmin info WOLF          # todo sobre un clan
/clanadmin freeze WOLF        # congelar el banco del clan
/clanadmin base WOLF remove   # quitar la base de un clan
/clanadmin spy                # leer los chats de clanes
/ibmenus list                 # tus propios menús
/rubies help                  # los comandos de esta moneda
/rubies history Steve         # las operaciones del jugador en esta moneda
/rubies reset Steve           # otra vez el saldo inicial
```

<a id="every-command"></a>
### Todos los comandos: otros nombres y qué puede seguir

Todos los comandos del plugin. Los otros nombres hacen lo mismo. `rubies` es el comando de cualquiera de sus monedas. Los nombres se cambian en los ajustes, vea [nombres propios de comandos](CONFIG.es.md#command-names). `give`, `reset`, `start` y similares son para administradores; los jugadores no los ven en las sugerencias.

| Comando | Otros nombres | Subcomandos | Permiso |
|---|---|---|---|
| `/ac` | `/allychat` | — | `ibeconomy.clan` |
| `/account` | `/sharedaccount` | `create` `deposit` `withdraw` `add` `remove` `delete` `list` | `ibeconomy.account` |
| `/achievements` | `/ach` | `reset` | `ibeconomy.achievements` |
| `/ah` | `/auction` | `sell` `sellinv` `bid` `player` `search` `my` `sales` `mail` `prices` `admin` | `ibeconomy.auction` |
| `/anarchymenu` | `/amenu` | — | — |
| `/anarchyservers` | `/anarchies` | — | — |
| `/announce` | `/obyava` | — | `ibeconomy.announce` |
| `/arena` | — | `leave` `top` | `ibeconomy.arena` |
| `/balance` | `/bal` `/money` | — | `ibeconomy.balance` |
| `/baltop` | `/balancetop` `/moneytop` | — | `ibeconomy.baltop` |
| `/bank` | — | `deposit` `withdraw` `upgrade` `info` | `ibeconomy.bank` |
| `/battleitems` | `/bitems` | `give` | `ibeconomy.battleitems` |
| `/bid` | `/liveauction` | `start` `stop` | `ibeconomy.auction.live` |
| `/blackjack` | `/bj` | — | — |
| `/booster` | `/boosters` `/boost` | `buy` `give` `clear` | `ibeconomy.booster` |
| `/bounty` | `/hunt` | `list` `set` | `ibeconomy.bounty` |
| `/buyer` | `/skup` | `put` `auto` `ores` `wood` `farm` `mobs` `fish` `blocks` `other` | `ibeconomy.buyer` |
| `/casino` | — | `coinflip` `jackpot` `rps` `crash` `roulette` `mines` `tower` `slots` `blackjack` `stats` | `ibeconomy.casino` |
| `/cc` | `/clanchat` | — | `ibeconomy.clan` |
| `/clan` | `/clans` | `create` `info` `list` `top` `join` `leave` `invite` `accept` `deny` `kick` `role` `transfer` `bank` `chest` `home` `sethome` `delhome` `chat` `tag` `shop` `levels` `settings` `rename` `desc` `rules` `mute` `unmute` `kit` `log` `disband` `help` `base` `tasks` `boost` `salary` `bonus` `ally` `unally` `war` `fame` | `ibeconomy.clan` |
| `/clanadmin` | — | `list` `info` `rename` `leader` `kick` `xp` `bank` `vault` `log` `freeze` `delete` `spy` `base` `point` | `ibeconomy.clan.admin` |
| `/clanbank` | `/cbank` | `info` `deposit` `withdraw` | `ibeconomy.clanbank` |
| `/cmdprices` | — | — | `ibeconomy.commandcost.list` |
| `/coinflip` | `/cf` | `accept` `deny` `cancel` `toggle` `stats` | — |
| `/coins` | `/coin` | `withdraw` `deposit` | `ibeconomy.coins` |
| `/collections` | `/collection` | — | `ibeconomy.collections` |
| `/contest` | — | — | `ibeconomy.contest` |
| `/contracts` | `/contract` | `start` `stop` | `ibeconomy.contracts` |
| `/courier` | — | — | `ibeconomy.courier` |
| `/crash` | — | `cashout` | — |
| `/daily` | `/reward` | — | `ibeconomy.daily` |
| `/dmarket` | `/rubymarket` | `sell` `sellinv` `player` `search` `my` `sales` `mail` `admin` | `ibeconomy.dmarket` |
| `/donateshop` | `/dshop` | `battle` `vip` `legend` `mixed` | `ibeconomy.shop` |
| `/drinks` | `/bar` | — | `ibeconomy.drinks` |
| `/duel` | `/duels` | `accept` `deny` `test` | `ibeconomy.duel` |
| `/dupecheck` | — | — | `ibeconomy.dupewatch` |
| `/eco` | `/economy` | `give` `take` `set` `reset` `history` `undo` `stats` | `ibeconomy.eco` |
| `/events` | `/ecoevents` | — | `ibeconomy.events` |
| `/exchange` | `/convert` | — | `ibeconomy.exchange` |
| `/findshop` | `/shops` | — | `ibeconomy.findshop` |
| `/goal` | `/goals` `/crowdfund` | `give` `create` `delete` `reset` `addcmd` `clearcmd` | `ibeconomy.goal` |
| `/halloffame` | `/hof` `/seasons` | — | `ibeconomy.halloffame` |
| `/helpers` | `/helper` | `miner` `forester` `farmer` `fisher` `hunter` | `ibeconomy.helpers` |
| `/history` | `/transactions` | — | `ibeconomy.history` |
| `/hubmenu` | — | — | — |
| `/ibcase` | `/cases` `/crates` | `keys` `history` `open` `create` `delete` `list` `templates` `template` `holo` `givekey` `takekey` `givetotem` `additem` `addprize` | — |
| `/ibeconomy` | `/ibe` `/ibeco` | `help` `reload` `info` `network` `currencies` `groups` `reset` `confirm` `cancel` `startbalance` `import` `history` `hide` `unhide` `menu` `backup` `backups` `restore` `freeze` `unfreeze` `frozen` `open` `holo` `update` `welcome` `editor` `search` `setup` `language` `doctor` `report` | `ibeconomy.admin` |
| `/ibholo` | `/ibhologram` | `create` `templates` `set` `text` `move` `delete` `list` `menu` `refresh` | `ibeconomy.holo` |
| `/ibkit` | — | — | `ibeconomy.kit` |
| `/ibkits` | `/joinkits` | `give` `reset` `list` `import` `reload` | `ibeconomy.kits.admin` |
| `/ibmenu` | `/ibm` | `admin` | `ibeconomy.menu` |
| `/ibmenus` | `/cmenu` | `open` `list` `reload` | — |
| `/ibmine` | `/mine` | `wand` `pos1` `pos2` `create` `copy` `set` `unset` `interval` `percent` `reset` `info` `list` `trees` `delete` | `ibeconomy.mine.admin` |
| `/ibstatue` | `/ibstatues` `/topstatue` | `podium` `set` `move` `remove` `list` `update` `holo` | `ibeconomy.statues.admin` |
| `/ibtool` | — | `give` | `ibeconomy.bigtools.admin` |
| `/ibtopup` | `/ibdonate` | — | — |
| `/ibtrader` | `/ibnpc` `/traders` | `create` `presets` `list` `info` `set` `additem` `addcommand` `removeitem` `items` `addtrade` `removetrade` `holo` `move` `open` `delete` | `ibeconomy.trader.admin` |
| `/insurance` | `/insure` | `buy` | `ibeconomy.insurance` |
| `/jackpot` | `/jp` | — | — |
| `/jobs` | `/job` | `join` `quit` | `ibeconomy.jobs` |
| `/lend` | `/p2ploan` | `accept` `deny` `repay` `list` | `ibeconomy.lend` |
| `/loan` | `/credit` | `info` `take` `repay` `forgive` | `ibeconomy.loan` |
| `/lottery` | `/lotto` | `info` `buy` `draw` | `ibeconomy.lottery` |
| `/mail` | `/parcels` `/ibmail` | `send` | `ibeconomy.auction` |
| `/mapevents` | — | `start` `stop` `tp` | `ibeconomy.mapevents` |
| `/mapmoney` | `/movemoney` | — | `ibeconomy.mapmoney` |
| `/market` | — | — | `ibeconomy.market` |
| `/mines` | — | — | — |
| `/moveitems` | `/itemmove` | — | `ibeconomy.moveitems` |
| `/myshops` | — | — | `ibeconomy.findshop` |
| `/mystats` | `/moneystats` | `day` `week` `month` | `ibeconomy.mystats` |
| `/orders` | `/order` | `create` `my` `search` `mail` | `ibeconomy.orders` |
| `/pass` | `/battlepass` | `addxp` | `ibeconomy.pass` |
| `/path` | `/newbie` | `start` `stop` | `ibeconomy.path` |
| `/pay` | — | — | `ibeconomy.pay` |
| `/payrequest` | `/requestmoney` | — | `ibeconomy.payrequest` |
| `/paytoggle` | `/togglepay` | — | `ibeconomy.paytoggle` |
| `/phome` | `/privathome` | — | `ibeconomy.privat.home` |
| `/privat` | `/privates` | `info` `list` `add` `remove` `view` `toggle` `shop` `home` `sethome` `repair` `upgrade` `shield` `hide` `holo` `effects` `menu` `clan` `give` `delete` `cleanup` | `ibeconomy.privat` |
| `/promo` | `/promocode` | — | `ibeconomy.promo` |
| `/pvp` | — | `leave` `top` | `ibeconomy.arena` |
| `/pvpmode` | — | `on` `off` | `ibeconomy.pvp` |
| `/quests` | `/tasks` | — | `ibeconomy.quests` |
| `/ranks` | `/privileges` | `my` `prefix` `removeprefix` `removejoin` | `ibeconomy.ranks` |
| `/realty` | `/estate` `/houses` | `list` `buy` `rent` `extend` `my` `info` `sell` `tp` `add` `remove` `free` `cleanup` | `ibeconomy.realty` |
| `/referral` | `/ref` `/invitedby` | — | `ibeconomy.referral` |
| `/roulette` | — | `red` `black` `green` | — |
| `/rps` | — | `accept` `deny` | — |
| `/rubies` | `/ruby` | `pay` `top` `help` `give` `take` `set` `reset` `history` | — |
| `/sell` | — | `hand` | `ibeconomy.sell` |
| `/sellchest` | — | `info` `buy` `give` | `ibeconomy.sellchest` |
| `/sellwand` | — | `info` `buy` `give` | `ibeconomy.sellchest` |
| `/shop` | `/store` | — | `ibeconomy.shop.use` |
| `/slots` | — | `create` `delete` `list` | — |
| `/smith` | — | — | `ibeconomy.smith` |
| `/stickers` | `/sticker` | `off` `give` | `ibeconomy.stickers` |
| `/storage` | `/sklad` | — | `ibeconomy.storage` |
| `/survivalmenu` | `/smenu` | — | — |
| `/survivalservers` | `/survivals` | — | — |
| `/termdeposit` | `/term` | `list` `open` `close` | `ibeconomy.termdeposit` |
| `/topkills` | `/killtop` | `day` `week` `wipe` | `ibeconomy.playertops` |
| `/toponline` | `/playtop` | `day` `week` `wipe` | `ibeconomy.playertops` |
| `/toprewards` | `/topprizes` | `info` `payout` | `ibeconomy.toprewards` |
| `/tops` | `/stats` | — | `ibeconomy.tops` |
| `/tower` | — | — | — |
| `/trade` | `/ibtrade` | `accept` `deny` | `ibeconomy.trade` |
| `/trap` | `/trapka` | `give` | `ibeconomy.trap` |
| `/treasury` | — | `info` `give` `take` `add` | `ibeconomy.treasury` |
| `/vote` | — | `top` `test` | `ibeconomy.vote` |
| `/withdraw` | `/banknote` | — | `ibeconomy.banknote` |
| `/worth` | — | — | `ibeconomy.worth` |

---

<a id="all-permissions"></a>
## 56. Todos los permisos: quién tiene qué

Los jugadores normales ya tienen todo lo necesario. Los permisos se dan para ofrecer más o para quitar un comando. Con LuckPerms:

```
/lp group vip permission set ibeconomy.daily.vip true             # dar un permiso a un rango
/lp group default permission set ibeconomy.casino false           # quitar un comando a todos
/lp user Steve permission set ibeconomy.holo true                 # dar un permiso a un solo jugador
```

**Los tienen todos desde el principio, no hay que dar nada**

| Permiso | Comando |
|---|---|
| `ibeconomy.balance` | `/balance` |
| `ibeconomy.balance.others` | `/balance <player>` |
| `ibeconomy.pay` | `/pay` |
| `ibeconomy.baltop` | `/baltop` |
| `ibeconomy.paytoggle` | `/paytoggle` |
| `ibeconomy.banknote` | `/withdraw` |
| `ibeconomy.bank` | `/bank` |
| `ibeconomy.exchange` | `/exchange` |
| `ibeconomy.payrequest` | `/payrequest` |
| `ibeconomy.history` | `/history` |
| `ibeconomy.account` | `/account` |
| `ibeconomy.banknote.personal` | `/withdraw <amount> [currency] <player>` |
| `ibeconomy.loan` | `/loan` |
| `ibeconomy.termdeposit` | `/termdeposit` |
| `ibeconomy.menu` | `/ibmenu` |
| `ibeconomy.daily` | `/daily` |
| `ibeconomy.lottery` | `/lottery` |
| `ibeconomy.bounty` | `/bounty` |
| `ibeconomy.casino` | `/casino` |
| `ibeconomy.casino.coinflip` | `/coinflip` |
| `ibeconomy.casino.jackpot` | `/jackpot` |
| `ibeconomy.casino.rps` | `/rps` |
| `ibeconomy.casino.crash` | `/crash` |
| `ibeconomy.casino.roulette` | `/roulette` |
| `ibeconomy.casino.mines` | `/mines` |
| `ibeconomy.casino.tower` | `/tower` |
| `ibeconomy.casino.blackjack` | `/blackjack` |
| `ibeconomy.casino.slots` | `/slots` |
| `ibeconomy.coinflip` | `/coinflip` |
| `ibeconomy.sell` | `/sell` |
| `ibeconomy.worth` | `/worth` |
| `ibeconomy.shop` | `/donateshop` |
| `ibeconomy.subscriptions` | `/subscriptions` |
| `ibeconomy.coins` | `/coins` |
| `ibeconomy.clanbank` | `/clanbank` |
| `ibeconomy.trade` | `/trade` |
| `ibeconomy.trader.use` | Comerciar con comerciantes NPC |
| `ibeconomy.case.use` | Abrir cajas |
| `ibeconomy.sign.use` | Usar carteles de tienda |
| `ibeconomy.sign.create.trade` | Crear tu propio cartel `[Trade]` |
| `ibeconomy.halloffame` | `/halloffame` |
| `ibeconomy.mapmoney` | `/mapmoney` |
| `ibeconomy.realty` | `/realty` |
| `ibeconomy.realty.tp` | `/realty tp <region>` |
| `ibeconomy.earn` | `earnings` |
| `ibeconomy.goal` | `/goal` |
| `ibeconomy.referral` | `/referral` |
| `ibeconomy.insurance` | `/insurance` |
| `ibeconomy.lend` | `/lend` |
| `ibeconomy.promo` | `/promo` |
| `ibeconomy.toprewards` | `/toprewards` |
| `ibeconomy.privat` | `/privat` |
| `ibeconomy.privat.home` | `/phome` |
| `ibeconomy.auction` | `/ah` · `/ibmail` |
| `ibeconomy.clan` | `/clan` · `/cc` · `/ac` |
| `ibeconomy.dmarket` | `/dmarket` |
| `ibeconomy.playertops` | `/topkills` · `/toponline` |
| `ibeconomy.orders` | `/orders` |
| `ibeconomy.market` | `/market` |
| `ibeconomy.findshop` | `/findshop` · `/myshops` |
| `ibeconomy.sellchest` | `/sellchest` · `/sellwand` |
| `ibeconomy.commandcost.list` | `/cmdprices` |
| `ibeconomy.vote` | `/vote` |
| `ibeconomy.achievements` | `/achievements` |
| `ibeconomy.collections` | `/collections` |
| `ibeconomy.contracts` | `/contracts` |
| `ibeconomy.auction.live` | `/bid` |
| `ibeconomy.mystats` | `/mystats` |
| `ibeconomy.quests` | `/quests` |
| `ibeconomy.path` | `/path` |
| `ibeconomy.moveitems` | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | sin límite diario, no lo tiene nadie |
| `ibeconomy.arena` | arenas: entrar, salir, top |
| `ibeconomy.arena.bypass` | entrar en una arena cerrada sin la entrada |
| `ibeconomy.duel` | duelos con apuesta |
| `ibeconomy.pvp` | `/pvpmode`: combate y protección de novato |
| `ibeconomy.pvp.toggle` | `/pvpmode on` y `/pvpmode off`, hace falta también `toggle.enabled` |
| `ibeconomy.combat.bypass` | los comandos funcionan en combate |
| `ibeconomy.mapevents` | ventana de eventos |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` y `tp`, el botón de teletransporte en el chat |
| `ibeconomy.contest` | ventana del concurso |
| `ibeconomy.courier` | tomar paquetes |
| `ibeconomy.battleitems` | fabricar, ver y usar objetos de combate |
| `ibeconomy.battleitems.admin` | dar objetos de combate |
| `ibeconomy.trap` | fabricar, ver y usar la trampa |
| `ibeconomy.trap.admin` | dar la trampa |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**Los tiene OP. Para un moderador, usa los comandos de arriba**

| Permiso | Comando |
|---|---|
| `ibeconomy.bypass.playtime` | Puede enviar dinero antes de `pay.min-playtime-minutes` |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Recibir avisos de protección |
| `ibeconomy.eco.undo` | `/eco undo <id>` |
| `ibeconomy.eco.stats` | `/eco stats [days]` |
| `ibeconomy.treasury` | `/treasury` |
| `ibeconomy.treasury.manage` | `/treasury give\|take\|add` |
| `ibeconomy.loan.admin` | `/loan info\|forgive <player>` |
| `ibeconomy.lottery.admin` | `/lottery draw` |
| `ibeconomy.open` | `/ibeconomy open <player> <menu>` |
| `ibeconomy.holo` | `/ibholo` |
| `ibeconomy.trader.admin` | `/ibtrader` |
| `ibeconomy.case.admin` | `/ibcase` |
| `ibeconomy.casino.admin` | `/slots create\|delete` |
| `ibeconomy.update.notify` | Aviso al entrar de una nueva versión de IB Economy |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | Crear carteles `[SellAll]` (vender todo con un clic) |
| `ibeconomy.sign.admin` | Abrir y romper cofres y carteles de tienda ajenos |
| `ibeconomy.realty.admin` | `/realty add\|remove\|free\|cleanup` |
| `ibeconomy.mine.admin` | `/ibmine` |
| `ibeconomy.goal.admin` | `/goal reset <goal>` |
| `ibeconomy.toprewards.admin` | `/toprewards payout` |
| `ibeconomy.privat.admin` | `/privat give\|delete\|list <player>\|cleanup` |
| `ibeconomy.auction.admin` | `/ah admin list\|remove\|clear` · `/bid start\|stop` |
| `ibeconomy.clan.admin` | `/clanadmin` |
| `ibeconomy.contracts.admin` | `/contracts start\|stop` |
| `ibeconomy.achievements.admin` | `/achievements reset` |
| `ibeconomy.mystats.others` | `/mystats <player>` |
| `ibeconomy.orders.admin` | Cerrar pedidos de otros |
| `ibeconomy.findshop.teleport` | Teletransporte a una tienda desde `/findshop` |
| `ibeconomy.sellchest.admin` | Dar, abrir y romper cualquier cofre vendedor |
| `ibeconomy.vote.admin` | `/vote test` |
| `ibeconomy.autobalance` | `/autobalance` |
| `ibeconomy.dupewatch` | `/dupecheck` |
| `ibeconomy.pass.admin` | `/pass addxp` |
| `ibeconomy.menus.admin` | `/ibmenus` |
| `ibeconomy.statues.admin` | `/ibstatue` |
| `ibeconomy.kits.admin` | `/ibkits` |
| `ibeconomy.booster.admin` | `/booster give\|clear` |
| `ibeconomy.admin` | `/ibeconomy` |
| `ibeconomy.menu.admin` | `/ibmenu admin` |
| `ibeconomy.quickedit` | Shift+clic derecho en un holograma, aldeano, estatua o caja abre su ficha (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**No los tiene nadie. Dalos tú a los rangos**

| Permiso | Qué da |
|---|---|
| `ibeconomy.protection.bypass` | Nunca se congela automáticamente |
| `ibeconomy.bypass.tax` | Sin impuesto de transferencia |
| `ibeconomy.bypass.cooldown` | Sin espera entre transferencias |
| `ibeconomy.top.exempt` | Nunca aparece en el top |
| `ibeconomy.tax.exempt` | Sin impuesto a la riqueza |
| `ibeconomy.deathloss.exempt` | Sin pérdida de dinero al morir |
| `ibeconomy.bounty.exempt` | No se le puede poner recompensa |
| `ibeconomy.bypass.paylimit` | Sin límite diario de transferencias |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Multiplicadores de la recompensa diaria (`daily.multipliers`, se puede añadir cualquier permiso) |
| `ibeconomy.trader.remote` | 1.4.8: abrir comerciantes con botones de menú sin ir al NPC (`…remote.<tienda>` — una tienda) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | Sin límite diario en el casino |
| `ibeconomy.jobs.vip` | Más trabajos a la vez |
| `ibeconomy.dupewatch.bypass` | La vigilancia de duplicados no lo revisa |
| `ibeconomy.topup` | `ibtopup` desde un jugador (solo con `donations.console-only: false`); la consola nunca lo necesita |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | más protecciones: `privat.limit.5` — 5 por mapa |
| Cualquier permiso de `playtime-rewards.rewards.<nombre>.permission` (ejemplo `ibeconomy.reward.vip`) | Esa recompensa por tiempo de juego (con `mode: best` gana la mayor) |
| `ibeconomy.earn.vip` | Bonus al dinero por mobs y minerales (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | La protección contra multicuentas no lo comprueba |
| `ibeconomy.realty.unlimited` | Sin límite de regiones |
| `ibeconomy.referral.late` | `/referral` después de `claim-within-minutes` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | Todos los comandos gratis · un comando gratis |

---

<a id="where-placeholders"></a>
## 57. Placeholders y etiquetas: dónde ponerlos

Un placeholder es una palabra como `%ibeco_balance_short%`. El juego muestra un número o un texto en su lugar. Hace falta PlaceholderAPI; el plugin añade sus placeholders solo.

| Dónde aparece | Dónde escribirlo | Después |
|---|---|---|
| nombre en TAB y sobre la cabeza | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| marcador de la derecha | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| texto encima y debajo de la lista de jugadores | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| chat con CMI | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| tu propio holograma | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| tu propio menú | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Comprobación en el juego:** el comando muestra lo que ve el jugador. Si ves el propio placeholder, tiene un error, falta PlaceholderAPI o la función está apagada en `config.yml`.

```
/papi parse me %ibeco_balance_short%
```

Todos los placeholders completos y con ejemplos están [en la lista](#all-placeholders).

<a id="name-tags"></a>
### Para el nombre

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | la etiqueta del clan con sus colores y un espacio detrás |
| `%ibeco_clan_tag%` | [WOLF] | lo mismo sin el espacio |
| `%ibeco_clan_tag_plain%` | WOLF | la etiqueta sin colores |
| `%ibeco_title%` |  | el título de logro que eligió el jugador |

Los 29 estilos de etiqueta con sus códigos están [aquí](#clan-tags), paso a paso para TAB y chat [aquí](#clan-tab-chat).

**Ejemplo.** Rango, clan, nombre y título en TAB:

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Etiquetas para hologramas

Solo funcionan dentro de los hologramas: en `/ibholo text` y en `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | una línea divisoria |
| `{map}` | el mapa del holograma |
| `{player}` | nombre del jugador, para hologramas personales |
| `{online}` | cuántos jugadores hay en línea |
| `{balances}` | dinero del jugador en cada mapa, para hologramas personales |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | los más ricos; quién ganó más en la semana y en el día |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | los diez mejores clanes |
| `{clans:fame:3}` · `{clanwars:5}` | salón de la fama de clanes; guerras en curso |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | top de muertes y de tiempo de juego |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | mayores recompensas, mejores pedidos, precios del mercado |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | el tesoro, todo el dinero, el más rico, ganado hoy |
| `{prizes:week}` · `{rates}` | premios de la semana; tipos de cambio |
| `{countdown}` | tiempo hasta el evento |
| `{bar:40}` · `{bar:3/10}` | una barra de progreso |
| `{if:%ibeco_daily_ready%?Yes\|No}` | un texto u otro |
| `{t:ht-top-title}` | un texto del archivo de idioma |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | un brillo recorre el texto |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | dos colores que fluyen |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | una onda |
| `{anim:rainbow:TEXT}` | un arcoíris |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | pulsación |
| `{anim:blink,&a:TEXT}` | parpadeo |
| `{anim:type:TEXT}` | máquina de escribir |
| `{anim:scroll:TEXT}` | texto en movimiento |
| `&a` · `&l` · `&#FF8800` | color, negrita, cualquier color por su código |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Comandos en premios y productos: qué palabras se pueden usar

Los premios, productos, misiones, kits, votos y códigos promocionales pueden ejecutar **comandos de consola**. Escríbalos sin `/` (con ella también funciona). Las palabras en `%…%` se cambian por valores reales:

| Palabra | En qué se convierte | Dónde funciona |
|---|---|---|
| `%player%` | el nombre del jugador | en todas partes |
| `%uuid%` | su UUID | en todas partes |
| `%ibeco_balance%` y cualquier otra | cualquier [placeholder del plugin](#all-placeholders) o de PlaceholderAPI (1.6.0) | en todas partes, mientras el jugador está conectado |
| `%map%` | el mapa del premio | jefe, concursos, arenas, logros, colecciones, contratos, subasta en vivo, salón de la fama |
| `%place%` | el puesto | premios de los tops |
| `%level%` · `%job%` | el nivel y el trabajo | comandos por nivel de trabajo |
| `%streak%` | días seguidos | `/daily` |
| `%inviter%` | quién invitó al jugador | invitaciones |
| `%amount%` | cuánto se pagó | pagos regulares |
| `%time%` | por cuánto tiempo | un rango de una caja |
| `%goal%` | el nombre de la meta | metas del servidor |

**Comandos listos**

```
lp user %player% parent addtemp vip 3d  # VIP por 3 días (LuckPerms)
lp user %player% parent add vip         # VIP para siempre (LuckPerms)
ibcase givekey %player% donate 1        # una llave de caja
ibkits give %player% starter            # un kit
rubies give %player% 50                 # 50 rubíes
eco give %player% 1000                  # 1000 dólares
ibtool give %player% drill              # una herramienta 3×3
stickers give %player% heroes           # un paquete de stickers
say ¡%player% ha vencido al jefe! Saldo: %ibeco_balance_formatted%  # escribir a todos, con un placeholder
```

> [!WARNING]
> No ponga en comandos de consola placeholders con texto que escribe el propio jugador (su prefijo, un apodo de otro plugin): podría añadir algo de más al comando.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. Novedades de 1.5.4: tiendas, rangos, aserradero, comprador, almacén

Cada función tiene aquí su propio archivo, así `config.yml` sigue siendo corto. En cada archivo `enabled: false` apaga la función. Después de editar escribe `/ibe reload`. Los archivos se crean al iniciar 1.5.4 por primera vez; lo que cambiaste antes no se toca.

| Qué es | Cómo abrir | Archivo en `plugins/IBEconomy/` |
|---|---|---|
| [Tienda por categorías](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [Herramientas 3×3](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Menús de un mapa](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Rangos](#ranks) | `/ranks` | `game/ranks.yml` |
| [Ventana de kits](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Stickers](#stickers) | `/stickers` | `game/stickers.yml` |
| [Mina y aserradero](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Comprador](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Almacén personal](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Herrero](#smith) | `/smith` | `shops/smith.yml` |
| [Bebidas](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Anuncios de pago](#announce) | `/announce` | `shops/announce.yml` |
| [Ventana de clasificación](#tops-window) | `/tops` | `game/tops.yml` |
| [Pantalla de premio](#win-screen) | — | `game/win-screen.yml` |
| [Aldeanos con encargos](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Clan: kit, reglas y silencio](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Inventario entero e historial de ventas](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [El editor: comerciantes, kits, cajas](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [La web en las descripciones](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### Lo primero: pon tus mapas

Muchos archivos tienen una línea `maps:`. La función solo trabaja en los mapas escritos ahí; en otros el jugador ve «solo funciona en los mapas …». El plugin no sabe cómo se llaman tus mundos, así que escríbelos tú. Un grupo de `world-groups` en `config.yml` son todos sus mundos, también Nether y End. Un nombre de mundo es solo ese mundo.

```yaml
maps: [anarchy]                                # el grupo: mundo normal, Nether y End
maps: [anarchy, anarchy2]                      # dos grupos
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # mundos sueltos sin grupo
maps: []                                       # todos los mapas
```

Los nombres de los mundos son los nombres de las carpetas del servidor. Un admin que abra el menú en el mapa equivocado verá además qué archivo editar.

<a id="server-shop"></a>
### Tienda por categorías

`/shop` abre la tienda del mapa donde está el jugador. El plugin reparte por sí solo todos los objetos de Minecraft en categorías, no hay que listar miles. Los objetos de versiones nuevas salen solo donde existen.

Más fácil con el ratón (1.6.0): `/ibe editor` → página 2 → «Tiendas de los mapas». Elige la tienda de un mapa: las categorías están donde las ven los jugadores. Un clic abre los artículos: haz clic en uno para cambiar precio, moneda, cantidad o encantamientos. Clic derecho en la categoría: nombre, icono y multiplicador. Para añadir un artículo, haz clic en un objeto de tu inventario. Todo cambio se puede deshacer.

Las categorías de stickers, kits, potenciadores y venta son botones: el clic izquierdo abre lo que hay dentro (paquetes, kits, precios) y el derecho el botón: nombre, icono, sí/no.

1. Abre `shops/server-shops.yml`, busca la tienda y escribe tus mapas en su `maps:`.
2. El precio de compra se calcula solo: precio de `shops/prices.yml` × `markup`. Con `markup: 5` comprar cuesta cinco veces más que vender.
3. ¿Otro precio para un objeto? Escríbelo en `prices` de la categoría, en monedas o rubíes. `0` lo quita de la venta.
4. Escribe `/ibe reload` y `/shop`.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # TUS mapas
    markup: 5               # comprar cuesta 5 veces más que vender
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # el plugin reúne minerales y lingotes
        prices:
          DIAMOND: 400                             # precio propio
          ELYTRA: {buy: 500, currency: rubies}     # por rubíes
          TNT: 0                                   # no se vende
```

En la ventana el clic izquierdo compra, el derecho vende uno, Shift + derecho vende todo. Armas y armaduras encantadas, libros, pociones, generadores y herramientas 3×3 están en `items`: hay un ejemplo de cada uno. Un generador comprado recuerda su mob y se recoge con un pico de Toque de seda.

**Precio `0` y `remove`.** Con el precio `0` el objeto no se puede comprar, pero sí vender allí mismo; una línea roja dice «Aquí no se vende, solo te lo compramos». Para quitarlo del todo de la categoría, escribe en ella `remove: [ELYTRA]`. Así, en Supervivencia los élitros están solo en el equipo: los normales por monedas y los encantados por rubíes.

`guard: 1.4` evita «comprar y vender más caro»: el precio de compra nunca baja de lo que el servidor paga ahora, con potenciadores y eventos.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Tienda por categorías: Supervivencia, Anarquía, bloques, precios, spawners" width="800"></a><br><sub>Tienda por categorías: Supervivencia, Anarquía, bloques, precios, spawners</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Equipo: armaduras, armas, herramientas, combate, pociones, libros" width="800"></a><br><sub>Equipo: armaduras, armas, herramientas, combate, pociones, libros</sub></p>

<a id="big-tools"></a>
### Herramientas 3×3

Un pico o una pala que rompe un cubo 3×3×3 de un golpe, 27 bloques: 3 de alto, 3 de ancho y 3 de fondo. Se vende en la tienda de Anarquía o lo das tú:

```
/ibtool give Steve drill
```

Las parcelas están a salvo: cada uno de los 27 bloques se rompe de forma normal en nombre del jugador, así que WorldGuard, los bloques de protección y otros plugins deciden cada bloque. Cofres, generadores, carteles y corazones de clan no se rompen nunca. En la mina y el aserradero rompe un bloque; con Shift también. Los trabajos pagan un bloque, no los 27. Dónde funciona: `maps` y `disabled-maps` en `game/big-tools.yml`.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="Herramientas 3×3" width="800"></a><br><sub>Herramientas 3×3</sub></p>

<a id="multi-tools"></a>
#### Multiherramientas (1.6.2)

Pico, pala, hacha y azada en un solo objeto: **Shift + clic derecho** lo convierte en la siguiente, los encantamientos y la durabilidad se mantienen. Eficiencia X, Irrompibilidad V, Fortuna III. Hay dos: la normal y la 3×3. En la tienda la imagen cambia cada segundo.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="La multiherramienta 3×3: cuatro herramientas en una" width="640"></a><br><sub>La multiherramienta 3×3: cuatro herramientas en una</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

Se venden en la tienda de Anarquía: en el equipo, entre las herramientas, y en las herramientas 3×3. Los precios están en `shops/server-shops.yml`, los encantamientos y la lista (`modes`) en `game/big-tools.yml`. Al actualizar se añaden solas; las líneas de la tienda que cambiaste se quedan igual.

<a id="special-goods"></a>
### Runas, tótems y objetos especiales (1.6.2)

En la tienda de Anarquía, el equipo tiene dos pestañas nuevas tras las armas, y en la armadura hay cuatro escudos irrompibles.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Equipo en la tienda de Anarquía: escudos, runas y tótems, artículos especiales" width="800"></a><br><sub>Equipo en la tienda de Anarquía: escudos, runas y tótems, artículos especiales</sub></p>

**Las runas, los tótems y los escudos** funcionan mientras están en la segunda mano; lo que da cada uno está escrito en el idioma del juego del jugador. Un tótem sigue salvando una vez de la muerte y entonces se gasta.

| Nombre | Qué da | Rubíes |
|---|---|---|
| Runa de fuerza | +30% daño, −30% velocidad | 139 |
| Runa de resistencia | +1 resistencia al empuje, +10% velocidad, +10% daño, −4 salud | 179 |
| Runa de velocidad | +6 salud, +20% velocidad, +20% velocidad de ataque, −15% daño | 79 |
| Runa de absorción | −50% salud, +20% velocidad, +50% daño | 479 |
| Runa celestial | +4 salud, +120% velocidad de ataque | 479 |
| Runa complementaria | +20 salud, +20% daño | 479 |
| Runa de suerte | +1 suerte, +2 salud | 199 |
| Tótem - buena salud I | +4 salud | 49 |
| Tótem - buena salud II | +20 salud | 119 |
| Tótem - fuerza | +4 daño, −4 salud | 79 |
| Tótem - refuerzo | +10% velocidad, +4 armadura, +4 dureza de armadura | 99 |
| Tótem - velocidad | +6 salud, +20% velocidad, +20% velocidad de ataque, −15% daño | 99 |
| Tótem - coloso | +30% daño, −30% velocidad | 119 |
| Tótem - equilibrio | +4 salud, +8% velocidad, +8% daño | 119 |
| Escudo irrompible | — | 79 |
| Escudo irrompible - buena salud | +10 salud | 179 |
| Escudo irrompible - fuerza | +20% daño | 239 |
| Escudo irrompible - cazador | +10% velocidad, +10% velocidad de ataque, −2 armadura | 199 |

**Especial**: armadura de netherita y élitros irrompibles, la armadura del errante, herramientas divinas que rompen 3×3×3, la espada de farmeo, el fragmento del perforador (excava el doble de rápido desde la segunda mano), arco, ballesta, tridente, lanza (en versiones que la tienen) y TNT autoencendida. La TNT potente rompe obsidiana con un 10% de probabilidad. Las zonas protegidas están a salvo: donde la TNT está prohibida no se puede colocar ni explota.

```
/ibtool give Steve god-pickaxe
```

**Tu propio objeto con propiedades** en `shops/server-shops.yml`: dónde actúa (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), qué y cuánto.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Bloques mejorados (1.6.2)

Se venden en la tienda de Anarquía, categoría «Bloques mejorados». Coloca el bloque y úsalo como uno normal; si lo rompes con un pico, cae con las mismas propiedades. Una explosión lo arranca entero, con todo lo que hay dentro.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Bloques mejorados: la categoría en la tienda, el cargador de chunks y el superhorno" width="800"></a><br><sub>Bloques mejorados: la categoría en la tienda, el cargador de chunks y el superhorno</sub></p>

| Bloque | Qué hace | Rubíes |
|---|---|---|
| Horno eficiente | Funciona 3 veces más rápido que un horno normal! | 12 |
| Horno de la suerte | Funde 2 veces más de lo que pones (32 minerales = 64 lingotes) | 29 |
| Horno ahorrador | El combustible dura 3 veces más que en un horno normal | 9 |
| Horno combo | Reúne lo que hacen 2 hornos: Eficiente + Suerte | 39 |
| Superhorno | Reúne lo que hacen los 3 hornos: Eficiente + Suerte + Ahorrador | 44 |
| Soporte para pociones eficiente | Funciona 3 veces más rápido que un soporte normal! | 13 |
| Soporte para pociones ahorrador | Gasta 3 veces menos combustible que uno normal | 11 |
| Soporte para pociones combo | Reúne lo que hacen los 2 soportes: Eficiente + Ahorrador | 19 |
| Yunque indestructible | Este yunque nunca se rompe al usarlo | 9 |
| Cargador de chunks | Mantiene los chunks cargados aunque no estés cerca! | 1299 |

**El cargador de chunks** mantiene cargados 4 chunks a su alrededor (81 en total), también tras reiniciar: tolvas, hornos y redstone siguen funcionando cuando no hay nadie cerca. Haz clic derecho una vez cada 24 horas; una hora antes del final el dueño recibe un mensaje. Un jugador puede tener 2 cargadores y en todo el servidor funcionan 20: muchos cargadores ralentizan el servidor. Las plantas crecen y los mobs aparecen solo cerca de jugadores, así funciona Minecraft.

Darlo tú mismo:

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Velocidad, suerte, combustible, radio y límites: `/ibe editor` → página 2 → «Bloques mejorados», o `game/power-blocks.yml`. La suerte no multiplica la esponja mojada (`no-luck`), si no, se podría copiar sin fin.

<a id="map-menus"></a>
### Menús de un mapa

Dos menús listos: Anarquía y Supervivencia. Cada uno abre solo en sus mapas; en los demás no abre de ningún modo: ni con comando, ni con el objeto en la mano, ni con botón u holograma.

¿Tus mapas se llaman de otro modo (por ejemplo `anarchy2` y su End)? Escríbelos en `maps:` del archivo del menú. En un mapa sin menú propio el objeto de la mano abre el menú principal, como antes.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**Cómo llega el jugador a un mapa.** Menú del hub → ANARCHY → elección de servidor → «Anarquía 1» → hub de Anarquía, donde ya funciona su menú. SURVIVAL igual, pero directo al mapa. «Atrás» en la elección vuelve al menú del hub. Las ventanas son `menus/anarchy-servers.yml` y `menus/survival-servers.yml`: el botón lleva al primer mundo que exista: `anarchy_hub`, `anarchy`, `anarchy1`; en Supervivencia, `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**Un segundo servidor.** En el mismo archivo hay un botón `anarchy2` oculto con `#`. Quita `#`, escribe tu mundo y las casillas: dos botones, 12 y 14; tres, 11, 13, 15. Añade también el mapa nuevo a `maps:` de `menus/anarchy.yml`.

**El botón RTP** del menú de Anarquía funciona también desde el hub: `[action] rtp:anarchy_hub>anarchy` envía del mundo `anarchy_hub` a un lugar aleatorio de `anarchy`; en el propio mapa es un `/rtp` normal. Otros nombres igual: `hub>mapa`, varios pares con coma. Hace falta un plugin con `/rtp`: con BetterRTP y CMI va directo; con otro, primero al mapa y luego `/rtp`. Si BetterRTP tiene `Overrides` para ese mundo, se usan.

**Atrás.** «Atrás» en cualquier ventana vuelve a la anterior: menú de Anarquía → tienda → stickers → tienda → menú. El objeto de la mano y `/ibm` abren el menú de tu mapa. ¿No lo quieres? `hand-item: false`. Los botones de admin solo se ven con el permiso `ibeconomy.menu.admin`.

Algunos botones ejecutan comandos de otros plugins: `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. ¿No los tienes? Pon el tuyo en la línea `[player] …` o borra el bloque del botón.

**Hub y Spawn son botones distintos.** «Hub» lleva siempre al hub del servidor. «Spawn» ejecuta `/spawn` (CMI, EssentialsX): lleva a donde el comando lleve desde ese mapa, por ejemplo del mapa de Anarquía a su hub. Sin `/spawn`, va al punto de aparición del mundo. ¿Otro lugar? Escríbelo en vez de `[action] spawn`:

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Subasta y mercado de donación.** Ambos botones están en el menú de Anarquía. En Supervivencia el mercado de donación (los jugadores se venden por rubíes) está apagado: allí cada uno se lo gana. Al actualizar pasa lo mismo si la lista era la estándar `[hub]`; tu propia lista no cambia, recomendamos añadir `survival`. Donde está apagado, tampoco sale en la subasta. Encenderlo o apagarlo: el nombre del mapa en `config.yml`:

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Cambia los nombres del hub para tu servidor.** VIRUS, OLD, PARTY GAMES, ANARCHY y SURVIVAL en `menus/hub.yml` son nuestro ejemplo. Cambia `name` y el mundo en `world:`, borra lo que sobre y `/ibmenus reload`. Por ejemplo, VIRUS pasa a ser tu mapa Creative:

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**Tras actualizar**, todos los menús del plugin se renuevan una vez, también los editados. Los archivos viejos están en `menus/before-1.5.4/`; los menús con nombres propios se quedan.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Menús del hub, Anarquía y Survival decorados en el editor. Es un ejemplo: colores, marcos y botones los eliges tú" width="800"></a><br><sub>Menús del hub, Anarquía y Survival decorados en el editor. Es un ejemplo: colores, marcos y botones los eliges tú</sub></p>

<a id="ranks"></a>
### Rangos

> [!TIP]
> **Más fácil con el ratón (1.5.7):** `/ibe editor` → «Misiones, trabajos, premios» → Rangos. [Paso a paso](#editor-rewards).

`/ranks` muestra diez rangos listos: VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. El jugador ve qué da cada uno y cuánto cuesta, y lo compra en el menú. Los que ya tiene salen en verde.

Un rango es un grupo de LuckPerms. Quien está en el grupo tiene el rango. Crea primero los grupos ([todos los comandos listos para pegar](#tab-cmi-lp)). Luego la compra en el menú mete al jugador en el grupo 30 días. A mano se hace así:

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

Más parcelas y lotes, menos impuesto de subasta, sueldo por jugar, varios trabajos a la vez y el descuento del herrero salen de `game/ranks.yml`: no hacen falta permisos. Cada rango incluye el anterior. Los extras propios se activan en la línea `flags`:

| `flags` | Qué da |
|---|---|
| `own-prefix` | prefijo propio antes del nick: `/ranks prefix &6Rey`. No pasan palabrotas en ruso ni inglés, tampoco con letras parecidas o cifras |
| `trail` | rastro de partículas, se elige en `/ranks my` |
| `lightning` | rayo inofensivo al entrar |
| `join-text` | mensaje propio al entrar |
| `instant-home` | `/phome` al instante; tras una pelea, pasados 15 segundos |
| `free-stickers` | todos los stickers gratis |
| `kits-no-wait` | kits cada hora y no cada dos días |
| `auto-sell` | [venta automática](#buyer) del botín |

**Qué rango tiene cada ventaja.** legend: `auto-sell`; warden: `instant-home`; dragon: `trail`; thunder: `lightning`, `join-text`, `free-stickers`; absolute: `own-prefix`, `kits-no-wait`. Un rango superior incluye las ventajas de los inferiores. Sin rango, en `/ranks my` los botones salen grises con el rango necesario. A los 30 días dejan de funcionar, pero el texto, el prefijo y la estela se recuerdan. El rayo viene encendido; se apaga en `/ranks my`.

**Dónde las usa el jugador:**

- `/buyer auto` — `auto-sell`. Apagada tras la compra: el jugador la abre y elige categorías
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

Estos comandos también aparecen en la descripción de cada rango en `/ranks`.

**Pasar una ventaja a otro rango.** Escríbela en la línea `flags` del rango que quieras y quítala del anterior. Por ejemplo, la estela ya desde Premium:

```yaml
# plugins/IBEconomy/game/ranks.yml → ranks
  premium:
    flags: [trail]                         # +
    perks: ["{t:rk-p-kit-knight}", "{t:rk-p-fly}", "{t:rk-p-chatcolor}", "{t:rk-p-trail}"]   # /ranks: text
  dragon:
    flags: []                              # - trail
    perks: ["{t:rk-p-rainbow}"]
```

`/ibe reload`

Un extra se puede dar suelto: `/lp user Steve permission set ibeconomy.rank.trail true`. Para vender rangos solo en tu web pon `price: 0`.

> [!WARNING]
> Nunca des a los jugadores `/give`, `/eco give`, creativo, `/more`, `/enchant`, `/fix`, WorldEdit ni el permiso `*`, ni con el rango más caro: eso imprime dinero y rompe la economía.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Rangos: qué da cada uno y cuánto cuesta" width="800"></a><br><sub>Rangos: qué da cada uno y cuánto cuesta</sub></p>

<a id="kits-window"></a>
### Ventana de kits

`/ibkit` abre una ventana con todos los kits: verde — tómalo, reloj — espera, rojo — hace falta un rango. «Buscador» es para todos, cada dos días; los demás los da un rango (`rank:` en `game/kits.yml`). `instant-price` vende el kit sin esperar. `maps:` del kit dice dónde se toma: pon tus mapas.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Kits en una ventana" width="800"></a><br><sub>Kits en una ventana</sub></p>

<a id="stickers"></a>
### Stickers

Un sticker es una palabra tras el nick: «Steve Dragón». Se compra el paquete una vez y se usa cualquiera de sus stickers. El color es la rareza. Para verlo en el chat y en TAB, [inserta el placeholder](#tab-cmi-lp). Regalar un paquete:

```
/stickers give Steve heroes
/stickers give Steve all
```

**Tus propios stickers con el ratón (1.6.0).** `/ibe editor` → página 2 → «Stickers».

1. «Nuevo paquete» → escribe un nombre. Es tu categoría, con su color, icono, precio y moneda.
2. Abre el paquete → «Stickers de este paquete» → «Añadir un sticker» → escribe una palabra → elige uno de 16 colores o el tuyo.
3. Un clic en tu sticker cambia el texto y el color, Shift+clic derecho lo borra. También puedes añadir los tuyos a los paquetes ya hechos.

Los paquetes y stickers del plugin no se pueden borrar, pero un paquete se puede apagar. Los jugadores no ven un paquete vacío. Todos ven tus stickers tal como los escribiste, sin traducción.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="Mis ventajas, stickers y cómo se ven en el chat" width="800"></a><br><sub>Mis ventajas, stickers y cómo se ven en el chat</sub></p>

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#stickers).

<a id="sawmill"></a>
### Mina y aserradero

**Mina de una mezcla lista**

1. `/ibmine wand` da [el hacha dorada del plugin](#golden-axe) (una normal no sirve). Clic izquierdo: primera esquina; derecho: segunda.
2. `/ibmine create mine1 rich` llena el sitio. Se rellena sola cada 15 minutos y sube a los jugadores que estén dentro.
3. Cada 250 bloques hay un premio que sube con el nivel. Tu mezcla: en `mine-presets` de `game/zones.yml`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Mezcla | Contenido |
|---|---|
| `starter` | para principiantes: piedra, carbón, cobre, hierro, algo de lapislázuli |
| `rich` | pizarra profunda, minerales y bloques raros de oro, esmeralda y diamante |
| `nether` | netherrack, cuarzo, oro, escombros ancestrales raros |
| `gems` | amatista, lapislázuli, redstone, diamantes, esmeraldas: buena para un rango |

**Un aserradero**

1. Pon árboles: normales, grandes o propios. Las hojas son solo adorno.
2. Selecciona el sitio con la misma hacha dorada, con espacio sobre las hojas más altas.
3. `/ibmine create forest1 forest`: el plugin encuentra los árboles y dice cuántos hay. Si los cambias: `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

Un árbol cae con cinco hachazos y vuelve a crecer al instante. Solo lo ve el jugador, el mundo no cambia, así que nada se pierde ni con una caída del servidor. No suelta troncos, da dinero; cada 12.º árbol paga un premio. No hay espera; si la quieres: `forest.tree-rest-seconds` en `game/zones.yml` (por ejemplo, 20). Dentro no se rompe nada más; el admin edita en creativo.

**El panel lateral**

`board.mode: own` (por defecto): lo dibuja nuestro plugin. TAB oculta el suyo mientras el jugador está dentro y luego lo devuelve. No hay que configurar nada.

`board.mode: placeholders`: lo dibuja TAB. Pon este panel ENCIMA del normal, TAB muestra el primero que encaja; para la mina igual con `=mine`:

```yaml
# plugins/TAB/config.yml  →  scoreboard: scoreboards:
    forest:
      display-condition: "%ibeco_zone%=forest"
      title: "&a&lSawmill"
      lines:
        - "&eLevel %ibeco_zone_level%"
        - "%ibeco_zone_bar% &7%ibeco_zone_percent%%"
        - "&fIncome: &a%ibeco_zone_income%"
        - "&fBonus: &e%ibeco_zone_bonus%"
```

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="La mina y el aserradero: panel, golpes al árbol, pago" width="800"></a><br><sub>La mina y el aserradero: panel, golpes al árbol, pago</sub></p>

<a id="buyer"></a>
### Comprador

`/buyer` abre al comprador. «Meter las cosas» es una ventana como un cofre: pasa objetos a cualquier casilla, el botón verde muestra la suma y cuántos no acepta. Púlsalo y llega el dinero. Lo no vendido vuelve: al cerrar, morir, salir o parar el servidor.

Precios y límite diario son los de `/sell`: `shops/prices.yml` y `sell.daily-limit` en `shops/sell.yml`. Clic izquierdo en una categoría: lista de precios; derecho: subir precios, +3 % por nivel, hasta 10, por separado en cada mapa.

`upgrades.owner: clan` hace la mejora común para todo el clan. No subas mucho el porcentaje: la tienda vende cinco veces más caro y los potenciadores se suman.

La venta automática toma cada 15 segundos el botín de las categorías elegidas. No toca la barra rápida ni lo que tenga nombre o encantamientos. Requiere el extra `auto-sell` y solo funciona en los mapas de `auto-sell.maps` (por defecto Supervivencia).

**Cómo activa el jugador la venta automática.** `/buyer` → «Venta automática» (o directamente `/buyer auto`) → clic en las categorías. Cada una se activa por separado: con los minerales activos, se venden solos, y la madera y el pescado se quedan en el inventario. Las activas brillan; otro clic las apaga. Cada jugador tiene su elección y se recuerda.

Los bloques de construcción y «otros» no se venden solos, para que nadie pierda materiales por error. Al llegar al límite diario, la venta espera al día siguiente. **Ajustes en `shops/buyer.yml`:**

```yaml
# plugins/IBEconomy/shops/buyer.yml
auto-sell:
  enabled: true
  maps: [survival, survival1]   # [] = all
  every-seconds: 15
  hotbar: false
categories:
  blocks:
    auto-sell: false
```

**Un aldeano junto a la mina o el aserradero.** Ponte en el lugar y escribe el primer comando. Un clic abre al instante la ventana de venta: arrastra objetos y el precio se recalcula. El botón verde vende lo que hay en la ventana; el de esmeralda, «Vender todo el inventario», todo lo que tenga precio, aunque no hayas puesto nada. Lo encantado o con nombre propio no se toca.

¿Quieres que abra el menú completo con categorías y niveles, como `/buyer`? El segundo comando. Volver a la ventana: el tercero.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="El comprador: categorías, mejoras, ventana de venta" width="800"></a><br><sub>El comprador: categorías, mejoras, ventana de venta</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Aldeanos listos: comprador, camarero, capataz y almacenero" width="800"></a><br><sub>Aldeanos listos: comprador, camarero, capataz y almacenero</sub></p>

<a id="personal-storage"></a>
### Almacén personal

`/storage` es un cofre personal que siempre va con el jugador: 45 casillas por página, propio en cada mapa. Más páginas se compran en la ventana. Los objetos están en la base de datos y sobreviven a la muerte. Precios en `pages`:

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # la primera página es gratis
  - {price: 5000}                     # la segunda por monedas
  - {price: 120, currency: rubies}    # la tercera por rubíes
```

No borres la línea de una página ya comprada: no verán sus cosas hasta que vuelva (los objetos siguen ahí). `gift-pages` regala páginas a los rangos. `clear-on-wipe: true` vacía los almacenes del mapa al reiniciarlo.

**Dónde no funciona.** `disabled-maps: [hub, lobby, spawn, anarchy]`: por defecto no hay almacén en el hub ni en Anarquía — allí el botín se arriesga en los asaltos, no se guarda a salvo. Si lo quieres en Anarquía, quita `anarchy` y escribe `/ibe reload`.

> [!TIP]
> **Recomendamos prohibir los shulkers.** Por defecto se puede guardar todo, también shulkers con su contenido. Una página tiene 45 casillas, pero con shulkers caben 45 × 27 = 1215 pilas, así que casi nadie necesita comprar más páginas. Abre `plugins/IBEconomy/shops/storage.yml`, busca hacia el final la línea `blocked: []` y **reemplázala** (no añadas otra):
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Luego `/ibe reload`. Los shulkers que ya están dentro no desaparecen: se pueden sacar, pero no volver a meter. `*` significa cualquier letra, así que sirve para todos los colores; otros objetos van en la misma lista con comas, por ejemplo `"SPAWNER"`. Si tu servidor hace wipes, pon también `clear-on-wipe: true` en el mismo archivo; si no, los objetos pasan a la nueva temporada.

<a id="smith"></a>
### Herrero

`/smith` repara el objeto en la mano o todo y encanta: clic, un nivel; Shift + clic, el máximo. La reparación depende del material y del desgaste, el encantamiento del nivel. Precios en `shops/smith.yml`; `0`: no se vende. Descuento de rango: `smith-discount` en `game/ranks.yml`.

Desde 1.5.5 el botón del herrero está en los menús de Anarquía y Supervivencia. También puedes poner un aldeano: `/ibtrader create smith1 enchanter-smith`. No lo confundas con la plantilla `blacksmith`: es un comerciante normal de herramientas y armaduras.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="El herrero: reparar un objeto, repararlo todo, encantamientos" width="480"><br><sub>El herrero: reparar un objeto, repararlo todo, encantamientos</sub></p>

<a id="drinks"></a>
### Bebidas

`/drinks`: el jugador paga y recibe el efecto al momento. No hay objeto, así que nada que copiar ni revender. Repetir suma tiempo, tres raciones como mucho. Bebida propia: copia un bloque en `shops/drinks.yml`, línea `"efecto;nivel;segundos"`. Los vapers están en el archivo pero apagados (`vapes: enabled: false`); si hay niños, déjalo así.

Vapes (1.6.0): encienda «Se venden vapes» en `/ibe editor` → página 2 → «Bebidas» → Vapes y el `/shop` de Supervivencia tendrá la categoría «Vapes» con cinco tipos: menta (velocidad), mango (salto, visión nocturna), frutos rojos (prisa), hielo (resistencia al fuego, respiración acuática), cereza (regeneración, resistencia). Clic derecho es una calada, 20 en cada uno (`puffs`). Efectos, nombres y caladas se cambian ahí; los precios, en `/ibe editor` → página 2 → «Tiendas de los mapas». `in-drinks: true` los muestra también en `/drinks`.

> [!IMPORTANT]
> **Los vapes están desactivados por defecto.** Son solo para servidores con público adulto (18+). Si en su servidor juegan niños, no los active.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Vapers: la categoría en la tienda de Supervivencia, el interruptor y el menú /drinks. Al principio desactivados" width="700"></a><br><sub>Vapers: la categoría en la tienda de Supervivencia, el interruptor y el menú /drinks. Al principio desactivados</sub></p>

<a id="announce"></a>
### Anuncios de pago

El jugador escribe el texto, ve cómo quedará y pulsa «Enviar»; solo entonces se cobra. No pasan palabrotas, enlaces ni direcciones de servidores. Un jugador, cada 10 minutos; dos anuncios, con un minuto entre ellos. Todo en `shops/announce.yml`.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Ventana de clasificación

Dinero, ganancias, asesinatos, tiempo y clanes en una ventana. El reloj cambia el periodo (hoy, semana, desde el wipe, total), el mapa cambia el mapa; abajo, tu puesto y lo que falta para el siguiente. Directo: `/tops kills week`. `skip-maps` oculta los hubs.

<a id="win-screen"></a>
### Pantalla de premio

Un gran texto en el centro en el idioma del jugador: premio de caja, casino, lotería, gran venta, recompensa diaria, logro, puesto en el top. Cada caso se ajusta aparte: desde qué suma, texto, color, sonido, segundos y si también va al chat.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # solo desde 1000
    title: "&a&lYOU WON"      # texto y color propios
    subtitle: "&e+%prize%"
    chat: false               # sin mensaje en el chat
```

<a id="quest-npcs"></a>
### Aldeanos con encargos

El minero, el guardabosques, la granjera, el pescador y el cazador piden cosas cada día, pagan y cogen confianza. Hay cinco niveles: sube la paga, se abren encargos mejores y cada nivel trae un regalo. Ponte en el sitio y colócalos:

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

También sin aldeanos: `/helpers`, `/helpers miner`, acción `helper:miner`. Paga = precio de `/sell` × `pay-factor` (1.6); no pases de 3 o saldrá a cuenta comprar en la tienda. No toman cosas con nombre ni encantamientos. Uno propio: copia un bloque en `npcs`, `/ibtrader create petr villager` y `/ibtrader set petr action helper:tu_bloque`.

Los aldeanos trabajan en Supervivencia y Anarquía, la confianza es aparte en cada mapa. En el hub están apagados (`disabled-maps: [hub, lobby, spawn]`), para que el pago no vaya al saldo del hub. Buenos sitios: el spawn del mapa o junto a la mina, con el comprador.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="Un aldeano de misiones, bebidas con efectos y el herrero" width="800"></a><br><sub>Un aldeano de misiones, bebidas con efectos y el herrero</sub></p>

<a id="clan-extras"></a>
### Clan: kit, reglas y silencio

- `/clan kit` — un kit por miembro al día en cada mapa; el nivel del clan decide el contenido (`kit` en `clans/clans.yml`). Un recién llegado espera 24 horas. Lo que da cada nivel se ve en `/clan` → «Niveles del clan»; hasta el nivel 2 el botón del kit es gris.
- `/clan rules <text>` — reglas del clan, líneas separadas con `;`. El nuevo las ve al entrar, `/clan rules` las muestra otra vez, `/clan rules -` las quita.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — el jugador no puede escribir en el chat del clan. Para quien puede expulsar; también hay botón en la ventana del miembro.

<a id="sale-history"></a>
### Inventario entero e historial de ventas

- `/ah sellinv <price>` — cada pila del inventario es un lote a ese precio. La barra rápida se queda; con `all` al final también se vende. También en el mercado de rubíes: `/dmarket sellinv 5`.
- `/ah sales` — los últimos 45 tratos: qué, por cuánto, a quién, en qué mapa y cuándo. También un botón en «Mis lotes».

<a id="editor-154"></a>
### El editor: comerciantes, kits, cajas

`/ibe editor` → **Todos los comerciantes**: todos los que has puesto, con su lugar. Abre el tuyo y pulsa «Borrar al comerciante» con Shift: desaparece con sus artículos. Aún más rápido: míralo y Shift+clic derecho. Las tiendas incluidas están en «Artículos de los comerciantes» y no se borran.

**Los kits** aparecen con los mismos nombres que en `/ibkit`; la línea gris es el nombre en `game/kits.yml`. Un kit incluido se apaga, no se borra. «Precio: gratis» es una vez por espera; «Precio sin esperar», lo que cuesta tomarlo antes.

**Quién puede tomar un kit.** El botón «Rango» es un grupo de LuckPerms: lo toman los jugadores de ese grupo o superior, sin otro permiso. «Permiso: -» es normal: es un permiso adicional para tus kits. Todos los kits: `ibeconomy.kit.all`.

**Un kit como premio de caja.** El kit entero, sin rango ni espera. Las cajas incluidas ya tienen kits y rangos nuevos; la actualización los pone en todos los servidores, el archivo anterior: `backups/old-files/cases-templates.yml.before-1.5.4`; tus propias cajas no cambian. Para añadirlo tú:

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### La web en las descripciones

Escribe la dirección una vez y será la primera línea gris de todas las descripciones, una línea del panel de la mina y el aserradero y el enlace «Recargar» cuando falten rubíes. Vacío: no se muestra. En un menú tuyo se oculta con `site: false` en su archivo.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI y LuckPerms: qué escribir y dónde

Hace falta PlaceholderAPI. Haz una copia del archivo antes de editarlo.

**TAB: rango antes del nick, sticker después.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

Qué es cada cosa: `%ibeco_prefix%` — el prefijo propio del jugador (de `/ranks my`), `%ibeco_clan_tag_%` — la etiqueta del clan, `%luckperms-prefix%` — el prefijo del rango en LuckPerms, `%rel_ibeco_sticker%` — el sticker en el idioma de quien mira. Lo que el jugador no tiene no se muestra y no deja espacios de más. No pongas espacios entre ellos: ya van dentro. Luego `/tab reload`. Resultado: `[Max] [WOLF] [Dragon] Steve`.

**El orden en la lista de TAB** se pone aparte, en `plugins/TAB/config.yml`. Un grupo que no esté ahí va al final. Escribe tus grupos del más alto al más bajo y luego `/tab reload`:

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**El chat de CMI.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` es para jugadores con el permiso `cmi.chatgroup.1`, `.2`, `.3`. Si lo olvidas, no tendrán prefijo ni sticker en el chat. Luego `/cmi reload`. `%rel_…%` no funciona en el chat, solo en TAB. Si el chat lo dibuja otro plugin (por ejemplo LPC), pon los mismos placeholders en su formato, no en CMI.

**Comprobación:** `/papi parse me %ibeco_prefix%` muestra tu prefijo propio, `/papi parse me %luckperms_prefix%` — el de LuckPerms.

**Otra forma: el nombre del rango en el idioma de cada jugador.** `%rel_ibeco_rank_prefix%` en TAB y `%ibeco_rank_prefix%` en el chat muestran el prefijo propio y, si no hay, el nombre traducido del rango (sin corchetes). Entonces no des prefijo de LuckPerms a los diez grupos, o el rango saldrá dos veces: `Dragón[Dragon]`.

**LuckPerms: los diez rangos, listos para pegar en la consola.**

En la consola sin barra. Los comandos (`/hat`, `/fly`, casas) son de CMI; en EssentialsX los permisos se llaman distinto (`essentials.hat`, `essentials.fly`), los grupos son iguales.

```
/lp creategroup vip
/lp group vip setweight 30
/lp group vip meta setprefix 30 "&a[VIP] &f"
/lp group vip permission set cmi.command.hat true
/lp group vip permission set cmi.command.workbench true
/lp group vip permission set cmi.command.ender true
/lp group vip permission set cmi.command.sethome.2 true

/lp creategroup vipplus
/lp group vipplus setweight 35
/lp group vipplus meta setprefix 35 "&b[VIP+] &f"
/lp group vipplus parent add vip
/lp group vipplus permission set cmi.command.feed true
/lp group vipplus permission set cmi.command.dback true
/lp group vipplus permission set cmi.command.sethome.3 true

/lp creategroup premium
/lp group premium setweight 40
/lp group premium meta setprefix 40 "&9[Premium] &f"
/lp group premium parent add vipplus
/lp group premium permission set cmi.command.fly true world=survival
/lp group premium permission set cmi.colors.publicmessage.* true
/lp group premium permission set cmi.command.sethome.4 true

/lp creategroup deluxe
/lp group deluxe setweight 45
/lp group deluxe meta setprefix 45 "&d[Deluxe] &f"
/lp group deluxe parent add premium
/lp group deluxe permission set cmi.command.pweather true
/lp group deluxe permission set cmi.command.ptime true
/lp group deluxe permission set cmi.command.sethome.5 true

/lp creategroup legend
/lp group legend setweight 50
/lp group legend meta setprefix 50 "&6[Legend] &f"
/lp group legend parent add deluxe
/lp group legend permission set cmi.command.glow true
/lp group legend permission set cmi.command.sethome.6 true

/lp creategroup ultra
/lp group ultra setweight 55
/lp group ultra meta setprefix 55 "&c[Ultra] &f"
/lp group ultra parent add legend
/lp group ultra permission set cmi.command.nick true
/lp group ultra permission set cmi.fullserver.bypass true
/lp group ultra permission set cmi.command.sethome.8 true

/lp creategroup warden
/lp group warden setweight 60
/lp group warden meta setprefix 60 "&2[Griefer's Bane] &f"
/lp group warden parent add ultra
/lp group warden permission set cmi.command.sethome.10 true

/lp creategroup dragon
/lp group dragon setweight 65
/lp group dragon meta setprefix 65 "&5[Dragon] &f"
/lp group dragon parent add warden
/lp group dragon permission set cmi.colors.nickname.* true
/lp group dragon permission set cmi.command.sethome.12 true

/lp creategroup thunder
/lp group thunder setweight 70
/lp group thunder meta setprefix 70 "&e[Thunderer] &f"
/lp group thunder parent add dragon
/lp group thunder permission set cmi.command.sethome.15 true

/lp creategroup absolute
/lp group absolute setweight 75
/lp group absolute meta setprefix 75 "&#ff2d55[ABSOLUTE] &f"
/lp group absolute parent add thunder
/lp group absolute permission set cmi.command.sethome.20 true
```

**El peso (`setweight`)** dice qué grupo está más alto. Si un jugador tiene varios grupos, se muestra el prefijo del que tiene más peso. Sin peso, los grupos nuevos quedan al final de `/lp editor`, por debajo de `default`. El número tras `setprefix` es la prioridad del prefijo: ponlo igual al peso. El personal va por encima de los rangos, por ejemplo: builder 78, admin 80, owner 99.

| Grupo | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Peso | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

¿Ya existen los grupos? Usa solo las líneas `setweight` y `setprefix`, y borra antes el prefijo viejo del grupo: dos prefijos se estorban. Si en el chat ves las letras `&#ff2d55` en vez de un color, tu chat no conoce esos colores: escribe `&4`.

¿Dudas con un permiso de tu versión de CMI? En el juego: `/cmi checkperm hat`. Parcelas, lotes, sueldo, trabajos y descuentos no necesitan comandos: el plugin los toma de `game/ranks.yml` según el grupo.

> [!WARNING]
> Permite `/fly` solo en Supervivencia, si no la Anarquía pierde sentido. En LuckPerms se puede dar para un mundo: `/lp group premium permission set cmi.command.fly true world=survival`. `survival` es el nombre de la carpeta de tu mundo, pon el tuyo.

---

<a id="v154-lists"></a>
## 60. 1.5.4: todos los comandos, permisos, placeholders, acciones y aldeanos

**Comandos**

| | | |
|---|---|---|
| `/shop [category]` | tienda de este mapa | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | rangos; tus extras; prefijo propio | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | quitar el prefijo o el mensaje de entrada | `ibeconomy.ranks.admin` |
| `/ibkit` | ventana de kits | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | stickers; quitar | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | regalar un paquete | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | comprador, ventana de venta, venta automática | `ibeconomy.buyer` |
| `/storage [page]` | almacén personal | `ibeconomy.storage` |
| `/smith` | reparación y encantamientos | `ibeconomy.smith` |
| `/drinks` | bebidas con efectos | `ibeconomy.drinks` |
| `/announce <text>` | anuncio de pago | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | clasificación | `ibeconomy.tops` |
| `/helpers [name]` | aldeanos con encargos | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | todo el inventario; historial | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | kit, reglas, silencio | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | dar una herramienta 3×3 | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | mina o aserradero listo; volver a buscar árboles | `ibeconomy.mine.admin` |

**Otros permisos**

| | |
|---|---|
| `ibeconomy.kit.all` | todos los kits de rango sin el rango |
| `ibeconomy.announce.color` | colores en anuncios |
| `ibeconomy.announce.bypass` | anuncios sin espera |
| `ibeconomy.rank.<flag>` | un extra sin rango, por ejemplo `ibeconomy.rank.trail` |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | rango: idioma del servidor (chat), del jugador, de quien mira (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | su id; estrellas |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | prefijo propio o vacío; prefijo propio o, si no hay, el rango |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | el sticker; vacío si no hay |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` o vacío; nombre del sitio |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | nivel, barra, porcentaje, XP y cuánta falta |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | ingresos de esta visita, de hoy, hasta el premio (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | mina: cuándo se rellena, qué % queda |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | niveles del jugador, en cualquier sitio |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | progreso de nivel, árboles talados y dinero ganado; para minas `zone_mine_…`, bloques picados. En cualquier sitio |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | vendido hoy, límite, si la venta automática está activa |
| `%ibeco_buyer_level_<category>%` | nivel de una categoría: ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | páginas del jugador en este mapa; máximo |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | nivel de confianza, puntos, encargos de hoy: miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Camino del novato |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | cuántos traslados quedan hoy, `∞` — sin límite; el precio común |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | id de la arena del jugador o vacío; su nombre |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | luchadores en su arena; en la arena con ese id, se ve desde cualquier sitio |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | en esta visita: muertes causadas, muertes, racha, ganancias |
| `%ibeco_arena_combat%` (1.6.0) | línea «en combate» o «puede salir» |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | puesto en el top de la semana, muertes en total, líder y las suyas |
| `%ibeco_arenakills_week%` (1.6.0) | muertes propias en arenas: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | puesto en el top de la arena |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | muertes en duelos: `day`, `week`, `wipe`, `all`; puesto en el top de duelos |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | si el jugador está en combate (`true`/`false`), cuántos segundos, con quién |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | si el jugador está en duelo, rival, su salud, apuesta, tiempo |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | tipo de duelo y kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | duelos ganados y perdidos |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | qué hay ahora y cuándo el siguiente; igual con `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | concurso: puntos, puesto, los tres primeros |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | jefe: nombre, salud, salud total, su daño |
| `%ibeco_boss_tier%` (1.6.2) | nivel del jefe |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | los mejores por daño |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | mensajero: metros al destinatario, tiempo, paquetes que quedan hoy |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | trabajos del jugador, permitidos, suma de niveles, trabajadores en el servidor |
| `%ibeco_site%` | dirección de `server-site` |

**Acciones para botones, hologramas y aldeanos**

En un archivo de menú: `[action] buyer`. Holograma-botón y clic en cualquier holograma:

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Aldeanos listos**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Camino del novato: `/path` (1.5.7)

Entra un jugador nuevo y no sabe qué hacer. El plugin lo guía: en el chat aparecen un paso, una pista y el botón **[Abrir]**. Hecho: premio y siguiente paso. Al final, un gran premio.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path: la ruta del novato" width="480"></a><br><sub>/path: la ruta del novato</sub></p>

**Quién lo ve.** Solo quien entra al servidor por primera vez, y una sola vez. Los antiguos no ven nada, ni siquiera después de un wipe. No hay que activarlo a cada uno: entra alguien nuevo y el camino empieza solo.

| Servidor | Al principio |
|---|---|
| Instalaste 1.5.7 como primera versión | Activado |
| Actualizaste desde una versión anterior | Apagado: mira los pasos y actívalo tú |

**Activarlo y probarlo**

1. `/ibe editor` → «Misiones, trabajos, premios» → «Camino del novato» → «El camino».
2. «Probarlo tú mismo» o el comando `/path start`: te conviertes en novato y lo ves todo con sus ojos. Al acabar, `/path stop`.
3. Dárselo a un jugador antiguo: `/path start <nombre>`.

**Dónde funciona.** Anarquía y Supervivencia tienen pasos distintos y cada mapa guarda su progreso. En el hub no hay pasos: allí se le dice al novato a qué mapas ir y se le dan botones.

**Anarquía**

| | Paso | Pista | Premio |
|---|---|---|---|
| 1 | Abre el menú | Ahí está todo: dinero, tienda, trabajos, protecciones. Clic derecho con el reloj de la casilla 9 o el botón de abajo. | 100 |
| 2 | Coge un kit | Armadura, herramientas y comida gratis. Los kits gratuitos están marcados en la ventana. | 100 |
| 3 | Pica mineral: 15 | Cada mineral da dinero al momento. Busca la mina o cava hacia abajo. | 200 |
| 4 | Gana vendiendo: 300 | Ten un objeto en la mano y escribe /sell, o mete todo en la ventana de venta. | 200 |
| 5 | Coloca tu primera protección | Compra un bloque de protección, ve donde estará tu casa y colócalo. Nadie podrá romper nada dentro mientras el bloque siga en pie. | 200 + una llave de caja |
| 6 | Abre una caja | Por la protección te dieron una llave. Úsala: ¡puede tocarte cualquier cosa! | 150 |
| 7 | Mata mobs: 15 | Cada mob hostil paga. Lo más fácil es de noche, con la armadura del kit. | 250 |
| 8 | Únete a un clan o crea el tuyo | Juntos es más fácil: base, almacén y guerras. La lista de clanes está en la ventana. | 300 |
| 9 | Pon algo en la subasta | Ten un objeto en la mano y escribe /ah sell y un precio. ¡Los jugadores pagan más que la tienda! | 250 |
| | **El gran premio** | | **2500 + una llave de caja** |

**Supervivencia**

| | Paso | Pista | Premio |
|---|---|---|---|
| 1 | Abre el menú | Ahí está todo: dinero, tienda, trabajos, protecciones. Clic derecho con el reloj de la casilla 9 o el botón de abajo. | 100 |
| 2 | Consigue un trabajo | Al minero le pagan por el mineral, al granjero por la cosecha, al cazador por los mobs. A más nivel, más paga. | 200 |
| 3 | Tala árboles en el aserradero: 5 | Golpea el tronco con un hacha varias veces: el árbol cae y te pagan. Los árboles vuelven a crecer. | 200 |
| 4 | Gana vendiendo: 500 | Ten un objeto en la mano y escribe /sell, o mete todo en la ventana de venta. | 200 |
| 5 | Compra algo en la tienda | Bloques, comida, herramientas, por secciones. Haz clic en un objeto y elige cuántos. | 150 |
| 6 | Coloca tu primera protección | Compra un bloque de protección y colócalo donde estará tu casa. Es para siempre: nadie rompe ni coge nada dentro. | 200 + una llave de caja |
| 7 | Recoge el premio diario | Entra cada día: cuanto más larga la racha, mayor el premio. | 100 |
| 8 | Ayuda a un aldeano | Trae lo que pide un aldeano: paga y empieza a confiar. Más confianza, mejor paga. | 250 |
| 9 | Mete dinero en el banco | El dinero del banco crece solo y no se pierde al morir. | 200 |
| 10 | Pon algo en la subasta | Ten un objeto en la mano y escribe /ah sell y un precio. ¡Los jugadores pagan más que la tienda! | 250 |
| | **El gran premio** | | **2500 + una llave de caja** |

**Cambiar los pasos.** «Camino del novato» → el mapa. Los pasos van de arriba abajo: Shift+clic sube un paso, Shift+clic derecho lo borra, «Añadir» añade uno. En la ficha del paso: «Nombre», «Pista», «Qué hacer», «Cuántos», «Qué abre» y el premio. «Ajustes generales»: el gran premio, los mapas y adónde lleva el botón «Ir a este mapa». «Un camino para otro mapa» crea un camino para cualquier otro mapa.

**Qué puede ser un paso** (y una misión de `/quests`)

| Tipo | Qué hacer |
|---|---|
| `sell-money` | Ganar vendiendo |
| `sell-items` | Vender objetos |
| `mine` | Picar mineral |
| `kill` | Matar mobs |
| `chop` | Talar en el aserradero |
| `auction-lot` | Poner un lote en la subasta |
| `auction-sell` | Vender en la subasta |
| `auction-buy` | Comprar en la subasta |
| `case-open` | Abrir una caja |
| `casino-play` | Jugar en el casino |
| `daily` | Recoger el premio diario |
| `helper` | Encargo de un aldeano |
| `job-join` | Conseguir un trabajo |
| `clan-join` | Unirse o crear un clan |
| `privat-place` | Colocar una protección |
| `shop-buy` | Comprar en la tienda o a un mercader |
| `kit` | Coger un kit |
| `menu` | Abrir el menú |
| `bank` | Ingresar en el banco |
| `pay` | Enviar dinero a un jugador |
| `order` | Hacer un pedido |
| `realty` | Comprar o alquilar una casa |
| `map-visit` | Visitar un mapa |

- Si la función del paso está apagada (sin subasta, sin aserradero, sin WorldGuard), se omite solo.
- Lo que el novato hizo antes de tiempo cuenta al momento cuando le toca.
- Un paso se puede omitir: `/path` → Shift+clic derecho. Entonces no hay premio por él ni gran premio al final. Para prohibirlo: `allow-skip: false`.
- «Recordar cada»: el paso actual se repite en el chat; 0, nunca.
- Placeholders para TAB y el marcador: `%ibeco_path%` es el paso actual, `%ibeco_path_step%` es `3/9`. Vacíos para quien no hace el camino.
- **El botón «Ir a este mapa»** (1.5.8) lleva al novato al mapa de este camino. No hay que ajustar nada: el lugar sale de los mapas elegidos para el camino, se llamen como se llamen.
  - Si el grupo de ese mapa tiene un hub o un lobby (`hub`, `lobby` o `spawn` en el nombre del mundo), el jugador llega allí. Si no, al mundo normal del mapa: `anarchy: [Anarchy, Anarchy_Hub]` lleva a `Anarchy_Hub`, `survival: [survival1, survival1_nether]` a `survival1`.
  - Desde el hub general es al instante. Desde otro mapa hay que quedarse quieto 5 segundos, para que nadie huya así de una pelea.
  - ¿Otro lugar? El camino → «Ajustes generales» → **Botón «Ir a este mapa»** → elige un mundo de la lista. «Solo» lo deja como antes. Si los mapas están en otro servidor de la red, se abre el menú del hub, con el botón de ese mapa.
- Lo mismo en el archivo `game/newbie-path.yml`. Comando `/path`, permiso `ibeconomy.path` (lo tienen todos).

<a id="item-transfer"></a>
## 62. Trasladar objetos entre Anarquías: `/moveitems` (1.5.8)

El servidor tiene varias Anarquías y un jugador quiere pasar a otra con sus cosas. Va al aldeano «Traslado de objetos», elige una Anarquía, mete los objetos en una ventana y paga rubíes. Los objetos salen del inventario y esperan en la otra Anarquía en `/ibmail`. Un solo precio por todo el traslado: una espada o 45 pilas cuestan lo mismo.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Traslado de objetos: el aldeano, la ventana con objetos y precio, la elección de Anarquía" width="700"></a><br><sub>Traslado de objetos: el aldeano, la ventana con objetos y precio, la elección de Anarquía</sub></p>

Funciona en un servidor con varios mapas y en una red de servidores. Los inventarios de Multiverse-Inventories y plugins parecidos no se tocan.

**Qué hace el jugador**

1. Va a la Anarquía donde están los objetos. Hace clic en el aldeano o escribe `/moveitems`.
2. Ve todas las demás Anarquías: el precio y cuántos jugadores hay allí ahora. Pulsa la que quiera.
3. Pone los objetos en las casillas de arriba o pulsa «Meter todo»: entra todo lo permitido y la armadura puesta se queda.
4. Si quiere, pulsa «Llevar dinero»: 25 %, 50 %, 75 % o todo el dinero de este mapa. No se cobran más rubíes por ello.
5. Pulsa el botón verde «Trasladar» y otra vez: «¿Seguro?». Solo entonces se cobran los rubíes.
6. Va a esa Anarquía. En el chat sale el botón **[Abrir el correo]**: un clic y luego recoger todo. Lo mismo abren el botón «Tus objetos están aquí» en la ventana `/moveitems` y el comando `/ibmail`.

Cambió de idea antes de pagar — cerró la ventana, salió del servidor, murió, se teletransportó — los objetos vuelven (tras una muerte caen junto con los demás).

**Cómo configurarlo: un servidor, varias Anarquías**

1. Una Anarquía es una línea en `world-groups` en `config.yml`, junto con su hub: `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. Los nombres pueden ser cualquiera. [Cómo hacer varias Anarquías](#several-anarchies).
2. Ve a la primera Anarquía o a su hub y ponte donde deba estar el aldeano. `/ibe editor` → «Traslado de objetos» → «Colocar al aldeano» con Shift+clic izquierdo. Este mapa entra solo en la lista.
3. «Añadir mapa» → elige los demás mapas, uno a uno o «Añadir todas las Anarquías». Salen de `world-groups`, no hay que escribir nada. Tampoco confirmar: ya se puede trasladar entre todos los mapas de la lista, ida y vuelta.
4. Pon un aldeano también en los demás mapas, o que los jugadores escriban allí `/moveitems`. Luego pulsa «Abrir como jugador» y mira la ventana.

**Lo decide la lista, no los nombres.** Si un mapa no está en la lista, no se traslada nada a él. Por eso Supervivencia simplemente no se añade. El hub y su Anarquía son un grupo, o sea, una línea de la lista: el jugador envía los objetos desde el hub de una Anarquía y los recoge con `/ibmail` en el mismo hub de la otra.

<a id="item-transfer-example"></a>
### Ejemplo: 4 Anarquías de principio a fin

Supongamos que tienes 4 Anarquías iguales. Cada una tiene su hub, y desde el hub el jugador se teletransporta al mapa. Usa tus propios nombres de mundos, estos son solo un ejemplo.

**Paso 1. Grupos de mapas.** Archivo `plugins/IBEconomy/config.yml`, sección `world-groups`. Una Anarquía es una línea: a la izquierda el nombre del grupo; entre corchetes, su hub, el mapa, el Nether y el End.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Paso 2. Nombres bonitos.** Sección `group-names` del mismo archivo. Así verán los jugadores las Anarquías en las ventanas. Si no hace falta, sáltalo.

```yaml
group-names:
  anarchy: "Anarquía"
  anarchy2: "Anarquía 2"
  anarchy3: "Anarquía 3"
  anarchy4: "Anarquía 4"
```

Guarda el archivo y escribe `/ibe reload`.

**Paso 3. Un inventario para el hub y su Anarquía.** Si Multiverse-Inventories separa los inventarios, el hub y el mapa de una Anarquía deben estar allí en un mismo grupo (comando `/mvinv group`). Si no, lo recogido del correo en el hub se queda en el hub. Si no separas inventarios, sáltalo.

**Paso 4. El aldeano.** Ve al hub de la primera Anarquía y ponte donde deba estar. `/ibe editor` → «Traslado de objetos» → Shift+clic izquierdo en «Colocar al aldeano». «Anarquía» aparece enseguida en la lista.

**Paso 5. Las demás Anarquías.** En la misma ventana: «Añadir mapa» → «Anarquía 2». Igual con «Anarquía 3» y «Anarquía 4». No añadas los hubs aparte: ya están dentro de sus grupos.

**Paso 6. Aldeanos en los demás hubs.** Ve a los hubs 2, 3 y 4 y coloca uno en cada uno, como en el paso 4.

**Lo que debe salir.** Cuatro iconos en la ventana «Traslado de objetos»: Anarquía, Anarquía 2, Anarquía 3, Anarquía 4, y el interruptor dice «Funciona, mapas de destino: 4». En el archivo `game/item-transfer.yml` se ve así:

```yaml
maps:
  anarchy:
    opened: "2026-12-28"
  anarchy2:
    opened: "2026-12-28"
  anarchy3:
    opened: "2026-12-28"
  anarchy4:
    opened: "2026-12-28"
```

**Compruébalo.** En el hub de la primera Anarquía pulsa el aldeano → «Anarquía 2» → mete un objeto → el botón verde dos veces. Ve al hub 2 y escribe `/ibmail`: el objeto está ahí. Devuélvelo de la misma forma.

**Cinco Anarquías, diez, más**: todo igual, otra línea en `world-groups`, `/ibe reload`, «Añadir mapa», un aldeano en el hub nuevo.

**Anarquías en servidores distintos.** Sus mundos pueden llamarse igual, pero el nombre del grupo a la izquierda debe ser distinto en cada servidor: `anarchy: [Anarchy_Hub, Anarchy]` en el primero, `anarchy2: [Anarchy_Hub, Anarchy]` en el segundo. Después mira «Red de servidores», más abajo.

**Se abrió una Anarquía nueva**

`/ibe editor` → «Traslado de objetos» → «Añadir mapa» → la nueva. Eso es todo: todos la ven en la ventana, con el precio común de 50 rubíes. Si quieres, dale su precio, nombre e icono y coloca allí un aldeano. Puede haber cuantas Anarquías quieras, diez o más.

**Los botones de un mapa**

Pulsa un mapa de la lista y se abre su ficha.

| Botón | Qué hace |
|---|---|
| Precio de un traslado aquí | Clic +5, clic derecho −5, Shift+clic — escribir un número. 0 — gratis. Sin tocar — vale el precio común |
| Abierto para traslados | Apagado — aquí no se puede traer nada, pero sí llevarse objetos de aquí. Así se hace un traslado en un solo sentido: de la Anarquía 1 a la 2, y no al revés |
| Nombre | Cómo se llama el mapa en la ventana: `&c&lAnarquía 2`. Vacío — el nombre de `config.yml` |
| Icono | Pulsa cualquier objeto de tu inventario, abajo |
| Día de apertura | Solo hace falta para «Mapa nuevo cerrado, días» |
| Eliminar | Shift+clic. El reloj (deshacer) lo devuelve |

En la lista: Shift+clic — un puesto antes, Shift+clic derecho — eliminar.

**Ajustes generales**

`/ibe editor` → «Traslado de objetos» → «Ajustes generales». Lo mismo está en el archivo `game/item-transfer.yml`.

| Ajuste | Al principio | Qué significa |
|---|---|---|
| `price` | `50` | precio de un traslado para los mapas sin precio propio |
| `currency` | vacío | vacío — la moneda de donación (rubíes); o el nombre de otra, por ejemplo `dollars` |
| `per-day` | `3` | cuántos traslados al día tiene un jugador, 0 — sin límite |
| `new-map-days` | `0` | una Anarquía nueva está cerrada a los traslados estos días desde su apertura, para que los ricos no la dominen. 0 — abierta enseguida |
| `combat-seconds` | `15` | tras un combate con un jugador no hay traslados durante estos segundos |
| `slots` | `45` | cuántas pilas caben en un traslado, 1–45 |
| `money.enabled` | `true` | el botón «Llevar dinero» |
| `money.fee-percent` | `0` | comisión sobre el dinero, % |
| `money.max` | `0` | no más de esto por traslado, 0 — sin límite |
| `blocked` | shulkers, cofres, barriles, sacos | lo que no se puede trasladar; `*` — cualquier letra: `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — los bloques de protección se pueden trasladar. Al principio no: en el mapa nuevo se fabrican o se compran otra vez. Los bloques normales de hierro, oro y diamante no cuentan como protección y sí se trasladan |

Nunca se trasladan, digan lo que digan los ajustes: billetes y monedas, el objeto del menú y todo lo que tenga objetos dentro. Las protecciones ya puestas se quedan siempre en su mapa.

**Ejemplo del archivo**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # precio común
  anarchy2:
    price: 80                 # precio propio
    name: "&c&lAnarquía 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # para new-map-days
```

Editado a mano: `/ibe reload`.

**Red de servidores (BungeeCord, Velocity)**

1. La red ya debe funcionar: una base MySQL y `network.enabled: true` en cada servidor. [Cómo conectar servidores](NETWORK.es.md).
2. En el primer servidor rellena la lista en el editor. La Anarquía de otro servidor no sale entre los mapas listos: pulsa «Escribir el nombre» y pon su grupo de `world-groups` de aquel servidor, por ejemplo `anarchy2`.
3. Copia `game/item-transfer.yml` a todos los servidores y escribe allí `/ibe reload`: la lista y los precios deben ser iguales.
4. Coloca un aldeano en cada servidor.

El jugador traslada los objetos, pasa al otro servidor como siempre y los recoge allí con `/ibmail`. El límite diario es común para toda la red. Cada objeto lo entrega un solo servidor, así que no se puede duplicar.

**Comandos, permisos, placeholders**

| Qué | Para qué |
|---|---|
| `/moveitems` · `/itemmove` | abrir la lista de Anarquías |
| `/moveitems anarchy2` | abrir enseguida la ventana de esa Anarquía |
| `/ibtrader create mover item-mover` | colocar al aldeano con un comando |
| `/ibholo create move1 button moveitems` | un botón de holograma |
| `[action] moveitems` | un botón en tu propio menú |
| `ibeconomy.moveitems` | puede trasladar objetos, lo tienen todos |
| `ibeconomy.moveitems.unlimited` | sin límite diario, no lo tiene nadie |
| `%ibeco_moveitems_left%` | cuántos traslados quedan hoy, `∞` — sin límite |
| `%ibeco_moveitems_price%` | el precio común |

**Si algo va mal**

| Qué se ve | Por qué |
|---|---|
| «Desde aquí aún no hay a dónde trasladar objetos» | No hay otro mapa en la lista. Añádelo |
| «Solo se trasladan objetos desde estos mapas» | El mapa no está en la lista y no tiene aldeano, por ejemplo el hub común o Supervivencia |
| Mensaje de que ese objeto no se puede trasladar | Un shulker, un cofre u otra cosa de `blocked` |
| «No quedan traslados hoy» | El límite diario. Empieza de nuevo a medianoche |
| Tras el traslado los objetos no están en el inventario | Están en `/ibmail`, y solo en la Anarquía de destino. Esperan todo lo necesario |
| Escribes `/mail` y sale el correo de otro plugin | CMI y EssentialsX tienen el mismo comando. Pulsa **[Abrir el correo]** en el chat o escribe `/ibmail`: siempre es el correo de IB Economy |
| Cómo apagarlo | `/ibe editor` → «Traslado de objetos» → el primer botón, o `enabled: false` |

---

<a id="v160"></a>
## 63. Novedades de 1.6.0: por dónde empezar

En esta versión hay arenas PvP y arenas de duelos, modo combate (en vez de DeluxeCombat), airdrop, comerciante secreto, concursos, jefe, mensajero, copia de seguridad completa y una segunda página del editor. Todo se hace con el ratón, no hace falta escribir nada en archivos.

Tras actualizar, nada nuevo se activa solo: primero marque los mapas. Los menús de sus jugadores también quedan como estaban, los botones nuevos los añade usted.

**¿Actualiza desde 1.5.8?** Pare el servidor, cambie el jar y arránquelo. El plugin hace el resto:

- el dinero, los hologramas, los aldeanos, las cajas, los menús y sus ajustes se quedan. El `config.yml` anterior se guarda en `backups/config`;
- nada nuevo empieza solo: marque antes los mapas;
- cambian unos pocos precios de `/shop`: manzana dorada encantada 90 → 20 rubíes, 16 manzanas doradas 60 → 20 rubíes, y en Anarquía son algo más baratas las manzanas, la dinamita y las cargas de viento. Si puso su propio precio, se queda el suyo;
- los artículos de combate de Anarquía tienen dos precios: clic izquierdo, dólares; clic derecho, rubíes (o al revés). Ambos se cambian en «Tiendas de los mapas»; para quitar el segundo, póngalo a 0;
- el botón «Arena PvP» de los menús de Anarquía y Survival abre la arena del plugin. Mientras no haya arena ejecuta `/warp pvp`, como antes. Si tampoco existe ese comando, el jugador lee que el PvP aún no está configurado.

| Qué hay de nuevo | | |
|---|---|---|
| **[Arenas PvP](#pvp-arena)** | `/arena` | arena redonda o rectangular, valla invisible, reglas propias, premio por muerte, marcador y top |
| **[Duelos con apuesta](#duels)** | `/duel` | un jugador reta a otro, el ganador se lleva el bote |
| **[Modo combate](#combat-mode)** | `/pvpmode` | tras un golpe no se escapa con un comando; quien sale del juego muere |
| **[Airdrop](#airdrop)** | `/mapevents` | una caja con objetos cae del cielo, las coordenadas están en el chat |
| **[Comerciante secreto](#secret-trader)** | `/mapevents` | viene por poco tiempo con objetos raros |
| **[Concursos](#contests)** | `/contest` | quién pesca más, pica más, tala más |
| **[Jefe](#boss)** | `/mapevents` | todos lo golpean juntos, el premio se reparte según el daño |
| **[Mensajero](#courier)** | `/courier` | llevar un paquete por dinero |
| **[Brújula](#event-compass)** | `/ibe editor` | una flecha hacia el airdrop, el comerciante secreto y el destinatario del paquete; se activa por separado. Los admins reciben un botón de teletransporte |
| **[Objetos de combate](#battle-items)** | `/battleitems` | la lista de objetos de combate y sus recetas |
| **[Cofre de la muerte](#death-chest)** | `/mapevents` | según el horario en una arena PvP, se lo lleva el primero |
| **[Tiendas de los mapas con el ratón](#server-shop)** | `/ibe editor` | categorías, artículos, precios y monedas del `/shop` de cada mapa |
| **[Sus propios stickers](#stickers)** | `/ibe editor` | paquetes propios, palabras propias y 16 colores |
| **[Trampa: un cubo de obsidiana](#trap)** | `/trap` | la receta y cómo usar la trampa |
| **[Copia de seguridad completa](#full-backup)** | `/ibe backup` | toda la base de datos y todos los archivos en un solo archivo zip |
| **[Editor, página 2](#editor-page-2)** | `/ibe editor` | pase, eventos, logros, clanes, casino y todo lo nuevo |
| **[Premios para los tres primeros](#boss-prizes)** | `/ibe editor` | dinero, objetos y comandos para los puestos 1–3: jefe y concursos |
| **[Palabras en comandos](#command-words)** | `/ibe editor` | `%player%`, cualquier placeholder y ejemplos listos |
| **[Cada botón de la página 2](EDITOR.es.md)** | `/ibe editor` | qué hace, el valor inicial, la clave del archivo |
| **[Cada comando](#every-command)** | — | otros nombres, subcomandos, permisos |

<a id="work-maps"></a>
### Primero marque los mapas

Cada función nueva solo funciona en los mapas que usted eligió. Si no hay ningún mapa marcado, no funciona en ninguna parte, aunque la función esté activada.

1. Escriba `/ibe editor` y pulse abajo «Página siguiente».
2. Haga clic en la función, por ejemplo «Airdrop».
3. Pulse «Dónde funciona». Se abre la lista de todos los mapas de su servidor.
4. Haga clic en los mapas donde debe funcionar: los marcados llevan una marca. Listo, no hay que recargar nada.

> [!IMPORTANT]
> Un mapa es un grupo de `world-groups` en `config.yml`. El mundo normal, el Nether y el End de una Anarchy junto con su hub son un solo mapa. Si falta un mapa en la lista, añádalo allí primero.
>
> ¿Aún no hay grupos de mapas (`world-groups: {}`, como recién instalado)? Entonces la lista muestra los propios mundos. Marca tu mundo normal, por ejemplo `world`: su Nether y su End van con él.

Lo mismo en un archivo:

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**«Dónde funciona» y «En qué mundo (opcional)»: la diferencia**

| Botón | Qué muestra | Qué hace |
|---|---|---|
| «Dónde funciona» | mapas | **activa** la función. Sin ninguno marcado no funciona en ningún sitio |
| «En qué mundo (opcional)» | los mundos reales de los mapas marcados: hub, mundo normal, Nether, End | solo indica en cuál de ellos. No activa nada |

El segundo botón lo tienen el airdrop, el comerciante secreto, los concursos y el mensajero, y no hace falta tocarlo. Sin nada marcado, la caja y el comerciante aparecen en el mundo normal del mapa, no en su hub. El plugin reconoce un hub por la palabra `hub`, `lobby` o `spawn` en el nombre de la carpeta. ¿Su hub se llama de otra forma? Marque el mundo correcto en «En qué mundo (opcional)» y no habrá error posible. Con varios marcados, cada vez se elige uno al azar.

**Ejemplo.** El mapa «Anarquía» tiene los mundos `anarchy_lobby`, `anarchy` y `anarchy_nether`. En «Dónde funciona» marca «Anarquía». El airdrop cae en `anarchy`. Si quiere que caiga también en el Nether, marque `anarchy` y `anarchy_nether` en «En qué mundo (opcional)».

<a id="editor-page-2"></a>
### Editor, página 2

El botón «Página siguiente» está abajo en `/ibe editor`. En todas las ventanas es igual: un clic en el icono cambia el valor, el clic derecho baja un número, Shift + clic — escribir el suyo. Si se equivoca, el reloj de arriba lo devuelve todo.

Cada botón de esta página, su valor al principio y dónde está en el archivo: **[la lista completa](EDITOR.es.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="La página 2 del editor, las tiendas de los mapas y los ajustes del mensajero" width="800"></a><br><sub>La página 2 del editor, las tiendas de los mapas y los ajustes del mensajero</sub></p>

| Botón | Qué se cambia |
|---|---|
| Pase de temporada | niveles del pase de temporada: experiencia, premios gratis y de pago |
| Eventos económicos | días y horas de los eventos, multiplicadores de dinero, descuentos, mapas |
| Logros | metas y premios, puede añadir los suyos |
| Stickers | stickers en el chat y la lista de jugadores: paquetes, precios, sus propios signos |
| Potenciadores | precio de un potenciador, cuánto multiplica y cuántos minutos |
| Códigos promo | sus códigos: dinero, objetos, cuántas veces se puede usar |
| Anuncios de pago | precio y pausa de los anuncios de pago |
| Herrero | precios de reparación y encantamientos, qué no se vende |
| Bebidas | bebidas y vapes: efectos, precio, tiempo |
| Almacén personal | páginas del almacén y su precio |
| Casino | apuestas e imágenes de las tragaperras |
| Clanes | precio de crear, dinero, roles, niveles, experiencia, tareas, potenciadores, guerras, bases |
| Tiendas de los mapas | `/shop` de cada mapa: categorías, artículos, precios, equipo, libros, pociones |
| Airdrop · Mercader secreto · Concursos · Jefe · Mensajero | eventos del mapa: horario, lugares, objetos y premios. «Empezar ahora» lo inicia ya, «Detener» lo detiene |
| Arenas PvP y de duelos · Duelos con apuesta · Modo de combate | hacha dorada, arena nueva, valla, aldeanos, apuestas, reglas de combate |
| Objetos de combate | recetas, tiempo, radio y efectos, los mapas de todos los objetos y la trampa |
| Cofre de la muerte | en qué arenas, horario, objetos y probabilidades |

Para activar o desactivar una novedad entera: `/ibe editor` → «Funciones: sí / no». Allí están todas las funciones del plugin, también las nuevas.

<a id="window-looks"></a>
### Su propio aspecto de las ventanas nuevas

En las ventanas de arena, duelos, eventos, airdrop, comerciante secreto, concurso, jefe y mensajero se cambian el título y su color, el cristal del borde (marco), el cristal de dentro (relleno) y los textos del cristal.

Con el ratón: `/ibe editor` → «Menús» → la ventana. O el botón «Aspecto de la ventana» en la ficha de la función.

En archivo es `game/windows.yml`. Un `title` vacío es el título ya hecho que cada jugador ve en su idioma. Un título propio será igual para todos.

---

<a id="pvp-arena"></a>
## 64. Arenas PvP: `/arena` (1.6.0)

Un lugar donde todos luchan contra todos. En cualquier muerte, por un jugador, un jefe, mobs o una caída, los objetos caen y son de quien los recoja; los niveles se quedan y por una muerte se paga. Nadie entra ni sale por accidente.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="Una arena PvP: la valla invisible con cúpula, los aldeanos de entrada y salida, el marcador y el top" width="800"></a><br><sub>Una arena PvP: la valla invisible con cúpula, los aldeanos de entrada y salida, el marcador y el top</sub></p>

**Qué ve el jugador**

1. Hace clic en un aldeano o un holograma, o escribe `/arena`. La ventana muestra todas las arenas del mapa: cuántos luchadores hay, qué pasa con los objetos, el premio y los mejores.
2. Hace clic en una arena y aparece en un lugar al azar dentro. Los primeros 5 segundos está protegido: nadie le pega y él tampoco puede pegar.
3. A la derecha aparece solo un marcador: luchadores, muertes causadas, muertes, racha, ganancias, puesto en el top.
4. Si muere, aparece fuera al momento. Si le mató un jugador, los objetos quedan en la arena y cualquiera allí puede cogerlos. Puede entrar otra vez.
5. Para salir hace clic en el aldeano de la salida o escribe `/arena leave` y sale al instante. La arena no echa a nadie. Durante un combate no se puede salir. Quien sale del juego en combate muere.

Hay dos tipos de arena. **Arena PvP** — todos contra todos, entrada libre. **Arena de duelos** — dentro solo hay dos, los demás no entran; es para [`/duel`](#duels). Las dos se pueden vallar.

El botón «Arena PvP» del menú de un mapa abre la misma ventana que `/arena`. Si todavía no hay arena, ejecuta `/warp pvp`, si tiene ese warp. Si no, el jugador ve que el PvP aún no está configurado.

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#arenas).

<a id="arena-make"></a>
### Crear una arena en un minuto

1. Construya un sitio para luchar o elija uno hecho. Póngase allí.
2. `/ibe editor` → «Página siguiente» → «Arenas PvP y de duelos» → «Tomar el hacha dorada». Es el hacha dorada del plugin, un hacha dorada normal no sirve.
3. Arena redonda: clic izquierdo en el bloque del centro, clic derecho en un bloque del borde. Rectangular: dos esquinas opuestas.
4. Vuelva a la misma ventana, pulse «Nueva arena PvP» o «Nueva arena de duelos» y elija la forma. La región de WorldGuard la crea el plugin y el mapa se marca solo.
5. Abra la arena en la lista y pulse «Vallar la arena». El plugin pone bloques invisibles en el borde y arriba, solo donde hay aire; sus paredes no se tocan. El mismo botón quita la valla.
6. «Colocar un aldeano» → «Aldeano: entrada»: póngase fuera, donde debe estar la entrada, y haga clic. Después «Aldeano: salida»: va dentro, junto al borde.
7. Entre usted mismo y compruebe. El premio por muerte se cambia en la ficha de la arena.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="Las arenas en el editor: la lista, los botones de una arena PvP y de una de duelos" width="800"></a><br><sub>Las arenas en el editor: la lista, los botones de una arena PvP y de una de duelos</sub></p>

> [!TIP]
> ¿Ya hay una región de WorldGuard con una arena antigua? Marque el mismo lugar con el hacha y cree una arena del plugin. Su región tiene prioridad 15 y gana a la antigua. Si la antigua tiene más, suba «Prioridad de la región WorldGuard» en la ficha.

Altura: la arena toma todo entre los dos bloques marcados y algo más por arriba. Si los jugadores saltan más alto, marque el segundo punto más arriba.

WorldGuard no es obligatorio: sin él, el propio plugin protege los bloques de la arena.

<a id="arena-settings"></a>
### Todos los botones de una arena

Un clic en la arena de la lista abre su ficha. Se puede cambiar en cualquier momento, incluso con gente luchando.

| Botón | Qué hace |
|---|---|
| Ir allí · Mostrar el borde | le lleva al centro; muestra el borde con partículas 15 segundos, solo lo ve usted |
| Vallar la arena | bloques invisibles alrededor y arriba, un segundo clic quita solo esos |
| Techo de la valla · Altura de la cúpula | el techo plano está a la altura de los muros. La cúpula empieza en lo alto de los muros y sube suavemente hacia el centro: muros hasta 85, altura de la cúpula 16 — 101 en el centro. 0 — la altura se calcula sola. Una valla ya puesta se rehace sola en unos segundos |
| Marcar de nuevo | puntos nuevos del hacha dorada para una arena hecha; quite antes la valla antigua |
| Adónde salir | dónde aparece el jugador al salir o morir: donde está usted o de donde vino |
| Dónde aparece | en un lugar al azar o en los puntos que usted marcó |
| Protección al entrar, segundos | cuántos segundos no se puede pegar a un recién llegado; 0 — sin protección |
| Los objetos se conservan al morir · Los niveles se conservan | `keep-items`: apagado, los objetos son para quien mató; encendido, siempre se quedan; `keep-levels`: lo mismo para los niveles |
| Precio de entrada | 0 — gratis; el dinero va a la tesorería |
| Qué se permite | perlas, manzanas, pociones, bebidas, tótems, escudos, arcos, cristales, tridentes, mazas, cañas de pescar. La fruta de chorus, los élitros y volar están prohibidos al principio |
| Otros objetos prohibidos | cualquier objeto, por ejemplo `NETHERITE_*` o `FIREWORK_ROCKET` |
| Comandos prohibidos en la arena | no funcionan en la arena ni sin combate: casa (`sethome`), llamar amigos (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, reparar. La lista se cambia; `sethome` cierra también `/cmi sethome`. En los ajustes comunes de las arenas |
| Solo por la entrada | a pie no se entra, solo por la entrada |
| `reward` | premio por muerte: dinero, otra moneda, objetos, comandos |
| La misma víctima cuenta, veces al día · Contar jugadores de una IP | protección contra trampas: la misma víctima cuenta 10 veces al día, los jugadores de una misma dirección no cuentan |

<a id="arena-help"></a>
**Si algo va mal**

| Qué se ve | Qué hacer |
|---|---|
| No se ve si hay valla | Abra la arena → **Mostrar el borde**. O use `/gamemode creative`, tome una barrera (`/minecraft:give @s barrier`) en la mano principal y acérquese: se verán los bloques invisibles |
| Los jugadores salen por arriba | Pulse **Vallar la arena**. Allí está también el botón **Techo de la valla**: plano o cúpula. ¿La arena es demasiado baja? Márquela de nuevo con el segundo punto más alto |
| Los jugadores no pueden golpearse | Los primeros 5 segundos tras entrar hay protección. Mientras el jefe vive, todos pelean solo contra él: `no-pvp: true` en los ajustes comunes del jefe |
| No viene el jefe o el cofre de la muerte | Solo salen en arenas PvP, no en las de duelos. Compruebe qué arenas están marcadas y la dificultad del mundo: en pacífico no hay mobs |

<a id="arena-board"></a>
### El marcador de la arena y TAB

El marcador aparece al entrar y desaparece al salir: el anterior vuelve solo. Si tiene TAB, este cede el sitio al nuestro durante ese tiempo. No hay que configurar nada.

Las líneas, el título y un aspecto aparte para el duelo se cambian en «Arenas PvP y de duelos» → «Ajustes generales» o en el archivo. Abajo está la dirección de `server-site`.

**Tablero del duelo (1.6.2):** el rival y sus corazones, tu ping y el suyo, la apuesta y cuánto falta para el final. Líneas: `board.duel-lines`; valores nuevos: `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

¿Quiere que el marcador lo dibuje TAB? Ponga `mode: off` y añada a TAB dos marcadores. Deben estar ENCIMA del normal: TAB muestra el primero que encaja.

```yaml
# plugins/TAB/config.yml  →  scoreboard: scoreboards:
    ibeco-duel:
      display-condition: "%ibeco_duel%=true"
      title: "&b&lDUEL"
      lines:
        - "&7Rival: &f%ibeco_duel_enemy%"
        - "&7Health: &c%ibeco_duel_enemy_health% ❤"
        - "&7Stake: &6%ibeco_duel_stake%"
        - "&7Time: &e%ibeco_duel_time%"
    ibeco-arena:
      display-condition: "%ibeco_arena%!="
      title: "&c&lARENA"
      lines:
        - "%ibeco_arena_name%"
        - "&7Fighters: &f%ibeco_arena_fighters%"
        - "&7Kills: &a%ibeco_arena_kills% &7Deaths: &c%ibeco_arena_deaths%"
        - "&7Streak: &e%ibeco_arena_streak%"
        - "&7Earned: &6%ibeco_arena_earned%"
        - "%ibeco_arena_combat%"
        - "&7Your place: &e#%ibeco_arena_place%"
        - "&7Leader: &f%ibeco_arena_leader% &7(%ibeco_arena_leader_kills%)"
```

Estos placeholders funcionan en cualquier plugin con PlaceholderAPI: en el chat, la lista de jugadores, los hologramas. Fuera de la arena están vacíos.

<a id="arena-tops"></a>
### Top, hologramas y estatuas

Las muertes en la arena cuentan en el top general (`/tops kills`) y en el top propio de la arena (`/tops arena`). Hay top del día, la semana, el wipe y de siempre.

```
/arena top                         # los mejores luchadores: un clic cambia el periodo
/ibholo create a1 arena-top        # holograma del top, pasa las páginas
/ibholo create a2 arena-top-week   # solo de la semana; también hay arena-top-day y arena-top-all
/ibholo create a3 arena-enter      # holograma de entrada: un clic abre las arenas
/ibstatue podium arena top:arena   # podio de los tres mejores luchadores
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

Todo esto se hace también con el ratón: `/ibe editor` → «Poner un holograma o botón», «Poner un comerciante», «Poner estatuas del top». Cualquier texto se cambia luego como siempre: Shift + clic derecho sobre él. ¿Actualizó desde una versión antigua y quiere la pestaña de la arena en `/tops`? Añada `arena` a `kinds` en el archivo `game/tops.yml`.

**Si algo va mal**

| Qué se ve | Qué hacer |
|---|---|
| `/arena` escribe «Esto aún no está abierto en ningún mapa.» | Marque el mapa: «Arenas PvP y de duelos» → «Ajustes generales» → «Dónde funciona» |
| Los jugadores no se pueden pegar | En `server.properties` debe estar `pvp=true`. Mire si hay otra región de WorldGuard con más prioridad y `pvp deny`. Los miembros de un clan no se pegan si así está puesto en el clan |
| Una muerte no contó | La misma víctima más de 10 veces al día o jugadores de una misma dirección: el chat lo dice |
| Alguien atravesó la valla | La arena se cambió después de la valla. Quite la valla y póngala de nuevo |
| El marcador parpadea | Lo dibujan dos plugins a la vez. Deje uno: `mode: own` o las líneas en TAB |

---

<a id="duels"></a>
## 65. Duelos con apuesta: `/duel` (1.6.0)

Un jugador reta a otro y elige uno de **tres duelos**: con kits del servidor, por dinero o a todo. Ambos aceptan, se cobran las apuestas a los dos y el ganador se lleva el bote. La apuesta también puede ser 0.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Duelos: una arena bajo una cúpula, el aldeano, el inicio del combate, el marcador y la ventana" width="800"></a><br><sub>Duelos: una arena bajo una cúpula, el aldeano, el inicio del combate, el marcador y la ventana</sub></p>

¿Cambiaste de idea? Mientras nadie haya golpeado, el aldeano «Salida» dentro de la arena o `/arena leave` cancela el duelo: en 5 segundos (`leave-seconds`) las apuestas vuelven a los dos y puedes moverte. Tras el primer golpe no hay salida. Para ver la arena y el panel a solas: `/duel test` o el catalejo en la ficha de la arena.

La duración del duelo es `max-minutes`: 5 al principio, `0` — hasta la victoria, y así lo dice el panel. Si nadie golpea durante `idle-minutes` minutos (2), es empate: las apuestas vuelven y la arena queda libre. Avisa 30 segundos antes. Todo está en `/ibe editor` → página 2 → «Duelos con apuesta».

**Cómo es**

1. `/duel` abre una ventana con las cabezas de los jugadores. Haga clic en una y elija uno de los tres duelos; la apuesta se pone ahí mismo, `0` es sin apuesta. Más rápido: `/duel Steve dinero 5000`.
2. El rival ve en el chat los botones «aceptar» y «rechazar». Tiene 60 segundos. También con comandos: `/duel accept` o `/duel deny`.
3. Los dos pasan a la arena de duelos, 5 segundos de cuenta atrás y empieza el combate.
4. El ganador recibe el bote y los dos vuelven a donde estaban.

| Cómo acabó | Qué pasa con las apuestas |
|---|---|
| El duelista mató él mismo al rival | Recibe todo el bote menos un 5% para la tesorería |
| Hay otros jugadores en la arena | No pueden herir a los duelistas ni los duelistas a ellos: ni con espada, flecha, poción o cristal. Los demás luchan entre sí como siempre |
| Se acabó el tiempo (5 minutos) | Empate, se devuelven las dos apuestas |
| Un jugador salió del juego | Perdió, el bote es del rival |
| Expulsión o reinicio del servidor | Se devuelven las dos apuestas |

**Cómo activarlo**

1. Cree una arena: «Arenas PvP y de duelos» → «Nueva arena de duelos» — [paso a paso](#arena-make). Haga dos si habrá muchos duelos: en una arena lucha una pareja.
2. «Duelos con apuesta» → «Dónde funciona» → marque el mapa.
3. Ponga un aldeano: «Aldeano: duelos». No es obligatorio, `/duel` funciona igual.

Sin arena de duelos, la pareja lucha en una arena PvP normal entre los demás. ¿No lo quieres? Apaga `on-common-arena`.

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # vacío — dinero del mapa, también vale rubies
min-stake: 0
max-stake: 100000
tax-percent: 5          # cuánto va a la tesorería
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # sin arena de duelos — en una normal
allow-same-ip: false
protect: true           # los demás no hieren a los duelistas; false — sí, y si matan, se devuelven las apuestas
```

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#duels).

<a id="duel-modes"></a>
### Tres tipos de duelos (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="Los tres tipos de duelos y el panel del combate" width="800"></a><br><sub>Los tres tipos de duelos y el panel del combate</sub></p>

| Duelo | Con qué se lucha | Qué pierde el perdedor |
|---|---|---|
| **Con kits del servidor** | ambos reciben el mismo kit; las cosas propias se guardan y vuelven tras el combate | solo la apuesta |
| **Por dinero** | cosas propias; ambos conservan el inventario | la apuesta y lo gastado en el combate: manzanas, pociones, flechas |
| **A todo** | cosas propias | la apuesta y todo el inventario: cae y el ganador lo recoge |

Elige al rival en la ventana `/duel`, en el aldeano de duelos o con un holograma (`/ibholo set <holograma> click duel`), y se abre la ventana con los tres duelos. Con comandos es más rápido, `Tab` sugiere cada palabra en el idioma del jugador:

```
/duel Steve                       # elegir uno de los tres duelos
/duel Steve kits espadachín       # kit del servidor, sin apuesta
/duel Steve kits espadachín 1000  # el mismo kit y 1000 cada uno
/duel Steve dinero 1000           # cosas propias, ambos las conservan
/duel Steve todo 1000             # dinero y todo el inventario
/duel Steve todo 0                # solo el inventario, sin dinero
```

- Las palabras `kit`, `money` y `all` funcionan en cualquier idioma.
- **Salir del juego durante el combate es perder.** La victoria y las apuestas son del rival. Con kits y por dinero, quien salió conserva su inventario; a todo, cae.
- En el duelo a todo, el ganador tiene 10 segundos (`return-seconds`) para recoger los objetos y luego vuelve.
- ¿Sobra un tipo de duelo? `/ibe editor` → página 2 → duelos: apágalo. Si queda uno, no sale la ventana de elección.
- El botón de la arena que conserva los objetos es para combates normales: el duelo sigue su propia regla.

<a id="duel-kits"></a>
### Kits de duelo: listos y propios (1.6.2)

Hay cinco kits listos: **Espadachín**, **Hachero** (escudo y ballesta), **Arquero**, **Pociones** (fuerza, velocidad, curación) y **Netherita** (tótems y manzanas encantadas). El kit existe solo durante el combate: no se puede tirar, guardar en un cofre ni vender, y al terminar desaparece. Las cosas propias, la experiencia y los efectos vuelven, aunque el servidor se caiga en pleno combate. En cada kit listo hay pociones arrojadizas de Fuerza II, Velocidad II y Resistencia al fuego, 99 de cada una en una casilla, y 3 pilas de perlas de ender (48).

**Cómo hacer tu propio kit**

1. Coloca las cosas en tu inventario tal como deben estar en el combate: la armadura puesta, un escudo o tótem en la segunda mano, la espada, las pociones y la comida en su sitio.
2. `/ibe editor` → página 2 → duelos → «Kits de duelo». Haz clic en un kit listo o añade uno.
3. Pulsa «Guardar mi inventario como kit» con **Mayús+clic**. Tus cosas se quedan contigo.
4. Pon el nombre, el icono y, si quieres, efectos para todo el combate. El permiso hace un kit solo para algunos, por ejemplo `group.vip`.
5. Reta a un amigo: `/duel Steve kits`.

Para cambiar un kit listo: «Coger el kit», recoloca y guarda otra vez.

**Cantidades y objetos con el ratón.** Abre la ficha del kit y haz clic en el libro con el contenido. La ventana muestra el kit por casillas: arriba la armadura y la segunda mano, abajo la barra rápida.

- Clic en un objeto: uno más. Clic derecho: uno menos. Con Shift: de 16 en 16. Con 0 desaparece del kit.
- En una casilla caben hasta 99, también pociones. La armadura y las armas siempre de una en una.
- Clic en algo de tu propio inventario, abajo: se añade una copia al kit, lo tuyo se queda contigo.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="Qué hay en el kit: clic — uno más, clic derecho — uno menos" width="420"></a><br><sub>Qué hay en el kit: clic — uno más, clic derecho — uno menos</sub></p>

**La recompensa del servidor** por ganar con kits está apagada al principio. «Recompensa por ganar con kits» fija la suma y «Recompensas al día, máximo» es 10, para que dos amigos no fabriquen dinero.

```yaml
# plugins/IBEconomy/pvp/duel-kits.yml
kits:
  sword:
    name: "{t:dkn-sword}"
    icon: DIAMOND_SWORD
    enabled: true
    permission: ""
    effects: []                 # "speed:1:600"
    items:
      "helmet": {item: DIAMOND_HELMET, enchants: ["protection:2"]}
      "offhand": {item: SHIELD}
      "0": {item: DIAMOND_SWORD, enchants: ["sharpness:3"]}
      "1": {item: GOLDEN_APPLE, amount: 8}
      "2": {item: SPLASH_POTION, potion: STRONG_STRENGTH, amount: 99, max-stack: 99}   # 99 / slot
      "3-5": {item: ENDER_PEARL, amount: 16}
      "6-21": {item: SPLASH_POTION, potion: STRONG_HEALING}
```

---

<a id="combat-mode"></a>
## 66. Modo combate: `/pvpmode` (1.6.0)

Si pegan a un jugador, para los dos empieza un combate de 15 segundos. Mientras dura no se escapa con un comando, y quien sale del juego muere y pierde sus objetos. Cada golpe nuevo empieza la cuenta otra vez.

**Qué pasa en combate**

- Los comandos no funcionan, salvo los mensajes: `/msg`, `/r`, `/tell`, `/w`, `/pm`. Añada los suyos en «Comandos permitidos».
- Los teletransportes del plugin (spawn, hub, casa, bases de clan, tiendas) también esperan al final del combate.
- Se apaga el vuelo. Sobre la barra corre el tiempo y arriba se ve la salud del rival.
- Tras una muerte el combate acaba enseguida si no luchaba con nadie más.
- Una expulsión o un reinicio del servidor no es huida: el jugador no muere.

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#combat).

<a id="replace-deluxecombat"></a>
### Sustituir DeluxeCombat

Mientras en el servidor esté DeluxeCombat, CombatLogX, PvPManager o un plugin parecido, nuestro modo combate calla y no toca nada. Los dos no se molestan.

1. Apague el servidor y quite el archivo DeluxeCombat de `plugins`. La carpeta de ajustes puede quedarse.
2. Encienda el servidor. `/ibe editor` → «Página siguiente» → «Modo de combate» → «Dónde funciona» → marque los mapas donde se permite PvP.
3. Llame a un segundo jugador y péguele: sobre la barra debe correr el tiempo. Pruebe `/spawn`: no deja. Compruebe con un jugador normal, a un admin los comandos le funcionan en combate.
4. Salga del juego durante el combate y vuelva: está muerto y los objetos están en el suelo.

En las arenas PvP del plugin el modo combate funciona siempre, aunque no haya ningún mapa marcado.

### Ajustes

| Ajuste | Qué es |
|---|---|
| `seconds` | cuántos segundos dura un combate |
| `block-commands` · `allowed-commands` | prohibir comandos; cuáles se permiten |
| `no-flight` · `no-elytra` | apagar el vuelo; prohibir los élitros |
| `action-bar` · `health-bar` | tiempo sobre la barra; tras tu golpe, `hit-seconds` segundos: nombre, corazones y daño, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | la salud del rival también en una barra arriba; al principio apagado, arriba va el jefe |
| `quit-is-death` | salió en combate — muere |
| `kill-messages` · `messages` | sus mensajes de muerte: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | a un novato no le pegan los primeros 30 minutos de juego; él quita la protección con `/pvpmode on`; 0 — apagado |
| `cooldowns` | pausa entre manzanas encantadas 20 segundos, entre doradas ninguna; contra un jefe no hay pausa (`at-boss`) |
| `toggle.enabled` | un jugador apaga su PvP con `/pvpmode off`. Apagado; hace falta también el permiso `ibeconomy.pvp.toggle` |
| `enchanted-apple-recipe` | receta de la manzana dorada encantada: una manzana y 8 bloques de oro. El juego no la tiene, por eso está apagada al principio |

`/pvpmode` sin palabras dice al jugador si está en combate y cuánta protección de novato le queda.

<a id="trap"></a>
### Trampa: un cubo de obsidiana: `/trap` (1.6.0)

Un objeto para combates. Clic derecho y alrededor del jugador crece un cubo cerrado de obsidiana: paredes, techo y suelo. Dura 10 segundos; nadie puede romperlo, volarlo ni empujarlo. Luego desaparece y cada bloque vuelve a su sitio, aunque el servidor se haya caído. Cada uso gasta una trampa; la siguiente funciona a los 30 segundos.

**Cómo se fabrica:** en el centro un fragmento de netherita, arriba y abajo bloques de diamante, a izquierda y derecha perlas de ender, obsidiana en las cuatro esquinas. Los jugadores ven la receta con `/trap`.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Encender: `/ibe editor` → página 2 → «Objetos de combate» → «Ajustes generales» → «Dónde funciona» → marque el mapa. En otros mapas no se puede fabricar, comprar ni usar.
2. También está en la tienda de donaciones de los mapas marcados por 50 rubíes. El precio se cambia en `/ibe editor` → Menús → Tienda de donaciones. Para darla: `/trap give Steve 4`.
3. Su propia receta: «Objetos de combate» → «Trampa» → «Receta». Haga clic en una casilla y luego en un objeto de su inventario. Ahí están también la duración, la espera, el tamaño y el bloque del cubo.

Funciona en los privados de los jugadores y todo vuelve a su sitio. En arenas PvP y duelos también funciona, un poco lejos de la pared. No funciona donde una región de WorldGuard prohíbe pelear (spawn). No toca cofres, camas ni puertas.

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#trap).

<a id="battle-items"></a>
### Objetos de combate: `/battleitems` (1.6.0)

Solo se consiguen de tres formas: fabricándolos, en la tienda de donaciones por rubíes o comprándolos a jugadores en la subasta. No están en `/shop`, el mercado ni los airdrops. Los jugadores se los venden solo en la subasta; el comprador (`/sell`, `/buyer`) nunca los acepta. El ajuste es «Vender solo en la subasta». Los jugadores ven las recetas también sin este comando: `/ibmenu` → «Objetos de combate: recetas».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Objetos de combate: el holograma, la ventana, la trampa y su receta, la tienda de donación" width="800"></a><br><sub>Objetos de combate: el holograma, la ventana, la trampa y su receta, la tienda de donación</sub></p>

| Objeto | Qué hace | Esquinas | Arriba y abajo | Izquierda y derecha | Centro | Rubíes |
|---|---|---|---|---|---|---|
| Desorientación | los enemigos a 10 bloques reciben ceguera, náuseas y debilidad | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Polvo revelador | los enemigos a 15 bloques pierden la invisibilidad y se ven a través de las paredes 15 s | glowstone dust | gold block | diamond | sugar | 30 |
| Aura divina | quita los efectos malos a usted y a los de su clan a 5 bloques, y da regeneración, resistencia y velocidad | gold block | ghast tear | diamond | phantom membrane | 60 |
| Tornado de fuego | los enemigos a 8 bloques arden 8 s, los bloques no arden | blaze rod | magma cream | diamond | fire charge | 40 |
| Bola de nieve helada | láncela: los enemigos a 3 bloques de donde cae no se mueven 3 s | blue ice | diamond | packed ice | snowball | 45 |
| Talismán de Fuerza | +2 de daño, −4 de salud | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Talismán del Titán | +3 de armadura, +2 de dureza, −10% de velocidad | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Talismán del Viento | −2 de armadura, +15% de velocidad | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Esfera de Vida | −1 de daño, +4 de salud | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Esfera de Furia | +3 de daño, −3 de armadura, +10% de velocidad de ataque | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Esfera del Abismo | +2 de daño, +2 de salud, +2 de armadura, −15% de velocidad de ataque | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Los talismanes y esferas se llevan en la mano izquierda (tecla F) y funcionan mientras estén ahí; uno a la vez.

1. Encender: `/ibe editor` → página 2 → «Objetos de combate» → «Ajustes generales» → «Dónde funciona» → marque el mapa. La trampa funciona ahí también.
2. Cada objeto se abre por separado: la receta casilla por casilla, el tiempo, el radio, los efectos, lo que da un talismán. Los cambios valen también para los ya entregados. «Añadir» crea un talismán nuevo. Precios: `/ibe editor` → Menús → Tienda de donaciones → battle.

No dañan a los de su clan, a los novatos protegidos ni a quienes están en un duelo ajeno. En arenas PvP y duelos los objetos y la trampa funcionan de inmediato, aunque la arena esté en otro mapa; para prohibirlos, apague «Objetos de combate» en la ficha de la arena. En un spawn con `pvp: deny` no funcionan.

**Cómo se usan**

| En la mano | Qué pulsar |
|---|---|
| Desorientación, Polvo revelador, Aura divina, Tornado de fuego | clic derecho: actúa al momento a su alrededor |
| Bola de nieve helada | clic derecho: lanzarla |
| Talismanes y esferas | nada: páselos a la mano izquierda (tecla F) y funcionan mientras estén ahí |
| Trampa | clic derecho: el cubo crece a su alrededor y de quien esté cerca |

**Si falta un objeto o no funciona**

| Qué se ve | Qué hacer |
|---|---|
| No está el botón «Objetos de combate» en la tienda de donaciones | El mapa no está marcado: «Objetos de combate» → «Ajustes generales» → «Dónde funciona». Compruébelo en el propio mapa: el hub común no tiene tienda de donaciones |
| Está el botón, pero falta un objeto | Está apagado: ábralo en «Objetos de combate» y actívelo |
| Un objeto no se puede fabricar | Está en otro mapa o su receta está apagada en su ficha |
| «Aquí no se puede pelear» | Una región de WorldGuard con `pvp: deny`, normalmente el spawn. Para permitirlo: «Ajustes generales» → donde está prohibido pelear |

La trampa se ajusta en el mismo sitio, la primera de la lista. Los mapas se marcan una sola vez para todos los objetos y la trampa. El botón «Tomar uno para ti» de la ficha le da un objeto para probar.

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#battle).

---

<a id="airdrop"></a>
## 67. Eventos: airdrop (1.6.0)

Cada dos horas cae del cielo una caja con objetos. Hay ocho tipos: el normal «Airdrop», «Airdrop de guerra», «Airdrop del tesoro», «Airdrop mágico» y el raro «Airdrop legendario». Y el cofre místico de tres niveles: normal, rico y de élite. Cada uno tiene su caja y sus objetos, y nunca cae el mismo dos veces seguidas. El chat da las coordenadas, sobre la caja hay un rayo y un reloj. A los 5 minutos se abre y los objetos son de quien llegue. Luego la caja desaparece y el lugar queda como estaba.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="Un airdrop abierto y lo que hay dentro, el comerciante secreto y sus artículos" width="700"></a><br><sub>Un airdrop abierto y lo que hay dentro, el comerciante secreto y sus artículos</sub></p>

La caja no cae en el agua, ni en un terreno privado ajeno, ni en una región.

**Activarlo en un minuto**

1. `/ibe editor` → «Página siguiente» → «Airdrop» → «Dónde funciona» → marque el mapa.
2. Haga clic en un tipo y ponga los objetos: un clic en un objeto de su inventario lo añade a la lista con sus encantamientos y su nombre. Cada objeto tiene su probabilidad y en la caja siempre hay al menos cinco distintos. Ahí también se cambian el nombre, el bloque de la caja y la frecuencia; los tipos se pueden añadir, copiar y borrar. Empezar uno: `/mapevents start airdrop anarchy war`.
3. Pulse «Empezar ahora» para verlo ya. «Detener» lo quita.
4. Después viene solo. La ventana `/mapevents` muestra a los jugadores qué hay ahora y cuándo es el siguiente.

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#airdrop).

<a id="event-schedule"></a>
### Horario: igual para airdrop, comerciante, concursos y jefe

Cada evento tiene sus ajustes, pero todos funcionan igual:

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Eventos: el holograma del mapa, los ajustes del airdrop, los concursos y el comerciante secreto, la barra del concurso" width="800"></a><br><sub>Eventos: el holograma del mapa, los ajustes del airdrop, los concursos y el comerciante secreto, la barra del concurso</sub></p>

| Ajuste | Qué es |
|---|---|
| `schedule` | venir solo; `false` — solo con el botón y el comando del admin |
| `every-minutes` · `spread-minutes` | cada cuántos minutos y cuánto añadir al azar para que nadie adivine la hora |
| `min-players` | cuántos jugadores debe haber en el mapa; si hay menos, el evento espera |
| `days` · `from` · `to` | días de la semana y horas del servidor; vacío — cada día |
| `worlds` | en qué mundos del mapa (nombres de sus carpetas); vacío — el mundo normal para el airdrop y el comerciante, todos los mundos para los concursos |

```
/mapevents                              # ventana de eventos del mapa
/mapevents start airdrop anarchy        # empezar ahora en este mapa
/mapevents stop airdrop anarchy         # detener
/ibholo create e1 map-events            # holograma con todos los eventos
/ibholo create e2 airdrop               # holograma solo del airdrop
/ibtrader create e3 event-keeper        # aldeano que abre la ventana de eventos
```

**Qué aldeano colocar.** El airdrop, el comerciante secreto, los concursos, el jefe y el cofre de la muerte comparten **un solo aldeano**: «Aldeano: eventos». El botón está en los ajustes de cada evento, pero coloca siempre el mismo, así que basta uno por mapa. Muestra los eventos activos en ese mapa: qué hay ahora y cuándo es el siguiente. El airdrop, el comerciante y el cofre aparecen sin aldeano. Solo tienen los suyos la arena (entrada y salida), los duelos y el mensajero.

| Qué se ve | Qué hacer |
|---|---|
| Faltan eventos en la ventana | No están marcados en este mapa: abra el evento → «Dónde funciona». El jefe y el cofre se activan por arenas, no por mapas |
| Un evento no llega solo | Pocos jugadores (`min-players`), otra hora o `schedule: false`. Para probar ya: «Empezar ahora» |
| La caja cayó demasiado lejos | Baje `max-distance` o suba `open-after-seconds` para que dé tiempo a llegar |
| El airdrop cayó en el hub | Marque el mundo normal del mapa en «En qué mundo (opcional)» |

<a id="event-compass"></a>
### La brújula y el teletransporte para admins

**La brújula** es una barra arriba de la pantalla: una flecha hacia el lugar, los metros y el tiempo. La flecha se mueve cuando el jugador gira. Se activa y se desactiva por separado en cada función:

| Función | Al principio | Qué cambia |
|---|---|---|
| Airdrop | desactivada | actívela — todo el mapa ve el camino a la caja, incluso con `tell-place: false` |
| Comerciante secreto | desactivada | actívela — ya no hay que buscarlo por la pista, la flecha lleva directamente a él |
| Mensajero | activada | desactívela — en vez de la barra, el jugador recibe en el chat las coordenadas del destinatario |

**Desde 1.6.2 las barras de eventos arriba en la pantalla están desactivadas al principio**, también en servidores actualizados: varios eventos a la vez tapaban la pantalla. Los jugadores ven los eventos en el chat, en el holograma de eventos, con el aldeano de eventos y en `/mapevents`. ¿Quiere una barra? Airdrop y comerciante secreto: `compass`; concursos: «Barra arriba» (`boss-bar` en `events/contests.yml`). Una vez activada, se queda activada.

**Dónde se cambia:** `/ibe editor` → página siguiente → airdrop (ajustes comunes), comerciante secreto (ajustes) o mensajero → **«Brújula arriba de la pantalla»**. Un clic la activa, otro la desactiva. Funciona al instante, aunque la caja ya haya caído. Al lado está el color de la barra.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**Teletransporte para admins.** Cuando cae un airdrop, llega el comerciante secreto o aparece el destinatario de un paquete, los admins reciben en el chat una línea con el botón **`[Teletransportarse]`**. Los jugadores no lo ven.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="El botón de teletransporte que solo ven los admins" width="560"></a><br><sub>El botón de teletransporte que solo ven los admins</sub></p>

- Le deja en suelo seguro a unos 10 bloques, mirando al lugar. Así el paquete no se entrega solo y usted puede mirar, comprobar o hacer una foto.
- Si usted mismo lleva un paquete, este botón no lo hace perder. Un teletransporte normal, sí.
- Lo mismo con un comando: `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- ¿Demasiadas líneas en el chat? Desactive **«Botón de teletransporte para admins»** en los mismos ajustes, por separado en cada función.
- El permiso es `ibeconomy.mapevents.admin`; los operadores lo tienen.
- Para el jefe y el cofre de la muerte no existe este botón: siempre están en la arena.

### Ajustes del airdrop

| Ajuste | Qué es |
|---|---|
| `min-distance` · `max-distance` | a qué distancia del spawn del mundo cae, en bloques |
| `open-after-seconds` · `stay-minutes` | cuándo se abre y cuánto tiempo queda abierto |
| `tell-place` · `beam` | escribir las coordenadas en el chat; rayo sobre la caja. Sin lo primero, los jugadores buscarán el rayo |
| `compass` · `bar-color` | la brújula arriba de la pantalla y su color. [En detalle](#event-compass) |
| `admin-teleport` | el botón de teletransporte en el chat para admins |
| `items` · `max-items` | en cada tipo: qué hay dentro, con qué probabilidad, cuántos objetos distintos (`min-items`, `max-items`) |
| `call` | un jugador llama al airdrop por rubíes con un botón en `/mapevents`. Apagado al principio |

| Tipo | `weight` | Frecuencia | Objetos distintos |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| Airdrop de guerra | 25 | 19% | 5–9 |
| Airdrop del tesoro | 20 | 15% | 5–9 |
| Airdrop mágico | 20 | 15% | 5–9 |
| Airdrop legendario | 6 | 5% | 5–9 |
| Cofre místico | 12 | 9% | 5–8 |
| Cofre místico rico | 6 | 5% | 6–9 |
| Cofre místico de élite | 2 | 2% | 7–10 |

La proporción sale de la suma de los números `weight`: si sube uno, los demás salen menos. Un tipo que no necesite se apaga en su ficha.

---

<a id="secret-trader"></a>
## 68. Eventos: comerciante secreto (1.6.0)

Cada tres horas llega al mapa un aldeano con objetos raros. Se queda 15 minutos, trae poco y hay que encontrarlo: el chat solo dice el lugar aproximado.

**Cómo activarlo**

1. «Mercader secreto» → «Ajustes» → «Dónde funciona» → marque el mapa.
2. «Productos»: ya hay 8 artículos listos. Cambie el precio, la moneda y la cantidad o añada un objeto de su inventario.
3. Pulse «Empezar ahora» y búsquelo.

| Ajuste | Qué es |
|---|---|
| `place` | `random` — lugar al azar, `spots` — uno de los suyos |
| `spots` | sus lugares: póngase allí y pulse el botón, las veces que quiera |
| `hint` | qué dice el chat: `exact` — exacto, `area` — aproximado, `none` — nada |
| `compass` · `bar-color` | la brújula arriba de la pantalla y su color. [En detalle](#event-compass) |
| `admin-teleport` | el botón de teletransporte en el chat para admins |
| `stay-minutes` | cuántos minutos se queda |
| `goods-count` | cuántos artículos distintos trae de toda la lista |
| `goods` | `stock` — cuántos tiene en total, `per-player` — cuántos puede comprar un jugador, `weight` — cuanto mayor, más a menudo sale |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#trader).

---

<a id="contests"></a>
## 69. Eventos: concursos: `/contest` (1.6.0)

Cada hora y media todos en el mapa compiten 10 minutos. `/contest` muestra el tiempo, sus puntos y el líder. Los tres primeros reciben premios; para participar basta con jugar.

| Tipo | Puntos por |
|---|---|
| `fish` | peces pescados |
| `ore` | mineral picado |
| `wood` | madera talada |
| `mobs` | criaturas eliminadas |
| `harvest` | cosecha madura recogida |

Los bloques puestos a mano y las criaturas de generadores no cuentan.

**Cómo activarlo**

1. «Concursos» → «Concursos y horario» → «Ajustes generales» → «Dónde funciona» → marque el mapa.
2. En la misma lista hay cinco concursos listos. Apague los que no quiera, cambie el tiempo y el nombre.
3. «Premios de tres puestos»: dinero, objetos y comandos para cada puesto.

El comando `/contest` muestra al jugador los puntos y los tres primeros. Para iniciar uno concreto: `/mapevents start contest anarchy fishing`. Un premio también puede ser un comando:

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#contest).

---

<a id="boss"></a>
## 70. Eventos: jefe (1.6.0)

Cada cuatro horas sale un jefe y todos luchan juntos contra él. Arriba se ven su salud y su propio daño. El premio se reparte: más daño, más dinero. Los tres primeros reciben además objetos. Los jefes solo salen en arenas PvP, esté la arena en el mapa que esté. El jefe camina por la arena hasta que lo matan o se acaba su tiempo, aunque no haya nadie en el servidor, y se le ve desde fuera.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Dos jefes en la arena con sus ayudantes, el holograma del jefe y el cofre de la muerte" width="700"></a><br><sub>Dos jefes en la arena con sus ayudantes, el holograma del jefe y el cofre de la muerte</sub></p>

Hay cinco jefes listos, de uno débil a uno muy fuerte. Cada vez sale **uno al azar**: no el que estuvo la última vez en esa arena, y arenas distintas reciben jefes distintos a la vez. El nivel se ve en el nombre y en el color de la barra. Cada uno tiene sus trucos y premios, y puedes añadir los tuyos. El jefe no rompe bloques.

¿Actualizas desde 1.6.0 o 1.6.1? Los jefes nuevos se añaden solos y los dos antiguos reciben la nueva fuerza y el nuevo bote. Los jefes que hiciste tú no se tocan.

**Cómo activarlo**

1. El jefe sale en una arena PvP. [Cree una](#arena-make) y vendrá allí según el horario.
2. ¿Varias arenas? «Jefe» → «Jefes y horario» → «Ajustes generales» → «En qué arenas»: marque una, varias o «Todas las arenas PvP».
3. Pulse «Empezar ahora» y compruebe. En dificultad pacífica no hay criaturas, así que tampoco habrá jefe.

| Ajuste | Qué es |
|---|---|
| `arenas` | en qué arenas: `[all]`: en todas; `[pvp-1, pvp-2]`: en esas; vacío: en ninguna |
| `tier` · `chance` | nivel y probabilidad: `common`, `rare`, `epic`, `legendary`, `mythic`; el doble sale el doble de veces, `0` — solo con el botón de inicio |
| `mob` · `health` · `damage` · `speed` · `size` | qué criatura, cuánta salud, cómo pega, a qué velocidad va y su tamaño. [Cómo hacer un jefe más fuerte o más débil](#boss-strength) |
| `money` | dinero para todos, se reparte según el daño |
| `min-damage-percent` | quien hizo menos de este porcentaje no recibe premio |
| `start-on` | `all`: en todas las marcadas a la vez; `random`: cada vez en una de ellas |
| `no-pvp` | mientras el jefe vive, los jugadores de la arena no se pegan, para luchar juntos; `false` — pueden, como siempre |
| `abilities` | trucos: rayos, empujar, atraer, quemar, envenenar, llamar sirvientes, furia al final; los ayudantes salen junto con el jefe |
| `ability-seconds` | cada cuántos segundos hace un truco |

El holograma `/ibholo create b1 boss` muestra la salud del jefe y los mejores por daño, y cuando no está, cuánto falta. Comandos: `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Jefe | Nivel | Salud | Daño | Minutos | Dinero para todos |
|---|---|---|---|---|---|
| Bruto podrido | Común | 200 | 10 | 8 | 1000 |
| Reina araña | Raro | 400 | 15 | 8 | 4000 |
| Jefe del hacha | Épico | 1000 | 20 | 10 | 10000 |
| Gigante de arena | Legendario | 1500 | 30 | 12 | 20000 |
| Rey Wither | Mítico | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Cinco jefes: el rango, la salud y el daño de cada uno" width="800"></a><br><sub>Cinco jefes: el rango, la salud y el daño de cada uno</sub></p>

Un daño de 40 mata de un golpe a un jugador sin armadura; con netherita y Protección IV, un golpe quita unos 4 corazones. Un truco hace menos daño que un golpe, así que no mata de lejos de una vez a quien va bien armado.

Nuevo en 1.6.2: `leap` salta y golpea el suelo, `dash` embiste, `freeze` congela 3 segundos, `blind` ciega 4, `heal` se cura un 5%, `shield` escudo de 4 segundos (5 veces menos daño), `fireballs` bolas de fuego, `blink` aparece por la espalda. Cada uno se activa con un clic en la ficha del jefe.

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="La ficha de un jefe: todo se cambia con el ratón" width="420"></a><br><sub>La ficha de un jefe: todo se cambia con el ratón</sub></p>

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#boss).

<a id="boss-cmi-bar"></a>
### Barra de vida de CMI arriba: cómo quitarla

¿Tienes CMI en el servidor? Muestra arriba su propia barra de vida de todo lo que golpeas: jugadores, mobs y jefes. Por eso con el jefe hay dos barras con el mismo nombre: la nuestra y la de CMI, con un número entre paréntesis, como en la imagen. En duelos y PvP nuestro plugin no muestra nada arriba: la salud del rival está sobre la barra rápida y en el tablero.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="La barra de CMI arriba en la pantalla" width="640"><br><sub>La barra de CMI arriba en la pantalla</sub></p>

**Cómo quitarla**

1. Abre el archivo `plugins/CMI/config.yml`.
2. Pulsa Ctrl+F y busca `HpBarEnabled`. Está en la sección `BossBar`.
3. Cambia `true` por `false` y guarda.
4. Escribe `/cmi reload` en el servidor.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

La barra de CMI desaparece en todas partes, la nuestra queda. ¿Quieres conservarla para los mobs normales? Deja `true` y añade los mobs de los jefes a `HpBarBlackList`: `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. En los duelos la barra de CMI seguirá: esa lista es solo para mobs.

<a id="boss-prizes"></a>
### Premios del jefe: el fondo común y tres puestos

Por un jefe se dan dos premios distintos, y se suman:

| Premio | Quién lo recibe | Dónde cambiarlo |
|---|---|---|
| **El fondo común** | todos los que hicieron al menos el 1% del daño (`min-damage-percent`). Se reparte según el daño | ficha del jefe → «Dinero para todos, por daño» |
| **Premios por puesto** | los tres primeros por daño, además de su parte | ficha del jefe → **Premios de tres puestos** |

**Ejemplo.** El fondo es de 30 000. Usted hizo la mitad del daño y quedó primero: recibe 15 000 del fondo y además el premio del primer puesto.

**Cómo ajustar los premios por puesto**

1. `/ibe editor` → **Página siguiente** → **Jefe** → ficha del jefe → **Premios de tres puestos**.
2. Haga clic en el primer, segundo o tercer puesto.
3. Rellene lo que necesite, el resto puede quedar vacío:

| Botón | Qué da |
|---|---|
| **Premio: dinero** | dinero para este puesto. Shift + clic — escribir la cantidad |
| **Moneda** | en qué moneda: también en rubíes. Vacío — la principal |
| **Premio: objetos** | haga clic en objetos de su inventario, con encantamientos y nombres |
| **Comandos** | todo lo demás: un privilegio, una llave de caja, un kit. Lo ejecuta la consola, `%player%` es el ganador |
| **Nombre del premio** | si el premio es un comando, dígalo con palabras, por ejemplo «VIP por 3 días»: eso se verá en el chat. Vacío — el chat dirá «bonus» |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "VIP por 3 días"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Cada jefe tiene sus premios, los listos y los tuyos. Un puesto vacío no da nada; el dinero del bote llega igual.
- ¿Actualizas desde una versión anterior? Los premios comunes pasaron a la ficha de cada jefe que no tenía propios, no se pierde nada.
- ¿El ganador se fue del servidor o a otro mapa? El dinero llega al momento, los objetos y comandos esperan a que vuelva al mapa de la arena. Sin sitio en el inventario — los objetos llegan a `/ibmail`.
- Los premios de los [concursos](#contests) se ajustan igual: **Concursos** → **Premios de tres puestos**.
- Qué palabras entienden los comandos y ejemplos listos: [aquí](#command-words).

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#contest-prizes).

<a id="boss-strength"></a>
### Cómo hacer un jefe más fuerte o más débil

Cada jefe tiene sus propios ajustes y todo se cambia con el ratón. ¿Pelean 15 personas y cae demasiado rápido? Dele más vida. ¿Nadie puede vencerlo? Baje el daño.

1. `/ibe editor` → **Página siguiente** → **Jefe** → **Jefes y horario**.
2. Haga clic en el jefe que quiera, por ejemplo el Gigante de arena.
3. Haga clic en un botón: clic izquierdo — más, clic derecho — menos. **Shift + clic — escribir su propio número en el chat**, para números grandes es más rápido.
4. Los números nuevos valen desde la próxima aparición. ¿Está ahora en la arena? Pulse **Detener** y luego **Empezar ahora**.
5. ¿Se ha pasado? **Deshacer**, abajo, deshace el último cambio.

| Botón | Qué cambia |
|---|---|
| **Salud** | cuánto hay que golpearlo; hasta 1.000.000 |
| **Daño por golpe** | con qué fuerza golpea. Sus habilidades quitan más o menos la mitad. Con menos del 30 % de vida golpea 1,25 veces más fuerte |
| **Velocidad, un zombi: 0.23** | a qué velocidad corre; por encima de 0.35 cuesta escapar |
| **Tamaño, 1: normal** | su tamaño; el nombre sobre la cabeza sube solo |
| **Habilidades** | lo que sabe hacer: rayos, empujar, atraer, quemar, envenenar, llamar ayudantes, furia al final. Clic — elegir las que quiera |
| **Habilidad cada, segundos** | cuanto menor es el número, más a menudo las usa |
| **Ayudantes: qué mob** · **Ayudantes: cuántos** | quién lo ayuda y cuántos son, hasta 20; 0 — nadie |
| **Minutos** | cuánto tiempo se queda. ¿Le ha dado mucha vida? Añada también minutos, o se irá vivo |
| **Dinero para todos, por daño** | el premio para todos, se reparte según el daño |

**Por dónde empezar.** Son números aproximados. Pruébelos y ajústelos a sus jugadores:

| Quién está en la arena | Vida | Daño |
|---|---|---|
| 1–3 jugadores, armadura normal | 600–1000 | 9–12 |
| 4–8 jugadores | 2000–4000 | 12–18 |
| 10–15 jugadores, netherita encantada | 5000–10000 | 25–40 |

El juego cuenta unos dos golpes por segundo sobre un mismo mob, sin importar cuántos jugadores lo golpeen. Con buenas espadas, 900 de vida es medio minuto de golpes seguidos y 6000 son 4–5 minutos. En realidad tarda más: la gente se aparta, se cura y pelea con los ayudantes.

**Su propio jefe:** en la lista de jefes pulse **Añadir** y elija el mob, el nombre, la vida y el daño. Para que salga solo él, desactive **Funciona** en los demás. Al añadir, escribe el nombre en cualquier idioma: será el nombre del jefe, y el nombre interno para el archivo lo crea el plugin. El color del nombre es un botón aparte.

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  sand-giant:
    health: 6000
    damage: 20
    minutes: 20
    minions: {mob: HUSK, count: 6}
```

<a id="death-chest"></a>
### Cofre de la muerte (1.6.0)

Según el horario aparece en una arena PvP un cofre con cuenta atrás. Al acabar el tiempo se abre y los objetos son para quien llegue primero. Solo puede cogerlos quien está en la arena, y se puede pelear junto al cofre: de eso se trata.

**Cómo activarlo**

1. Haga una [arena PvP](#arena-make). Sin ella el cofre no tiene dónde aparecer.
2. `/ibe editor` → página 2 → «Cofre de la muerte» → «Ajustes generales» → las arenas: todas o solo las que quiera.
3. Haga clic en un tipo de cofre y meta objetos de su inventario, cada uno con su probabilidad.
4. «Empezar ahora» y véalo usted mismo.

| Ajuste | Qué es | Al principio |
|---|---|---|
| `arenas` | en qué arenas; vacío: en ninguna | `[all]` |
| `start-on` | `random`: en una de ellas, `all`: en todas a la vez | `random` |
| `every-minutes` · `spread-minutes` | cada cuántos minutos y cuánto añadir al azar | `180` · `30` |
| `min-players` | cuántos jugadores deben estar conectados en los mapas de esas arenas | `2` |
| `open-after-seconds` | en cuántos segundos se abre | `120` |
| `stay-minutes` | cuántos minutos queda abierto | `5` |

Comandos: `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**En qué se diferencia del airdrop:** el airdrop cae en un lugar al azar del mapa y hay que encontrarlo. El cofre de la muerte está en la arena y hay que pelear por él.

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#deathchest).

---

<a id="courier"></a>
## 71. Mensajero: `/courier` (1.6.0)

Un trabajo sencillo para novatos. El jugador toma un paquete y lo lleva al destinatario. Cuanto más lejos, más se paga.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="El mensajero: el aldeano, el destinatario, la ventana, la brújula y el pago" width="800"></a><br><sub>El mensajero: el aldeano, el destinatario, la ventana, la brújula y el pago</sub></p>

1. Hace clic en el aldeano mensajero o escribe `/courier`. Un segundo clic confirma.
2. Arriba hay una flecha, cuántos metros y cuánto tiempo queda.
3. Llega al destinatario, hace clic en él y recibe el dinero.

El destinatario aparece solo en un lugar al azar del mapa y luego desaparece. Teletransporte o muerte: paquete perdido. Por defecto son 5 paquetes al día.

**Cómo activarlo**

1. «Mensajero» → «Dónde funciona» → marque el mapa.
2. Allí mismo está «Aldeano mensajero». Basta un aldeano por mapa. Lo mismo con un comando: `/ibtrader create kurier courier`.

**El mensajero en el hub de un mapa.** El aldeano puede estar en el hub de Anarquía y también en Anarquía; los dos mundos deben estar en el mismo grupo de `world-groups` en config.yml. El jugador toma el paquete en el hub y arriba de la pantalla pone a qué mundo ir. Cuando llega (portal, foso, `/rtp`), el destinatario aparece cerca de él y se enciende la flecha. Durante el primer minuto un teletransporte en ese mundo no pierde el paquete: el destinatario aparecerá cerca del lugar nuevo.

| Ajuste | Qué es |
|---|---|
| `pay` | `base` se paga siempre, `per-100-blocks` — por cada 100 bloques, `max` — nunca más que esto |
| `min-distance` · `max-distance` | a qué distancia puede estar el destinatario |
| `time` | cuánto tiempo se da: `base-seconds` más `seconds-per-100-blocks` |
| `worlds` | en qué mundos aparece el destinatario; vacío — el plugin elige solo |
| `per-day` | cuántos paquetes al día; 0 — sin límite |
| `lose-on-teleport` · `lose-on-death` | perder el paquete al teletransportarse y al morir |
| `compass` · `bar-color` | la brújula arriba de la pantalla y su color. [En detalle](#event-compass) |
| `admin-teleport` | el botón de teletransporte en el chat para admins |

Cada botón y cada ajuste: [EDITOR](EDITOR.es.md#courier).

---

<a id="full-backup"></a>
## 72. Copia de seguridad completa: `/ibe backup` (1.6.0)

Antes solo se copiaban los saldos. Ahora, junto a ellos, una vez al día se guarda una copia completa: toda la base de datos y todos los archivos del plugin. Son el correo, la subasta, clanes, terrenos privados, cajas, misiones, hologramas, aldeanos, estatuas, arenas, tops y ajustes.

Funciona igual con MySQL y sin él. Está en `plugins/IBEconomy/backups/full-….zip`.

**Cómo recuperarlo todo**

1. Escriba `/ibe backups` y busque la copia por su fecha.
2. `/ibe restore full-….zip` y confirme.
3. Reinicie el servidor. Todo vuelve al arrancar, y lo que había antes se guarda en `before-restore-….zip`.
4. Si cambia de idea antes de reiniciar: `/ibe restore cancel`.

```
/ibe backup                                     # hacer una copia ahora
/ibe backups                                    # lista de copias
/ibe restore full-2026-12-29_03-00-00.zip       # recuperarlo todo, luego reiniciar
/ibe restore cancel                             # cancelar
```

> [!WARNING]
> La copia completa contiene sus ajustes con la contraseña de MySQL y los enlaces de Discord. No la envíe a nadie. El plugin no copia los mundos ni los inventarios de los jugadores: para eso hace falta una copia normal de la carpeta del servidor.

En una red con MySQL compartido, recupere la copia con los demás servidores apagados.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # copia completa junto con los saldos
  full-keep: 5          # cuántas guardar
  history-days: 30      # cuántos días de historial incluir, 0 — todo
  files-in-mysql: true  # copia de los archivos en la propia base MySQL
```

<a id="mysql-files"></a>
### Copia de los archivos dentro de MySQL (1.6.0)

Con `storage.type: mysql` el plugin guarda en la base una copia reciente de sus archivos: clanes, subasta, tiendas, comerciantes, hologramas, arenas y ajustes. Está en la tabla `ibeco_files` y se actualiza cada 10 minutos, al apagar el servidor y tras `/ibe backup`. Así basta una copia de la base (del hosting o phpMyAdmin) para recuperarlo todo.

**Se perdió la carpeta del plugin o te mudaste a otro servidor**

1. Instala el plugin de nuevo, escribe en `config.yml` la misma base MySQL (en una red también la sección `network`) e inicia el servidor. El dinero ya está ahí.
2. `/ibe restore mysql` muestra las copias: fecha, número de archivos y el comando listo.
3. Escribe el comando de la lista, por ejemplo `/ibe restore mysql server-1a2b3c`, confirma con `/ibe confirm` y reinicia el servidor.
4. Vuelve a escribir el token de la web y el enlace de Discord: en la copia no hay contraseñas, tokens ni webhooks.

- El dinero y todo lo que ya está en la base no cambian. Los archivos actuales se guardan antes en `backups/before-restore-files-….zip`.
- Cada carpeta del plugin tiene su propia copia, así que una instalación nueva nunca borra la anterior. En una red el nombre empieza por el del servidor.
- Con SQLite no hay que hacer nada: `data.db` está en la misma carpeta del plugin. Copia la carpeta entera con el servidor apagado o usa `/ibe backup`.

---

<a id="v160-lists"></a>
## 73. 1.6.0: comandos, permisos, placeholders, hologramas y aldeanos

**Comandos**

| | | |
|---|---|---|
| `/arena [id]` | ventana de arenas; `/arena pvp-1` — directo a esta | `ibeconomy.arena` |
| `/arena leave` | salir de la arena | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | top de luchadores de la arena | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | lo mismo que `/arena`: ventana de arenas; `/pvp pvp-1` — directo a esta, `/pvp leave` — salir | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | duelos: la ventana o el reto directo | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | duelo con kit del servidor: las cosas propias se guardan y vuelven | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | duelo por dinero con cosas propias, ambos conservan el inventario | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | duelo a todo: la apuesta y todo el inventario del perdedor | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | aceptar el reto, rechazarlo | `ibeconomy.duel` |
| `/duel test [arena]` | un admin prueba solo la arena de duelos: puntos y panel, sin apuestas; salir: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | si está en combate, protección de novato | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | apagar y encender su PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` | eventos del mapa: qué hay ahora y cuándo el siguiente | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | iniciar o detener un evento | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | teletransporte al lugar, a unos 10 bloques de él | `ibeconomy.mapevents.admin` |
| `/contest` | concurso en marcha y sus puntos | `ibeconomy.contest` |
| `/courier` | tomar un paquete | `ibeconomy.courier` |
| `/battleitems` | la lista de objetos de combate y sus recetas | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | dar un objeto a un jugador | `ibeconomy.battleitems.admin` |
| `/trap` | la receta y cómo usar la trampa | `ibeconomy.trap` |
| `/trap give <player> [amount]` | dar la trampa a un jugador | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | recuperar una copia completa; cancelar | `ibeconomy.admin` |
| `/ibe restore mysql [nombre]` | recuperar los archivos de la copia en MySQL; sin nombre, la lista | `ibeconomy.admin` |

**Permisos**

| | | |
|---|---|---|
| `ibeconomy.arena` | todos | arenas: entrar, salir, top |
| `ibeconomy.arena.bypass` | nadie | entrar en una arena cerrada sin la entrada |
| `ibeconomy.duel` | todos | duelos con apuesta |
| `ibeconomy.pvp` | todos | `/pvpmode`: combate y protección de novato |
| `ibeconomy.pvp.toggle` | nadie | `/pvpmode on` y `/pvpmode off`, hace falta también `toggle.enabled` |
| `ibeconomy.combat.bypass` | admins | los comandos funcionan en combate |
| `ibeconomy.mapevents` | todos | ventana de eventos |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` y `tp`, el botón de teletransporte en el chat |
| `ibeconomy.contest` | todos | ventana del concurso |
| `ibeconomy.courier` | todos | tomar paquetes |
| `ibeconomy.battleitems` | todos | fabricar, ver y usar objetos de combate |
| `ibeconomy.battleitems.admin` | admins | dar objetos de combate |
| `ibeconomy.trap` | todos | fabricar, ver y usar la trampa |
| `ibeconomy.trap.admin` | admins | dar la trampa |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | id de la arena del jugador o vacío; su nombre |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | luchadores en su arena; en la arena con ese id, se ve desde cualquier sitio |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | en esta visita: muertes causadas, muertes, racha, ganancias |
| `%ibeco_arena_combat%` | línea «en combate» o «puede salir» |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | puesto en el top de la semana, muertes en total, líder y las suyas |
| `%ibeco_arenakills_week%` | muertes propias en arenas: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | puesto en el top de la arena |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | muertes en duelos: `day`, `week`, `wipe`, `all`; puesto en el top de duelos |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | si el jugador está en combate (`true`/`false`), cuántos segundos, con quién |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | si el jugador está en duelo, rival, su salud, apuesta, tiempo |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | tipo de duelo y kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | duelos ganados y perdidos |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | qué hay ahora y cuándo el siguiente; igual con `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | concurso: puntos, puesto, los tres primeros |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | jefe: nombre, salud, salud total, su daño |
| `%ibeco_boss_tier%` (1.6.2) | nivel del jefe |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | los mejores por daño |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | mensajero: metros al destinatario, tiempo, paquetes que quedan hoy |

Para otro mapa añádalo al final: `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Hologramas**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Líneas propias en cualquier holograma:

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Aldeanos y estatuas**

```
/ibtrader create n1 arena-keeper       # entrada: ventana de todas las arenas
/ibtrader create n2 arena-exit         # salida de la arena
/ibtrader create n3 duelist            # duelos
/ibtrader create n4 event-keeper       # eventos del mapa
/ibtrader create n5 courier            # mensajero
/ibstatue podium s1 top:kills          # más muertes causadas
/ibstatue podium s2 top:arena          # los mejores en la arena
/ibstatue podium s3 top:online         # más tiempo en el juego
```

**Acciones para botones de menú, hologramas y aldeanos**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

Condiciones nuevas para misiones, logros y la ruta del novato (campo `type`):

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ Al contenido</a> · <a href="CONFIG.es.md">Guía de configuración</a> · <a href="README.es.md">README</a></p>
