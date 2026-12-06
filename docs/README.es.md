<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · **Español** · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

**Guía de configuración, cada ajuste explicado:** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Saldo en cada mapa" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="Historial de transacciones" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Banco" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Cheque" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Jugadores más ricos" height="190"></a>
</p>

# IB Economy

Plugin de economía con varias monedas para servidores de Minecraft. Una moneda principal para tiendas y trabajos, cualquier número de monedas extra (por ejemplo, una de donaciones), saldos separados por mapa, banco con intereses, cheques, cambio de moneda, cuentas compartidas, protección contra dupeos, copias de seguridad y panel web. Gratis; el código se puede leer, pero copiarlo o modificarlo requiere permiso del autor.

## Funciones

- **Varias monedas.** Cada moneda es un archivo en `currencies/`: nombre, símbolo, decimales, saldo inicial, límites, impuesto de transferencia, espera, comando propio (`/rubies`).
- **Saldos por mapa.** Los mundos se agrupan en mapas (Survival, Anarquía, Hub...). Una moneda puede tener su propio saldo en cada mapa o uno para todo el servidor. El dinero se queda en su mapa: transferencias, banco, cuentas compartidas y cheques funcionan dentro de un mapa, así que lo ganado en Anarquía no se gasta en Supervivencia.
- **Vault y VaultUnlocked.** Tiendas, trabajos, subastas y mercados usan la moneda principal mediante Vault; los plugins de VaultUnlocked ven todas las monedas.
- **Recompensa por tiempo de juego.** Cada N minutos de juego activo el jugador recibe dinero (el AFK no cuenta). Cantidades distintas por permiso.
- **Banco con intereses.** Ahorros separados de la cartera, niveles con capacidad e interés. Se puede desactivar. Los jugadores AFK no reciben intereses.
- **Cheques.** `/withdraw 1000` convierte dinero en un objeto. Cada cheque sirve una sola vez, así que una copia dupeada no vale nada.
- **Cambio.** `/exchange rubies dollars 5` con los tipos que fijes y solo en las direcciones permitidas.
- **Cuentas compartidas.** Cuentas de clan o ciudad con dueño y miembros.
- **Protección contra anomalías.** Avisa a los admins cuando un jugador recibe demasiado en poco tiempo; congelación automática opcional.
- **Protección contra multicuentas.** Un jugador nuevo solo puede dar dinero (`/pay`, cheques, cuentas compartidas) tras `pay.min-playtime-minutes` minutos de juego (60 por defecto), así las cuentas secundarias no pueden alimentar a la principal.
- **Copias de seguridad.** Copias CSV automáticas de todos los saldos, restauración con un comando: `/ibeconomy restore`.
- **Panel web.** Vista de solo lectura en el navegador: totales, top, saldos e historial de un jugador. Acceso con token.
- **Discord.** Transferencias grandes y acciones de admin a un canal mediante webhook.
- **Funciona junto a CMI, EssentialsX y otros.** Ver [Modo de compatibilidad](#modo-de-compatibilidad).
- **Importación** desde CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints y cualquier economía de Vault.
- **10 idiomas**: inglés, ruso, ucraniano, alemán, español, francés, polaco, portugués, turco y chino. Cada jugador puede ver los mensajes en el idioma de su juego.
- **Folia** desde el primer día.
- **Redes de servidores** (BungeeCord, Velocity, Waterfall): un ajuste activa el dinero compartido en todos los servidores. Desactivado por defecto — un solo servidor no necesita MySQL.
- **Tesoro del servidor (1.1).** Impuestos, comisiones y pérdidas no desaparecen, se acumulan en el tesoro; desde él los admins pagan premios y préstamos.
- **Finanzas (1.1).** Préstamos con interés y multa por retraso, depósitos a plazo, impuesto a la riqueza, impuesto por inactividad, `/eco undo` y estadísticas de la economía.
- **Mecánicas de juego (1.1).** Pérdida de dinero al morir en los mapas elegidos, recompensas por cabezas, recompensa diaria con racha, lotería, cara o cruz.
- **Comercio (1.1).** `/sell` y `/worth` con precios por mapa y límite diario, tienda de moneda de donación, pagos periódicos (alquiler de terreno, cuota VIP), cheques nominativos, monedas físicas con protección contra duplicación.
- **Integraciones (1.1).** Banco de clan y de ciudad (SimpleClans, Towny...), comandos de bot de Discord con DiscordSRV, `/ibe open` para NPC y hologramas, nombres de mapas por idioma, ActionBar y sonido al recibir dinero, límite diario de transferencias.
- **Comercio (1.1.2).** Ventana segura `/trade` para objetos y dinero, carteles de tienda `[Buy]` `[Sell]` `[Trade]` al estilo EssentialsX, menú `/pay` con cabezas de jugadores, precios flotantes de `/sell`.
- **Donaciones (1.1.2).** Recarga desde la web: tu tienda vende solo la moneda de donación y ejecuta un comando de consola; los jugadores no pueden usarlo y el mismo pago nunca se entrega dos veces.
- **Tops (1.1.2).** Hologramas de top integrados (total, semana, día), una página pública del top en su propio puerto, gráficos en el panel web.
- **Temporadas (1.2.0).** Antes de reiniciar un mapa, el plugin hace copia de todos los saldos y guarda el top del mapa como temporada: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Dinero entre mapas (1.2.0).** `/mapmoney` mueve tu propio dinero a otro mapa por las rutas permitidas, con comisión (por ejemplo 30%), en un solo sentido.
- **Tienda de regiones (1.2.0).** Venta y alquiler de regiones de WorldGuard (casas) con el dinero de su mapa: `/realty`.
- **Ganancias y minas (1.2.0).** Dinero por mobs y minerales con protección contra abusos, minas que se rellenan solas, impuesto sobre la renta.
- **Comunidad (1.2.0).** Metas del servidor (crowdfunding), referidos con control de IP, seguro contra la pérdida de dinero al morir, préstamos entre jugadores, protección contra multicuentas, códigos promocionales (listos, desactivados).
- **Bedrock (1.2.0).** Los jugadores de Geyser/Floodgate ven formularios con botones en lugar de menús de cofre.
- **Premios del top (1.2.1).** Cada semana y cada mes los 3 jugadores que más ganan en cada mapa reciben premios del tesoro automáticamente (5000 / 3000 / 1000 por defecto); los admins recargan el tesoro con `/treasury add`.
- **Protecciones con bloques (1.2.1).** Coloca un bloque de oro o diamante y aparece una región de WorldGuard a su alrededor. Hologramas, resistencia, raids, escudo anti-raid de pago, protecciones ocultas y efectos por rubíes, `/phome`; ajustes propios para anarquía y supervivencia.
- **Cartel [SellAll] (1.2.2).** Un clic vende todo el inventario a los precios de `prices.yml`, como `/sell all`: ponlo junto a una mina.
- **Recogida automática en minas (1.2.2).** En las minas todo lo que cae de un bloque va directo al inventario de quien lo rompió: nadie a su lado puede quitárselo.

## Capturas de pantalla

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Saldo en cada mapa"><br><sub>Saldo en cada mapa</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Recompensa por tiempo de juego"><br><sub>Recompensa por tiempo de juego</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Jugadores más ricos"><br><sub>Jugadores más ricos</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banco"><br><sub>Banco</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Cheque"><br><sub>Cheque</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Cobrar un cheque"><br><sub>Cobrar un cheque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Historial de transacciones"><br><sub>Historial de transacciones</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Tipos de cambio"><br><sub>Tipos de cambio</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menú de administrador"><br><sub>Menú de administrador</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Cuentas compartidas"><br><sub>Cuentas compartidas</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Información del plugin"><br><sub>Información del plugin</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholders en el scoreboard"><br><sub>Placeholders en el scoreboard</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Bot de Discord: !balance y !top"><br><sub>Bot de Discord: !balance y !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: transferencias grandes y acciones de admins"><br><sub>Discord: transferencias grandes y acciones de admins</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Confirmación de una transferencia grande"><br><sub>Confirmación de una transferencia grande</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Estadísticas de la economía: /eco stats"><br><sub>Estadísticas de la economía: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: !top de varios mapas"><br><sub>Discord: !top de varios mapas</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Historial: clic en una línea para deshacer"><br><sub>Historial: clic en una línea para deshacer</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Depósitos a plazo con botón [Cerrar antes]"><br><sub>Depósitos a plazo con botón [Cerrar antes]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Tienda de donación"><br><sub>Tienda de donación</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Cheque nominativo"><br><sub>Cheque nominativo</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Préstamos"><br><sub>Préstamos</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Lotería"><br><sub>Lotería</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Recompensa diaria y /sell"><br><sub>Recompensa diaria y /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Intercambio seguro: las dos mitades de la ventana"><br><sub>Intercambio seguro: las dos mitades de la ventana</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Solicitud de intercambio con botones"><br><sub>Solicitud de intercambio con botones</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Escribir tu propia cantidad"><br><sub>Escribir tu propia cantidad</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Holograma: jugadores más ricos"><br><sub>Holograma: jugadores más ricos</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Holograma: más ganancias de la semana"><br><sub>Holograma: más ganancias de la semana</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Holograma: más ganancias de hoy"><br><sub>Holograma: más ganancias de hoy</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="Cartel [Buy]"><br><sub>Cartel [Buy]</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Cartel [Trade] en un cofre"><br><sub>Cartel [Trade] en un cofre</sub></td></tr>
</table>

## Requisitos

| | |
|---|---|
| Servidor | Spigot, Bukkit, Paper, Purpur, Folia, Youer (y otros híbridos compatibles con Bukkit) |
| Minecraft | 1.21.x y 26.x — cada build se arranca automáticamente en Paper 1.21.11 y en el último Paper 26.x |
| Java | 21 o superior (los servidores de Minecraft 26.x usan Java 25) |
| Opcional | Vault o VaultUnlocked, PlaceholderAPI |

## Instalación

1. Pon `IBEconomy-<versión>.jar` en `plugins/`.
2. Instala Vault o VaultUnlocked si tus tiendas y trabajos usan Vault (casi todos lo hacen).
3. Arranca el servidor. El plugin crea `plugins/IBEconomy/` con `config.yml`, `currencies/` y `lang/`.
4. Define tus mapas en `world-groups` y el idioma en `language`, y ejecuta `/ibeconomy reload`.

Si tienes otro plugin de economía (CMI, EssentialsX, EasyEco...), lee primero el [Modo de compatibilidad](#modo-de-compatibilidad).

## Cambiar desde otro plugin

1. Instala IB Economy junto al plugin antiguo.
2. Arranca el servidor y ejecuta uno de:
   - `/ibe import easyeco` — saldos y mapas de EasyEco (los mapas se copian si `world-groups` está vacío);
   - `/ibe import essentials` — desde `userdata` de EssentialsX;
   - `/ibe import playerpoints rubies` — PlayerPoints a la moneda rubies;
   - `/ibe import vault CMI` — desde cualquier plugin de economía registrado en Vault.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — directamente desde su base SQLite (la tabla se encuentra sola).
3. Revisa la vista previa y confirma con `/ibe confirm` en menos de 30 segundos.
4. Quita el plugin antiguo (o desactiva su economía) y reinicia.

## Modo de compatibilidad

La clave `economy-provider` de `config.yml` decide quién guarda el dinero **principal**:

| Valor | Qué pasa |
|---|---|
| `ibeconomy` | IB Economy guarda el dinero, se registra en Vault y ocupa `/balance`, `/pay`, `/baltop`. Recomendado. |
| `CMI`, `Essentials`, `XConomy`, ... | El plugin indicado guarda la moneda principal. IB Economy la lee y cambia mediante Vault, no registra sus propios `/balance` y `/pay`, y sigue ofreciendo monedas extra, banco, cheques, recompensas y placeholders. |
| `auto` | Si encuentra otro plugin de economía, ese guarda la moneda principal; si no, IB Economy. |

Solo un plugin puede guardar el mismo dinero, por eso es un único valor y no una lista de interruptores.

## Red de servidores (BungeeCord, Velocity)

Un solo servidor no necesita nada aquí: el modo red está desactivado por defecto y no hace falta MySQL.

Para varios servidores detrás de BungeeCord, Velocity o Waterfall con dinero compartido:

1. Crea una base de datos MySQL o MariaDB.
2. En cada servidor pon `storage.type: mysql` y los mismos datos de conexión.
3. En cada servidor pon `network.enabled: true` y un `network.server-name` único (`survival`, `skyblock`, ...).
4. Usa los mismos archivos de `currencies/` y los mismos `world-groups` en todos los servidores.
5. Reinicia los servidores. `/ibeconomy info` muestra «Red: activada».

| Clave | Por defecto | Significado |
|---|---|---|
| `network.enabled` | `false` | Activar el modo red |
| `network.server-name` | `""` | Nombre único de este servidor |
| `network.sync` | `database` | Cómo se enteran los servidores de los cambios: `database` — por la tabla `ibeco_sync` de la misma base, sin instalar nada, unos 0,5 s de retraso; `redis` — por Redis Pub/Sub, al instante, necesita un servidor Redis |
| `network.poll-millis` | `500` | Cada cuánto buscar cambios con `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Conexión a Redis |

Cómo funciona: cada cambio de saldo va directo a la base como una sola orden atómica, así que el dinero no se pierde ni se gasta dos veces aunque un jugador use dos servidores a la vez. Los demás servidores reciben un mensaje corto «saldo cambiado» y vuelven a leerlo. Pagar a un jugador en otro servidor funciona, y el mensaje «has recibido dinero» le llega allí. El top, el historial, los cheques, las cuentas compartidas y las congelaciones de protección también son comunes. No hay que instalar nada en el proxy.

## Novedades de 1.2.2

Sustituye el jar y reinicia el servidor. `config.yml` se actualiza solo una vez: cada mapa de protecciones recibe `hologram.lines` y las protecciones de anarquía con `height: 0` pasan a ser cubos. Después los ajustes son tuyos. Una sección de `config.yml` borrada por error vuelve con sus valores por defecto.

### Cartel [SellAll]

Un cartel que vende todo de golpe, como `/sell all`: ponlo junto a una mina o granja. Línea 1 `[SellAll]`, línea 2 vacía (todo lo de `prices.yml`) o un objeto (`iron_ingot`). Lo crean los admins (`ibeconomy.sign.create.sellall`); funciona aunque el comando `/sell` esté apagado.

### Lo que cae en la mina es para quien rompe el bloque

En las minas todo lo que cae de un bloque va directo al inventario de quien lo rompió: nadie a su lado puede quitárselo. Lo que no cabe queda en el suelo, pero solo ese jugador puede recogerlo. La experiencia del mineral también va directo a él. `mines.auto-pickup: false` y `auto-pickup-exp: false` lo desactivan.

### Protecciones en mapas de supervivencia

`hologram.lines` elige por mapa las líneas del holograma: `type, owner, size, durability, shield, id`. La plantilla de supervivencia muestra solo tipo, dueño, tamaño e ID, sin corazones ni anti-raid. Donde las protecciones no tienen resistencia (`damaged-by: []`), reparar y mejorar desaparecen del menú; los efectos, el escudo y las protecciones ocultas se apagan por mapa con su propio `enabled: false`.

La altura de una protección es `height` de cada tipo en `types`: `0` — toda la altura del mundo (por defecto en supervivencia), `N` — N bloques hacia arriba y hacia abajo desde el bloque. En anarquía las protecciones son cubos, `height` = (`size` − 1) / 2, porque la región baja `height` bloques, incluye la capa del propio bloque y sube `height` bloques (`size: 5, height: 2` → 2 + 1 + 2 = 5): hierro 5x5x5, oro 7x7x7, diamante 11x11x11, esmeralda 15x15x15, netherita 31x31x31 — el bloque se esconde bajo tierra y los asaltantes cavan hasta él. Una altura nueva vale para las protecciones nuevas. Más: [cómo funcionan size y height](CONFIG.es.md#cómo-funcionan-size-y-height).

### Correcciones

Las minas copia (`/ibmine create <nombre> copy`) de cualquier forma ahora se rellenan con `reset-percent`: solo cuentan los bloques reales de la forma, no el aire ni los huecos alrededor.


## Novedades de 1.2.1

Sustituye el jar y reinicia el servidor. Las secciones `top-rewards` y `private-blocks` se añaden solas al final de `config.yml`; tus ajustes se mantienen.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="Novedades de 1.2.1" width="900"></p>

### Protecciones con bloques (WorldGuard)

Un jugador coloca un bloque de protección (por defecto un bloque fabricado de hierro, oro, diamante, esmeralda o netherita) y a su alrededor aparece una región de WorldGuard con él como dueño. Solo funciona en los mundos que indiques y cada mapa tiene sus propios ajustes: anarquía — raids y explosiones; supervivencia — protecciones justas y permanentes (plantilla lista, desactivada por defecto).

| Bloque | Tamaño | Resistencia | Precio en la tienda |
|---|---|---|---|
| Bloque de hierro | 5x5x5 | 1 | 5,000 |
| Bloque de oro | 7x7x7 | 1 | 10,000 |
| Bloque de diamante | 11x11x11 | 2 | 25,000 |
| Bloque de esmeralda | 15x15x15 | 3 | 50,000 |
| Bloque de netherita | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Un holograma sobre el bloque: tipo, dueño, tamaño, resistencia en corazones, anti-raid, ID.
- Agachado al colocar — bloque normal. Dentro de tu propia protección el bloque siempre es normal (puedes construir con él). `/privat toggle` — desactivarlo para ti.
- Prioridad 10: las protecciones caben dentro de zonas grandes de menor prioridad y nunca pisan otras protecciones ni regiones con prioridad 10+ (spawn, hub).
- Resistencia: cada explosión cerca del bloque quita 1. En cero el bloque desaparece (no cae) y la protección se va. El bloque en sí no se puede volar, empujar con pistones ni romper con un wither.
- Raid: el dueño y los miembros reciben un título, un sonido y un mensaje con coordenadas; durante 2 minutos tras el último impacto no se puede quitar, reparar ni proteger con escudo.
- Escudo anti-raid `/privat shield <horas>` por dinero: las explosiones no dañan la protección; pausa entre escudos.
- Protección oculta `/privat hide` por rubíes: solo el dueño y los miembros ven el holograma y la información.
- Efectos en tu protección durante 1 hora: invisibilidad y resistencia por rubíes; prisa, velocidad, regeneración, visión nocturna por dinero.
- Reparación y mejora de resistencia por dinero; todo el dinero va al tesoro.
- Un mensaje al entrar o salir de tu propia protección (las ajenas no se delatan).
- `/phome [n]` — teletransporte a tu protección (5 s sin moverte, desde los mundos permitidos); `/privat sethome` — el punto.
- `/privat shop` — comprar bloques de protección (por ejemplo en el hub de anarquía con dinero de anarquía); admins: `/privat give`.
- Clic en el bloque — un menú (los jugadores de Bedrock reciben un formulario).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # raids
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # ejemplo
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # ejemplo
    survival:
      enabled: false                     # actívalo para protecciones justas
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # permanentes
      flags: {pvp: deny, tnt: deny}
```

### Logo al arrancar

Al arrancar, la consola muestra el logo de IB Economy en un marco: versión, servidor, almacenamiento, monedas, funciones activas y tiempo de arranque. `startup-banner: false` — una línea corta.

### Premios del top de la semana y del mes

Cada 7 días los tres jugadores que más ganaron en un mapa reciben premios: 5000, 3000 y 1000. Cada 30 días, el top del mes (15000, 9000, 3000). El dinero sale del tesoro (impuestos, comisiones, transferencias entre mapas...), así que los premios no imprimen dinero nuevo.

- «Ganado» es el ingreso del juego: ventas, trabajos, mobs y minerales, bono diario, lotería, recompensas, intereses, invitaciones. El dinero enviado por otros jugadores no cuenta, así que un puesto no se compra con transferencias. `by: balance` — ordenar por el saldo al final del periodo.
- Cada mapa tiene su propio top y sus premios (Survival, Anarchy, Virus por separado). `maps` — qué mapas (vacío = todos), `skip-maps` — cuáles omitir (hub).
- Si el tesoro tiene menos que el premio, el premio se reduce a lo que hay. `from-treasury: false` — premios con dinero nuevo.
- Los ganadores se anuncian en el chat y en Discord; cada uno recibe un mensaje personal. `commands` — comandos extra por puesto (rango, objeto).
- Tantos puestos como números en `rewards`; puedes añadir periodos propios (por ejemplo `day: {days: 1, ...}`).
- El primer periodo empieza al arrancar el servidor con 1.2.1; el primer pago semanal, 7 días después.
- Los admins con `ibeconomy.top.exempt` y los jugadores ocultos no entran en el top.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # vacío = todos los mapas
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1.º, 2.º, 3.º puesto; más números = más puestos
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1.er puesto
```

Comandos: `/toprewards` — periodos, premios y tiempo restante (todos); `/toprewards payout week` — pagar los premios de la semana ahora y empezar una semana nueva (admin). Placeholder: `%ibeco_toprewards_week_left%` — tiempo hasta el pago semanal.

### Poner dinero en el tesoro

`/treasury add <cantidad> [moneda] [mapa]` — un admin pone dinero en el tesoro, por ejemplo para los primeros premios o para pruebas. Los jugadores no pueden. Ejemplo: `/treasury add 20000 dollars anarchy`. El tesoro de las monedas globales ahora se muestra como «todo el servidor» en vez de «-».


## Novedades de 1.2.0

Cambia el jar y reinicia el servidor. Las 13 secciones nuevas se añaden solas al final de `config.yml`; tus ajustes se quedan. Todo se apaga con `enabled: false`. **Desactivado por defecto:** ganancias, impuesto sobre la renta, códigos promocionales. Lo demás está activo pero no hace nada hasta que lo configures (rutas, regiones, metas).

<p align="center"><img src="images/headers/new-1.2.0.png" alt="Novedades de 1.2.0" width="900"></p>

### Temporadas y salón de la fama

Reiniciar un mapa sigue siendo un comando: `/ibeconomy reset dollars anarchy 0` (o `all` para todos). Ahora, antes del reinicio:

- se hace una copia de **todos** los saldos (`backups/`, restaurar con `/ibeconomy restore <archivo>`);
- el top del mapa (`seasons.keep-top`, 10 por defecto) se guarda como temporada — temporada 1, 2, 3...

Tops antiguos: `/halloffame anarchy` (última temporada), `/halloffame anarchy 2` o `/baltop anarchy season 1`. Placeholders: `%ibeco_season_anarchy%` (número de la última temporada), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (top de la última temporada).

### Mover dinero entre mapas

`/mapmoney` muestra las rutas abiertas y las comisiones. `/mapmoney survival 5000` mueve 5000 desde tu mapa actual a Survival, `/mapmoney anarchy virus 5000` — desde cualquier mapa. La comisión va al tesoro.

```yaml
map-transfer:
  no-return: true     # tras Anarchy → Survival el jugador ya nunca podrá mover Survival → Anarchy
  once: false         # true — cada ruta solo una vez
  min: 100
  daily-limit: 0      # 0 — sin límite
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — cualquier mapa
```

Sin ruta no hay transferencia. Con `no-return: true` el dinero no puede ir y volver: quien movió Anarchy → Survival no puede mover Survival → Anarchy.

### Tienda de regiones (WorldGuard)

Necesita WorldGuard 7. Crea una región como siempre (`//wand`, `/rg define house1`) y ponla en el mercado:

- `/realty add house1 sale 50000` — venta para siempre;
- `/realty add house1 rent 5000 7` — alquiler de 7 días por 5000 (ampliar: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — en otra moneda.

El precio va en el dinero del mapa de la región: una casa en Virus se paga con dinero de Virus (llévalo con `/mapmoney`). Jugadores: `/realty` — menú, `/realty list` — lista en el chat con **[Comprar]** / **[Alquilar]**, `/realty buy|rent|extend <región>`, `/realty my`, `/realty info <región>`, `/realty sell <región>` (revender por `sell-back-percent`, 50% por defecto), `/realty tp <región>`. Si estás dentro de la región, puedes omitir el nombre.

El comprador pasa a ser dueño de la región en WorldGuard (se quitan los miembros). Al terminar el alquiler la región queda libre; `warn-hours` (24) antes el dueño recibe un aviso. `max-owned` — regiones por jugador (3). Admin: `/realty free <región>` — desalojar, `/realty remove <región>` — retirar del mercado. El dinero va al tesoro.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Ganancias: mobs y minerales

`earnings.enabled: true` — dinero por matar mobs y picar minerales, precios en `mobs` y `ores`. Se paga una vez por minuto en una línea del historial; la action bar muestra `+2 (zombie)`.

- `maps` — dónde paga (vacío — en todos), `disabled-maps` — nunca (Survival por defecto);
- `ores-only-in-mines: true` — el mineral solo paga dentro de minas;
- antiabuso: no pagan los mobs de spawner y de huevo, los bloques puestos por jugadores, el toque de seda, el modo creativo; `hourly-cap` (2000) — máximo por hora;
- granjas de mobs: `chunk-kill-limit` (30) mobs por chunk cada `chunk-window-minutes` (10) minutos — una granja o el grindeo AFK en un sitio deja de pagar pronto, cazar normalmente sí paga; tampoco pagan los mobs de cría, gólems ni slimes divididos;
- `vip-bonus-percent` para `ibeconomy.earn.vip`.

El mineral y el botín de mobs se venden con `/sell` (sección `sell`, precios por mapa en `prices.yml`) o en carteles `[Sell]`.

### Minas que se rellenan

Una zona que se vuelve a llenar de mineral sola — por ejemplo, una mina en el hub de anarquía.

1. Selecciona la zona como quieras: `/ibmine wand` da un hacha de oro (clic izquierdo en un bloque — esquina 1, clic derecho — esquina 2); o el hacha de WorldEdit `//wand` — su selección se usa sola; o `/ibmine pos1` y `/ibmine pos2` (el bloque que miras) si no usas hachas;
2. `/ibmine create hub` — la mina estándar con mineral mezclado de `mines.default-blocks` en config.yml (piedra, carbón, hierro, oro, diamantes);
   `/ibmine create iron iron_ore` — solo hierro, 100%; `/ibmine create ores iron_ore gold_ore` — mitad y mitad; `/ibmine create mix stone:70 iron_ore:30` — tus propias partes; también minerales de mods: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — cambiar el contenido después (peso = proporción);
4. `/ibmine interval hub 15` — rellenar cada 15 minutos, `/ibmine percent hub 70` — o al 70% minado;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Ejemplos — un mineral por mina (selecciona una zona nueva antes de cada una; la primera palabra tras `create` es el nombre):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Modo copia — una mina construida a mano.** Coloca los bloques como quieras (cualquiera, también de mods), selecciona la zona y usa `/ibmine create hub copy`. El plugin recuerda cada bloque exactamente donde está, y cada relleno devuelve la misma imagen: mineral en los mismos sitios, piedra en los mismos sitios. ¿Cambiaste el diseño? Reconstrúyelo y usa `/ibmine copy hub` — se guarda el nuevo aspecto. La copia se guarda en `mines/<nombre>.copy`. Solo se guardan bloques, no el contenido de cofres. `/ibmine set` no se aplica a minas copia.

Solo los admins (`ibeconomy.mine.admin`, op) pueden crear minas — en manos de jugadores el hacha no hace nada.

Los jugadores de dentro suben arriba. Las minas se guardan en `mines.yml`. Placeholders: `%ibeco_mine_hub_reset%` (tiempo hasta rellenar), `%ibeco_mine_hub_left%` (% que queda).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Impuesto sobre la renta

`income-tax.enabled: true`, `percent: 5` — el 5% de los ingresos elegidos va al tesoro. `types` — qué ingresos: `EARN, SELL, SIGN_SELL` por defecto; también `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Sin impuesto: `ibeconomy.tax.exempt`.

### Metas del servidor (crowdfunding)

```yaml
server-goals:
  announce-from: 1000
  goals:
    fountain:
      name: "&bFountain at spawn"
      target: 100000
      commands:
        - "broadcast The fountain is built!"
```

O directamente en el juego, sin config.yml: `/goal create fountain 100000 Fuente del spawn`, luego `/goal addcmd fountain broadcast ¡La fuente está construida!` (se guarda en `goals.yml`; `/goal delete fountain` la borra).

`/goal` — barras de progreso, `/goal give fountain 500` — aportar. Al llegar a la meta todos reciben un mensaje y se ejecutan los comandos. `/goal reset fountain` — empezar de nuevo. Placeholders: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Referidos

Un nuevo jugador escribe `/referral <quien invitó>` en sus primeros `claim-within-minutes` (60) minutos. Cuando ha jugado `required-minutes` (120), ambos reciben premio: `reward-referrer` (500) y `reward-invitee` (250), más `commands`. Las cuentas de una misma IP no pueden invitarse (`block-same-ip`); por jugador cuentan hasta `max-per-player` (20). `/referral` — a cuántos invitaste. Placeholders: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Seguro

`/insurance` — estado y precio, `/insurance buy 7` — asegurarse 7 días (`price-per-day` 100, hasta `max-days` 30). Mientras dure, morir no cuesta dinero (sección `death-loss`) o cuesta menos — `cover-percent`. Placeholders: `%ibeco_insurance%` (tiempo restante), `%ibeco_insured%`.

### Préstamos entre jugadores

- `/lend Steve 1000 10 7` — ofrecer a Steve 1000 al 10% por 7 días (devuelve 1100);
- `/lend accept` · `/lend deny` — el prestatario responde (2 minutos);
- `/lend` — mis deudas y quién me debe, `/lend repay [número] [cantidad]` — devolver, también por partes.

Tras el vencimiento, la deuda se cobra sola del dinero del deudor (lo que haya), y hasta pagarla no puede enviar dinero. Límites: `max-active-per-borrower` (3 — no se puede pedir a 30 personas), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Placeholders: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Protección contra multicuentas

El plugin recuerda las últimas IP de cada jugador. Cuando dinero u objetos van entre cuentas que entraron desde la misma IP (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (por defecto) — pasa, y los admins con `ibeconomy.protection.alerts` reciben un mensaje;
- `mode: block` — se rechaza.

`checks` — qué comprobar. No se comprueba: `ibeconomy.alts.bypass`. Cada caso va a `admin-actions.log`.

### Códigos promocionales (listos, desactivados)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. Un código también puede tener `currency`, `permission` y `commands`.

### Menús para Bedrock

Con Geyser + Floodgate, los jugadores de móvil y consola ven cada menú del plugin — banco, `/pay`, top, tiendas, regiones, menú de admin — como un formulario con botones. No hay que configurar nada; sin Floodgate nada cambia. Apagar: `bedrock-menus.enabled: false`.

## Novedades de 1.1.5

Sustituye el jar y reinicia el servidor. La nueva sección `join-message` se añade sola a `config.yml` y está **activada**.

- **Saludo al entrar.** Cuando un jugador entra (con AuthMe — después de `/login`) ve su cabeza dibujada con bloques y al lado: el dinero en cada mapa, los rubíes y otras monedas globales, el ahorro en el banco, su puesto en el top, un préstamo pendiente, la recompensa diaria y los botones **[Banco] [Recompensa] [Historial]**. El texto sigue `language`, en los 10 idiomas.
- **Los mapas sin dinero se omiten.** `hide-maps` (por defecto `hub, lobby, spawn`) nunca aparecen, `maps` elige los mapas a mano, `hide-empty-maps: true` omite los mapas donde el jugador no tiene nada.
- **Cabeza:** una imagen de 8×8 desde `head.url` (mc-heads.net por nombre). Si no se carga, se muestra la cara de Steve; `head.enabled: false` — solo texto.
- **Recompensa diaria en el mapa correcto.** En el hub `/daily` muestra botones de mapas y el jugador elige adónde va la recompensa; `/daily <mapa>` la envía directamente. Hub: `daily.hub-maps` (por defecto `hub, lobby, spawn`); mapas permitidos: `daily.reward-maps` (vacío — todos los mapas de `world-groups`).
- `/ibeconomy welcome [jugador]` — ver el saludo sin volver a entrar.
- **Nuevos placeholders:** `%ibeco_balances%` / `%ibeco_balances_<moneda>%` — el dinero de cada mapa en una línea (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<mapa>%` — ahorro en el banco. `%ibeco_balances%` funciona también con `join-message.enabled: false`. Mapas: `join-message.maps` (vacío — todos los mapas de `world-groups`) sin `join-message.hide-maps`; nombres de `group-names`; también se muestran los mapas con 0.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Saludo al entrar" width="640"><br><sub>Saludo al entrar</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="En el hub /daily pregunta a qué mapa va la recompensa" width="640"><br><sub>En el hub /daily pregunta a qué mapa va la recompensa</sub></p>

**¿Usas CMI?** CMI también saluda a los jugadores (`Motd: welcomeMessage` en `plugins/CMI/config.yml`); al arrancar, IB Economy te lo recuerda en la consola. Deja un solo saludo:

- el de IB Economy — pon `Motd: none` en el `config.yml` de CMI y ejecuta `/cmi reload`; si `joinServer` en `plugins/CMI/Settings/EventCommands.yml` ejecuta `cmi ctext ...`, pon también `Enabled: false` allí;
- el de CMI — pon `join-message.enabled: false` y añade placeholders de IB Economy al texto `welcomeMessage` en `plugins/CMI/CustomText.yml`, por ejemplo:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Novedades de 1.1.4

Sustituye el jar y reinicia el servidor. `config.yml` se actualiza solo: en `update-check` el antiguo `interval-hours` pasa a ser `interval-seconds` y se añade `github-fallback`; el resto de tus ajustes se mantiene.

- **La comprobación de actualizaciones funciona en más servidores.** Se consulta Spigot igual que lo hacen otros plugins; en 1.1.2–1.1.3 la petición podía fallar en silencio en algunos núcleos (por ejemplo Youer) y no aparecía el aviso.
- **GitHub Releases como alternativa.** Si Spigot no responde, el plugin comprueba GitHub Releases (`github-fallback: true`); el botón [Descargar] lleva entonces a GitHub.
- **Los errores se muestran.** Si una comprobación falla, la consola muestra el motivo una vez (código HTTP o error) y una línea cuando vuelve a funcionar.
- **`/ibeconomy update`** — comprobar ahora mismo y ver la respuesta (funciona incluso con `enabled: false`).
- **Intervalo en segundos:** `interval-seconds` (mínimo 60): `600` = 10 minutos, `1800` = 30 minutos, `3600` = 1 hora (por defecto), `10800` = 3 horas. La comprobación está activada por defecto, aunque falte la sección en `config.yml`.
- **Menú de admin:** los saldos de un jugador tienen un botón **← Atrás** a la lista de jugadores, y el historial abierto desde ahí, un botón Atrás a los saldos.

## Novedades de 1.1.2

Cada función tiene su propia sección en `config.yml` con `enabled: true/false`. Tras la actualización, las nuevas secciones se **añaden automáticamente al final de tu config.yml** y los textos nuevos a `lang/*.yml`. Reinicia el servidor por completo (no `/reload`).

| Función | Sección de `config.yml` | Por defecto | Comandos |
|---|---|---|---|
| Intercambio seguro: ventana compartida para objetos y dinero, confirman ambos, los objetos vuelven al cerrar o salir | `trade` | sí | `/trade <jugador>` |
| Carteles de tienda al estilo EssentialsX: `[Buy]`, `[Sell]` (servidor) y `[Trade]` (tienda de jugador en un cofre) | `signs` | sí | — |
| Menú `/pay`: cabezas de jugadores → cantidad → confirmación | `pay-menu` | sí | `/pay` |
| Precios flotantes de `/sell`: bajan cuando se vende mucho un objeto y se recuperan cada hora | `sell.floating` | no | `/worth` |
| Recarga de la moneda de donación desde la web (solo consola) | `donations` | sí | `ibtopup` |
| Hologramas de top: más ricos, más ganancias de la semana, de hoy | `holograms` | sí | `/ibholo` |
| Página pública del top para jugadores, puerto propio 8156 | `public-top` | sí | — |
| Comprobación de actualizaciones: la consola y los admins al entrar reciben un aviso de nueva versión con enlace de descarga (Spigot; GitHub Releases si Spigot no responde). A mano: `/ibeconomy update` | `update-check` | sí | — |
| Saludo al entrar: cabeza, dinero en cada mapa (sin el hub), banco, top, préstamo, recompensa diaria y botones. Probar: `/ibeconomy welcome` | `join-message` | sí | — |
| Gráficos en el panel web: día, semana, mes, medio año | `stats` | sí | panel web |
| Importación desde CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Carteles de tienda.** Línea 1 — `[Buy]`, `[Sell]` o `[Trade]`; línea 2 — cantidad; línea 3 — id del objeto (`diamond`) o `hand` (el objeto en la mano, con encantamientos y nombre); línea 4 — precio, para `[Trade]` `B 100 : S 60` (precio de compra y de venta). Tras el precio puede ir una moneda: `100 rubies`. `[Trade]` va en un cofre o barril: clic derecho compra de él, clic izquierdo vende en él, el dueño recibe el dinero. Nadie más puede abrir, romper, volar o vaciar con una tolva un cofre de tienda.

**Recarga desde la web.** En tu tienda (Tebex, EasyDonate, tu propia web) configura el comando de consola `ibtopup {player} {amount} {payment_id}`. La tienda vende solo la moneda; los rangos y kits se compran en el juego en `/donateshop`. Solo la consola o RCON pueden ejecutarlo (`donations.console-only: true`); nadie tiene `ibeconomy.topup`, ni siquiera los OP. Bono opcional según la cantidad (`donations.bonus`) y anuncio en el chat.

**Hologramas.** Ponte donde lo quieras y ejecuta `/ibholo create <nombre> top`, `week` o `day`, opcionalmente con moneda y mapa: `/ibholo create spawn top dollars survival`. También `move`, `delete`, `list`, `refresh`. No hace falta un plugin de hologramas (TextDisplay); se guardan en `holograms.yml` y se actualizan cada minuto. La semana cuenta desde el lunes y el día desde medianoche; qué operaciones cuentan como ganancia se define en `holograms.earn-types`. El mapa puede ser cualquiera, no solo en el que estás: pon en el hub un holograma con el top de Anarchy — `/ibholo create anarchy_top top anarchy` — o cambia el mapa de uno existente con `/ibholo set <nombre> map <mapa>` (`here` — el mapa donde está). Moneda y mapa en cualquier orden. Desde la 1.1.3 no hay límite: pon tantos hologramas de cualquier tipo como quieras en cualquier mapa. El nombre puede omitirse — `/ibholo create top` lo llama `top-1`, `top-2`, etc.; un nombre ya usado ya no mueve el holograma viejo, sino que sugiere uno libre. Todos los hologramas se actualizan cada minuto (`refresh-minutes`). Las transferencias entre jugadores (`/pay`, `/trade`, carteles `[Trade]`) no cuentan como ganancias; añade `PAY_IN` a `earn-types` para contarlas.

**Página pública del top.** Funciona sola, sin el panel de administración: `http://<ip-del-servidor>:8156/` — top total, semanal y diario, pestañas de monedas y mapas, cabezas de jugadores. Abre el puerto en tu hosting para compartir el enlace; `public-top.enabled: false` la desactiva.

## Novedades de 1.1

Cada función de abajo tiene su propia sección en `config.yml` con `enabled: true/false`; una función desactivada no registra comandos ni hace nada. Al actualizar desde 1.0, las nuevas secciones **se añaden automáticamente al final de tu config.yml** (tus ajustes y comentarios no cambian). Ajusta los valores y ejecuta `/ibeconomy reload`.

| Función | Sección de `config.yml` | Por defecto | Comandos |
|---|---|---|---|
| Tesoro del servidor: recoge impuestos y comisiones, paga premios y préstamos | `treasury` | sí | `/treasury` |
| Impuesto a la riqueza: porcentaje sobre la parte que supera un umbral | `wealth-tax` | no | — |
| Impuesto por inactividad para quien no entra en N días | `inactive-tax` | no | — |
| Préstamos con interés, plazo, multa por retraso y bloqueo de transferencias | `loans` | no | `/loan` |
| Depósitos a plazo: dinero bloqueado N días a mayor interés | `term-deposits` | no | `/termdeposit` |
| Deshacer cualquier operación por su número del historial | `undo` | sí | `/eco undo <n.º>` |
| Estadísticas de la economía: dinero creado y retirado por tipo | `stats` | sí | `/eco stats [días]`, panel web |
| Pérdida de dinero al morir en los mapas elegidos (al asesino, en cheque o al tesoro) | `death-loss` | no | — |
| Recompensas por la cabeza de jugadores | `bounty` | no | `/bounty` |
| Recompensa diaria con bonus por racha y multiplicadores por permiso | `daily` | sí | `/daily` |
| Lotería con bote propio en cada mapa | `lottery` | no | `/lottery` |
| Cara o cruz entre dos jugadores | `coinflip` | no | `/coinflip` |
| Vender objetos al servidor, precios por mapa en `prices.yml`, límite diario | `sell` | no | `/sell`, `/worth` |
| Tienda de moneda de donación desde `shop.yml` | `donation-shop` | no | `/donateshop` |
| Pagos periódicos: alquiler de terreno por bloques, cuota VIP | `subscriptions` | no | `/subscriptions` |
| Monedas físicas con registro de emisión contra duplicación | `coins` | no | `/coins` |
| Banco de clan o de ciudad (cualquier plugin de clanes con PlaceholderAPI) | `clans` | no | `/clanbank` |
| Comandos de bot de Discord con DiscordSRV | `discord-bot` | no | `!balance`, `!top` |
| ActionBar y sonido al recibir dinero | `notifications` | sí | — |
| Límite diario de transferencias por moneda | `pay-limit` | no | — |

También es nuevo: cheques nominativos `/withdraw <cantidad> [moneda] <jugador>` (`banknotes.personal`), nombres de mapas por idioma en `group-names` (`survival_group: {en: Survival, es: Supervivencia}`), `network.run-global-tasks` (en una red solo un servidor calcula impuestos, lotería y depósitos), `/ibe open <jugador> <menú>` para NPC y hologramas (Citizens, FancyNpcs, DecentHolograms: ejecutarlo como comando de consola) y `#n.º` al inicio de cada línea del historial para `/eco undo`.

**No confundir:** un **cheque** (`/withdraw`, desde 1.0, activo) es un papel con un importe fijo que se cobra una vez con clic derecho; **cara o cruz** (`/coinflip`, desactivado) no es un objeto, sino una apuesta 50/50 entre dos jugadores; las **monedas físicas** (`/coins`, desactivadas) son dinero en forma de objetos de oro apilables (1, 10, 100). Los cheques nominativos están activos por defecto (`banknotes.personal: true`).

## Comandos

### Jugadores

| Comando | Alias | Qué hace | Permiso |
|---|---|---|---|
| `/balance [jugador] [moneda]` | `bal`, `money` | Saldo en el mapa actual; con moneda, en todos los mapas | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <jugador> <cantidad> [moneda]` | | Transferencia. Las cantidades grandes piden confirmación | `ibeconomy.pay` |
| `/pay * <cantidad>` | | Pagar a todos los jugadores en línea | `ibeconomy.pay.all` |
| `/baltop [moneda] [mapa] [página] [text]` | `balancetop`, `moneytop` | Jugadores más ricos (menú o chat). En cualquier orden: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — en el chat en vez del menú | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Aceptar o rechazar transferencias | `ibeconomy.paytoggle` |
| `/withdraw <cantidad> [moneda]` | `banknote` | Emitir un cheque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <cantidad\|all>\|upgrade\|info]` | | Banco; sin argumentos abre el menú | `ibeconomy.bank` |
| `/exchange <de> <a> <cantidad>` | `convert` | Cambiar monedas | `ibeconomy.exchange` |
| `/payrequest <jugador> <cantidad> [moneda]` | `requestmoney` | Pedir un pago (botones Pagar / Rechazar) | `ibeconomy.payrequest` |
| `/history [moneda] [página]` | `transactions` | Tu historial en un menú | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Cuentas compartidas: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Comando de una moneda extra (definido en su archivo) | `ibeconomy.balance` |
| `/withdraw <cantidad> [moneda] <jugador>` | | Cheque nominativo: solo ese jugador puede cobrarlo | `ibeconomy.banknote.personal` |
| `/loan [take <cantidad>\|repay [cantidad\|all]]` | `credit` | Préstamo | `ibeconomy.loan` |
| `/termdeposit [open <plan> <cantidad>\|close <n.º>]` | `term` | Depósitos a plazo | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Recompensa diaria | `ibeconomy.daily` |
| `/lottery [buy [cantidad]]` | `lotto` | Lotería | `ibeconomy.lottery` |
| `/bounty [list\|set <jugador> <cantidad>\|<jugador>]` | `hunt` | Recompensas por cabezas | `ibeconomy.bounty` |
| `/coinflip <jugador> <cantidad>` · `accept\|deny <jugador>` | `cf` | Cara o cruz | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<objeto>]` · `/worth [objeto]` | | Vender objetos al servidor, ver precios | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Tienda de donación | `ibeconomy.shop` |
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

### Admins

| Comando | Qué hace |
|---|---|
| `/eco give\|take\|set <jugador> <cantidad> [moneda] [mapa]` | Cambiar un saldo. Añade `order:<id>` para tiendas de donaciones: el mismo pedido nunca se entrega dos veces |
| `/eco reset <jugador> [moneda] [mapa]` | Volver al saldo inicial |
| `/eco history <jugador> [página] [moneda]` | Historial |
| `/rubies give\|take\|set <jugador> <cantidad>` | Lo mismo para una moneda extra |
| `/ibeconomy reload` | Recargar configuración, monedas y textos |
| `/ibeconomy info` · `currencies` · `groups` | Estado, lista de monedas, lista de mapas |
| `/ibeconomy reset <moneda> <mapa\|all> <cantidad> [--force]` | Wipe de una moneda en un mapa. Las monedas protegidas necesitan `--force` |
| `/ibeconomy startbalance <moneda> <mapa> <cantidad\|default>` | Saldo inicial de los jugadores nuevos en un mapa |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Importar saldos (CMI, XConomy y TNE desde su base SQLite) |
| `/ibeconomy hide\|unhide <jugador>` | Ocultar a un jugador del top |
| `/ibeconomy menu` | Menú de admin: jugadores → saldos, clic para dar o quitar; «← Atrás» vuelve a la lista de jugadores |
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
| `/privat` · `info` · `add\|remove <jugador>` · `list` · `view` · `menu` · `toggle` | Protecciones con bloques |
| `/privat repair` · `upgrade` · `shield <horas>` · `hide` · `effects` · `shop` · `sethome` | Protección: reparar, escudo, oculta, efectos, tienda |
| `/phome [n]` · `/privat home [n]` | Teletransporte a tu protección |
| `/privat give <jugador> <tipo> [cantidad]` · `delete` · `list <jugador>` | Admin: protecciones |
| `/lottery draw` | Sortear la lotería ahora |
| `/loan info <jugador>` · `forgive <jugador>` | Ver o perdonar el préstamo de un jugador |
| `/ibeconomy open <jugador> <top\|history\|bank\|shop\|comando...>` | Abrir un menú a un jugador (NPC, holograma, botón) |
| `/ibholo create [nombre] top\|week\|day [moneda] [mapa]` · `move` · `delete` · `list` · `refresh` | Hologramas de top de cualquier mapa (también `/ibe holo`); `/ibholo set <nombre> map\|currency\|type\|size <valor>` cambia uno existente |
| `ibtopup <jugador> <cantidad> [id-pago]` | Recarga de donación desde la consola o la web; el mismo id de pago nunca se entrega dos veces |
| `/ibeconomy reset ...` (1.2.0) | Antes del reinicio: copia de todos los saldos y el top del mapa guardado como temporada |
| `/realty add <región> sale <precio> [moneda] [mundo]` · `add <región> rent <precio> <días> ...` · `remove\|free <región>` | Poner regiones de WorldGuard en el mercado, retirarlas, desalojar |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Minas que se rellenan |
| `/goal create <id> <cantidad> [nombre]` · `addcmd <id> <comando>` · `clearcmd` · `delete` · `reset <meta>` | Iniciar una meta desde el juego (goals.yml), añadir comandos, borrar, reiniciar |

`/ibeconomy` también se puede escribir `/ibe` o `/ibeco`. Cada acción de admin se guarda en `admin-actions.log`.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — el top de un mapa en el chat" width="640"><br><sub>/baltop anarchy text — el top de un mapa en el chat</sub></p>

## Permisos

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
| `ibeconomy.update.notify` | op | Aviso al entrar de una nueva versión de IB Economy |
| `ibeconomy.topup` | nadie | `ibtopup` desde un jugador (solo con `donations.console-only: false`); la consola nunca lo necesita |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | todos | Comandos de jugador de 1.2.0 y ganancias |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | todos | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | todos | protecciones, `/phome` |
| `ibeconomy.privat.admin` | op | dar, borrar, abrir y romper cualquier protección |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | nadie | más protecciones: `privat.limit.5` — 5 por mapa |
| Cualquier permiso de `playtime-rewards.rewards.<nombre>.permission` (ejemplo `ibeconomy.reward.vip`) | nadie | Esa recompensa por tiempo de juego (con `mode: best` gana la mayor) |
| `ibeconomy.earn.vip` | nadie | Bonus al dinero por mobs y minerales (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | nadie | La protección contra multicuentas no lo comprueba |
| `ibeconomy.realty.unlimited` | nadie | Sin límite de regiones |
| `ibeconomy.referral.late` | nadie | `/referral` después de `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) también recibe avisos de multicuentas; `ibeconomy.tax.exempt` también libra del impuesto sobre la renta.

Todos los permisos de administración de 1.1 están incluidos en `ibeconomy.admin`. Ejemplos para LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (desactivar un comando para jugadores), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Los jugadores normales no pueden cambiar saldos ajenos: todo comando que lo hace necesita `ibeconomy.eco` o `ibeconomy.admin`.

**Ocultar a los admins del top.** Da a un jugador o grupo `ibeconomy.top.exempt` y desaparecerá de todos los tops: `/baltop`, el menú del top, los placeholders del top y el panel web. Su dinero no se toca y sus propios comandos de saldo funcionan igual. Ejemplo para LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Si quitas el permiso (o lo pones en `false`), el jugador vuelve al top en cuanto entra o abre `/baltop`. Ojo: `*` también incluye este permiso, así que un owner con `*` queda oculto; para seguir en el top, ponlo de forma explícita: `/lp group owner permission set ibeconomy.top.exempt false`.

## Placeholders (PlaceholderAPI)

| Placeholder | Valor |
|---|---|
| `%ibeco_balance%` | Moneda principal en el mapa actual |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<moneda>%` | Otra moneda, p. ej. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<moneda>_<mapa>%` | Saldo en un mapa concreto |
| `%ibeco_top_<moneda>_<n>_name%` · `_value` · `_value_formatted` | Puesto `n` del top |
| `%ibeco_top_<moneda>_position%` | Puesto del jugador |
| `%ibeco_currency_<moneda>_symbol%` · `_name` · `_plural` | Nombres de la moneda |
| `%ibeco_group%` | Mapa actual |
| `%ibeco_server_total_<moneda>%` | Todo el dinero de una moneda en el servidor |
| `%ibeco_paytoggle%` | Si acepta transferencias |
| `%ibeco_treasury%` · `%ibeco_treasury_<moneda>[_<mapa>]%` | Dinero del tesoro |
| `%ibeco_toprewards_<periodo>_left%` | Tiempo hasta el pago de los premios del top (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Protecciones: cantidad, límite, raid ahora |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | La protección donde está el jugador |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Préstamo: deuda, tiempo restante, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Depósitos a plazo: cantidad y total |
| `%ibeco_bounty%` | Recompensa por el jugador |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Recompensa diaria |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Lotería |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banco del clan |
| `%ibeco_pay_left[_<moneda>]%` | Cuánto se puede enviar todavía hoy |
| `%ibeco_balances%` · `%ibeco_balances_<moneda>%` | Dinero en cada mapa en una línea (sin `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Ahorro en el banco |
| `%ibeco_season_<mapa>%` · `%ibeco_hof_<mapa>_<puesto>_name%` · `_value` | Temporadas: último número; top de la última temporada |
| `%ibeco_mine_<mina>_reset%` · `%ibeco_mine_<mina>_left%` | Mina: tiempo hasta rellenar, % que queda |
| `%ibeco_earned_hour%` | Ganado con mobs y minerales esta hora |
| `%ibeco_goal_<meta>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Meta del servidor |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Invitados, contados |
| `%ibeco_insurance%` · `%ibeco_insured%` | Seguro: tiempo restante, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Lo que debes a jugadores, lo que te deben |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Regiones propias, ofertas libres |

Los placeholders de dinero aceptan también `_formatted` y `_short` al final.

## Configuración

**Cada ajuste se explica en la [guía de configuración](CONFIG.es.md)** — sección por sección, con valores por defecto: `config.yml`, archivos de monedas, `prices.yml` y `shop.yml`.

Una tienda de donaciones entrega la moneda con un comando de consola, por ejemplo `rubies give {name} 100` o `eco give {name} 100 rubies order:{id}`.

## Panel web

Pon `web-panel.enabled: true` y reinicia. El token se crea en `plugins/IBEconomy/web-token.txt`. Abre `http://<servidor>:8765/` e introduce el token. El panel solo muestra datos; no puede cambiar saldos. Para acceder desde internet, ponle HTTPS delante (nginx, Cloudflare Tunnel) o deja `bind: 127.0.0.1` y usa un túnel SSH.

**Gráficos (1.1.2).** La página de estadísticas muestra gráficos de un día, una semana, un mes y medio año. La página pública del top para jugadores se describe en «Novedades de 1.1.2».

## Para desarrolladores

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "recompensa de misión");
```

Eventos: `IBTransactionEvent` (cancelable, antes de una transferencia) e `IBBalanceChangeEvent` (después de cualquier cambio).

## Compilar

```
gradle build
```

El jar aparece en `build/libs/`. La versión se define en un solo lugar: `version=` en `gradle.properties`. GitHub Actions compila cada push; una etiqueta `v1.0.0` publica una release (debe coincidir con `gradle.properties`).

## Licencia

Copyright © 2026 Igrobar. Todos los derechos reservados. IB Economy es gratis, pero **no es de código abierto**. Texto completo: [LICENSE](../LICENSE).

- **Se permite:** descargar el plugin desde GitHub o SpigotMC y usarlo en cualquier número de servidores, también de pago; cambiar su configuración, idiomas y archivos de monedas; escribir plugins propios que lo usen mediante su API, Vault o PlaceholderAPI.
- **No se permite sin permiso escrito del autor:** modificar el código, hacer forks o versiones modificadas, volver a subir o distribuir el plugin o su código en cualquier sitio, venderlo o incluirlo en paquetes de pago, quitar el nombre del autor.
- **Permiso:** abre un [issue](https://github.com/mdreval/IBEconomy/issues) o escribe al autor en SpigotMC.

El plugin se ofrece sin ninguna garantía.
