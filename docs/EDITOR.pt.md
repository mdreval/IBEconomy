[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · **Português** · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

# Editor, página 2: cada botão

Aqui está **cada botão** da segunda página do `/ibe editor` (1.6.0): como mudar, o que vem no início e onde fica no arquivo. O que cada função faz e como iniciá-la está no [guia](GUIDE.pt.md#v160).

**Como abrir:** `/ibe editor` → **Próxima página**. Permissão: `ibeconomy.admin`.

- **Número:** um clique soma, clique direito subtrai, **Shift + clique** — escrever seu número no chat. Os limites estão na tabela.
- **Ligado / desligado:** um clique.
- **Texto e listas:** clique e depois escreva no chat. `cancel` — não mudar nada.
- **Itens:** abra o botão e clique em itens do seu inventário, embaixo; eles ficam com você.
- **Desfazer:** o relógio no topo desfaz até 30 mudanças.
- Tudo é salvo na hora, `/ibe reload` não é preciso. Ele é preciso quando você edita o arquivo à mão.

| | |
|---|---|
| [Arenas PvP e de duelos](#arenas) | [Duelos com aposta](#duels) |
| [Modo de combate](#combat) | [Itens de combate](#battle) |
| [Itens de combate → A armadilha](#trap) | [Airdrop](#airdrop) |
| [Mercador secreto → Configurações](#trader) | [Mercador secreto → Produtos](#trader-goods) |
| [Competições → Competições e horário](#contest) | [Chefe → Chefes e horário](#boss) |
| [Competições / Chefe → Prêmios dos três lugares](#contest-prizes) | [Baú da morte](#deathchest) |
| [Entregador](#courier) | [Passe de temporada](#pass) |
| [Eventos econômicos](#events) | [Conquistas](#achievements) |
| [Stickers](#stickers) | [Stickers → um pacote → stickers próprios](#sticker) |
| [Boosters](#boosters) | [Códigos promocionais](#promo) |
| [Anúncios pagos](#announce) | [Ferreiro](#smith) |
| [Bebidas → Bebidas](#drinks) | [Bebidas → Vapes](#vapes) |
| [Depósito pessoal](#storage) | [Cassino](#casino) |
| [Cassino → Caça-níqueis: símbolos](#slots) | [Clãs → Configurações principais](#clan-common) |
| [Clãs → Dinheiro e wipe](#clan-money) | [Clãs → Cargos](#clan-roles) |
| [Clãs → Níveis](#clan-levels) | [Clãs → Experiência](#clan-xp) |
| [Clãs → Tarefas](#clan-tasks) | [Clãs → Boosters do clã](#clan-boosters) |
| [Clãs → Estilos de tag](#clan-styles) | [Clãs → Base e escudo](#clan-base) |
| [Clãs → Níveis da base](#clan-base-levels) | [Clãs → Guerras, pontos, fama](#clan-wars) |
| [Clãs → Kits do clã](#clan-kits) |  |

<a id="arenas"></a>
## Arenas PvP e de duelos

Arquivo: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | — | `name` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `IRON_SWORD` | `icon` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Que tipo** | clique — escolher da lista: `pvp` — Arena PvP; `duel` — Arena de duelos | `pvp` | `type` |
| **Raio, blocos** | de 3 a 500 | — | `radius` |
| **Base, Y** | de -64 a 2000 | — | `min-y` |
| **Topo, Y** | de -64 a 2000 | — | `max-y` |
| **Onde aparece** | clique — escolher da lista: `random` — Em lugar aleatório dentro; `points` — Nos pontos marcados | `random` | `entry` |
| **Pontos de chegada** | Clique — lugares no mapa | `[]` | `points` |
| **Proteção ao entrar, segundos** | de 0 a 600 | `5` | `protect-seconds` |
| **Parado para sair, segundos**<br>0 — saída na hora. Em luta, nunca | de 0 a 600 | `0` | `leave-seconds` |
| **Itens ficam após a morte**<br>Desligado: os itens caem em qualquer morte: por jogador, chefe, mobs ou queda | ligado ou desligado | `false` | `keep-items` |
| **Níveis ficam após a morte** | ligado ou desligado | `true` | `keep-levels` |
| **Abate cura** | ligado ou desligado | `false` | `heal-on-kill` |
| **Jogadores no máximo** | de 0 a 1000 | `0` | `max-players` |
| **Preço de entrada** | número | `0` | `entry-price` |
| **O que é permitido** | abrir, um clique liga cada um: `pearl` — Pérolas do Ender; `golden-apple` — Maçãs douradas; `enchanted-apple` — Maçãs douradas encantadas; `potion` — Poções; `drinks` — Bebidas de /drinks; `totem` — Totens; `shield` — Escudos; `bow` — Arcos e bestas; `crystal` — Cristais e âncoras; `trident` — Tridentes; `mace` — Maças; `wind-charge` — Cargas de vento; `fishing-rod` — Varas de pesca; `battle-items` — Itens de combate; `chorus` — Fruta do coro; `elytra` — Élitro; … | — | `allow` |
| **Outros itens proibidos**<br>Por exemplo NETHERITE_* ou FIREWORK_ROCKET | Clique — linha por linha | `[]` | `forbidden` |
| **Só pela entrada**<br>Ninguém entra a pé | ligado ou desligado | `true` | `closed` |
| **Teto da cerca**<br>A cúpula começa no alto das paredes e sobe até o meio da arena. Uma cerca pronta se refaz sozinha alguns segundos depois do clique | clique — escolher da lista: `flat` — Plano; `dome` — Cúpula | `flat` | `roof` |
| **Altura da cúpula**<br>Quantos blocos o meio fica acima das paredes. 0 — calculado pelo tamanho da arena | de 0 a 300 | `0` | `dome-height` |
| **Prioridade da região WorldGuard**<br>Deve ser maior que a das regiões em volta, senão valem as regras delas | de 0 a 1000 | `15` | `priority` |
| **Prêmio: dinheiro** | número | `100` | `reward.money` |
| **Moeda** | escolher uma moeda da lista | `""` | `reward.currency` |
| **Prêmio: itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | `[]` | `reward.items` |
| **Comandos**<br>Rodam no console, %player% é o jogador: ibcase givekey %player% common 1 | Clique — linha por linha | `[]` | `reward.commands` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Mesma vítima conta, vezes ao dia**<br>Quantas mortes do mesmo jogador por dia dão dinheiro e contam no top. 0 — todas | de 0 a 10000 | `10` | `same-victim-per-day` |
| **Contar jogadores do mesmo IP**<br>Desligado — matar a própria segunda conta não dá nada | ligado ou desligado | `false` | `count-same-ip` |
| **Comandos proibidos na arena**<br>Não funcionam nem sem luta. Por exemplo sethome: fecha também /cmi sethome | Clique — linha por linha | … | `blocked-commands` |
| **Placar lateral na arena** | ligado ou desligado | `true` | `board.enabled` |
| **De quem é o placar** | clique — escolher da lista: `own` — Do plugin; `off` — Nenhum (TAB mostra) | `own` | `board.mode` |
| **Título do placar** | escrever no chat | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **Linhas do placar**<br>Que palavras usar: [no guia](GUIDE.pt.md#arena-board) | Clique — linha por linha | … | `board.lines` |
| **Título em duelo** | escrever no chat | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **Linhas em duelo** | Clique — linha por linha | … | `board.duel-lines` |

<a id="duels"></a>
## Duelos com aposta

Arquivo: `plugins/IBEconomy/pvp/duels.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Aposta mínima**<br>Para duelos por dinheiro. 0 (sem aposta) sempre pode | número | `0` | `min-stake` |
| **Aposta máxima** | número | `100000` | `max-stake` |
| **Aposta inicial**<br>O que a janela /duel mostra primeiro | número | `0` | `default-stake` |
| **Passo dos botões**<br>Quanto um clique em «mais» ou «menos» muda a aposta | número | `500` | `step` |
| **Ao tesouro, %** | de 0 a 100 | `5` | `tax-percent` |
| **Tempo para responder, segundos** | de 10 a 3600 | `60` | `accept-seconds` |
| **Contagem antes da luta, segundos** | de 0 a 600 | `5` | `start-seconds` |
| **Luta mais longa, minutos**<br>Depois, empate e as apostas voltam. 0 — sem limite, até a vitória | de 0 a 1000 | `5` | `max-minutes` |
| **Ninguém bate: empate após, minutos**<br>Para que dois que não lutam não ocupem a arena. As apostas voltam. 0 — não vigiar | de 0 a 1000 | `2` | `idle-minutes` |
| **Voltar da arena após, segundos**<br>Tempo do vencedor para pegar os itens do rival; depois volta | de 0 a 600 | `10` | `return-seconds` |
| **Segundos para sair antes da luta**<br>O aldeão "Saída" ou /arena leave. As apostas voltam aos dois. Depois do primeiro golpe não há saída | de 0 a 600 | `5` | `leave-seconds` |
| **Sem arena de duelos — usar a comum**<br>Sem arena de duelos livre, a luta acontece em uma arena PvP | ligado ou desligado | `true` | `on-common-arena` |
| **Os outros não interferem**<br>Na arena PvP os dois duelistas só ferem um ao outro. Os outros não os ferem, nem eles aos outros | ligado ou desligado | `true` | `protect` |
| **Permitir mesmo endereço**<br>Desligado — duas contas do mesmo endereço não passam dinheiro por duelo | ligado ou desligado | `false` | `allow-same-ip` |
| **Duelos com kits do servidor**<br>As próprias coisas são guardadas e voltam | ligado ou desligado | `true` | `modes.kit` |
| **Duelos por dinheiro**<br>Equipamento próprio, os dois mantêm o inventário | ligado ou desligado | `true` | `modes.money` |
| **Duelos vale tudo**<br>O perdedor larga todo o inventário | ligado ou desligado | `true` | `modes.all` |
| **Recompensa por vencer com kits**<br>Paga pelo servidor, 0 — nenhuma | número | `0` | `kit-reward` |
| **Recompensas por dia, no máximo** | de 0 a 10000 | `10` | `kit-reward-per-day` |
| **Comandos permitidos com um kit** | Clique — linha por linha | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Kits de duelo** (`plugins/IBEconomy/pvp/duel-kits.yml`): Vista e organize as coisas no lugar: armadura, segunda mão, poções, comida. O duelo vai entregar exatamente assim, suas coisas ficam com você. [GUIDE](GUIDE.pt.md#duel-kits)

**Quantidades e itens com o rato.** Abra a ficha do kit e clique no livro com o conteúdo. A janela mostra o kit por espaços: em cima a armadura e a segunda mão, em baixo a barra rápida.

- Clique num item: mais um. Botão direito: menos um. Com Shift: de 16 em 16. Com 0 sai do kit.
- Num espaço cabem até 99, poções também. Armaduras e armas sempre uma a uma.
- Clique em algo do seu próprio inventário, em baixo: uma cópia entra no kit, o seu fica consigo.

<a id="combat"></a>
## Modo de combate

Arquivo: `plugins/IBEconomy/pvp/combat.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **O combate dura, segundos** | de 1 a 600 | `15` | `seconds` |
| **Sem comandos em combate** | ligado ou desligado | `true` | `block-commands` |
| **Comandos permitidos** | Clique — linha por linha | … | `allowed-commands` |
| **Sem voar em combate** | ligado ou desligado | `true` | `no-flight` |
| **Sem élitro em combate** | ligado ou desligado | `false` | `no-elytra` |
| **Tempo acima da barra** | ligado ou desligado | `true` | `action-bar` |
| **Vida do rival após um golpe** | ligado ou desligado | `true` | `health-bar` |
| **Por quanto tempo mostrar, segundos** | de 1 a 30 | `2` | `hit-seconds` |
| **Vida do rival numa barra no topo** | ligado ou desligado | `false` | `top-bar` |
| **Sair do jogo é morrer** | ligado ou desligado | `true` | `quit-is-death` |
| **Morto por jogador: itens sempre caem**<br>Mesmo que o mundo mantenha o inventário (keepInventory). Não afeta arenas nem duelos: têm regras próprias | ligado ou desligado | `false` | `always-drop` |
| **Mensagens de abate próprias** | ligado ou desligado | `true` | `kill-messages` |
| **Textos de abate**<br>%killer%, %victim%, %weapon%, %health% | Clique — linha por linha | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Proteção de novato, minutos** | de 0 a 100000 | `30` | `newbie-minutes` |
| **Pausa da maçã encantada, segundos** | de 0 a 3600 | `20` | `cooldowns.enchanted-apple` |
| **Pausa da maçã dourada, segundos** | de 0 a 3600 | `0` | `cooldowns.golden-apple` |
| **Pausa só em combate e arenas** | ligado ou desligado | `true` | `cooldowns.only-in-combat` |
| **Pausa também contra um chefe** | ligado ou desligado | `false` | `cooldowns.at-boss` |
| **Receita da maçã encantada**<br>Uma maçã e 8 blocos de ouro | ligado ou desligado | `false` | `enchanted-apple-recipe` |
| **Jogadores desligam o PvP: /pvpmode**<br>Precisa também da permissão ibeconomy.pvp.toggle | ligado ou desligado | `false` | `toggle.enabled` |
| **Trocar de novo após, minutos** | de 0 a 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Blocos melhorados

Arquivo: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:pb-super-furnace}` | `name` |
| **O bloco** | clicar em um item do seu inventário, embaixo | `FURNACE` | `item` |
| **Vezes mais rápido** | de 1 a 100 | `3` | `speed` |
| **Vezes mais itens** | de 1 a 16 | `2` | `luck` |
| **O combustível dura mais, vezes** | de 1 a 100 | `3` | `fuel` |
| **Raio, chunks** | de 0 a 8 | `4` | `radius` |
| **Funciona após o clique, horas** | de 1 a 100000 | `24` | `hours` |
| **Carregadores por jogador** | de 0 a 1000 | `2` | `loaders.per-player` |
| **Carregadores no servidor** | de 0 a 10000 | `20` | `loaders.per-server` |
| **O que a sorte não multiplica** | Clique — linha por linha | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.pt.md#power-blocks)

<a id="battle"></a>
## Itens de combate

Arquivo: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `disorientation`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:bi-disorientation}` | `name` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **O item na mão** | clicar em um item do seu inventário, embaixo | `ENDER_EYE` | `item` |
| **Brilha** | ligado ou desligado | `true` | `glow` |
| **De novo em, segundos** | de 0 a 100000 | `45` | `cooldown-seconds` |
| **Raio, blocos** | de 1 a 50 | `10` | `radius` |
| **Efeitos** | abrir: escolher efeitos, níveis e segundos | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Queimam, segundos** | de 1 a 60 | — | `fire-seconds` |
| **Congelados, segundos** | de 1 a 30 | — | `freeze-seconds` |
| **Dano** | de -20 a 100 | — | `stats.attack_damage` |
| **Vida, 2 = um coração** | de -19 a 200 | — | `stats.max_health` |
| **Armadura** | de -30 a 30 | — | `stats.armor` |
| **Resistência da armadura** | de -20 a 20 | — | `stats.armor_toughness` |
| **Velocidade, %** | de -90 a 300 | — | `stats.movement_speed` |
| **Velocidade de ataque, %** | de -90 a 300 | — | `stats.attack_speed` |
| **Pode ser fabricada** | ligado ou desligado | `true` | `recipe.enabled` |
| **Quantas saem** | de 1 a 64 | `1` | `recipe.amount` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Onde a luta é proibida**<br>Ligado: também no spawn com pvp: deny. Nos privados funciona sempre | ligado ou desligado | `false` | `in-safe-zones` |
| **Vender só no leilão**<br>Ligado: nem em lojas de placa nem por encomendas. O comprador nunca os aceita | ligado ou desligado | `true` | `auction-only` |

<a id="trap"></a>
## Itens de combate → A armadilha

Arquivo: `plugins/IBEconomy/pvp/trap.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Quantos segundos dura** | de 1 a 600 | `10` | `seconds` |
| **De novo em, segundos** | de 0 a 100000 | `30` | `cooldown-seconds` |
| **Lado do cubo, blocos**<br>5 — 3×3 por dentro, 7 — 5×5 por dentro | de 3 a 11 | `5` | `size` |
| **Bloco do cubo** | clicar em um item do seu inventário, embaixo | `OBSIDIAN` | `block` |
| **O item na mão** | clicar em um item do seu inventário, embaixo | `NETHERITE_SCRAP` | `item` |
| **Nome** | escrever no chat | `{t:tp-name}` | `name` |
| **Brilha** | ligado ou desligado | `true` | `glow` |
| **Pode ser fabricada** | ligado ou desligado | `true` | `recipe.enabled` |
| **Quantas saem** | de 1 a 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Airdrop

Arquivo: `plugins/IBEconomy/events/airdrop.yml` → `list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `common`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:adn-common}` | `name` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Bloco da caixa** | clicar em um item do seu inventário, embaixo | `CHEST` | `block` |
| **Com que frequência aparece**<br>Mais que os outros — mais vezes | de 0 a 10000 | `40` | `weight` |
| **Itens diferentes, no mínimo** | de 1 a 27 | `5` | `min-items` |
| **Itens no máximo** | de 1 a 27 | `9` | `max-items` |
| **O que há dentro**<br>Itens, cada um com sua chance | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | … | `items` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Pelo horário**<br>Desligado — só com "Iniciar agora" | ligado ou desligado | `true` | `schedule` |
| **A cada quantos minutos** | de 1 a 100000 | `120` | `every-minutes` |
| **Mais um acaso, minutos**<br>A cada 90 e mais 30 — o próximo vem em 90–120 minutos | de 0 a 100000 | `30` | `spread-minutes` |
| **Jogadores no mapa, mínimo** | de 1 a 1000 | `2` | `min-players` |
| **Dias**<br>Nada escolhido — todo dia | abrir, um clique liga cada um: `MON` — segunda; `TUE` — terça; `WED` — quarta; `THU` — quinta; `FRI` — sexta; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Começa**<br>Hora do servidor: 18:00 | escrever no chat | `00:00` | `from` |
| **Termina**<br>Hora do servidor: 22:00 | escrever no chat | `23:59` | `to` |
| **Em qual mundo (opcional)**<br>Nenhum — o mundo normal do mapa, não o hub | Clique: escolher os mapas | `[]` | `worlds` |
| **Não mais perto que, blocos**<br>Do spawn do mundo | de 0 a 1000000 | `100` | `min-distance` |
| **Não mais longe que, blocos** | de 1 a 1000000 | `1500` | `max-distance` |
| **Abre após, segundos**<br>Antes disso não abre, a contagem fica em cima | de 0 a 100000 | `300` | `open-after-seconds` |
| **Fica, minutos** | de 1 a 10000 | `10` | `stay-minutes` |
| **Dizer as coordenadas** | ligado ou desligado | `true` | `tell-place` |
| **Feixe acima** | ligado ou desligado | `true` | `beam` |
| **Bússola no topo da tela**<br>Uma seta e a distância até o lugar para os jogadores do mapa | ligado ou desligado | `false` | `compass` |
| **Cor da barra** | clique — escolher da lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Vermelho; `GREEN` — Verde; `YELLOW` — Amarelo; `PURPLE` — Roxo; `WHITE` — Branco | `YELLOW` | `bar-color` |
| **Botão de teleporte para admins**<br>Admins veem no chat o botão de teleporte, jogadores não | ligado ou desligado | `true` | `admin-teleport` |
| **Jogadores chamam pagando**<br>O botão fica em /mapevents: o jogador paga e um airdrop cai no mapa dele | ligado ou desligado | `false` | `call.enabled` |
| **Preço da chamada** | número | `100` | `call.price` |
| **Moeda da chamada** | escolher uma moeda da lista | `rubies` | `call.currency` |
| **Pausa entre chamadas, minutos** | número | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Mercador secreto → Configurações

Arquivo: `plugins/IBEconomy/events/secret-trader.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Pelo horário**<br>Desligado — só com "Iniciar agora" | ligado ou desligado | `true` | `schedule` |
| **A cada quantos minutos** | de 1 a 100000 | `180` | `every-minutes` |
| **Mais um acaso, minutos**<br>A cada 90 e mais 30 — o próximo vem em 90–120 minutos | de 0 a 100000 | `60` | `spread-minutes` |
| **Jogadores no mapa, mínimo** | de 1 a 1000 | `1` | `min-players` |
| **Dias**<br>Nada escolhido — todo dia | abrir, um clique liga cada um: `MON` — segunda; `TUE` — terça; `WED` — quarta; `THU` — quinta; `FRI` — sexta; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Começa**<br>Hora do servidor: 18:00 | escrever no chat | `00:00` | `from` |
| **Termina**<br>Hora do servidor: 22:00 | escrever no chat | `23:59` | `to` |
| **Em qual mundo (opcional)**<br>Nenhum — o mundo normal do mapa, não o hub | Clique: escolher os mapas | `[]` | `worlds` |
| **Nome acima da cabeça** | escrever no chat | `{t:sc-name}` | `name` |
| **Onde** | clique — escolher da lista: `random` — Em lugar aleatório; `spots` — Nos lugares marcados | `random` | `place` |
| **Lugares marcados** | Clique — lugares no mapa | `[]` | `spots` |
| **Não mais perto que, blocos**<br>Do spawn do mundo | de 0 a 1000000 | `50` | `min-distance` |
| **Não mais longe que, blocos** | de 1 a 1000000 | `800` | `max-distance` |
| **O que o chat diz** | clique — escolher da lista: `exact` — Coordenadas exatas; `area` — Mais ou menos onde; `none` — Procurem | `area` | `hint` |
| **Bússola no topo da tela**<br>Uma seta e a distância até o lugar para os jogadores do mapa | ligado ou desligado | `false` | `compass` |
| **Cor da barra** | clique — escolher da lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Vermelho; `GREEN` — Verde; `YELLOW` — Amarelo; `PURPLE` — Roxo; `WHITE` — Branco | `PURPLE` | `bar-color` |
| **Botão de teleporte para admins**<br>Admins veem no chat o botão de teleporte, jogadores não | ligado ou desligado | `true` | `admin-teleport` |
| **Fica, minutos** | de 1 a 10000 | `15` | `stay-minutes` |
| **Produtos que traz**<br>Cada vez ele traz tantos produtos aleatórios da lista | de 1 a 21 | `5` | `goods-count` |
| **Roupa** | clique — escolher da lista: `CARTOGRAPHER` — Cartógrafo; `CLERIC` — Clérigo; `LIBRARIAN` — Bibliotecário; `WEAPONSMITH` — Armeiro; `ARMORER` — Ferreiro de armaduras; `BUTCHER` — Açougueiro; `FARMER` — Fazendeiro; `FISHERMAN` — Pescador; `FLETCHER` — Flecheiro; `LEATHERWORKER` — Coureiro; `MASON` — Pedreiro; `SHEPHERD` — Pastor; `TOOLSMITH` — Ferramenteiro; `NITWIT` — Simplório | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Mercador secreto → Produtos

Arquivo: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

Na entrada do arquivo, por exemplo `totem`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Item** | clicar em um item do seu inventário, embaixo | `TOTEM_OF_UNDYING` | `item` |
| **Preço** | número | `15000` | `price` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Quantos ele tem** | de 1 a 10000 | `3` | `stock` |
| **Por jogador, 0 — sem limite** | de 0 a 10000 | `1` | `per-player` |
| **Com que frequência aparece**<br>Mais que os outros — mais vezes | de 0 a 10000 | `10` | `weight` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |

<a id="contest"></a>
## Competições → Competições e horário

Arquivo: `plugins/IBEconomy/events/contests.yml` → `list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `fishing`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:ctn-fishing}` | `name` |
| **O que conta** | clique — escolher da lista: `fish` — Peixes; `ore` — Minério; `wood` — Madeira; `mobs`; `harvest` — Colheita madura | `fish` | `type` |
| **Minutos** | de 1 a 10000 | `10` | `minutes` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Pelo horário**<br>Desligado — só com "Iniciar agora" | ligado ou desligado | `true` | `schedule` |
| **A cada quantos minutos** | de 1 a 100000 | `90` | `every-minutes` |
| **Mais um acaso, minutos**<br>A cada 90 e mais 30 — o próximo vem em 90–120 minutos | de 0 a 100000 | `20` | `spread-minutes` |
| **Jogadores no mapa, mínimo** | de 1 a 1000 | `2` | `min-players` |
| **Dias**<br>Nada escolhido — todo dia | abrir, um clique liga cada um: `MON` — segunda; `TUE` — terça; `WED` — quarta; `THU` — quinta; `FRI` — sexta; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Começa**<br>Hora do servidor: 18:00 | escrever no chat | `00:00` | `from` |
| **Termina**<br>Hora do servidor: 22:00 | escrever no chat | `23:59` | `to` |
| **Em qual mundo (opcional)**<br>Nenhum — em todos os mundos do mapa | Clique: escolher os mapas | `[]` | `worlds` |
| **Barra no topo**<br>Vida ou placar no topo da tela | ligado ou desligado | `false` | `boss-bar` |
| **Cor da barra** | clique — escolher da lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Vermelho; `GREEN` — Verde; `YELLOW` — Amarelo; `PURPLE` — Roxo; `WHITE` — Branco | `YELLOW` | `bar-color` |
| **Pontos para prêmio, mínimo**<br>Quem tiver menos pontos não ganha prêmio nem em primeiro lugar | de 1 a 100000 | `1` | `min-score` |

<a id="boss"></a>
## Chefe → Chefes e horário

Arquivo: `plugins/IBEconomy/events/boss.yml` → `list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `wither-king`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:bon-wither-king}` | `name` |
| **Cor do nome**<br>Nada escolhido: como no próprio nome | clique — escolher da lista | — | `color` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `WITHER_SKELETON_SKULL` | `icon` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Nível**<br>Aparece no nome e na cor da barra. A força é ajustada à parte | clique — escolher da lista: `common` — Comum; `rare` — Raro; `epic` — Épico; `legendary` — Lendário; `mythic` — Mítico | `mythic` | `tier` |
| **Chance de aparecer**<br>A cada vez aparece um chefe aleatório. O dobro do número: o dobro de vezes, 0 — só com o botão de iniciar agora | de 0 a 1000 | `10` | `chance` |
| **Qual mob** | clique — escolher da lista: `ZOMBIE` — Zumbi; `HUSK` — Zumbi-múmia; `SKELETON` — Esqueleto; `STRAY` — Esqueleto vagante; `WITHER_SKELETON` — Esqueleto Wither; `PIGLIN_BRUTE` — Piglin bárbaro; `VINDICATOR` — Vingador; `IRON_GOLEM` — Golem de ferro; `RAVAGER` — Devastador; `BLAZE`; `SPIDER` — Aranha; `ZOGLIN`; `WARDEN` | `WITHER_SKELETON` | `mob` |
| **Vida** | de 1 a 1000000 | `2000` | `health` |
| **Dano por golpe** | de 0 a 1000 | `40` | `damage` |
| **Velocidade, um zumbi: 0.23** | de 0.05 a 1 | `0.28` | `speed` |
| **Tamanho, 1 — normal** | de 0.3 a 8 | `2` | `size` |
| **Brilha** | ligado ou desligado | `true` | `glow` |
| **Minutos** | de 1 a 10000 | `12` | `minutes` |
| **Dinheiro para todos, pelo dano**<br>O fundo comum. Metade do dano — metade do dinheiro. Os prêmios por lugar vêm por cima | número | `40000` | `money` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Habilidades** | abrir, um clique liga cada um: `lightning` — Raios; `shockwave` — Empurra; `pull` — Puxa; `fire` — Incendeia; `poison` — Veneno; `minions` — Chama ajudantes; `rage` — Fúria no final; `leap` — Salta e bate no chão; `dash` — Investe contra um jogador; `freeze` — Congela, 3 s; `blind` — Cega, 4 s; `heal` — Cura-se em 5%; `shield` — Escudo, 4 s; `fireballs` — Bolas de fogo; `blink` — Aparece pelas costas | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **Habilidade a cada, segundos**<br>Quanto menor o número, mais frequentes os truques | de 3 a 600 | `8` | `ability-seconds` |
| **Ajudantes: qual mob** | clique — escolher da lista: `ZOMBIE` — Zumbi; `HUSK` — Zumbi-múmia; `SKELETON` — Esqueleto; `STRAY` — Esqueleto vagante; `WITHER_SKELETON` — Esqueleto Wither; `PIGLIN_BRUTE` — Piglin bárbaro; `VINDICATOR` — Vingador; `IRON_GOLEM` — Golem de ferro; `RAVAGER` — Devastador; `BLAZE`; `SPIDER` — Aranha; `ZOGLIN`; `WARDEN` | `SKELETON` | `minions.mob` |
| **Ajudantes: quantos** | de 0 a 20 | `3` | `minions.count` |
| **O que tem na mão**<br>Só aparência, o dano não muda | clique — escolher da lista: `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **Prêmios dos três lugares**<br>[GUIDE](GUIDE.pt.md#boss-prizes) | abrir | — | `prizes` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Em quais arenas**<br>O chefe só aparece em arenas PvP, em qualquer mapa. Nenhuma marcada — em lugar nenhum | Clique: escolher os mapas | `[all]` | `arenas` |
| **Se houver várias arenas** | clique — escolher da lista: `all` — Em todas ao mesmo tempo; `random` — Em uma, por sorteio | `all` | `start-on` |
| **Pelo horário**<br>Desligado — só com "Iniciar agora" | ligado ou desligado | `true` | `schedule` |
| **A cada quantos minutos** | de 1 a 100000 | `240` | `every-minutes` |
| **Mais um acaso, minutos**<br>A cada 90 e mais 30 — o próximo vem em 90–120 minutos | de 0 a 100000 | `60` | `spread-minutes` |
| **Jogadores online, no mínimo**<br>0 — mesmo com o servidor vazio | de 0 a 1000 | `0` | `min-players` |
| **Dias**<br>Nada escolhido — todo dia | abrir, um clique liga cada um: `MON` — segunda; `TUE` — terça; `WED` — quarta; `THU` — quinta; `FRI` — sexta; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Começa**<br>Hora do servidor: 18:00 | escrever no chat | `00:00` | `from` |
| **Termina**<br>Hora do servidor: 22:00 | escrever no chat | `23:59` | `to` |
| **Jogadores não se atacam enquanto isso** | ligado ou desligado | `false` | `no-pvp` |
| **Barra no topo**<br>Vida ou placar no topo da tela | ligado ou desligado | `true` | `boss-bar` |
| **Cor da barra** | clique — escolher da lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Vermelho; `GREEN` — Verde; `YELLOW` — Amarelo; `PURPLE` — Roxo; `WHITE` — Branco | `PURPLE` | `bar-color` |
| **Dano para prêmio, mínimo, %**<br>Quem causou menos não recebe nem parte nem prêmio | de 0 a 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Competições / Chefe → Prêmios dos três lugares

Arquivo: `plugins/IBEconomy/events/contests.yml` → `prizes`

No chefe, os mesmos botões, o arquivo é `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [Como funciona, exemplos](GUIDE.pt.md#boss-prizes), [palavras para comandos](GUIDE.pt.md#command-words).

Na entrada do arquivo, por exemplo `1`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Prêmio: dinheiro** | número | `5000` | `money` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Prêmio: itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | `[]` | `items` |
| **Comandos**<br>Rodam no console, %player% é o jogador: ibcase givekey %player% common 1 | Clique — linha por linha | `[]` | `commands` |
| **Nome do prêmio**<br>Se o prêmio é um comando: {key:rare} | escrever no chat | — | `text` |

<a id="deathchest"></a>
## Baú da morte

Arquivo: `plugins/IBEconomy/events/death-chest.yml` → `list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `death`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:dcn-death}` | `name` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Bloco da caixa** | clicar em um item do seu inventário, embaixo | `CHEST` | `block` |
| **Com que frequência aparece**<br>Mais que os outros — mais vezes | de 0 a 10000 | `10` | `weight` |
| **Itens diferentes, no mínimo** | de 1 a 27 | `6` | `min-items` |
| **Itens no máximo** | de 1 a 27 | `10` | `max-items` |
| **O que há dentro**<br>Itens, cada um com sua chance | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | … | `items` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Em quais arenas**<br>O baú só aparece em arenas PvP. Nenhuma marcada — em lugar nenhum | Clique: escolher os mapas | `[all]` | `arenas` |
| **Se houver várias arenas** | clique — escolher da lista: `all` — Em todas ao mesmo tempo; `random` — Em uma, por sorteio | `random` | `start-on` |
| **Pelo horário**<br>Desligado — só com "Iniciar agora" | ligado ou desligado | `true` | `schedule` |
| **A cada quantos minutos** | de 1 a 100000 | `180` | `every-minutes` |
| **Mais um acaso, minutos**<br>A cada 90 e mais 30 — o próximo vem em 90–120 minutos | de 0 a 100000 | `30` | `spread-minutes` |
| **Jogadores online, no mínimo**<br>0 — mesmo com o servidor vazio | de 0 a 1000 | `2` | `min-players` |
| **Dias**<br>Nada escolhido — todo dia | abrir, um clique liga cada um: `MON` — segunda; `TUE` — terça; `WED` — quarta; `THU` — quinta; `FRI` — sexta; `SAT` — sábado; `SUN` — domingo | `[]` | `days` |
| **Começa**<br>Hora do servidor: 18:00 | escrever no chat | `00:00` | `from` |
| **Termina**<br>Hora do servidor: 22:00 | escrever no chat | `23:59` | `to` |
| **Abre após, segundos**<br>Antes disso não abre, a contagem fica em cima | de 0 a 100000 | `120` | `open-after-seconds` |
| **Fica, minutos** | de 1 a 10000 | `5` | `stay-minutes` |
| **Feixe acima** | ligado ou desligado | `true` | `beam` |

<a id="courier"></a>
## Entregador

Arquivo: `plugins/IBEconomy/events/courier.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Onde funciona**<br>Sem mapa — não funciona | Clique: escolher os mapas | `[]` | `maps` |
| **Em qual mundo (opcional)**<br>Onde o destinatário aparece. Nenhum — o plugin escolhe sozinho | Clique: escolher os mapas | `[]` | `worlds` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Pagamento base** | número | `100` | `pay.base` |
| **Mais por 100 blocos** | número | `200` | `pay.per-100-blocks` |
| **No máximo, 0 — sem limite** | número | `5000` | `pay.max` |
| **Não mais perto que, blocos**<br>Do jogador que pegou a encomenda | de 1 a 1000000 | `150` | `min-distance` |
| **Não mais longe que, blocos** | de 1 a 1000000 | `600` | `max-distance` |
| **Tempo base, segundos** | de 0 a 100000 | `60` | `time.base-seconds` |
| **Mais segundos por 100 blocos** | de 0 a 100000 | `30` | `time.seconds-per-100-blocks` |
| **Pacotes por dia, 0 — sem limite** | de 0 a 100000 | `5` | `per-day` |
| **Teleporte perde** | ligado ou desligado | `true` | `lose-on-teleport` |
| **Morte perde** | ligado ou desligado | `true` | `lose-on-death` |
| **Bússola no topo da tela**<br>Uma seta e a distância até o lugar para os jogadores do mapa | ligado ou desligado | `true` | `compass` |
| **Cor da barra** | clique — escolher da lista: `PINK` — Rosa; `BLUE` — Azul; `RED` — Vermelho; `GREEN` — Verde; `YELLOW` — Amarelo; `PURPLE` — Roxo; `WHITE` — Branco | `GREEN` | `bar-color` |
| **Botão de teleporte para admins**<br>Admins veem no chat o botão de teleporte, jogadores não | ligado ou desligado | `true` | `admin-teleport` |

<a id="pass"></a>
## Passe de temporada

Arquivo: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `1`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Para todos: dinheiro** | número | `200` | `free.money` |
| **Para todos: moeda** | escolher uma moeda da lista | — | `free.currency` |
| **Para todos: itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | — | `free.items` |
| **Para todos: comandos** | Clique — linha por linha | — | `free.commands` |
| **Para todos: texto no menu** | escrever no chat | — | `free.text` |
| **Premium: dinheiro** | número | `10` | `premium.money` |
| **Premium: moeda** | escolher uma moeda da lista | `rubies` | `premium.currency` |
| **Premium: itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | — | `premium.items` |
| **Premium: comandos** | Clique — linha por linha | — | `premium.commands` |
| **Premium: texto no menu** | escrever no chat | — | `premium.text` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Único ou por mapa** | clique — escolher da lista: `per-map` — um por mapa; `server` — um para o servidor | `per-map` | `mode` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub]` | `disabled-maps` |
| **Nova temporada** | clique — escolher da lista: `monthly` — todo mês; `weekly` — toda semana; `never` — nunca | `monthly` | `reset` |
| **XP por nível** | de 1 a 1000000 | `100` | `xp-per-level` |
| **Permissão do premium**<br>Quem tem recebe os prêmios premium: group.vip | escrever no chat | `group.vip` | `premium-permission` |
| **Nome do premium** | escrever no chat | `VIP` | `premium-name` |

<a id="events"></a>
## Eventos econômicos

Arquivo: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `double-weekend`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:ev-name-weekend}` | `name` |
| **Funciona** | ligado ou desligado | `false` | `enabled` |
| **Dias**<br>Nada escolhido — todo dia | abrir, um clique liga cada um: `MON` — segunda; `TUE` — terça; `WED` — quarta; `THU` — quinta; `FRI` — sexta; `SAT` — sábado; `SUN` — domingo | `[SAT, SUN]` | `days` |
| **Começa**<br>Hora do servidor: 18:00 | escrever no chat | `00:00` | `from` |
| **Termina**<br>Hora do servidor: 22:00 | escrever no chat | `23:59` | `to` |
| **Dinheiro por mobs e minério ×** | número | `2` | `earnings-multiplier` |
| **Preços de venda ×** | número | — | `sell-multiplier` |
| **XP do passe por missões ×** | número | `2` | `quest-xp-multiplier` |
| **Desconto na loja, %** | de 0 a 100 | — | `shop-discount` |
| **O cassino fica com menos, %** | de 0 a 100 | — | `casino-edge-minus` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Avisar no chat** | ligado ou desligado | `true` | `announce` |

<a id="achievements"></a>
## Conquistas

Arquivo: `plugins/IBEconomy/game/achievements.yml` → `achievements`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

Na entrada do arquivo, por exemplo `first-money`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:ach-first-money}` | `name` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `GOLD_NUGGET` | `icon` |
| **O que fazer** | clique — escolher da lista: `earn-money` — Ganhar dinheiro; `sell-items` — Vender itens; `sell-money` — Ganhar vendendo; `mine` — Minerar minério; `kill` — Matar mobs; `quest` — Completar missões; `case-open` — Abrir uma caixa; `auction-sell` — Vender no leilão; `auction-buy` — Comprar no leilão; `daily-streak` — Dias de /daily seguidos; `collection` — Completar coleções; `contract` — Participar de contratos; `arena-kill` — Vencer jogadores na arena PvP; `duel-win` — Vencer duelos; `airdrop` — Esvaziar airdrops; `contest` — Ficar entre os premiados; … | `earn-money` | `type` |
| **Quantos**<br>No nome {target} é este número | número | `1000` | `target` |
| **Só isto**<br>Bloco, mob ou caixa: DIAMOND, ZOMBIE, common. Vazio: qualquer um conta | escrever no chat | — | `filter` |
| **Título**<br>O jogador usa pelo menu. Mostrado por %ibeco_title%. Vazio — nenhum | escrever no chat | — | `title` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | — | `maps` |
| **Prêmio: dinheiro** | número | `100` | `reward.money` |
| **Moeda** | escolher uma moeda da lista | — | `reward.currency` |
| **Prêmio: itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | — | `reward.items` |
| **Comandos**<br>Rodam no console, %player% é o jogador: ibcase givekey %player% common 1 | Clique — linha por linha | — | `reward.commands` |
| **Nome do prêmio**<br>Se o prêmio é um comando: {key:rare} | escrever no chat | — | `reward.text` |

<a id="stickers"></a>
## Stickers

Arquivo: `plugins/IBEconomy/game/stickers.yml` → `packs`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `heroes`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:stp-heroes}` | `name` |
| **Cor** | uma das 16 cores ou a sua | `&b` | `color` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `SHIELD` | `icon` |
| **Preço** | número | `80` | `price` |
| **Moeda** | escolher uma moeda da lista | `rubies` | `currency` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Não nestes mapas** | Clique: escolher os mapas | `[]` | `disabled-maps` |
| **Aparência após o nick**<br>%sticker% — o sticker | escrever no chat | ` %sticker%` | `format` |
| **Cor: comuns** | uma das 16 cores ou a sua | `&7` | `rarities.common` |
| **Cor: incomuns** | uma das 16 cores ou a sua | `&b` | `rarities.uncommon` |
| **Cor: raros** | uma das 16 cores ou a sua | `&a` | `rarities.rare` |
| **Cor: épicos** | uma das 16 cores ou a sua | `&e` | `rarities.epic` |
| **Cor: lendários** | uma das 16 cores ou a sua | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Stickers → um pacote → stickers próprios

Arquivo: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | — | `name` |
| **Cor** | uma das 16 cores ou a sua | — | `color` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |

<a id="boosters"></a>
## Boosters

Arquivo: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `x1_5`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:booster-name-x1_5}` | `name` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `LIME_DYE` | `icon` |
| **Dinheiro ×** | de 1 a 100 | `1.5` | `multiplier` |
| **Minutos** | de 1 a 100000 | `30` | `minutes` |
| **Preço** | número | `5000` | `price` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Para o mapa todo** | ligado ou desligado | `false` | `global` |
| **Permissão**<br>Só vê quem tem. Com ! na frente, só quem não tem. Vazio: todos | escrever no chat | — | `permission` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **O que aumenta** | abrir, um clique liga cada um: `earnings` — mobs e minério; `sell` — /sell; `jobs` — trabalhos | `[earnings, sell, jobs]` | `applies-to` |
| **O próprio e o comum somam** | ligado ou desligado | `true` | `stack` |
| **Dinheiro ao tesouro** | ligado ou desligado | `true` | `to-treasury` |

<a id="promo"></a>
## Códigos promocionais

Arquivo: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Prêmio: dinheiro** | número | — | `amount` |
| **Moeda** | escolher uma moeda da lista | — | `currency` |
| **Prêmio: itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | — | `items` |
| **Comandos**<br>Rodam no console, %player% é o jogador: ibcase givekey %player% common 1 | Clique — linha por linha | — | `commands` |
| **Usos no total**<br>0 — sem limite | número | — | `uses` |
| **Por jogador, 0 — sem limite** | de 1 a 1000 | — | `per-player` |
| **Até quando**<br>Por exemplo 2027-01-31. Vazio — sempre | escrever no chat | — | `expires` |
| **Permissão**<br>Só vê quem tem. Com ! na frente, só quem não tem. Vazio: todos | escrever no chat | — | `permission` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |

<a id="announce"></a>
## Anúncios pagos

Arquivo: `plugins/IBEconomy/shops/announce.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Preço** | número | `1500` | `price` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Um jogador a cada, min** | número | `10` | `cooldown-minutes` |
| **Entre dois, s** | número | `60` | `pause-seconds` |
| **Letras, mínimo** | número | `5` | `min-length` |
| **Letras, máximo** | número | `120` | `max-length` |
| **Links permitidos** | ligado ou desligado | `false` | `links` |
| **Som** | escrever no chat | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **Aparência**<br>%player% — quem, %text% — o texto | Clique — linha por linha | … | `format` |

<a id="smith"></a>
## Ferreiro

Arquivo: `plugins/IBEconomy/shops/smith.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |
| **Reparo** | ligado ou desligado | `true` | `repair.enabled` |
| **Preços de reparo**<br>Reparo completo por material: IRON, DIAMOND, ELYTRA | abrir: um valor para cada privilégio | … | `repair.prices` |
| **Mais caro por nível de encantamento, %** | número | `5` | `repair.percent-per-enchant-level` |
| **Não menos que** | número | `10` | `repair.min-price` |
| **Encantar** | ligado ou desligado | `true` | `enchant.enabled` |
| **Preços de encantamentos**<br>Preço do nível 1; o 2 custa o dobro. 0 — não vende | abrir: um valor para cada privilégio | … | `enchant.prices` |
| **Nível máximo**<br>sharpness 7 — mais que no jogo. Vazio — como no Minecraft | abrir: um valor para cada privilégio | `[]` | `enchant.max-level` |
| **Não vende** | Clique — linha por linha | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## Bebidas → Bebidas

Arquivo: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `lemonade`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:dr-lemonade}` | `name` |
| **Cor** | uma das 16 cores ou a sua | `&e` | `color` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `POTION` | `icon` |
| **Preço** | número | `150` | `price` |
| **Moeda** | escolher uma moeda da lista | — | `currency` |
| **Espera, s** | número | `30` | `cooldown-seconds` |
| **Efeitos** | abrir: escolher efeitos, níveis e segundos | `[speed;1;480]` | `effects` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Esta seção funciona** | ligado ou desligado | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## Bebidas → Vapes

Arquivo: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `mint`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:dr-vape-mint}` | `name` |
| **Cor** | uma das 16 cores ou a sua | `&b` | `color` |
| **Ícone** | clicar em um item do seu inventário, embaixo | `BREEZE_ROD` | `icon` |
| **Preço** | número | `300` | `price` |
| **Tragadas em cada um** | de 1 a 10000 | `20` | `puffs` |
| **Moeda** | escolher uma moeda da lista | — | `currency` |
| **Espera, s** | número | `60` | `cooldown-seconds` |
| **Efeitos** | abrir: escolher efeitos, níveis e segundos | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Funciona** | ligado ou desligado | `true` | `enabled` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub, lobby, spawn]` | `disabled-maps` |
| **Vapes à venda**<br>Ligado: o /shop do Survival ganha a categoria "Vapes". Melhor não em servidores com crianças | ligado ou desligado | `false` | `sections.vapes.enabled` |
| **Também no menu /drinks** | ligado ou desligado | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Depósito pessoal

Arquivo: `plugins/IBEconomy/shops/storage.yml` → `pages`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Preço** | número | — | `price` |
| **Moeda** | escolher uma moeda da lista | — | `currency` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **Não pode guardar**<br>SPAWNER, *SHULKER_BOX (* — quaisquer letras) | Clique — linha por linha | `[]` | `blocked` |
| **Páginas grátis para ranks** | abrir: um valor para cada privilégio | … | `gift-pages` |
| **Esvaziar no wipe** | ligado ou desligado | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Cassino

Arquivo: `plugins/IBEconomy/game/casino.yml` → `casino`

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `enabled`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Moeda** | escolher uma moeda da lista | — | `currency` |
| **Aposta mínima** | número | — | `min` |
| **Aposta máxima** | número | — | `max` |
| **Taxa sobre o dinheiro, %**<br>Vai para o tesouro. 0 — nenhuma | de 0 a 100 | — | `fee-percent` |
| **O cassino fica com, %** | de 0 a 100 | — | `house-edge` |
| **Jogos por dia**<br>0 — sem limite | número | — | `daily-plays` |
| **Apostas abertas de uma vez** | número | — | `max-open` |
| **A aposta espera, min** | número | — | `expire-minutes` |
| **O desafio espera, s** | número | — | `expire-seconds` |
| **Rodada, s** | número | — | `duration-seconds` |
| **Esperar o segundo, min** | número | — | `wait-minutes` |
| **Jogadores no máximo** | número | — | `max-players` |
| **Tempo para escolher, s** | número | — | `pick-seconds` |
| **Tempo para apostar, s** | número | — | `betting-seconds` |
| **Entre rodadas, s** | número | — | `round-seconds` |
| **Velocidade** | número | — | `speed` |
| **Multiplicador máximo** | número | — | `max-multiplier` |
| **O vermelho paga ×** | número | — | `payout-red` |
| **O preto paga ×** | número | — | `payout-black` |
| **O verde paga ×** | número | — | `payout-green` |
| **Minas no início** | de 1 a 24 | — | `default-mines` |
| **Anunciar apostas a partir de** | número | — | `broadcast-bet` |
| **Botões de aposta** | Clique — linha por linha | — | `quick-bets` |
| **Jogar também por comando** | ligado ou desligado | — | `play-by-command` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **Limite de perdas por dia**<br>0 — sem limite | número | `0` | `daily-loss-limit` |
| **Anunciar prêmios a partir de** | número | `10000` | `broadcast-win` |
| **Contas alternativas não jogam entre si** | ligado ou desligado | `true` | `block-alts` |
| **Pode apostar rubis** | ligado ou desligado | `false` | `allow-extra-currencies` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Cassino → Caça-níqueis: símbolos

Arquivo: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Item** | clicar em um item do seu inventário, embaixo | — | `item` |
| **Frequência (peso)**<br>Mais que os outros — sai mais | número | — | `weight` |
| **Três iguais: aposta ×** | número | — | `pay3` |
| **Dois iguais: aposta ×** | número | — | `pay2` |

<a id="clan-common"></a>
## Clãs → Configurações principais

Arquivo: `plugins/IBEconomy/clans/clans.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Preço do clã** | número | `10000` | `create.price` |
| **Nome: mínimo** | de 1 a 32 | `3` | `create.name-min` |
| **Nome: máximo** | de 1 a 32 | `16` | `create.name-max` |
| **Tag: mínimo** | de 1 a 16 | `2` | `create.tag-min` |
| **Tag: máximo** | de 1 a 16 | `5` | `create.tag-max` |
| **Palavras proibidas** | Clique — linha por linha | … | `create.banned-words` |
| **Avisar no chat** | ligado ou desligado | `true` | `create.announce` |
| **Não nestes mapas** | Clique: escolher os mapas | `[hub]` | `disabled-maps` |
| **Esperar após sair, h** | número | `24` | `rejoin-hours` |
| **Novato, dias** | número | `3` | `novice-days` |
| **O convite dura, h** | número | `48` | `invite-hours` |
| **Membros não se ferem** | ligado ou desligado | `true` | `friendly-fire.protect` |
| **O líder pode mudar** | ligado ou desligado | `true` | `friendly-fire.allow-toggle` |
| **Chat do clã** | ligado ou desligado | `true` | `chat.enabled` |
| **Aparência do chat** | escrever no chat | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Casa do clã** | ligado ou desligado | `true` | `home.enabled` |
| **Ficar parado, s** | número | `5` | `home.warmup-seconds` |
| **Espera, s** | número | `60` | `home.cooldown-seconds` |
| **Novo líder após, dias** | número | `30` | `inactive.leader-days` |
| **Dissolver após, dias**<br>0 — nunca | número | `0` | `inactive.disband-days` |
| **Aliados no máximo** | número | `3` | `alliances.max` |

<a id="clan-money"></a>
## Clãs → Dinheiro e wipe

Arquivo: `plugins/IBEconomy/clans/clans.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Tesouro do clã** | ligado ou desligado | `true` | `bank.enabled` |
| **Taxas** | ligado ou desligado | `true` | `bank.fee.enabled` |
| **Taxa a cada, dias** | número | `7` | `bank.fee.every-days` |
| **Taxa máxima** | número | `100000` | `bank.fee.max` |
| **Percentual dos ganhos** | ligado ou desligado | `true` | `bank.percent.enabled` |
| **Percentual máximo** | de 0 a 100 | `10` | `bank.percent.max` |
| **Depósito do clã** | ligado ou desligado | `true` | `vault.enabled` |
| **Não pode guardar**<br>SPAWNER, *SHULKER_BOX (* — quaisquer letras) | Clique — linha por linha | `[]` | `vault.blocked` |
| **Salários a cada, dias** | número | `7` | `salaries.every-days` |
| **Salário máximo** | número | `50000` | `salaries.max` |
| **Rubis do clã** | ligado ou desligado | `true` | `rubies.enabled` |
| **Renomear o clã, rubis** | número | `100` | `rubies.rename-price` |
| **Ícone próprio, rubis** | número | `50` | `rubies.icon-price` |
| **Segunda casa, rubis** | número | `150` | `rubies.second-home-price` |
| **Wipe: manter tesouro, %** | de 0 a 100 | `0` | `wipe.keep-bank-percent` |
| **Wipe: esvaziar depósito** | ligado ou desligado | `true` | `wipe.clear-vault` |
| **Wipe: remover casas** | ligado ou desligado | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Clãs → Cargos

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `roles`

Na entrada do arquivo, por exemplo `deputy`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **O que pode** | abrir, um clique liga cada um: `vault` — depósito; `invite` — convidar; `kick` — expulsar; `withdraw` — sacar do tesouro; `sethome` — definir a casa; `settings` — configurações; `roles` — dar cargos; `upgrade` — comprar melhorias | … | `perms` |
| **Do tesouro por dia** | número | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Clãs → Níveis

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `levels`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Experiência necessária** | número | — | `xp` |
| **Membros** | número | — | `members` |
| **Espaços do depósito** | de 0 a 54 | — | `vault` |
| **O tesouro comporta** | número | — | `bank` |
| **Casas** | número | — | `homes` |

<a id="clan-xp"></a>
## Clãs → Experiência

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `sell-money`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Por cada** | número | `1000` | `each` |
| **Dá experiência ao clã** | número | `1` | `xp` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Por jogador ao dia, máximo** | número | `100` | `daily-limit-per-player` |
| **Contar jogadores do mesmo IP**<br>Desligado — matar a própria segunda conta não dá nada | ligado ou desligado | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Clãs → Tarefas

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **O que fazer** | clique — escolher da lista: `sell-money` — Ganhar vendendo; `kill` — Matar mobs; `mine` — Minerar minério; `quest` — Completar missões; `online` — Minutos online; `player-kill` — Matar jogadores; `auction-sell` — Vender no leilão; `daily` — Pegar o prêmio diário | — | `type` |
| **Quantidade** | número | — | `amount` |
| **Prêmio: dinheiro** | número | — | `money` |
| **Dá experiência ao clã** | número | — | `xp` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | — | `maps` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Tarefas por semana** | número | `3` | `per-week` |

<a id="clan-boosters"></a>
## Clãs → Boosters do clã

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `small`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Ícone** | clicar em um item do seu inventário, embaixo | `GLASS_BOTTLE` | `icon` |
| **Dinheiro ×** | de 1 a 100 | `1.25` | `multiplier` |
| **Minutos** | de 1 a 100000 | `60` | `minutes` |
| **Preço** | número | `20000` | `price` |
| **Moeda** | escolher uma moeda da lista | `""` | `currency` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Horas no máximo** | número | `24` | `max-hours` |

<a id="clan-styles"></a>
## Clãs → Estilos de tag

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

Na entrada do arquivo, por exemplo `plain`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Nome** | escrever no chat | `{t:cl-style-plain}` | `name` |
| **Aparência da tag**<br>%tag% — a tag | escrever no chat | `&8[&f%tag%&8]` | `format` |
| **Preço** | número | `0` | `price` |

<a id="clan-base"></a>
## Clãs → Base e escudo

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `base`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Bloco da base** | clicar em um item do seu inventário, embaixo | `LODESTONE` | `block` |
| **Ataques nos mapas** | Clique: escolher os mapas | `[anarchy]` | `raid-maps` |
| **Estranhos não entram** | ligado ou desligado | `false` | `closed-on-raid-maps` |
| **PvP na base** | ligado ou desligado | `true` | `pvp-on-raid-maps` |
| **Dívida tolerada, dias** | número | `7` | `grace-days` |
| **Após destruída esperar, h** | número | `24` | `destroyed-hours` |
| **Alcance da explosão, blocos** | número | `4.0` | `damage-radius` |
| **Dano sem ninguém online ×** | de 0 a 1 | `0.5` | `offline-damage` |
| **O ataque dura, s** | número | `120` | `raid-seconds` |
| **Preço do reparo** | número | `10000` | `repair-price` |
| **Como funciona o escudo** | clique — escolher da lista: `parts` — em partes; `strict` — estrito | `parts` | `shield.mode` |
| **Preço por hora** | número | `5000` | `shield.price-per-hour` |
| **Horas no máximo** | número | `12` | `shield.max-hours` |
| **A reserva volta em, h** | número | `24` | `shield.refill-hours` |
| **Pausa após o escudo, h** | número | `24` | `shield.cooldown-hours` |
| **Pausa mínima, h** | número | `3` | `shield.min-pause-hours` |
| **O escudo fecha a entrada** | ligado ou desligado | `true` | `shield.closes-entry` |
| **Letreiro animado, rubis** | número | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Clãs → Níveis da base

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Tamanho, blocos de largura** | de 3 a 501 | — | `size` |
| **Resistência** | número | — | `hp` |
| **Preço** | número | — | `price` |
| **Manutenção semanal** | número | — | `upkeep` |

<a id="clan-wars"></a>
## Clãs → Guerras, pontos, fama

Arquivo: `plugins/IBEconomy/clans/clans.yml`

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Guerras nos mapas** | Clique — linha por linha | `[anarchy]` | `wars.maps` |
| **Aposta mínima** | número | `10000` | `wars.min-stake` |
| **Aposta máxima** | número | `1000000` | `wars.max-stake` |
| **Ao tesouro, %** | de 0 a 100 | `5` | `wars.tax-percent` |
| **Preparação, h** | número | `24` | `wars.prepare-hours` |
| **A guerra dura, h** | número | `72` | `wars.fight-hours` |
| **Mortes para vencer** | número | `50` | `wars.points-to-win` |
| **A mesma vítima conta a cada, min** | número | `10` | `wars.same-victim-minutes` |
| **Nova guerra após, h** | número | `72` | `wars.again-hours` |
| **Pontos de captura nos mapas** | Clique — linha por linha | `[anarchy]` | `points.maps` |
| **A captura dura, s** | número | `300` | `points.capture-seconds` |
| **Renda por hora** | número | `1000` | `points.income-per-hour` |
| **Pontos por clã** | número | `1` | `points.per-clan` |
| **Raio, blocos** | número | `6` | `points.radius` |
| **Hall da fama** | ligado ou desligado | `true` | `fame.enabled` |
| **Prêmios por lugar** | abrir: dinheiro para cada lugar | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Clãs → Kits do clã

Arquivo: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

É uma lista: um clique em uma entrada abre a ficha dela, «Adicionar» cria uma nova.

**A ficha de uma entrada**

Na entrada do arquivo, por exemplo `2`:

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Itens** | abrir e clicar em itens do seu inventário; Shift + clique — quantidade (e chance) | … | `items` |

**Configurações gerais**

| Botão | Como mudar | No início | No arquivo |
|---|---|---|---|
| **Funciona** | ligado ou desligado | `true` | `enabled` |
| **A cada, h** | número | `24` | `every-hours` |
| **No clã pelo menos, h** | número | `24` | `member-hours` |
| **Mapas**<br>Grupos de world-groups ou mundos. Vazio: em todos os mapas | Clique: escolher os mapas | `[]` | `maps` |
