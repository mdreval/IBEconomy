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
| [Instalación](#installation) · [Migración](#moving-in) | **7. [Tienda de regiones](#region-shop)** | [Top](#top) · [Hologramas](#holograms) · [Bienvenida](#join-greeting) |
| [Quién guarda el dinero](#economy-provider) · [Red](#network) | **8. [Tesoro e impuestos](#treasury-and-taxes)** | [Top público](#public-top) · [Bedrock](#bedrock) · [Placeholders](#placeholders) |
| **2. [Monedas y mapas](#currencies-and-maps)** | [Tesoro](#treasury) · [Impuestos](#taxes) · [Pérdida al morir](#death-loss) | **12. [Protección y herramientas de admin](#protection-and-admin)** |
| [Monedas](#currencies) · [Mapas](#maps) · [Cambio](#exchange) | **9. [Juegos y comunidad](#games-and-community)** | [Anti-multicuentas](#alt-protection) · [Deshacer y estadísticas](#undo-and-stats) |
| [Dinero entre mapas](#map-transfer) · [Temporadas](#seasons) | [Recompensas](#bounties) · [Lotería](#lottery) · [Metas](#server-goals) | [Copias](#backups) · [Actualizaciones](#update-check) |
| **3. [Pagar y comerciar](#paying-and-trading)** | **10. [Tiendas y donaciones](#shops-and-donations)** | **13. [Discord y panel web](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Carteles](#signs) · [Cuentas](#shared-accounts) | [Tienda de donación](#donation-shop) · [Recarga](#website-top-up) | **14. [Idiomas, comandos, API](#languages-and-api)** |
| **4. [Banco y herramientas de dinero](#bank-and-money-tools)** | [Suscripciones](#subscriptions) | **15. [Comerciantes (NPC)](#traders)** |
| [Banco](#bank) · [Billetes](#banknotes) · [Préstamos](#loans) · [Seguro](#insurance) | | [Tienda](#trader-shop) · [Ventana de aldeano](#trader-merchant) · [Empleados](#trader-clerks) |
| **5. [Ganar dinero](#earning-money)** | | **16. [Cajas y tótems](#cases)** |
| [Por jugar](#playtime-reward) · [Diaria](#daily-reward) · [Mobs y mineral](#mobs-and-ore) | | [Llaves](#case-keys) · [Premios](#case-prizes) · [Tótems](#totems) |
| [Minas](#mines) · [/sell](#sell) · [Premios del top](#top-rewards) | | **17. [Casino](#casino)** · [Juegos](#casino-games) · [Límites](#casino-limits) · [Tragaperras](#casino-slots) |

> [!TIP]
> Cada función tiene su sección en `config.yml` con `enabled: true/false`. Cambia un valor y luego `/ibe reload`. Una función desactivada no registra sus comandos.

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

Un solo servidor no necesita nada aquí. Para varios servidores con dinero compartido:

1. Crea una base de datos MySQL o MariaDB.
2. En cada servidor: `storage.type: mysql` con la misma conexión, `network.enabled: true` y su propio `network.server-name`.
3. Los mismos archivos `currencies/` y `world-groups` en todas partes.
4. `network.run-global-tasks: true` en **exactamente un** servidor: ese ejecuta impuestos, lotería, depósitos y revisión de préstamos.
5. Reinicia. `/ibe info` muestra «Network: on».

Cada cambio de saldo es una sentencia atómica en la base, así que el dinero no se pierde ni se gasta dos veces, ni siquiera en dos servidores a la vez. `sync: database` no necesita nada, `sync: redis` es instantáneo. No se instala nada en el proxy. → [Ajustes](CONFIG.es.md#basics)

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
- Límite diario de `/pay` por moneda: `pay-limit` (desactivado por defecto).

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

El dinero se vuelve a comprobar en el momento del intercambio; aplican las mismas protecciones que en `/pay`. `trade.max-distance: 32` (0 — en cualquier lugar, el dinero necesita el mismo mapa).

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
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | vende todo el inventario a precios de `prices.yml`; línea 2 vacía = todo, o un objeto. Funciona incluso con `/sell` desactivado |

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

<a id="bank"></a>
### Banco con intereses

`/bank` — ahorros separados de la cartera. Las tiendas y `/pay` no pueden gastarlos.

- Intereses cada `interest-interval-minutes`: ahorros × `interest-percent`, pero no más de `max-interest`.
- Los jugadores AFK no reciben nada, así que las granjas AFK no funcionan. Con los valores por defecto el nivel 3 paga como máximo 400 por hora.
- `/bank upgrade` compra el siguiente nivel (más capacidad y más interés).

```yaml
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

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Depósitos a plazo con botón [Cerrar antes] · billete nominativo</sub></p>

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

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · /lend entre jugadores</sub></p>

→ [Ajustes: préstamos, depósitos, seguro](CONFIG.es.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Ganar dinero

**Sin dólares en el hub.** `no-income-maps: [hub]` en `config.yml` — en esos mapas no se gana dinero por mapa: `/sell` y sell all, carteles de venta, comerciantes sin mapa propio, mobs y minerales, cambio a dólares, préstamos, cobro de cheques, códigos promo en dólares. Los rubíes (moneda global) no se limitan. `[]` — sin límite. En el hub `/exchange` ofrece botones de mapas en el chat (`exchange.credit-maps`).

<a id="playtime-reward"></a>
### Recompensa por jugar

Cada `interval-minutes` de juego **activo** el jugador recibe dinero. Estar inactivo más de `afk-minutes` no cuenta.

```yaml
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

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>En el hub /daily pregunta el mapa · lotería, recompensa diaria y /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Dinero por mobs y mineral

Desactivado por defecto. Dinero por cada mob y cada mineral, pagado una vez por minuto como una línea de historial; la barra de acción muestra `+cantidad`.

- **Nunca paga:** modo creativo, mobs de generadores/huevos/cría, gólems, slimes divididos, mineral colocado por jugadores, toque de seda.
- `chunk-kill-limit: 30` por 10 minutos: las granjas de mobs y el farmeo AFK dejan de pagar.
- `hourly-cap: 2000`, `ores-only-in-mines`, mapas donde paga, un bonus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Minas que se regeneran

Una caja que se rellena sola de mineral, p. ej. en el hub de anarquía. Solo para admins (`ibeconomy.mine.admin`).

**1. Selecciona la zona** — como prefieras:

| Forma | Cómo |
|---|---|
| `/ibmine wand` | un hacha de oro: clic izquierdo — esquina 1, clic derecho — esquina 2 |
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

`/sell hand|all|<objeto>`, `/worth [objeto]` — vender objetos al servidor. Desactivado por defecto.

- Precios en `prices.yml`: precios generales y propios de cada mapa (`0` — no se compra en ese mapa).
- Los objetos con nombre o encantados no se compran; `daily-limit` limita el dinero por día.
- **Precios variables** (desactivados por defecto): cada `step` objetos vendidos bajan el precio un `drop-percent`, nunca por debajo de `min-percent`; los precios se recuperan cada hora.

<a id="referrals"></a>
### Referidos y códigos promocionales

- **Referidos:** un jugador nuevo escribe `/referral <quien_invita>` en su primera hora. Tras 2 horas de juego ambos reciben una recompensa y se ejecutan tus comandos. Cuentas de la misma IP no pueden invitarse entre sí.
- **Códigos** (desactivados por defecto): `/promo START2027` — cantidad, usos, por jugador, caducidad, permiso, comandos. → [Ajustes](CONFIG.es.md#more-features)

<a id="top-rewards"></a>
### Premios del top semanal y mensual

Cada 7 días los tres jugadores que más **ganaron** en un mapa reciben 5000 / 3000 / 1000; cada 30 días, 15000 / 9000 / 3000. Por separado en cada mapa.

- **Ganado** = ventas, mobs y mineral, recompensa diaria, recompensas, lotería, recompensas por cabeza, intereses, referidos. Los pagos de jugadores no cuentan, así que un puesto no se compra. `by: balance` ordena por el dinero al final del periodo.
- Los premios salen **del tesoro**; si no alcanza, el premio se reduce. Recárgalo: `/treasury add 20000 dollars anarchy`.
- Más puestos: `rewards: [10000, 5000, 3000, 1000, 500]`; un premio diario: `day: {days: 1, rewards: [500]}`; comandos por puesto dan rangos u objetos.
- `/toprewards` — periodos, premios y tiempo restante; `/toprewards payout week` paga ahora (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Ejemplo: top-rewards</b></summary>

```yaml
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

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Protecciones de todo tipo: dueño, tamaño, durabilidad en corazones, estado anti-raid, número</sub></p>

### Anarquía y supervivencia

| | Anarquía | Supervivencia |
|---|---|---|
| Tamaño | un cubo: 5×5×5 ... 31×31×31 | toda la altura del mundo |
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
| netherita | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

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
| `/privat effects` | invisibilidad, resistencia (rubíes), prisa, velocidad, regeneración, visión nocturna (dinero) — 1 hora dentro de la protección |
| `/privat add\|remove <jugador>` | miembros |
| `/phome [n]` · `/privat sethome` | teletransporte a tu protección (5 s sin moverte) |
| `/privat shop` | comprar bloques de protección, p. ej. en el hub de anarquía |
| `/privat give <jugador> <tipo>` | admin: dar bloques de protección |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · menú de la protección · escudo anti-raid · mensaje de entrada y salida</sub></p>

### Líneas del holograma

`hologram.lines` por mapa: `type, owner, size, durability, shield, id`. La durabilidad y el escudo aparecen solo donde el mapa los tiene. Sin `lines` — automático.

→ [Todos los ajustes de protecciones](CONFIG.es.md#block-privates)

---

<a id="region-shop"></a>
## 7. Tienda de regiones

> Necesita **WorldGuard 7** (WorldEdit para seleccionar).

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

`/donateshop` — un menú de `shop.yml`. Cada artículo: hueco, icono, nombre, descripción (`%price%`), precio, moneda, comandos de consola (`%player%`, `%uuid%`), permiso y `once` (una compra por jugador). Textos en el idioma del jugador: `{t:clave}` — una línea de `lang/*.yml`, `{key:<plantilla>}` — el nombre de la llave de esa caja. Las llaves de cajas en la tienda son físicas (`... 1 item`).

**Una tienda por mapa (1.3.4).** `shops:` en `shop.yml` guarda una tienda por mapa: `shops.hub` — solo rangos (VIP, VIP+, Premium, Deluxe, Legend, Ultra por rubíes, se dan al instante), `shops.default` — llaves y kits para cada mapa sin sección propia, con el nombre del mapa en el título; añade `shops.virus:` etc. para un mapa propio. El dinero se cobra en el mapa de la tienda. `/donateshop virus`, un botón `shop:virus` o `/ibholo create shop virus` abren la tienda de Virus desde cualquier lugar; lo comprado en el hub para otro mapa espera a que el jugador entre en él (`delivery: map`, rangos — `delivery: now`). `donation-shop.disabled-maps: [hub]` — ahí `shops.default` no se abre. Un `shop.yml` antiguo (solo `items`) se convierte solo al iniciar: tus artículos pasan a `shops.default`, se añade la tienda del hub y el archivo viejo se guarda como `shop-old.yml`.

**Tiendas propias, artículos por rango y descuentos (1.3.5).** Además de las tiendas de mapa, `shops:` admite tiendas con cualquier nombre: `shops.vip:` con `map: anarchy` es una segunda tienda en Anarchy (sin `map:` — el mapa donde está el jugador). Se abre con `/donateshop vip`, un botón o NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, desde Citizens `ibe open %player% shop:vip`) o un holograma `/ibholo create shop vip`. Tab sugiere solo las tiendas que el jugador puede abrir.
- `permission` / `permission-name` en la tienda — quién puede abrirla; los demás ven «Esta tienda es solo para VIP».
- `permission` / `permission-name` en un artículo — se ve con «🔒 Solo para Legend» en la descripción y no se puede comprar. `hide-locked: true` en la tienda los oculta (desactivado por defecto).
- `owned-permission: "group.vip"` — quien ya lo tiene ve «✔ Ya lo tienes» y no paga dos veces (los rangos del hub lo usan).
- `once: true` — tras la compra el artículo muestra «✔ Comprado».
- `discounts: {"group.vip": 5, "group.legend": 15}` en tienda o artículo — cuenta el mayor descuento del jugador; el precio viejo aparece tachado. En el hub es un descuento al siguiente rango.
El nuevo `shop.yml` trae ejemplos: `vip` (solo VIP, con un artículo solo para Legend), `legend` (artículos de una vez), `mixed` (para todos, mezcla de artículos para VIP, Premium, Legend y descuentos por rango). Los ejemplos se añaden solos una vez también a un `shop.yml` existente (`vip` y `mixed` en `anarchy`, `legend` en `survival`; cambia `map:` a tus mapas o quítalo); tus tiendas no se tocan y los ejemplos borrados no vuelven. La tienda del hub recibe también una vez el descuento al siguiente rango y «Ya lo tienes», si vende los rangos estándar; tus precios no cambian.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Tienda de rangos: un artículo para cada rango</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Plantillas de holograma shop-vip, shop-legend y shop-mixed</sub></p>

**Tu propia tienda en 4 pasos (1.3.6).**
1. En `shop.yml` copia cualquier tienda con nombre (por ejemplo `mixed`) dentro de `shops:` y ponle tu nombre, por ejemplo `prizes:`; define `map:`, `title: "&aPremios · %map%"` y tus artículos.
2. `/ibe reload` — el plugin crea solo la plantilla de holograma `shop-prizes` en `holograms-templates.yml` (el título sale de la tienda, el clic la abre). Cambia allí colores, icono y líneas como en cualquier plantilla.
3. Colócala: `/ibholo create shop-prizes`.
4. O conéctala de otra forma: botón `/ibholo create button shop:prizes` (muestra «Premios»), NPC `/ibtrader set <id> action shop:prizes`, Citizens y otros plugins de NPC — comando de consola `ibe open %player% shop:prizes`, o `/donateshop prizes`.
La plantilla se crea una vez: si la borras no vuelve (lista `shop-templates-made` al final de `holograms-templates.yml`; quita el nombre para crearla de nuevo).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Tienda de donación · préstamos</sub></p>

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

Cada `every-days` días los jugadores con un permiso pagan `amount` + `per-unit` × un número de PlaceholderAPI: alquiler de terreno según tamaño, una cuota VIP. Sin dinero suficiente — comandos `on-fail` (quitar el rango) y un reintento. `/subscriptions` muestra lo que se cobrará.

<details>
<summary><b>Ejemplo: alquiler de terreno</b></summary>

```yaml
subscriptions:
  enabled: true
  list:
    claim-rent:
      name: "Alquiler de terreno"
      permission: "griefprevention.createclaims"
      unit-placeholder: "%griefprevention_claims%"
      per-unit: 50
      every-days: 7
      on-fail: ["msg %player% ¡No se pagó el alquiler del terreno!"]
```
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
| `shop-vip` · `shop-legend` · `shop-mixed` | las tiendas de ejemplo de `shop.yml` en sus colores: VIP dorada, Legend morada, para todos azul; clic — esa tienda (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | premios de la semana y del mes, tiempo hasta el pago | `/ibholo create toprewards` |
| `halloffame` | top 3 de la última temporada | `/ibholo create halloffame anarchy` |
| `bounties` | las 5 recompensas más altas | `/ibholo create bounties` |
| `treasury` · `economy` | el tesoro · todo el dinero, el más rico, ganado hoy | `/ibholo create economy` |
| `exchange` · `realty` | tasas de cambio · casas en venta | `/ibholo create realty` |
| `event` | una cuenta atrás, luego «¡Ha empezado!» | `/ibholo create event 2026-12-31 20:00 Año Nuevo` |
| `info` | tus propias líneas: reglas, noticias | `/ibholo create rules info Reglas` |
| `balance` · `daily` · `welcome` | **personales**: cada uno ve su dinero, su racha, su nombre | `/ibholo create balance` |
| `button` | un botón que abre un menú | `/ibholo create button shop` |

Todos los botones usan esta plantilla; el texto sale de la acción (`casino:jackpot` → «Jackpot», `shop:prizes` → el nombre de la tienda), el icono se elige solo (`icon: auto`). Cambia `button` en `holograms-templates.yml` y cambian todos; para un botón con otro estilo copia `button` con otro nombre (`button-gold`, `needs: action`) y colócalo con `/ibholo create button-gold casino:jackpot`.

Ejemplo — un botón dorado: añade esto a `templates:` en `holograms-templates.yml`, `/ibe reload`, luego `/ibholo create button-gold casino:jackpot` (o cualquier otra acción).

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

Todas las animaciones fuera: `holograms.animations: false`. Textos, colores, iconos y tus propias plantillas están en `holograms-templates.yml` — cada línea puede usar `{anim:…}`, `{bar:…}`, `{if:…}` y `%placeholders%`; el archivo lo explica todo.

<a id="personal-holograms"></a>
**Hologramas personales**

`balance`, `daily`, `welcome` y cualquier plantilla con `personal: true` muestran a cada jugador sus propios números: un holograma, y cada uno ve su saldo, su racha y su nombre. Funciona cualquier placeholder de jugador, también los de PlaceholderAPI de otros plugins.

<a id="hologram-buttons"></a>
**Hologramas clicables y botones**

El clic derecho abre un menú: el holograma `top` abre el top, `lottery` — un boleto, `daily` — la recompensa. Cualquier holograma: `/ibholo set <nombre> click <acción>`; un botón aparte: `/ibholo create button <acción>`. Un top abre el top del mapa que muestra (el top de Anarquía en el hub abre el top de Anarquía). Los clics en cambio, meta, lotería, seguro y recompensas además envían botones al chat que ponen el comando en la línea del chat — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —; el jugador lo completa y pulsa Enter.

Acciones: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<comando del jugador>`, `console:<comando de consola con %player%>`. Las mismas acciones abren menús desde NPC de otros plugins: `ibe open %player% <acción>`.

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

<a id="public-top"></a>
### Top público y avisos

- **Top público** — `http://<ip-del-servidor>:8156/` para jugadores: top histórico, semanal y diario, pestañas de monedas y mapas, cabezas. Sin inicio de sesión, solo nombres y cantidades.
- **Avisos** — `+500$` sobre la barra rápida y un sonido cuando llega dinero.
- **NPC y botones** — `ibe open %player% bank|top|shop|daily` como comando de consola desde Citizens, FancyNpcs o DecentHolograms.

<a id="bedrock"></a>
### Menús para Bedrock

Con Geyser + Floodgate, los jugadores de móvil y consola ven cada menú — banco, `/pay`, top, historial, tiendas, `/realty`, protecciones, menú de admin — como un formulario con botones. No hay nada que configurar.

<a id="placeholders"></a>
### Placeholders

La lista completa está en el [README](README.es.md#placeholders). Reglas para todos:

- Cualquier placeholder de dinero acepta `_formatted` o `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<moneda>` — `dollars`, `rubies`; `<mapa>` — `survival_group`, `survival` o un mundo; `<n>` — un puesto del top.
- `%ibeco_balances%` — el dinero de todos los mapas en una línea: `Supervivencia: $12,450 · Anarquía: $3,200`.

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

- `/eco history <jugador>` muestra `#id` en cada línea — clic o `/eco undo <id>` la deshace (un pago vuelve al remitente).
- `/eco stats 7` — dinero creado y retirado por tipo; el panel web tiene gráficas por día, semana, mes y medio año.
- `/ibe menu` — menú de admin: jugadores, saldos, historial, dar y quitar con un clic.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — clic para deshacer · /ibe menu</sub>
</p>

<a id="backups"></a>
### Copias de seguridad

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


<a id="template-texts"></a>
### Textos de plantillas y claves `{t:…}`

Las plantillas de hologramas, comerciantes y cajas muestran textos mediante claves como `{t:ht-top-title}`. Una clave es una línea de `lang/<idioma>.yml` en el idioma del servidor (`language`; los hologramas personales, en el del jugador), así que al cambiar el idioma todo se traduce a la vez. En los archivos de plantillas cada clave tiene una pista con su texto: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Claves | Dónde |
|---|---|
| `ht-*` | hologramas (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | nombres de comerciantes, subtítulos y la línea «haz clic» (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | nombres de cajas, rarezas, tótems mágicos (`cases-templates.yml`) |

- **Cambiar en todas partes:** busca la clave en `plugins/IBEconomy/lang/<idioma>.yml`, edita el texto, `/ibe reload`. Cambian todos los hologramas, comerciantes y cajas con esa clave.
- **Cambiar en un solo lugar:** escribe tu propio texto en la plantilla en lugar de la clave, por ejemplo `name: "&e&lMinero Juan"`. Un texto propio es igual en cualquier idioma.
- Las actualizaciones nunca sobrescriben tus textos: el plugin solo añade claves nuevas que faltan.

---

<a id="traders"></a>
## 15. Comerciantes (NPC)

Comerciantes propios, sin Citizens ni otros plugins: un mob — un aldeano de cualquier oficio y bioma, un vendedor ambulante, un piglin... — está quieto, se gira hacia los jugadores, es invulnerable y tiene un nombre animado encima. Un clic abre su ventana. Los jugadores de Bedrock hacen clic como siempre.

Los comerciantes aparecen incluso donde WorldGuard u otra protección prohíbe mobs (`mob-spawning deny` en el hub). No se pueden mover, empujar ni herir; si algo desplaza a uno, vuelve a su sitio.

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
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | abre el banco, el cambio, `/realty`, bloques de protección, la lotería | action |
| `croupier` | abre el menú del [casino](#casino) (o un juego: `action casino:<juego>`) | action |
| `coin-merchant` | objetos por [monedas](#banknotes) en la ventana de aldeano | merchant |

<a id="trader-shop"></a>
### Tienda — compra y vende por dinero

Sostén un objeto: `/ibtrader additem <id> <precio de venta> <precio de compra> [cantidad] [existencias]` (`0` — no vende / no compra; el objeto se guarda entero, con nombre y encantamientos). `/ibtrader addcommand <id> <precio> <comando>` vende un comando — rango, kit; el icono es el objeto en la mano.

- Clic izquierdo compra un lote, Shift — 8 de una vez; clic derecho vende, Shift — todo. El botón de abajo cambia entre comprar / vender (útil en Bedrock).
- Un comprador (`ore-buyer`, `hunter`...) solo compra: el jugador vende su mineral o botín con clic derecho; un clic izquierdo en ese artículo lo avisa.
- Dinero del mapa donde está el comerciante. Las compras van al tesoro (`buy-to-treasury`); lo que compra es dinero nuevo o lo paga el tesoro (`sell-from-treasury`).
- Por artículo en `traders.yml`: `stock` y `restock-minutes`, `daily-limit` por jugador, `permission`, precio de compra variable (`price-drop-percent` por cada `price-drop-step` vendidos, nunca bajo `price-min-percent`, se recupera cada hora).

<a id="trader-merchant"></a>
### Ventana de aldeano — objeto por objeto

Sostén lo que recibirá el jugador: `/ibtrader addtrade <id> <precio> [precio2] [límite]`. Un precio es `DIAMOND:2`, `EMERALD:5` o monedas de IB Economy `coin:10x5` — 5 monedas de 10 del mapa del comerciante.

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

Un holograma o botón puede abrir un comerciante: `/ibholo set <nombre> click trader:<id>`. Los comerciantes colocados se guardan en `traders.yml`, las plantillas en `traders-templates.yml`, las existencias en `traders-state.yml`. → [Ajustes](CONFIG.es.md#traders) · [Textos de plantillas](#template-texts)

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

`config.yml` guarda el valor **por defecto** para todas las cajas: `cases.animation` sobre un bloque, `cases.menu-animation` sin bloque (holograma, NPC, `/ibe open`). Cada caja puede tener **su propia** `animation:` en `cases-templates.yml`: entonces se usa esa y las demás cajas mantienen el valor por defecto. Las cajas incluidas: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Sin bloque, `roulette`, `wheel`, `blind` y `quad` también funcionan; `circle`, `spin` y `beam` pasan a `menu-animation`. Los premios épicos y legendarios tienen fuegos artificiales y anuncio en el chat y en Discord.

| Animación | Qué ven los jugadores |
|---|---|
| `circle` (por defecto) | los premios giran sobre el bloque y desaparecen uno a uno; el que toca sube al centro |
| `spin` | el objeto sobre el bloque cambia rápido, se frena y se detiene en el premio |
| `beam` | de la caja sube una columna de luz, el premio sale volando con un destello |
| `quad` | aparecen 4 cofres alrededor del jugador y se abren uno tras otro; el premio está en el último |
| `roulette` | un menú de ruleta como en CS:GO (por defecto para `menu-animation`) |
| `wheel` | los premios forman un círculo en el menú, una luz da vueltas y se detiene en el premio |
| `blind` | 7 cartas cerradas — el jugador elige una (a los 20 segundos se abre sola) |

Durante una animación sobre el bloque, la tapa del cofre, cofre de ender, shulker o barril se abre y se vuelve a cerrar.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menús de cajas, la rueda, elegir carta, apertura sobre el bloque, llaves físicas en la tienda y /ibcase keys</sub></p>

<a id="case-look"></a>
### Aspecto de una caja

Cada ajuste de abajo está en la sección `cases` de `config.yml` (por defecto para todas las cajas) y se puede fijar para una caja en `cases-templates.yml`. La línea de la caja manda; sin línea — el valor de `config.yml`. Los dos archivos no se pisan de ninguna otra forma.

| Ajuste | Valores |
|---|---|
| `effect` | partículas alrededor de la caja: `helix` (espiral) · `ring` (anillo) · `vortex` (remolino) · `beacon` (columna) · `sparkle` (chispas) · `flame` · `none`. Por defecto `ring`; las incluidas: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | color de las partículas `"#RRGGBB"`; vacío — el color propio del efecto |
| `above` | qué flota sobre la caja: `none` (solo el texto, por defecto) · `key` (la llave) · `preview` (premios por turnos) |
| `hologram` | el texto sobre la caja: `true` (por defecto) / `false` |
| `animation` | la animación de apertura, ver la tabla de arriba |

```yaml
cases:
  legendary:
    animation: quad
    effect: beacon
    effect-color: "#FFC93C"
    above: none
    hologram: true
```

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

- Todo el contenido está en `cases-templates.yml`, sección `cases`: `price` y `currency` (`dollars` o `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` y la lista `rewards`. Después — `/ibe reload`.
- Una caja nueva — copia una plantilla con otro nombre (`vip-case:`), cámbiala y colócala: `/ibcase create spawn3 vip-case`.
- Añadir un objeto de la mano con nombre y encantamientos: `/ibcase additem <plantilla> <rareza> <peso>`; cuanto mayor el peso, más a menudo sale — los jugadores ven los porcentajes en el menú.
- Las cajas colocadas están en `cases.yml` (mundo, bloque, plantilla); `/ibcase delete <id>` quita una caja, el bloque queda normal.

<a id="case-own"></a>
### Tu propia caja

1. Copia cualquier plantilla en `cases-templates.yml` (sección `cases`) con un id nuevo, por ejemplo `vip-case:`. El id es lo que escribes en comandos y placeholders; `name` es lo que ven los jugadores.
2. Pon `name`, `icon`, cómo se abre (`key`, `price` + `currency`, `free-every-hours`) y, si quieres, su propia `animation`, `effect`, `above`. Luego `/ibe reload`.
3. Mira **cualquier bloque** a 6 bloques como máximo — un cofre, un shulker, un barril, un faro, un bloque decorativo — y escribe `/ibcase create vipspawn vip-case`.
4. Toma **cualquier objeto** en la mano — encantado, renombrado, con descripción, mejorado — y escribe `/ibcase additem vip-case epic 5`. El objeto se guarda entero; repite para cada premio. Dinero, rangos, llaves, tótems y comandos se escriben en `rewards` a mano.
5. Llaves: `/ibcase givekey <jugador> vip-case 1 item`, en la tienda — `ibcase givekey %player% vip-case 1 item`. Los placeholders usan el mismo id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

O crea la caja entera en el juego, sin abrir el archivo — todo se guarda al momento en `cases-templates.yml`, sin recargar:

```text
/ibcase template create vip-case                                                               # una caja vacía
/ibcase template create vip-case donate                                                        # una copia de donate
/ibcase template set vip-case name &d&lVIP case                                                # lo que ven los jugadores
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # icono, precio, llave, animación, partículas...
/ibcase template set vip-case animation default                                                # volver al valor de config.yml
/ibcase template info vip-case                                                                 # ajustes y premios numerados
/ibcase template removeitem vip-case 3                                                         # quitar el premio #3 (los admins también ven los números en el menú de la caja)
/ibcase template delete vip-case                                                               # borrar (solo si no está en ningún bloque)
```

```yaml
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
- **La tienda de donaciones vende llaves físicas** de todas las cajas con llave: `ibcase givekey %player% <plantilla> 1 item` en `shop.yml`. El nombre de la llave y los textos de la tienda siguen el idioma del jugador (`{key:donate}`, `{t:shop-price}`). Sin `item` el comando da una llave virtual — útil para admins, premios del top, códigos promocionales y recargas en la web.
- Una llave ganada en una caja es **virtual**: el chat dice «llave virtual» e indica dónde está (`/ibcase keys`, el menú de la caja).
- Un botón, holograma o NPC abre el menú de una caja: `/ibholo set <nombre> click case:donate`, `/ibe open <jugador> case:donate`.

<a id="case-prizes"></a>
### Premios, rangos y juego limpio

- Un premio es un objeto (guardado desde la mano con nombre y encantamientos), dinero de cualquier moneda, un rango por un tiempo (`{rank: vip, time: 7d}`), una llave de otra caja, un tótem mágico, niveles de XP o cualquier comando.
- Los rangos son grupos de LuckPerms en `cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra con pesos 30–55. Renómbralos y añade los tuyos; un rango temporal usa `parent addtemp ... accumulate`, así alarga el que el jugador ya tiene.
- Si sale un rango **menor** que el del jugador, el premio se vuelve a sortear (`lower-rank: reroll`, por defecto). Con `lower-rank: compensate` el jugador recupera lo gastado — la llave o el dinero — y puede abrir otra vez.
- Desde 1.3.6 pasa lo mismo con un rango que el jugador **ya tiene**: nunca sale dos veces. En el menú de la caja ese rango muestra «✔ Ya lo tienes» (o «✔ Tienes un rango mayor») y «En su lugar sale otro premio» (con `compensate` — se devuelve la llave o el dinero).
- Garantía (`pity`): tras N aperturas seguidas sin premio épico, la siguiente es épica o mejor. `daily-limit` — aperturas por día, `free-every-hours` — una apertura gratis.
- El premio se guarda antes de la animación: si el jugador sale o el servidor se detiene, lo recibe al volver a entrar.

<a id="totems"></a>
### Tótems

El **tótem de la inmortalidad** normal es un premio corriente. Los **tótems mágicos** funcionan en la mano secundaria y desaparecen cuando se acaban sus días (`totems` en `cases-templates.yml`):

| Tótem | Efecto |
|---|---|
| `luck` | Suerte y **+20 % de dinero** en `/sell` |
| `miner` | Prisa II |
| `night` | Visión nocturna |
| `speed` | Velocidad II y salto mejorado |
| `keeper` | en cualquier lugar del inventario: al morir conservas objetos y XP, el tótem se rompe |

Los tótems no se pueden lanzar ni colocar. Darlo a mano: `/ibcase givetotem <jugador> luck 3`.

Las cajas colocadas se guardan en `cases.yml`; el contenido y los precios, en `cases-templates.yml`. → [Ajustes](CONFIG.es.md#cases) · [Textos de plantillas](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Nueve juegos en un menú: `/casino` abre una ventana con un icono bonito para cada juego — un clic abre el juego. El casino está **apagado por defecto** (`casino.enabled: false`): son juegos de azar, actívalo solo donde tus reglas lo permitan. Cada juego se puede apagar por separado y tiene su comando, alias, moneda, límites de apuesta y botones de apuesta rápida.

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

---

<p align="center"><a href="#contents">↑ Al contenido</a> · <a href="CONFIG.es.md">Guía de configuración</a> · <a href="README.es.md">README</a></p>
