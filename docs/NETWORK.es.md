[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · **Español** · [Français](NETWORK.fr.md) · [Polski](NETWORK.pl.md) · [Português](NETWORK.pt.md) · [Türkçe](NETWORK.tr.md) · [中文](NETWORK.zh.md)

# Red de servidores: guía detallada

Para la versión 1.5.2 y posteriores. La necesitas si tus mapas están en servidores **distintos** (el hub en uno, Anarquía en otro, Survival en un tercero) y los jugadores pasan entre ellos con BungeeCord, Velocity o Waterfall.

> **¿Todos los mapas en un solo servidor? No necesitas nada de esto.** Deja `storage.type: sqlite` y `network.enabled: false`. No hace falta MySQL, todo funciona con archivos como antes.

**Contenido:** [1. Cómo funciona](#how) · [2. Qué necesitas](#need) · [3. La base MySQL](#mysql) · [4. Pasar los datos antiguos](#move) · [5. config.yml en cada servidor](#config) · [6. Archivos iguales](#files) · [7. Arranque y prueba](#check) · [8. El hub en su propio servidor](#hub) · [9. Qué es común](#shared) · [Arenas y eventos (1.6.0)](#v160) · [10. Seguridad](#safety) · [Copia y recuperación (1.6.0)](#backup) · [11. Redis](#redis) · [12. Errores](#errors) · [13. Preguntas](#faq)

> [!TIP]
> **1.5.7.** Varios hubs iguales: todo lo que hay en uno aparece en otro con un clic, también en otro servidor — [paso a paso](GUIDE.es.md#editor-copy)

<a id="how"></a>
## 1. Cómo funciona

Todos los servidores se conectan a **una sola base de datos MySQL** y guardan allí el dinero, los lotes, el correo, los pedidos y los contratos. Alguien pone un lote en Anarquía y medio segundo después se ve en el hub y en Survival.

- **En el proxy (Velocity, BungeeCord) no se instala nada.** El plugin va solo en los servidores de juego.
- Cada mapa conserva su dinero: los dólares de Anarquía no se vuelven dólares de Survival.
- Los objetos no cambian de mapa: lo comprado en la subasta de Anarquía se entrega solo en Anarquía.

<a id="need"></a>
## 2. Qué necesitas

1. **IB Economy 1.5.2 o posterior en todos los servidores, la misma versión.**
2. **Una base MySQL o MariaDB** para toda la red, no una por servidor.
3. Un proxy que los jugadores ya usen. Debe reenviar los UUID reales (Velocity: `player-information-forwarding-mode`, BungeeCord: `ip_forward: true`); si no, un jugador será personas distintas para cada servidor.
4. Una copia de la carpeta `plugins/IBEconomy` de cada servidor, por si acaso.

<a id="mysql"></a>
## 3. La base MySQL: de dónde sacarla y cómo crearla

**Opción A. Los servidores están en un hosting.** Abre el panel, la sección «Bases de datos» (Databases, MySQL) y pulsa «Crear». El panel muestra cinco datos: dirección (host), puerto (normalmente 3306), nombre de la base, usuario y contraseña. Apúntalos para el paso 5.

**Opción B. Tu propio ordenador o VPS.**

1. Descarga MariaDB Server de la página oficial mariadb.org e instálalo. El instalador pide una contraseña para `root`: recuérdala.
2. Abre «MySQL Client (MariaDB)» en el menú Inicio (en Linux: `sudo mariadb`) y escribe la contraseña de `root`.
3. Pega estas líneas cambiando `YOUR_PASSWORD` por una contraseña larga tuya:

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

Así aparece la base `ibeconomy` y el usuario `ibeconomy`, que solo puede entrar en ella. No uses `root` en el plugin.

**No hay que crear tablas**: el plugin las hace en el primer arranque.

**¿Servidores en máquinas distintas?** Entonces, en lugar de `localhost`, va la dirección de la máquina que se conecta. Ejemplo para un servidor con la dirección interna `10.0.0.5`:

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

En el `config.yml` de ese servidor se escribe la dirección de la máquina de la base en vez de `localhost`. Abre el puerto 3306 en el cortafuegos solo para las direcciones de tus servidores, nunca para todo internet.

<a id="move"></a>
## 4. Pasar los datos antiguos

¿Red nueva y aún sin dinero? Salta este paso.

Ya tienes un servidor con jugadores y dinero (archivo `data.db`):

1. Apaga el servidor y copia la carpeta `plugins/IBEconomy` a un lugar seguro.
2. En el `config.yml` de ese servidor pon `storage.type: mysql` y los datos de la base (sección `storage` del paso 5).
3. Enciende el servidor y escribe:

```text
/ibe import sqlite
/ibe confirm
```

4. Reinicia el servidor.

Pasa todo: saldos, historial, depósitos, préstamos, protecciones y progreso de misiones. O pasa todo o no pasa nada. El archivo antiguo queda al lado como `data.db.moved-to-mysql`. Si un jugador ya tiene dinero en MySQL, queda el saldo mayor.

Los lotes, el correo, los pedidos y los contratos pasan solos en el primer arranque con `network.enabled: true`. Sus archivos antiguos quedan en `data/` con el final `.moved-to-mysql`.

**¿Divides un servidor en varios?** Primero pasa los datos como arriba y luego reparte los mundos. No cambies los nombres de los mapas en `world-groups`: el dinero se guarda por el nombre del mapa.

<a id="config"></a>
## 5. config.yml en cada servidor

**La sección `storage` es igual en todos los servidores:**

```yaml
storage:
  type: mysql
  mysql:
    host: localhost
    port: 3306
    database: ibeconomy
    user: ibeconomy
    password: "YOUR_PASSWORD"
    parameters: "useSSL=false&characterEncoding=utf8"
    pool-size: 4
  table-prefix: "ibeco_"
```

**Las secciones `network` y `world-groups` son distintas.** Un ejemplo listo para tres servidores.

Servidor del **hub**:

```yaml
network:
  enabled: true
  server-name: "hub"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: [world]
  anarchy: []
  survival: []
```

Servidor de **Anarquía**:

```yaml
network:
  enabled: true
  server-name: "anarchy"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: []
  anarchy: [world, world_nether, world_the_end]
  survival: []
```

Servidor de **Survival**:

```yaml
network:
  enabled: true
  server-name: "survival"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: []
  anarchy: []
  survival: [world, world_nether, world_the_end]
```

Las dos reglas principales:

- **Cada servidor tiene su propio `server-name`.** Dos nombres iguales son un error, y el plugin lo avisa en la consola.
- **En `world-groups` están todos los mapas de la red en todos los servidores, pero los mundos solo donde existen.** `[]` significa «este mapa existe, pero en otro servidor». Por eso no importa que los mundos se llamen `world` en todos.

Deja `run-global-tasks: true` en todos. Los impuestos, la lotería y el wipe los hace igualmente un solo servidor: se ponen de acuerdo solos, y si se apaga, otro lo sustituye. `false` solo hace falta en un servidor que no deba hacerlo nunca.

<a id="files"></a>
## 6. Archivos iguales en todos los servidores

Configura un servidor y copia a los demás:

| Carpeta o archivo | ¿Copiar? |
|---|---|
| `currencies/` | **Siempre.** Las monedas deben coincidir |
| `lang/`, `group-names` en `config.yml` | Sí, para que los mapas se llamen igual |
| `shops/prices.yml`, `shops/exchange-market.yml` | Sí, si el hub muestra el mercado de ese mapa |
| `shops/shop.yml` | Sí, si la tienda de donaciones se abre también en el hub |
| `game/contracts.yml`, `shops/live-auction.yml` | Hacen falta en el servidor de su mapa; el hub los muestra sin archivos |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Sí: el clan, los privilegios y los stickers del jugador son los mismos en toda la red |
| `pvp/arenas.yml` | No: contiene las coordenadas de las arenas en el mundo de su servidor |
| lo demás de `pvp/`, la carpeta `events/` | Se puede, pero después revisa «Dónde funciona» en cada servidor |
| `holograms/`, `cases/`, `game/mines/` | No: hologramas, cajas y minas están en el mundo de su servidor |
| `data/`, `data.db` | **No los copies nunca** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` y los demás archivos de sección ([lista](CONFIG.es.md#config-files)) | Sí, las mismas reglas en todos los servidores. `admin/web-panel.yml`: dos servidores en una máquina necesitan puertos distintos |
| `config.yml` | Se puede, luego corrige `server-name` y `world-groups` |

<a id="check"></a>
## 7. Arranque y prueba

1. **Reinicia todos los servidores** (`/ibe reload` no basta para la red).
2. Escribe `/ibe network` en cualquiera. Deben verse todos:

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. Escribe `/ibe doctor`: revisa nombres, versiones, monedas y mapas de todos los servidores y dice qué corregir.
4. Pruébalo a mano, son dos minutos:
   - en Anarquía: `/eco give TuNombre 100`, ve al hub y `/balance dollars` mostrará ese dinero;
   - en Anarquía pon un lote con `/ah sell 10` y en el hub abre `/ah anarchy`: el lote está ahí;
   - cómpralo en el hub con otro jugador y entra con él en Anarquía: el objeto espera en `/ibmail`.

<a id="hub"></a>
## 8. El hub en su propio servidor

El hub no necesita los mundos de Anarquía. Desde el hub un jugador puede:

- ver la subasta, los pedidos, el mercado y los contratos de cualquier mapa: `/ah anarchy`, `/contracts anarchy`;
- comprar y pujar: el dinero sale del saldo de ese mapa y el objeto va al correo de ese mapa;
- pujar en la subasta en vivo (`/bid`) aunque esté en otro servidor.

Los objetos para contratos y pedidos se entregan solo en el propio mapa. El premio espera a que el jugador entre allí y se entrega solo.

Los hologramas en el hub para mapas de otros servidores se ponen como siempre:

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. Qué es común y qué no

| Común en toda la red | Propio de cada servidor |
|---|---|
| Saldos, tesorería, historial, tops | Ajustes y archivos |
| Subasta, correo `/ibmail`, paquetes, historial de precios | Bloques de protección, regiones de casas |
| Pedidos `/orders` | Tiendas de carteles y cofres |
| Contratos y subasta en vivo | Cofres de venta |
| Precios del mercado, precios variables de `/sell` y menús | Mercaderes (NPC) y sus existencias |
| Regalos, premios, potenciadores globales | Hologramas, estatuas, cajas, tragaperras |
| Depósitos, préstamos, lotería, metas, misiones, logros | Minas |
| Jugadores congelados, mensajes a un jugador en otro servidor | Inventarios (el plugin no los toca) |
| Clanes, su banco, almacén y etiquetas | |
| Bases, tareas, potenciadores, guerras, alianzas y puntos de clanes (se pagan y cuentan una vez) | |
| Victorias en arenas y duelos, stickers (1.6.0) | Arenas, eventos de mapa, mensajero, trampas (1.6.0) |

<a id="v160"></a>
### Arenas, duelos y eventos de mapa en una red (1.6.0)

Todo esto ocurre en un mundo, así que se configura en el servidor de su mapa. Marca el mapa en «Dónde funciona» en `/ibe editor` justo en ese servidor. En el hub no hay que marcar nada.

| Función | En qué servidor configurarla | Qué comparte toda la red |
|---|---|---|
| Arenas PvP y duelos | donde está la arena. Solo se puede retar a un jugador del mismo servidor | victorias, tops de luchadores, dinero |
| Airdrop, comerciante secreto, concursos, jefe, cofre de la muerte | donde están los mundos del mapa | las recompensas van al saldo de ese mapa |
| Mensajero | donde están los mundos del mapa | cuántos paquetes tomó hoy el jugador |
| Modo combate, objetos de combate, trampa | en cada servidor que los necesite | protección de novatos y la elección de `/pvp on` · `/pvp off` |
| Stickers | el mismo `game/stickers.yml` en todas partes | paquetes comprados y el sticker puesto |

**¿Un mapa en dos servidores (anarchy-1 y anarchy-2)?** El evento programado lo inicia solo uno de ellos, el otro espera. Cada uno tiene sus propias arenas.

Pon los hologramas de eventos en el servidor del mapa: el hub no ve lo que pasa en otro servidor.

<a id="safety"></a>
## 10. Seguridad

- **Un lote no se puede comprar dos veces.** Un lote, una carta, un premio o una puja se sacan de la base en un solo paso, y solo lo logra un servidor. Al segundo comprador se le devuelve el dinero al momento.
- **El mismo dinero no se puede gastar dos veces**, ni en dos servidores en el mismo segundo.
- **La base no responde**: los tratos no se hacen («La base de datos de la red no responde») y el dinero y los objetos siguen con el jugador. Un objeto que iba al correo espera en `data/network-outbox.txt` y llega cuando vuelve la base. No borres ese archivo.
- **Un servidor se cayó**: sus lotes y contratos están a salvo, la subasta en vivo la termina otro servidor.
- No enseñes a nadie la contraseña de la base. Quítala cuando compartas `config.yml` o una captura.
- Haz copias de la base, por ejemplo una al día:

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Actualiza el plugin en todos los servidores a la vez**: apágalos, cambia el archivo, enciéndelos.
- Si usas un plugin que lleva inventarios entre servidores, ajústalo para que los objetos de Anarquía no lleguen a Survival. IB Economy no vigila inventarios ajenos.

<a id="backup"></a>
### Copia y recuperación en una red (1.6.0)

- **Basta una copia de la base.** También guarda una copia reciente de los archivos de cada servidor: la tabla `ibeco_files`, sin contraseñas. Cada servidor tiene su copia y su nombre empieza por `server-name`. [En detalle](GUIDE.es.md#mysql-files)
- **`/ibe backup`** guarda toda la base común y los archivos del servidor donde lo escribes.

**Recuperar toda la red de una copia completa**

1. En el servidor que tiene la copia escribe `/ibe restore full-….zip` y `/ibe confirm`.
2. Apaga **todos** los servidores.
3. Inicia primero este servidor y espera en la consola la línea `Restore: the database was brought back`.
4. Inicia los demás. La base vuelve para toda la red, los archivos solo en el primer servidor.

**Se perdió la carpeta del plugin en un servidor**

1. Instala el plugin, escribe en `config.yml` las secciones `storage`, `network` y `world-groups` e inicia el servidor.
2. `/ibe restore mysql` muestra las copias. Elige la que empieza por el nombre de este servidor: `/ibe restore mysql anarchy-1a2b3c`, luego `/ibe confirm`.
3. Reinicia solo este servidor, los demás pueden seguir encendidos.

<a id="redis"></a>
## 11. ¿Hace falta Redis?

No. De serie (`sync: database`) los servidores se enteran por la misma base en medio segundo. Redis lo hace al instante y es útil en una red grande que ya lo tenga:

```yaml
network:
  sync: redis
  redis:
    host: localhost
    port: 6379
    username: ""
    password: "YOUR_REDIS_PASSWORD"
    channel: "ibeconomy"
```

El ajuste debe ser igual en todos los servidores. MySQL sigue siendo necesario. Si Redis no responde al arrancar, el plugin pasa solo a la base y lo avisa.

<a id="errors"></a>
## 12. Errores frecuentes

| Qué ves | Causa y solución |
|---|---|
| `/ibe network` muestra solo este servidor | Bases distintas. Compara `host`, `database` y `table-prefix`, reinicia ambos |
| `Access denied for user` | Usuario o contraseña incorrectos, o el usuario se creó para otra dirección (paso 3) |
| `Communications link failure`, `Connection refused` | La base no está encendida, la dirección es incorrecta o el cortafuegos cierra el puerto |
| «DOS SERVIDORES TIENEN EL MISMO server-name» | Pon nombres distintos y reinicia |
| «network.enabled es true, pero storage.type no es mysql» | Pon `storage.type: mysql` en ese servidor |
| `/ibe doctor`: falta un mapa en world-groups | Añade la línea `nombre_del_mapa: []` |
| Un jugador tiene dinero distinto en cada servidor | El proxy no reenvía los UUID o `currencies/` son distintas |
| El puerto 8156 u 8765 está ocupado | Dos servidores en un ordenador. Pon otro `port` en `public-top` y `web-panel` o apágalos en los demás |
| No aparece la arena, la caja o el jefe | El mapa está marcado en otro servidor. Márcalo en «Dónde funciona» donde están los mundos de ese mapa |
| Los votos no llegan | Votifier debe enviar el voto a un servidor cualquiera de la red: el premio llega adonde está el jugador |

<a id="faq"></a>
## 13. Preguntas

**¿El mismo mapa en dos servidores (anarchy-1 y anarchy-2)?** Sí: `server-name` distintos y el mismo nombre de mapa. Dinero, subasta y contratos serán comunes.

**¿Puede la base estar en el mismo ordenador que los servidores?** Sí, es lo más sencillo: `host: localhost`.

**¿Basta una máquina modesta?** Sí. El plugin solo escribe en la base cuando hay tratos.

**¿Cómo vuelvo a un solo servidor?** Deja `storage.type: mysql` y `network.enabled: true` en ese servidor y todo sigue funcionando. Si solo apagas `network`, los lotes y el correo se quedan en la base y no se ven en el juego.

**¿Pueden algunos servidores quedar aparte?** Sí, no actives `network` en ellos ni les des esta base.
