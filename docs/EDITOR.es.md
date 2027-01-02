[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · **Español** · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

# Editor, página 2: cada botón

Aquí está **cada botón** de la segunda página de `/ibe editor` (1.6.0): cómo cambiarlo, qué valor tiene al principio y dónde está en el archivo. Qué hace cada función y cómo iniciarla está en la [guía](GUIDE.es.md#v160).

**Cómo abrirlo:** `/ibe editor` → **Página siguiente**. Permiso: `ibeconomy.admin`.

- **Número:** un clic suma, clic derecho resta, **Shift + clic** — escribir su número en el chat. Los límites están en la tabla.
- **Sí / no:** un clic.
- **Texto y listas:** clic y luego escribir en el chat. `cancel` — no cambiar nada.
- **Objetos:** abra el botón y haga clic en objetos de su inventario, abajo; se quedan con usted.
- **Deshacer:** el reloj de arriba deshace hasta 30 cambios.
- Todo se guarda al momento, no hace falta `/ibe reload`. Hace falta si edita el archivo a mano.

| | |
|---|---|
| [Arenas PvP y de duelos](#arenas) | [Duelos con apuesta](#duels) |
| [Modo de combate](#combat) | [Objetos de combate](#battle) |
| [Objetos de combate → La trampa](#trap) | [Airdrop](#airdrop) |
| [Mercader secreto → Ajustes](#trader) | [Mercader secreto → Productos](#trader-goods) |
| [Concursos → Concursos y horario](#contest) | [Jefe → Jefes y horario](#boss) |
| [Concursos / Jefe → Premios de tres puestos](#contest-prizes) | [Cofre de la muerte](#deathchest) |
| [Mensajero](#courier) | [Pase de temporada](#pass) |
| [Eventos económicos](#events) | [Logros](#achievements) |
| [Stickers](#stickers) | [Stickers → un paquete → stickers propios](#sticker) |
| [Potenciadores](#boosters) | [Códigos promo](#promo) |
| [Anuncios de pago](#announce) | [Herrero](#smith) |
| [Bebidas → Bebidas](#drinks) | [Bebidas → Vapes](#vapes) |
| [Almacén personal](#storage) | [Casino](#casino) |
| [Casino → Tragaperras: símbolos](#slots) | [Clanes → Ajustes principales](#clan-common) |
| [Clanes → Dinero y reinicios](#clan-money) | [Clanes → Roles](#clan-roles) |
| [Clanes → Niveles](#clan-levels) | [Clanes → Experiencia](#clan-xp) |
| [Clanes → Tareas](#clan-tasks) | [Clanes → Potenciadores del clan](#clan-boosters) |
| [Clanes → Estilos de etiqueta](#clan-styles) | [Clanes → Base y escudo](#clan-base) |
| [Clanes → Niveles de la base](#clan-base-levels) | [Clanes → Guerras, puntos, fama](#clan-wars) |
| [Clanes → Kits del clan](#clan-kits) |  |

<a id="arenas"></a>
## Arenas PvP y de duelos

Archivo: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | — | `name` |
| **Icono** | clic en un objeto de su inventario, abajo | `IRON_SWORD` | `icon` |
| **Funciona** | sí o no | `true` | `enabled` |
| **Qué tipo** | clic — elegir de la lista: `pvp` — Arena PvP; `duel` — Arena de duelos | `pvp` | `type` |
| **Radio, bloques** | de 3 a 500 | — | `radius` |
| **Abajo, Y** | de -64 a 2000 | — | `min-y` |
| **Arriba, Y** | de -64 a 2000 | — | `max-y` |
| **Dónde aparece** | clic — elegir de la lista: `random` — En un lugar al azar dentro; `points` — En los puntos marcados | `random` | `entry` |
| **Puntos de aparición** | Clic: lugares del mapa | `[]` | `points` |
| **Protección al entrar, segundos** | de 0 a 600 | `5` | `protect-seconds` |
| **Quieto para salir, segundos**<br>0 — salida inmediata. En combate, nunca | de 0 a 600 | `0` | `leave-seconds` |
| **Los objetos se conservan al morir**<br>Apagado: los objetos caen con cualquier muerte: por un jugador, un jefe, mobs o una caída | sí o no | `false` | `keep-items` |
| **Los niveles se conservan** | sí o no | `true` | `keep-levels` |
| **Matar cura** | sí o no | `false` | `heal-on-kill` |
| **Jugadores máximo** | de 0 a 1000 | `0` | `max-players` |
| **Precio de entrada** | número | `0` | `entry-price` |
| **Qué se permite** | abrir, un clic activa cada uno: `pearl` — Perlas de ender; `golden-apple` — Manzanas doradas; `enchanted-apple` — Manzanas doradas encantadas; `potion` — Pociones; `drinks` — Bebidas de /drinks; `totem` — Tótems; `shield` — Escudos; `bow` — Arcos y ballestas; `crystal` — Cristales y anclas; `trident` — Tridentes; `mace` — Mazas; `wind-charge` — Cargas de viento; `fishing-rod` — Cañas de pescar; `battle-items` — Objetos de combate; `chorus` — Fruta coral; `elytra` — Élitros; … | — | `allow` |
| **Otros objetos prohibidos**<br>Por ejemplo NETHERITE_* o FIREWORK_ROCKET | Clic — línea por línea | `[]` | `forbidden` |
| **Solo por la entrada**<br>Nadie entra a pie | sí o no | `true` | `closed` |
| **Techo de la valla**<br>La cúpula empieza en lo alto de los muros y sube hacia el centro de la arena. Una valla ya puesta se rehace sola unos segundos después del clic | clic — elegir de la lista: `flat` — Plano; `dome` — Cúpula | `flat` | `roof` |
| **Altura de la cúpula**<br>Cuántos bloques sube el centro sobre los muros. 0 — se calcula según el tamaño de la arena | de 0 a 300 | `0` | `dome-height` |
| **Prioridad de la región WorldGuard**<br>Debe ser mayor que la de las regiones de alrededor, si no, ganan sus reglas | de 0 a 1000 | `15` | `priority` |
| **Premio: dinero** | número | `100` | `reward.money` |
| **Moneda** | elegir una moneda de la lista | `""` | `reward.currency` |
| **Premio: objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | `[]` | `reward.items` |
| **Comandos**<br>Los ejecuta la consola, %player% es el jugador: ibcase givekey %player% common 1 | Clic — línea por línea | `[]` | `reward.commands` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **La misma víctima cuenta, veces al día**<br>Cuántas muertes del mismo jugador al día dan dinero y cuentan en el top. 0 — todas | de 0 a 10000 | `10` | `same-victim-per-day` |
| **Contar jugadores de una IP**<br>No — matar a su segunda cuenta no da nada | sí o no | `false` | `count-same-ip` |
| **Comandos prohibidos en la arena**<br>No funcionan ni sin combate. Por ejemplo sethome: cierra también /cmi sethome | Clic — línea por línea | … | `blocked-commands` |
| **Panel lateral en la arena** | sí o no | `true` | `board.enabled` |
| **De quién es el panel** | clic — elegir de la lista: `own` — Del plugin; `off` — Ninguno (lo muestra TAB) | `own` | `board.mode` |
| **Título del panel** | escribir en el chat | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **Líneas del panel**<br>Qué palabras se pueden usar: [en la guía](GUIDE.es.md#arena-board) | Clic — línea por línea | … | `board.lines` |
| **Título en un duelo** | escribir en el chat | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **Líneas en un duelo** | Clic — línea por línea | … | `board.duel-lines` |

<a id="duels"></a>
## Duelos con apuesta

Archivo: `plugins/IBEconomy/pvp/duels.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Apuesta mínima**<br>Para duelos por dinero. 0 (sin apuesta) siempre se puede | número | `0` | `min-stake` |
| **Apuesta máxima** | número | `100000` | `max-stake` |
| **Apuesta inicial**<br>Lo que muestra primero la ventana /duel | número | `0` | `default-stake` |
| **Paso de los botones**<br>Cuánto cambia la apuesta un clic en «más» o «menos» | número | `500` | `step` |
| **Al tesoro, %** | de 0 a 100 | `5` | `tax-percent` |
| **Tiempo para responder, segundos** | de 10 a 3600 | `60` | `accept-seconds` |
| **Cuenta atrás, segundos** | de 0 a 600 | `5` | `start-seconds` |
| **Combate más largo, minutos**<br>Después, empate y las apuestas vuelven. 0 — sin límite, hasta la victoria | de 0 a 1000 | `5` | `max-minutes` |
| **Nadie golpea: empate a los, minutos**<br>Para que dos que no pelean no ocupen la arena. Las apuestas vuelven. 0 — no vigilar | de 0 a 1000 | `2` | `idle-minutes` |
| **Volver de la arena tras, segundos**<br>Tiempo del ganador para recoger los objetos del rival; luego vuelve | de 0 a 600 | `10` | `return-seconds` |
| **Segundos para salir antes del combate**<br>El aldeano «Salida» o /arena leave. Las apuestas vuelven a los dos. Tras el primer golpe no hay salida | de 0 a 600 | `5` | `leave-seconds` |
| **Sin arena de duelos: usar la común**<br>Si no hay arena de duelos libre, se lucha en una arena PvP | sí o no | `true` | `on-common-arena` |
| **Los demás no intervienen**<br>En una arena PvP los dos duelistas solo se hieren entre sí. Los demás no los hieren, ni ellos a los demás | sí o no | `true` | `protect` |
| **Permitir la misma dirección**<br>No — dos cuentas de una misma dirección no se pasan dinero con un duelo | sí o no | `false` | `allow-same-ip` |
| **Duelos con kits del servidor**<br>Las cosas propias se guardan y vuelven | sí o no | `true` | `modes.kit` |
| **Duelos por dinero**<br>Equipo propio, ambos conservan el inventario | sí o no | `true` | `modes.money` |
| **Duelos a todo**<br>El perdedor suelta todo el inventario | sí o no | `true` | `modes.all` |
| **Recompensa por ganar con kits**<br>La paga el servidor, 0 — ninguna | número | `0` | `kit-reward` |
| **Recompensas al día, máximo** | de 0 a 10000 | `10` | `kit-reward-per-day` |
| **Comandos permitidos con un kit** | Clic — línea por línea | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Kits de duelo** (`plugins/IBEconomy/pvp/duel-kits.yml`): Ponte las cosas y colócalas en su sitio: armadura, segunda mano, pociones, comida. Así las dará el duelo, tus cosas se quedan contigo. [GUIDE](GUIDE.es.md#duel-kits)

**Cantidades y objetos con el ratón.** Abre la ficha del kit y haz clic en el libro con el contenido. La ventana muestra el kit por casillas: arriba la armadura y la segunda mano, abajo la barra rápida.

- Clic en un objeto: uno más. Clic derecho: uno menos. Con Shift: de 16 en 16. Con 0 desaparece del kit.
- En una casilla caben hasta 99, también pociones. La armadura y las armas siempre de una en una.
- Clic en algo de tu propio inventario, abajo: se añade una copia al kit, lo tuyo se queda contigo.

<a id="combat"></a>
## Modo de combate

Archivo: `plugins/IBEconomy/pvp/combat.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **El combate dura, segundos** | de 1 a 600 | `15` | `seconds` |
| **Sin comandos en combate** | sí o no | `true` | `block-commands` |
| **Comandos permitidos** | Clic — línea por línea | … | `allowed-commands` |
| **Sin volar en combate** | sí o no | `true` | `no-flight` |
| **Sin élitros en combate** | sí o no | `false` | `no-elytra` |
| **Tiempo sobre la barra** | sí o no | `true` | `action-bar` |
| **Salud del rival tras un golpe** | sí o no | `true` | `health-bar` |
| **Cuánto mostrarla, segundos** | de 1 a 30 | `2` | `hit-seconds` |
| **Salud del rival en una barra arriba** | sí o no | `false` | `top-bar` |
| **Salir del juego es morir** | sí o no | `true` | `quit-is-death` |
| **Muerte por jugador: siempre suelta objetos**<br>Aunque el mundo conserve el inventario (keepInventory). No afecta a arenas ni duelos: tienen sus reglas | sí o no | `false` | `always-drop` |
| **Mensajes de muerte propios** | sí o no | `true` | `kill-messages` |
| **Textos de muerte**<br>%killer%, %victim%, %weapon%, %health% | Clic — línea por línea | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Protección de novato, minutos** | de 0 a 100000 | `30` | `newbie-minutes` |
| **Pausa de la manzana encantada, segundos** | de 0 a 3600 | `20` | `cooldowns.enchanted-apple` |
| **Pausa de la manzana dorada, segundos** | de 0 a 3600 | `0` | `cooldowns.golden-apple` |
| **Pausa solo en combate y arenas** | sí o no | `true` | `cooldowns.only-in-combat` |
| **Pausa también contra un jefe** | sí o no | `false` | `cooldowns.at-boss` |
| **Receta de la manzana encantada**<br>Una manzana y 8 bloques de oro | sí o no | `false` | `enchanted-apple-recipe` |
| **Los jugadores apagan el PvP: /pvpmode**<br>También necesita el permiso ibeconomy.pvp.toggle | sí o no | `false` | `toggle.enabled` |
| **Volver a cambiar tras, minutos** | de 0 a 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Bloques mejorados

Archivo: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:pb-super-furnace}` | `name` |
| **El bloque** | clic en un objeto de su inventario, abajo | `FURNACE` | `item` |
| **Veces más rápido** | de 1 a 100 | `3` | `speed` |
| **Veces más objetos** | de 1 a 16 | `2` | `luck` |
| **El combustible dura más, veces** | de 1 a 100 | `3` | `fuel` |
| **Radio, chunks** | de 0 a 8 | `4` | `radius` |
| **Funciona tras el clic, horas** | de 1 a 100000 | `24` | `hours` |
| **Cargadores por jugador** | de 0 a 1000 | `2` | `loaders.per-player` |
| **Cargadores en el servidor** | de 0 a 10000 | `20` | `loaders.per-server` |
| **Lo que la suerte no multiplica** | Clic — línea por línea | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.es.md#power-blocks)

<a id="battle"></a>
## Objetos de combate

Archivo: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `disorientation`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:bi-disorientation}` | `name` |
| **Funciona** | sí o no | `true` | `enabled` |
| **El objeto en la mano** | clic en un objeto de su inventario, abajo | `ENDER_EYE` | `item` |
| **Brilla** | sí o no | `true` | `glow` |
| **Se puede repetir en, segundos** | de 0 a 100000 | `45` | `cooldown-seconds` |
| **Radio, bloques** | de 1 a 50 | `10` | `radius` |
| **Efectos** | abrir: elegir efectos, niveles y segundos | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Arden, segundos** | de 1 a 60 | — | `fire-seconds` |
| **Congelados, segundos** | de 1 a 30 | — | `freeze-seconds` |
| **Daño** | de -20 a 100 | — | `stats.attack_damage` |
| **Salud, 2 = un corazón** | de -19 a 200 | — | `stats.max_health` |
| **Armadura** | de -30 a 30 | — | `stats.armor` |
| **Dureza de la armadura** | de -20 a 20 | — | `stats.armor_toughness` |
| **Velocidad, %** | de -90 a 300 | — | `stats.movement_speed` |
| **Velocidad de ataque, %** | de -90 a 300 | — | `stats.attack_speed` |
| **Se puede fabricar** | sí o no | `true` | `recipe.enabled` |
| **Cuántas salen** | de 1 a 64 | `1` | `recipe.amount` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **Donde no se puede pelear**<br>Encendido: también en el spawn con pvp: deny. En los privados funciona siempre | sí o no | `false` | `in-safe-zones` |
| **Vender solo en la subasta**<br>Encendido: ni en tiendas de cartel ni por encargos. El comprador nunca los acepta | sí o no | `true` | `auction-only` |

<a id="trap"></a>
## Objetos de combate → La trampa

Archivo: `plugins/IBEconomy/pvp/trap.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Cuántos segundos dura** | de 1 a 600 | `10` | `seconds` |
| **Se puede repetir en, segundos** | de 0 a 100000 | `30` | `cooldown-seconds` |
| **Lado del cubo, bloques**<br>5: 3×3 por dentro, 7: 5×5 por dentro | de 3 a 11 | `5` | `size` |
| **Bloque del cubo** | clic en un objeto de su inventario, abajo | `OBSIDIAN` | `block` |
| **El objeto en la mano** | clic en un objeto de su inventario, abajo | `NETHERITE_SCRAP` | `item` |
| **Nombre** | escribir en el chat | `{t:tp-name}` | `name` |
| **Brilla** | sí o no | `true` | `glow` |
| **Se puede fabricar** | sí o no | `true` | `recipe.enabled` |
| **Cuántas salen** | de 1 a 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Airdrop

Archivo: `plugins/IBEconomy/events/airdrop.yml` → `list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `common`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:adn-common}` | `name` |
| **Funciona** | sí o no | `true` | `enabled` |
| **Bloque de la caja** | clic en un objeto de su inventario, abajo | `CHEST` | `block` |
| **Con qué frecuencia sale**<br>Más que los otros: más a menudo | de 0 a 10000 | `40` | `weight` |
| **Objetos distintos, mínimo** | de 1 a 27 | `5` | `min-items` |
| **Objetos como máximo** | de 1 a 27 | `9` | `max-items` |
| **Qué hay dentro**<br>Objetos con su probabilidad | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | … | `items` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **Según horario**<br>Apagado: solo con «Empezar ahora» | sí o no | `true` | `schedule` |
| **Cada cuántos minutos** | de 1 a 100000 | `120` | `every-minutes` |
| **Más al azar, minutos**<br>Cada 90 y más 30 — el siguiente llega en 90–120 minutos | de 0 a 100000 | `30` | `spread-minutes` |
| **Jugadores en el mapa, mínimo** | de 1 a 1000 | `2` | `min-players` |
| **Días**<br>Nada elegido: todos los días | abrir, un clic activa cada uno: `MON` — lunes; `TUE` — martes; `WED` — miércoles; `THU` — jueves; `FRI` — viernes; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Empieza**<br>Hora del servidor: 18:00 | escribir en el chat | `00:00` | `from` |
| **Termina**<br>Hora del servidor: 22:00 | escribir en el chat | `23:59` | `to` |
| **En qué mundo (opcional)**<br>Ninguno: el mundo normal del mapa, no el hub | Clic: elegir los mapas | `[]` | `worlds` |
| **No más cerca de, bloques**<br>Desde el spawn del mundo | de 0 a 1000000 | `100` | `min-distance` |
| **No más lejos de, bloques** | de 1 a 1000000 | `1500` | `max-distance` |
| **Se abre a los, segundos**<br>Antes no se puede abrir, la cuenta atrás está encima | de 0 a 100000 | `300` | `open-after-seconds` |
| **Se queda, minutos** | de 1 a 10000 | `10` | `stay-minutes` |
| **Decir las coordenadas** | sí o no | `true` | `tell-place` |
| **Rayo encima** | sí o no | `true` | `beam` |
| **Brújula arriba de la pantalla**<br>Una flecha y la distancia al lugar para los jugadores del mapa | sí o no | `false` | `compass` |
| **Color de la barra** | clic — elegir de la lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Rojo; `GREEN` — Verde; `YELLOW` — Amarillo; `PURPLE` — Morado; `WHITE` — Blanco | `YELLOW` | `bar-color` |
| **Botón de teletransporte para admins**<br>Los admins ven en el chat el botón de teletransporte, los jugadores no | sí o no | `true` | `admin-teleport` |
| **Los jugadores lo piden pagando**<br>El botón está en /mapevents: el jugador paga y cae un airdrop en su mapa | sí o no | `false` | `call.enabled` |
| **Precio de pedirlo** | número | `100` | `call.price` |
| **Moneda del pedido** | elegir una moneda de la lista | `rubies` | `call.currency` |
| **Pausa entre pedidos, minutos** | número | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Mercader secreto → Ajustes

Archivo: `plugins/IBEconomy/events/secret-trader.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **Según horario**<br>Apagado: solo con «Empezar ahora» | sí o no | `true` | `schedule` |
| **Cada cuántos minutos** | de 1 a 100000 | `180` | `every-minutes` |
| **Más al azar, minutos**<br>Cada 90 y más 30 — el siguiente llega en 90–120 minutos | de 0 a 100000 | `60` | `spread-minutes` |
| **Jugadores en el mapa, mínimo** | de 1 a 1000 | `1` | `min-players` |
| **Días**<br>Nada elegido: todos los días | abrir, un clic activa cada uno: `MON` — lunes; `TUE` — martes; `WED` — miércoles; `THU` — jueves; `FRI` — viernes; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Empieza**<br>Hora del servidor: 18:00 | escribir en el chat | `00:00` | `from` |
| **Termina**<br>Hora del servidor: 22:00 | escribir en el chat | `23:59` | `to` |
| **En qué mundo (opcional)**<br>Ninguno: el mundo normal del mapa, no el hub | Clic: elegir los mapas | `[]` | `worlds` |
| **Nombre sobre la cabeza** | escribir en el chat | `{t:sc-name}` | `name` |
| **Dónde** | clic — elegir de la lista: `random` — En un lugar al azar; `spots` — En los lugares marcados | `random` | `place` |
| **Lugares marcados** | Clic: lugares del mapa | `[]` | `spots` |
| **No más cerca de, bloques**<br>Desde el spawn del mundo | de 0 a 1000000 | `50` | `min-distance` |
| **No más lejos de, bloques** | de 1 a 1000000 | `800` | `max-distance` |
| **Qué dice el chat** | clic — elegir de la lista: `exact` — Coordenadas exactas; `area` — Más o menos dónde; `none` — Búscalo | `area` | `hint` |
| **Brújula arriba de la pantalla**<br>Una flecha y la distancia al lugar para los jugadores del mapa | sí o no | `false` | `compass` |
| **Color de la barra** | clic — elegir de la lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Rojo; `GREEN` — Verde; `YELLOW` — Amarillo; `PURPLE` — Morado; `WHITE` — Blanco | `PURPLE` | `bar-color` |
| **Botón de teletransporte para admins**<br>Los admins ven en el chat el botón de teletransporte, los jugadores no | sí o no | `true` | `admin-teleport` |
| **Se queda, minutos** | de 1 a 10000 | `15` | `stay-minutes` |
| **Productos que trae**<br>Cada vez trae tantos productos al azar de la lista | de 1 a 21 | `5` | `goods-count` |
| **Ropa** | clic — elegir de la lista: `CARTOGRAPHER` — Cartógrafo; `CLERIC` — Clérigo; `LIBRARIAN` — Bibliotecario; `WEAPONSMITH` — Herrero de armas; `ARMORER` — Armero; `BUTCHER` — Carnicero; `FARMER` — Granjero; `FISHERMAN` — Pescador; `FLETCHER` — Flechero; `LEATHERWORKER` — Peletero; `MASON` — Albañil; `SHEPHERD` — Pastor; `TOOLSMITH` — Herrero; `NITWIT` — Simplón | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Mercader secreto → Productos

Archivo: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

En la entrada del archivo, por ejemplo `totem`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Objeto** | clic en un objeto de su inventario, abajo | `TOTEM_OF_UNDYING` | `item` |
| **Precio** | número | `15000` | `price` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Cuántos tiene** | de 1 a 10000 | `3` | `stock` |
| **Por jugador, 0: sin límite** | de 0 a 10000 | `1` | `per-player` |
| **Con qué frecuencia sale**<br>Más que los otros: más a menudo | de 0 a 10000 | `10` | `weight` |
| **Funciona** | sí o no | `true` | `enabled` |

<a id="contest"></a>
## Concursos → Concursos y horario

Archivo: `plugins/IBEconomy/events/contests.yml` → `list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `fishing`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:ctn-fishing}` | `name` |
| **Qué se cuenta** | clic — elegir de la lista: `fish` — Peces; `ore` — Mineral; `wood` — Madera; `mobs`; `harvest` — Cultivos maduros | `fish` | `type` |
| **Minutos** | de 1 a 10000 | `10` | `minutes` |
| **Funciona** | sí o no | `true` | `enabled` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **Según horario**<br>Apagado: solo con «Empezar ahora» | sí o no | `true` | `schedule` |
| **Cada cuántos minutos** | de 1 a 100000 | `90` | `every-minutes` |
| **Más al azar, minutos**<br>Cada 90 y más 30 — el siguiente llega en 90–120 minutos | de 0 a 100000 | `20` | `spread-minutes` |
| **Jugadores en el mapa, mínimo** | de 1 a 1000 | `2` | `min-players` |
| **Días**<br>Nada elegido: todos los días | abrir, un clic activa cada uno: `MON` — lunes; `TUE` — martes; `WED` — miércoles; `THU` — jueves; `FRI` — viernes; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Empieza**<br>Hora del servidor: 18:00 | escribir en el chat | `00:00` | `from` |
| **Termina**<br>Hora del servidor: 22:00 | escribir en el chat | `23:59` | `to` |
| **En qué mundo (opcional)**<br>Ninguno: en todos los mundos del mapa | Clic: elegir los mapas | `[]` | `worlds` |
| **Barra arriba**<br>Vida o marcador arriba en la pantalla | sí o no | `false` | `boss-bar` |
| **Color de la barra** | clic — elegir de la lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Rojo; `GREEN` — Verde; `YELLOW` — Amarillo; `PURPLE` — Morado; `WHITE` — Blanco | `YELLOW` | `bar-color` |
| **Puntos para premio, mínimo**<br>Quien tenga menos puntos no recibe premio ni en el primer puesto | de 1 a 100000 | `1` | `min-score` |

<a id="boss"></a>
## Jefe → Jefes y horario

Archivo: `plugins/IBEconomy/events/boss.yml` → `list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `wither-king`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:bon-wither-king}` | `name` |
| **Color del nombre**<br>Sin elegir: como en el propio nombre | clic — elegir de la lista | — | `color` |
| **Icono** | clic en un objeto de su inventario, abajo | `WITHER_SKELETON_SKULL` | `icon` |
| **Funciona** | sí o no | `true` | `enabled` |
| **Nivel**<br>Se ve en el nombre y el color de la barra. La fuerza se ajusta aparte | clic — elegir de la lista: `common` — Común; `rare` — Raro; `epic` — Épico; `legendary` — Legendario; `mythic` — Mítico | `mythic` | `tier` |
| **Probabilidad de salir**<br>Cada vez sale un jefe al azar. El doble de número: el doble de veces, 0 — solo con el botón de iniciar ahora | de 0 a 1000 | `10` | `chance` |
| **Qué mob** | clic — elegir de la lista: `ZOMBIE` — Zombi; `HUSK` — Zombi momificado; `SKELETON` — Esqueleto; `STRAY` — Esqueleto glacial; `WITHER_SKELETON` — Esqueleto del Wither; `PIGLIN_BRUTE` — Piglin bruto; `VINDICATOR` — Vindicador; `IRON_GOLEM` — Gólem de hierro; `RAVAGER` — Devastador; `BLAZE`; `SPIDER` — Araña; `ZOGLIN`; `WARDEN` | `WITHER_SKELETON` | `mob` |
| **Salud** | de 1 a 1000000 | `2000` | `health` |
| **Daño por golpe** | de 0 a 1000 | `40` | `damage` |
| **Velocidad, un zombi: 0.23** | de 0.05 a 1 | `0.28` | `speed` |
| **Tamaño, 1: normal** | de 0.3 a 8 | `2` | `size` |
| **Brilla** | sí o no | `true` | `glow` |
| **Minutos** | de 1 a 10000 | `12` | `minutes` |
| **Dinero para todos, por daño**<br>El fondo común. La mitad del daño — la mitad del dinero. Los premios por puesto van aparte | número | `40000` | `money` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Habilidades** | abrir, un clic activa cada uno: `lightning` — Rayos; `shockwave` — Empuja; `pull` — Atrae; `fire` — Prende fuego; `poison` — Veneno; `minions` — Llama ayudantes; `rage` — Furia al final; `leap` — Salta y golpea el suelo; `dash` — Embiste a un jugador; `freeze` — Congela, 3 s; `blind` — Ciega, 4 s; `heal` — Se cura un 5%; `shield` — Escudo, 4 s; `fireballs` — Bolas de fuego; `blink` — Aparece por la espalda | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **Habilidad cada, segundos**<br>Cuanto menor el número, más a menudo hace trucos | de 3 a 600 | `8` | `ability-seconds` |
| **Ayudantes: qué mob** | clic — elegir de la lista: `ZOMBIE` — Zombi; `HUSK` — Zombi momificado; `SKELETON` — Esqueleto; `STRAY` — Esqueleto glacial; `WITHER_SKELETON` — Esqueleto del Wither; `PIGLIN_BRUTE` — Piglin bruto; `VINDICATOR` — Vindicador; `IRON_GOLEM` — Gólem de hierro; `RAVAGER` — Devastador; `BLAZE`; `SPIDER` — Araña; `ZOGLIN`; `WARDEN` | `SKELETON` | `minions.mob` |
| **Ayudantes: cuántos** | de 0 a 20 | `3` | `minions.count` |
| **Qué lleva en la mano**<br>Solo aspecto, el daño no cambia | clic — elegir de la lista: `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **Premios de tres puestos**<br>[GUIDE](GUIDE.es.md#boss-prizes) | abrir | — | `prizes` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **En qué arenas**<br>El jefe solo sale en arenas PvP, estén en el mapa que estén. Ninguna marcada: en ningún sitio | Clic: elegir los mapas | `[all]` | `arenas` |
| **Si hay varias arenas** | clic — elegir de la lista: `all` — En todas a la vez; `random` — En una, al azar | `all` | `start-on` |
| **Según horario**<br>Apagado: solo con «Empezar ahora» | sí o no | `true` | `schedule` |
| **Cada cuántos minutos** | de 1 a 100000 | `240` | `every-minutes` |
| **Más al azar, minutos**<br>Cada 90 y más 30 — el siguiente llega en 90–120 minutos | de 0 a 100000 | `60` | `spread-minutes` |
| **Jugadores en línea, mínimo**<br>0 — aunque no haya nadie | de 0 a 1000 | `0` | `min-players` |
| **Días**<br>Nada elegido: todos los días | abrir, un clic activa cada uno: `MON` — lunes; `TUE` — martes; `WED` — miércoles; `THU` — jueves; `FRI` — viernes; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Empieza**<br>Hora del servidor: 18:00 | escribir en el chat | `00:00` | `from` |
| **Termina**<br>Hora del servidor: 22:00 | escribir en el chat | `23:59` | `to` |
| **Los jugadores no se golpean mientras** | sí o no | `false` | `no-pvp` |
| **Barra arriba**<br>Vida o marcador arriba en la pantalla | sí o no | `true` | `boss-bar` |
| **Color de la barra** | clic — elegir de la lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Rojo; `GREEN` — Verde; `YELLOW` — Amarillo; `PURPLE` — Morado; `WHITE` — Blanco | `PURPLE` | `bar-color` |
| **Daño para premio, mínimo, %**<br>Quien hizo menos no recibe ni parte ni premio | de 0 a 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Concursos / Jefe → Premios de tres puestos

Archivo: `plugins/IBEconomy/events/contests.yml` → `prizes`

El jefe tiene los mismos botones, el archivo es `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [Cómo funciona, ejemplos](GUIDE.es.md#boss-prizes), [palabras para comandos](GUIDE.es.md#command-words).

En la entrada del archivo, por ejemplo `1`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Premio: dinero** | número | `5000` | `money` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Premio: objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | `[]` | `items` |
| **Comandos**<br>Los ejecuta la consola, %player% es el jugador: ibcase givekey %player% common 1 | Clic — línea por línea | `[]` | `commands` |
| **Nombre del premio**<br>Si el premio es un comando: {key:rare} | escribir en el chat | — | `text` |

<a id="deathchest"></a>
## Cofre de la muerte

Archivo: `plugins/IBEconomy/events/death-chest.yml` → `list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `death`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:dcn-death}` | `name` |
| **Funciona** | sí o no | `true` | `enabled` |
| **Bloque de la caja** | clic en un objeto de su inventario, abajo | `CHEST` | `block` |
| **Con qué frecuencia sale**<br>Más que los otros: más a menudo | de 0 a 10000 | `10` | `weight` |
| **Objetos distintos, mínimo** | de 1 a 27 | `6` | `min-items` |
| **Objetos como máximo** | de 1 a 27 | `10` | `max-items` |
| **Qué hay dentro**<br>Objetos con su probabilidad | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | … | `items` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **En qué arenas**<br>El cofre solo aparece en arenas PvP. Ninguna marcada: en ningún sitio | Clic: elegir los mapas | `[all]` | `arenas` |
| **Si hay varias arenas** | clic — elegir de la lista: `all` — En todas a la vez; `random` — En una, al azar | `random` | `start-on` |
| **Según horario**<br>Apagado: solo con «Empezar ahora» | sí o no | `true` | `schedule` |
| **Cada cuántos minutos** | de 1 a 100000 | `180` | `every-minutes` |
| **Más al azar, minutos**<br>Cada 90 y más 30 — el siguiente llega en 90–120 minutos | de 0 a 100000 | `30` | `spread-minutes` |
| **Jugadores en línea, mínimo**<br>0 — aunque no haya nadie | de 0 a 1000 | `2` | `min-players` |
| **Días**<br>Nada elegido: todos los días | abrir, un clic activa cada uno: `MON` — lunes; `TUE` — martes; `WED` — miércoles; `THU` — jueves; `FRI` — viernes; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Empieza**<br>Hora del servidor: 18:00 | escribir en el chat | `00:00` | `from` |
| **Termina**<br>Hora del servidor: 22:00 | escribir en el chat | `23:59` | `to` |
| **Se abre a los, segundos**<br>Antes no se puede abrir, la cuenta atrás está encima | de 0 a 100000 | `120` | `open-after-seconds` |
| **Se queda, minutos** | de 1 a 10000 | `5` | `stay-minutes` |
| **Rayo encima** | sí o no | `true` | `beam` |

<a id="courier"></a>
## Mensajero

Archivo: `plugins/IBEconomy/events/courier.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Dónde funciona**<br>Sin mapas: no funciona | Clic: elegir los mapas | `[]` | `maps` |
| **En qué mundo (opcional)**<br>Dónde aparece el destinatario. Ninguno: el plugin elige solo | Clic: elegir los mapas | `[]` | `worlds` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Pago base** | número | `100` | `pay.base` |
| **Más por cada 100 bloques** | número | `200` | `pay.per-100-blocks` |
| **Máximo, 0: sin límite** | número | `5000` | `pay.max` |
| **No más cerca de, bloques**<br>Desde el jugador que tomó el paquete | de 1 a 1000000 | `150` | `min-distance` |
| **No más lejos de, bloques** | de 1 a 1000000 | `600` | `max-distance` |
| **Tiempo base, segundos** | de 0 a 100000 | `60` | `time.base-seconds` |
| **Más segundos por 100 bloques** | de 0 a 100000 | `30` | `time.seconds-per-100-blocks` |
| **Paquetes al día, 0: sin límite** | de 0 a 100000 | `5` | `per-day` |
| **El teletransporte lo pierde** | sí o no | `true` | `lose-on-teleport` |
| **La muerte lo pierde** | sí o no | `true` | `lose-on-death` |
| **Brújula arriba de la pantalla**<br>Una flecha y la distancia al lugar para los jugadores del mapa | sí o no | `true` | `compass` |
| **Color de la barra** | clic — elegir de la lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Rojo; `GREEN` — Verde; `YELLOW` — Amarillo; `PURPLE` — Morado; `WHITE` — Blanco | `GREEN` | `bar-color` |
| **Botón de teletransporte para admins**<br>Los admins ven en el chat el botón de teletransporte, los jugadores no | sí o no | `true` | `admin-teleport` |

<a id="pass"></a>
## Pase de temporada

Archivo: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `1`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Para todos: dinero** | número | `200` | `free.money` |
| **Para todos: moneda** | elegir una moneda de la lista | — | `free.currency` |
| **Para todos: objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | — | `free.items` |
| **Para todos: comandos** | Clic — línea por línea | — | `free.commands` |
| **Para todos: texto del menú** | escribir en el chat | — | `free.text` |
| **Premium: dinero** | número | `10` | `premium.money` |
| **Premium: moneda** | elegir una moneda de la lista | `rubies` | `premium.currency` |
| **Premium: objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | — | `premium.items` |
| **Premium: comandos** | Clic — línea por línea | — | `premium.commands` |
| **Premium: texto del menú** | escribir en el chat | — | `premium.text` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Único o por mapa** | clic — elegir de la lista: `per-map` — uno por mapa; `server` — uno para el servidor | `per-map` | `mode` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub]` | `disabled-maps` |
| **Nueva temporada** | clic — elegir de la lista: `monthly` — cada mes; `weekly` — cada semana; `never` — nunca | `monthly` | `reset` |
| **XP por nivel** | de 1 a 1000000 | `100` | `xp-per-level` |
| **Permiso para premium**<br>Quien lo tiene recibe los premios premium: group.vip | escribir en el chat | `group.vip` | `premium-permission` |
| **Nombre del premium** | escribir en el chat | `VIP` | `premium-name` |

<a id="events"></a>
## Eventos económicos

Archivo: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `double-weekend`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:ev-name-weekend}` | `name` |
| **Funciona** | sí o no | `false` | `enabled` |
| **Días**<br>Nada elegido: todos los días | abrir, un clic activa cada uno: `MON` — lunes; `TUE` — martes; `WED` — miércoles; `THU` — jueves; `FRI` — viernes; `SAT` — sábado; `SUN` — domingo | `[SAT, SUN]` | `days` |
| **Empieza**<br>Hora del servidor: 18:00 | escribir en el chat | `00:00` | `from` |
| **Termina**<br>Hora del servidor: 22:00 | escribir en el chat | `23:59` | `to` |
| **Dinero por mobs y minerales ×** | número | `2` | `earnings-multiplier` |
| **Precios de venta ×** | número | — | `sell-multiplier` |
| **XP del pase por misiones ×** | número | `2` | `quest-xp-multiplier` |
| **Descuento en la tienda, %** | de 0 a 100 | — | `shop-discount` |
| **El casino se queda menos, %** | de 0 a 100 | — | `casino-edge-minus` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Avisar en el chat** | sí o no | `true` | `announce` |

<a id="achievements"></a>
## Logros

Archivo: `plugins/IBEconomy/game/achievements.yml` → `achievements`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

En la entrada del archivo, por ejemplo `first-money`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:ach-first-money}` | `name` |
| **Icono** | clic en un objeto de su inventario, abajo | `GOLD_NUGGET` | `icon` |
| **Qué hacer** | clic — elegir de la lista: `earn-money` — Ganar dinero; `sell-items` — Vender objetos; `sell-money` — Ganar vendiendo; `mine` — Picar mineral; `kill` — Matar mobs; `quest` — Completar misiones; `case-open` — Abrir una caja; `auction-sell` — Vender en la subasta; `auction-buy` — Comprar en la subasta; `daily-streak` — Días de /daily seguidos; `collection` — Completar colecciones; `contract` — Participar en contratos; `arena-kill` — Vencer jugadores en la arena PvP; `duel-win` — Ganar duelos; `airdrop` — Vaciar airdrops; `contest` — Quedar entre los premiados; … | `earn-money` | `type` |
| **Cuántos**<br>En el nombre {target} es este número | número | `1000` | `target` |
| **Solo esto**<br>Bloque, mob o caja: DIAMOND, ZOMBIE, common. Vacío: vale cualquiera | escribir en el chat | — | `filter` |
| **Título**<br>El jugador lo elige en el menú. Lo muestra %ibeco_title%. Vacío: ninguno | escribir en el chat | — | `title` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | — | `maps` |
| **Premio: dinero** | número | `100` | `reward.money` |
| **Moneda** | elegir una moneda de la lista | — | `reward.currency` |
| **Premio: objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | — | `reward.items` |
| **Comandos**<br>Los ejecuta la consola, %player% es el jugador: ibcase givekey %player% common 1 | Clic — línea por línea | — | `reward.commands` |
| **Nombre del premio**<br>Si el premio es un comando: {key:rare} | escribir en el chat | — | `reward.text` |

<a id="stickers"></a>
## Stickers

Archivo: `plugins/IBEconomy/game/stickers.yml` → `packs`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `heroes`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:stp-heroes}` | `name` |
| **Color** | uno de 16 colores o uno propio | `&b` | `color` |
| **Icono** | clic en un objeto de su inventario, abajo | `SHIELD` | `icon` |
| **Precio** | número | `80` | `price` |
| **Moneda** | elegir una moneda de la lista | `rubies` | `currency` |
| **Funciona** | sí o no | `true` | `enabled` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **No en estos mapas** | Clic: elegir los mapas | `[]` | `disabled-maps` |
| **Aspecto tras el nombre**<br>%sticker%: el sticker | escribir en el chat | ` %sticker%` | `format` |
| **Color: comunes** | uno de 16 colores o uno propio | `&7` | `rarities.common` |
| **Color: poco comunes** | uno de 16 colores o uno propio | `&b` | `rarities.uncommon` |
| **Color: raros** | uno de 16 colores o uno propio | `&a` | `rarities.rare` |
| **Color: épicos** | uno de 16 colores o uno propio | `&e` | `rarities.epic` |
| **Color: legendarios** | uno de 16 colores o uno propio | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Stickers → un paquete → stickers propios

Archivo: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | — | `name` |
| **Color** | uno de 16 colores o uno propio | — | `color` |
| **Funciona** | sí o no | `true` | `enabled` |

<a id="boosters"></a>
## Potenciadores

Archivo: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `x1_5`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:booster-name-x1_5}` | `name` |
| **Icono** | clic en un objeto de su inventario, abajo | `LIME_DYE` | `icon` |
| **Dinero ×** | de 1 a 100 | `1.5` | `multiplier` |
| **Minutos** | de 1 a 100000 | `30` | `minutes` |
| **Precio** | número | `5000` | `price` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Para todo el mapa** | sí o no | `false` | `global` |
| **Permiso**<br>Solo lo ven quienes lo tienen. Con ! delante, solo quienes no. Vacío: todos | escribir en el chat | — | `permission` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Qué aumenta** | abrir, un clic activa cada uno: `earnings` — mobs y minerales; `sell` — /sell; `jobs` — trabajos | `[earnings, sell, jobs]` | `applies-to` |
| **El propio y el común se suman** | sí o no | `true` | `stack` |
| **Dinero al tesoro** | sí o no | `true` | `to-treasury` |

<a id="promo"></a>
## Códigos promo

Archivo: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Premio: dinero** | número | — | `amount` |
| **Moneda** | elegir una moneda de la lista | — | `currency` |
| **Premio: objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | — | `items` |
| **Comandos**<br>Los ejecuta la consola, %player% es el jugador: ibcase givekey %player% common 1 | Clic — línea por línea | — | `commands` |
| **Usos en total**<br>0: sin límite | número | — | `uses` |
| **Por jugador, 0: sin límite** | de 1 a 1000 | — | `per-player` |
| **Hasta qué día**<br>Por ejemplo 2027-01-31. Vacío: siempre | escribir en el chat | — | `expires` |
| **Permiso**<br>Solo lo ven quienes lo tienen. Con ! delante, solo quienes no. Vacío: todos | escribir en el chat | — | `permission` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |

<a id="announce"></a>
## Anuncios de pago

Archivo: `plugins/IBEconomy/shops/announce.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Precio** | número | `1500` | `price` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Un jugador cada, min** | número | `10` | `cooldown-minutes` |
| **Entre dos, s** | número | `60` | `pause-seconds` |
| **Letras, mínimo** | número | `5` | `min-length` |
| **Letras, máximo** | número | `120` | `max-length` |
| **Enlaces permitidos** | sí o no | `false` | `links` |
| **Sonido** | escribir en el chat | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **Aspecto**<br>%player%: quién, %text%: el texto | Clic — línea por línea | … | `format` |

<a id="smith"></a>
## Herrero

Archivo: `plugins/IBEconomy/shops/smith.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |
| **Reparación** | sí o no | `true` | `repair.enabled` |
| **Precios de reparación**<br>Reparación completa por material: IRON, DIAMOND, ELYTRA | abrir: un valor para cada privilegio | … | `repair.prices` |
| **Más caro por nivel de encantamiento, %** | número | `5` | `repair.percent-per-enchant-level` |
| **No menos de** | número | `10` | `repair.min-price` |
| **Encantar** | sí o no | `true` | `enchant.enabled` |
| **Precios de encantamientos**<br>Precio del nivel 1; el 2 cuesta el doble. 0: no se vende | abrir: un valor para cada privilegio | … | `enchant.prices` |
| **Nivel máximo**<br>sharpness 7: más que en el juego. Sin escribir: como en Minecraft | abrir: un valor para cada privilegio | `[]` | `enchant.max-level` |
| **No se venden** | Clic — línea por línea | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## Bebidas → Bebidas

Archivo: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `lemonade`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:dr-lemonade}` | `name` |
| **Color** | uno de 16 colores o uno propio | `&e` | `color` |
| **Icono** | clic en un objeto de su inventario, abajo | `POTION` | `icon` |
| **Precio** | número | `150` | `price` |
| **Moneda** | elegir una moneda de la lista | — | `currency` |
| **Espera, s** | número | `30` | `cooldown-seconds` |
| **Efectos** | abrir: elegir efectos, niveles y segundos | `[speed;1;480]` | `effects` |
| **Funciona** | sí o no | `true` | `enabled` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Esta sección funciona** | sí o no | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## Bebidas → Vapes

Archivo: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `mint`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:dr-vape-mint}` | `name` |
| **Color** | uno de 16 colores o uno propio | `&b` | `color` |
| **Icono** | clic en un objeto de su inventario, abajo | `BREEZE_ROD` | `icon` |
| **Precio** | número | `300` | `price` |
| **Caladas en cada uno** | de 1 a 10000 | `20` | `puffs` |
| **Moneda** | elegir una moneda de la lista | — | `currency` |
| **Espera, s** | número | `60` | `cooldown-seconds` |
| **Efectos** | abrir: elegir efectos, niveles y segundos | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Funciona** | sí o no | `true` | `enabled` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Se venden vapes**<br>Encendido: en /shop de Supervivencia aparece la categoría «Vapes». Mejor no en servidores con niños | sí o no | `false` | `sections.vapes.enabled` |
| **También en el menú /drinks** | sí o no | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Almacén personal

Archivo: `plugins/IBEconomy/shops/storage.yml` → `pages`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Precio** | número | — | `price` |
| **Moneda** | elegir una moneda de la lista | — | `currency` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **No se puede guardar**<br>SPAWNER, *SHULKER_BOX (*: cualquier letra) | Clic — línea por línea | `[]` | `blocked` |
| **Páginas de regalo por rango** | abrir: un valor para cada privilegio | … | `gift-pages` |
| **Vaciar al reiniciar el mapa** | sí o no | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Casino

Archivo: `plugins/IBEconomy/game/casino.yml` → `casino`

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `enabled`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Moneda** | elegir una moneda de la lista | — | `currency` |
| **Apuesta mínima** | número | — | `min` |
| **Apuesta máxima** | número | — | `max` |
| **Comisión del dinero, %**<br>Va a la tesorería. 0 — ninguna | de 0 a 100 | — | `fee-percent` |
| **El casino se queda, %** | de 0 a 100 | — | `house-edge` |
| **Partidas al día**<br>0: sin límite | número | — | `daily-plays` |
| **Apuestas abiertas a la vez** | número | — | `max-open` |
| **La apuesta espera, min** | número | — | `expire-minutes` |
| **El reto espera, s** | número | — | `expire-seconds` |
| **Ronda, s** | número | — | `duration-seconds` |
| **Esperar al segundo, min** | número | — | `wait-minutes` |
| **Jugadores máximo** | número | — | `max-players` |
| **Tiempo para elegir, s** | número | — | `pick-seconds` |
| **Tiempo para apostar, s** | número | — | `betting-seconds` |
| **Entre rondas, s** | número | — | `round-seconds` |
| **Velocidad** | número | — | `speed` |
| **Multiplicador máximo** | número | — | `max-multiplier` |
| **El rojo paga ×** | número | — | `payout-red` |
| **El negro paga ×** | número | — | `payout-black` |
| **El verde paga ×** | número | — | `payout-green` |
| **Minas al inicio** | de 1 a 24 | — | `default-mines` |
| **Anunciar apuestas desde** | número | — | `broadcast-bet` |
| **Botones de apuesta** | Clic — línea por línea | — | `quick-bets` |
| **Jugar también con comando** | sí o no | — | `play-by-command` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Límite de pérdidas al día**<br>0: sin límite | número | `0` | `daily-loss-limit` |
| **Anunciar premios desde** | número | `10000` | `broadcast-win` |
| **Las multicuentas no juegan entre sí** | sí o no | `true` | `block-alts` |
| **Se pueden apostar rubíes** | sí o no | `false` | `allow-extra-currencies` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Casino → Tragaperras: símbolos

Archivo: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Objeto** | clic en un objeto de su inventario, abajo | — | `item` |
| **Frecuencia (peso)**<br>Más que los otros: sale más | número | — | `weight` |
| **Tres iguales: apuesta ×** | número | — | `pay3` |
| **Dos iguales: apuesta ×** | número | — | `pay2` |

<a id="clan-common"></a>
## Clanes → Ajustes principales

Archivo: `plugins/IBEconomy/clans/clans.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Precio del clan** | número | `10000` | `create.price` |
| **Nombre: mínimo** | de 1 a 32 | `3` | `create.name-min` |
| **Nombre: máximo** | de 1 a 32 | `16` | `create.name-max` |
| **Etiqueta: mínimo** | de 1 a 16 | `2` | `create.tag-min` |
| **Etiqueta: máximo** | de 1 a 16 | `5` | `create.tag-max` |
| **Palabras prohibidas** | Clic — línea por línea | … | `create.banned-words` |
| **Avisar en el chat** | sí o no | `true` | `create.announce` |
| **No en estos mapas** | Clic: elegir los mapas | `[hub]` | `disabled-maps` |
| **Esperar tras salir, h** | número | `24` | `rejoin-hours` |
| **Novato, días** | número | `3` | `novice-days` |
| **La invitación dura, h** | número | `48` | `invite-hours` |
| **Los miembros no se dañan** | sí o no | `true` | `friendly-fire.protect` |
| **El líder puede cambiarlo** | sí o no | `true` | `friendly-fire.allow-toggle` |
| **Chat del clan** | sí o no | `true` | `chat.enabled` |
| **Aspecto del chat** | escribir en el chat | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Casa del clan** | sí o no | `true` | `home.enabled` |
| **Quedarse quieto, s** | número | `5` | `home.warmup-seconds` |
| **Espera, s** | número | `60` | `home.cooldown-seconds` |
| **Nuevo líder tras, días** | número | `30` | `inactive.leader-days` |
| **Disolver tras, días**<br>0: nunca | número | `0` | `inactive.disband-days` |
| **Aliados máximo** | número | `3` | `alliances.max` |

<a id="clan-money"></a>
## Clanes → Dinero y reinicios

Archivo: `plugins/IBEconomy/clans/clans.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Tesoro del clan** | sí o no | `true` | `bank.enabled` |
| **Cuotas** | sí o no | `true` | `bank.fee.enabled` |
| **Cuota cada, días** | número | `7` | `bank.fee.every-days` |
| **Cuota máxima** | número | `100000` | `bank.fee.max` |
| **Porcentaje de ganancias** | sí o no | `true` | `bank.percent.enabled` |
| **Porcentaje máximo** | de 0 a 100 | `10` | `bank.percent.max` |
| **Almacén del clan** | sí o no | `true` | `vault.enabled` |
| **No se puede guardar**<br>SPAWNER, *SHULKER_BOX (*: cualquier letra) | Clic — línea por línea | `[]` | `vault.blocked` |
| **Sueldos cada, días** | número | `7` | `salaries.every-days` |
| **Sueldo máximo** | número | `50000` | `salaries.max` |
| **Rubíes del clan** | sí o no | `true` | `rubies.enabled` |
| **Renombrar el clan, rubíes** | número | `100` | `rubies.rename-price` |
| **Icono propio, rubíes** | número | `50` | `rubies.icon-price` |
| **Segunda casa, rubíes** | número | `150` | `rubies.second-home-price` |
| **Reinicio: conservar tesoro, %** | de 0 a 100 | `0` | `wipe.keep-bank-percent` |
| **Reinicio: vaciar almacén** | sí o no | `true` | `wipe.clear-vault` |
| **Reinicio: quitar casas** | sí o no | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Clanes → Roles

Archivo: `plugins/IBEconomy/clans/clans.yml` → `roles`

En la entrada del archivo, por ejemplo `deputy`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Qué se permite** | abrir, un clic activa cada uno: `vault` — almacén; `invite` — invitar; `kick` — expulsar; `withdraw` — sacar del tesoro; `sethome` — poner la casa; `settings` — ajustes; `roles` — dar roles; `upgrade` — comprar mejoras | … | `perms` |
| **Del tesoro al día** | número | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Clanes → Niveles

Archivo: `plugins/IBEconomy/clans/clans.yml` → `levels`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Experiencia necesaria** | número | — | `xp` |
| **Miembros** | número | — | `members` |
| **Celdas de almacén** | de 0 a 54 | — | `vault` |
| **Límite del tesoro** | número | — | `bank` |
| **Casas** | número | — | `homes` |

<a id="clan-xp"></a>
## Clanes → Experiencia

Archivo: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `sell-money`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Por cada** | número | `1000` | `each` |
| **Da experiencia al clan** | número | `1` | `xp` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Por jugador al día, máximo** | número | `100` | `daily-limit-per-player` |
| **Contar jugadores de una IP**<br>No — matar a su segunda cuenta no da nada | sí o no | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Clanes → Tareas

Archivo: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Qué hacer** | clic — elegir de la lista: `sell-money` — Ganar vendiendo; `kill` — Matar mobs; `mine` — Picar mineral; `quest` — Completar misiones; `online` — Minutos en línea; `player-kill` — Matar jugadores; `auction-sell` — Vender en la subasta; `daily` — Recoger el premio diario | — | `type` |
| **Cantidad** | número | — | `amount` |
| **Premio: dinero** | número | — | `money` |
| **Da experiencia al clan** | número | — | `xp` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | — | `maps` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Tareas por semana** | número | `3` | `per-week` |

<a id="clan-boosters"></a>
## Clanes → Potenciadores del clan

Archivo: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `small`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Icono** | clic en un objeto de su inventario, abajo | `GLASS_BOTTLE` | `icon` |
| **Dinero ×** | de 1 a 100 | `1.25` | `multiplier` |
| **Minutos** | de 1 a 100000 | `60` | `minutes` |
| **Precio** | número | `20000` | `price` |
| **Moneda** | elegir una moneda de la lista | `""` | `currency` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Horas máximo** | número | `24` | `max-hours` |

<a id="clan-styles"></a>
## Clanes → Estilos de etiqueta

Archivo: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

En la entrada del archivo, por ejemplo `plain`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Nombre** | escribir en el chat | `{t:cl-style-plain}` | `name` |
| **Aspecto de la etiqueta**<br>%tag%: la etiqueta | escribir en el chat | `&8[&f%tag%&8]` | `format` |
| **Precio** | número | `0` | `price` |

<a id="clan-base"></a>
## Clanes → Base y escudo

Archivo: `plugins/IBEconomy/clans/clans.yml` → `base`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Bloque de la base** | clic en un objeto de su inventario, abajo | `LODESTONE` | `block` |
| **Asaltos en los mapas** | Clic: elegir los mapas | `[anarchy]` | `raid-maps` |
| **Los extraños no entran** | sí o no | `false` | `closed-on-raid-maps` |
| **PvP en la base** | sí o no | `true` | `pvp-on-raid-maps` |
| **Deuda permitida, días** | número | `7` | `grace-days` |
| **Tras destruirla esperar, h** | número | `24` | `destroyed-hours` |
| **Alcance de la explosión, bloques** | número | `4.0` | `damage-radius` |
| **Daño sin nadie en línea ×** | de 0 a 1 | `0.5` | `offline-damage` |
| **El asalto dura, s** | número | `120` | `raid-seconds` |
| **Precio de reparar** | número | `10000` | `repair-price` |
| **Cómo funciona el escudo** | clic — elegir de la lista: `parts` — por partes; `strict` — estricto | `parts` | `shield.mode` |
| **Precio por hora** | número | `5000` | `shield.price-per-hour` |
| **Horas máximo** | número | `12` | `shield.max-hours` |
| **La reserva vuelve en, h** | número | `24` | `shield.refill-hours` |
| **Pausa tras el escudo, h** | número | `24` | `shield.cooldown-hours` |
| **Pausa mínima, h** | número | `3` | `shield.min-pause-hours` |
| **El escudo cierra la entrada** | sí o no | `true` | `shield.closes-entry` |
| **Letrero animado, rubíes** | número | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Clanes → Niveles de la base

Archivo: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Tamaño, bloques de ancho** | de 3 a 501 | — | `size` |
| **Resistencia** | número | — | `hp` |
| **Precio** | número | — | `price` |
| **Mantenimiento semanal** | número | — | `upkeep` |

<a id="clan-wars"></a>
## Clanes → Guerras, puntos, fama

Archivo: `plugins/IBEconomy/clans/clans.yml`

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Guerras en los mapas** | Clic — línea por línea | `[anarchy]` | `wars.maps` |
| **Apuesta mínima** | número | `10000` | `wars.min-stake` |
| **Apuesta máxima** | número | `1000000` | `wars.max-stake` |
| **Al tesoro, %** | de 0 a 100 | `5` | `wars.tax-percent` |
| **Preparación, h** | número | `24` | `wars.prepare-hours` |
| **La guerra dura, h** | número | `72` | `wars.fight-hours` |
| **Bajas para ganar** | número | `50` | `wars.points-to-win` |
| **La misma víctima cuenta cada, min** | número | `10` | `wars.same-victim-minutes` |
| **Otra guerra tras, h** | número | `72` | `wars.again-hours` |
| **Puntos de captura en** | Clic — línea por línea | `[anarchy]` | `points.maps` |
| **La captura dura, s** | número | `300` | `points.capture-seconds` |
| **Ingreso por hora** | número | `1000` | `points.income-per-hour` |
| **Puntos por clan** | número | `1` | `points.per-clan` |
| **Radio, bloques** | número | `6` | `points.radius` |
| **Salón de la fama** | sí o no | `true` | `fame.enabled` |
| **Premios por puesto** | abrir: dinero para cada puesto | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Clanes → Kits del clan

Archivo: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

Es una lista: un clic en una entrada abre su ficha, «Añadir» crea una nueva.

**La ficha de una entrada**

En la entrada del archivo, por ejemplo `2`:

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Objetos** | abrir y hacer clic en objetos de su inventario; Shift + clic — cantidad (y probabilidad) | … | `items` |

**Ajustes generales**

| Botón | Cómo cambiarlo | Al principio | En el archivo |
|---|---|---|---|
| **Funciona** | sí o no | `true` | `enabled` |
| **Cada, h** | número | `24` | `every-hours` |
| **En el clan al menos, h** | número | `24` | `member-hours` |
| **Mapas**<br>Grupos de world-groups o mundos. Vacío: en todos los mapas | Clic: elegir los mapas | `[]` | `maps` |
