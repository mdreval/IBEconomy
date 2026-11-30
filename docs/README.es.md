<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · **Español** · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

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
- **Importación** desde EasyEco, EssentialsX, PlayerPoints y cualquier economía de Vault.
- **10 idiomas**: inglés, ruso, ucraniano, alemán, español, francés, polaco, portugués, turco y chino. Cada jugador puede ver los mensajes en el idioma de su juego.
- **Folia** desde el primer día.
- **Redes de servidores** (BungeeCord, Velocity, Waterfall): un ajuste activa el dinero compartido en todos los servidores. Desactivado por defecto — un solo servidor no necesita MySQL.

## Capturas de pantalla

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Saldo en cada mapa"><br><sub>Saldo en cada mapa</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Recompensa por tiempo de juego"><br><sub>Recompensa por tiempo de juego</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Jugadores más ricos"><br><sub>Jugadores más ricos</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banco"><br><sub>Banco</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Cheque"><br><sub>Cheque</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Cobrar un cheque"><br><sub>Cobrar un cheque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Historial de transacciones"><br><sub>Historial de transacciones</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Tipos de cambio"><br><sub>Tipos de cambio</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menú de administrador"><br><sub>Menú de administrador</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Cuentas compartidas"><br><sub>Cuentas compartidas</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Información del plugin"><br><sub>Información del plugin</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholders en el scoreboard"><br><sub>Placeholders en el scoreboard</sub></td></tr>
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

## Comandos

### Jugadores

| Comando | Alias | Qué hace | Permiso |
|---|---|---|---|
| `/balance [jugador] [moneda]` | `bal`, `money` | Saldo en el mapa actual; con moneda, en todos los mapas | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <jugador> <cantidad> [moneda]` | | Transferencia. Las cantidades grandes piden confirmación | `ibeconomy.pay` |
| `/pay * <cantidad>` | | Pagar a todos los jugadores en línea | `ibeconomy.pay.all` |
| `/baltop [moneda] [mapa]` | `balancetop`, `moneytop` | Jugadores más ricos (menú o chat) | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Aceptar o rechazar transferencias | `ibeconomy.paytoggle` |
| `/withdraw <cantidad> [moneda]` | `banknote` | Emitir un cheque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <cantidad\|all>\|upgrade\|info]` | | Banco; sin argumentos abre el menú | `ibeconomy.bank` |
| `/exchange <de> <a> <cantidad>` | `convert` | Cambiar monedas | `ibeconomy.exchange` |
| `/payrequest <jugador> <cantidad> [moneda]` | `requestmoney` | Pedir un pago (botones Pagar / Rechazar) | `ibeconomy.payrequest` |
| `/history [moneda] [página]` | `transactions` | Tu historial en un menú | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Cuentas compartidas: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Comando de una moneda extra (definido en su archivo) | `ibeconomy.balance` |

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
| `/ibeconomy import easyeco\|essentials\|playerpoints\|vault ...` | Importar saldos |
| `/ibeconomy hide\|unhide <jugador>` | Ocultar a un jugador del top |
| `/ibeconomy menu` | Menú de admin: jugadores → saldos, clic para dar o quitar |
| `/ibeconomy backup` · `backups` · `restore <archivo>` | Copias de seguridad |
| `/ibeconomy freeze\|unfreeze <jugador>` · `frozen` | Protección: congelar el dinero de un jugador |
| `/ibeconomy confirm` · `cancel` | Confirmar o cancelar un wipe, importación o restauración |

`/ibeconomy` también se puede escribir `/ibe` o `/ibeco`. Cada acción de admin se guarda en `admin-actions.log`.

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

## Configuración

`config.yml` está comentado en ruso e inglés. Secciones principales:

- `language`, `use-player-language` — idioma de los mensajes;
- `economy-provider`, `external-mode` — quién guarda el dinero;
- `world-groups`, `group-names` — mapas;
- `storage` — SQLite (por defecto) o MySQL/MariaDB;
- `pay` — confirmación a partir de una cantidad, solicitudes de pago;
- `playtime-rewards` — recompensa por tiempo en línea;
- `banknotes`, `bank`, `exchange` — funciones de la etapa 2, cada una desactivable;
- `shared-accounts`, `protection`, `web-panel`, `discord`, `backups`;
- `commands` — nombres y alias de todos los comandos, o `enabled: false`.

Una tienda de donaciones entrega la moneda con un comando de consola, por ejemplo `rubies give {name} 100` o `eco give {name} 100 rubies order:{id}`.

## Panel web

Pon `web-panel.enabled: true` y reinicia. El token se crea en `plugins/IBEconomy/web-token.txt`. Abre `http://<servidor>:8765/` e introduce el token. El panel solo muestra datos; no puede cambiar saldos. Para acceder desde internet, ponle HTTPS delante (nginx, Cloudflare Tunnel) o deja `bind: 127.0.0.1` y usa un túnel SSH.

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
