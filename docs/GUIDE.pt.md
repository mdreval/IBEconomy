<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Guia</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <b>Português</b> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Como cada função funciona e como configurá-la, passo a passo.<br>
Cada configuração com seu valor padrão: <a href="CONFIG.pt.md"><b>guia de configuração</b></a> · Visão geral: <a href="README.pt.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Sumário

| | | |
|---|---|---|
| **1. [Primeiros passos](#getting-started)** | **6. [Proteções por bloco](#block-privates)** | **11. [Top, hologramas e telas](#tops-and-screens)** |
| [Instalação](#installation) · [Migração](#moving-in) | **7. [Loja de regiões](#region-shop)** | [Top](#top) · [Hologramas](#holograms) · [Boas-vindas](#join-greeting) |
| [Quem guarda o dinheiro](#economy-provider) · [Rede](#network) | **8. [Tesouro e impostos](#treasury-and-taxes)** | [Top público](#public-top) · [Bedrock](#bedrock) · [Placeholders](#placeholders) |
| **2. [Moedas e mapas](#currencies-and-maps)** | [Tesouro](#treasury) · [Impostos](#taxes) · [Perda ao morrer](#death-loss) | **12. [Proteção e ferramentas de admin](#protection-and-admin)** |
| [Moedas](#currencies) · [Mapas](#maps) · [Hub e mapas fechados](#map-limits) · [Câmbio](#exchange) | **9. [Jogos e comunidade](#games-and-community)** | [Anti-contas alternativas](#alt-protection) · [Desfazer e estatísticas](#undo-and-stats) |
| [Dinheiro entre mapas](#map-transfer) · [Temporadas](#seasons) | [Recompensas](#bounties) · [Loteria](#lottery) · [Metas](#server-goals) | [Backups](#backups) · [Atualizações](#update-check) |
| **3. [Pagar e negociar](#paying-and-trading)** | **10. [Lojas e doações](#shops-and-donations)** | **13. [Discord e painel web](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Placas](#signs) · [Contas](#shared-accounts) | [Loja de doações](#donation-shop) · [Recarga](#website-top-up) | **14. [Idiomas, comandos, API](#languages-and-api)** |
| **4. [Banco e ferramentas de dinheiro](#bank-and-money-tools)** | [Assinaturas](#subscriptions) | **15. [Comerciantes (NPC)](#traders)** |
| [Banco](#bank) · [Cédulas](#banknotes) · [Empréstimos](#loans) · [Seguro](#insurance) | | [Loja](#trader-shop) · [Janela de aldeão](#trader-merchant) · [Atendentes](#trader-clerks) |
| **5. [Ganhar dinheiro](#earning-money)** | | **16. [Caixas e totens](#cases)** |
| [Tempo de jogo](#playtime-reward) · [Diária](#daily-reward) · [Mobs e minério](#mobs-and-ore) | | [Chaves](#case-keys) · [Prêmios](#case-prizes) · [Totens](#totems) |
| [Minas](#mines) · [/sell](#sell) · [Prêmios do top](#top-rewards) | | **17. [Cassino](#casino)** · [Jogos](#casino-games) · [Limites](#casino-limits) · [Caça-níqueis](#casino-slots) |
| **18. [Leilão e correio](#auction)** · [Correio e pacotes](#mail) | **19. [Missões](#quests)** · **20. [Passe de temporada](#season-pass)** | **21. [Eventos econômicos](#economy-events)** |
| **22. [Menu principal](#main-menu)** | | |

> [!TIP]
> Cada função tem sua seção em `config.yml` com `enabled: true/false`. Mude um valor e depois `/ibe reload`. Uma função desativada não registra seus comandos.

---

<a id="getting-started"></a>
## 1. Primeiros passos

<a id="installation"></a>
### Instalação

1. Coloque `IBEconomy-<versão>.jar` em `plugins/`.
2. Instale **Vault** ou **VaultUnlocked** se suas lojas e empregos usam Vault (quase todos usam).
3. Inicie o servidor — aparece `plugins/IBEconomy/` com `config.yml`, `currencies/` e `lang/`.
4. Defina os mapas em `world-groups` e o idioma em `language`, depois `/ibe reload`.

> [!NOTE]
> Já tem outro plugin de economia (CMI, EssentialsX, EasyEco)? Leia primeiro [Quem guarda o dinheiro](#economy-provider).

<a id="moving-in"></a>
### Migrar de outro plugin

1. Instale o IB Economy ao lado do plugin antigo e inicie o servidor.
2. Execute um comando de importação:

| Comando | De onde vêm os saldos |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — direto do banco SQLite deles |
| `/ibe import easyeco` | EasyEco com seus mapas |
| `/ibe import essentials` | `userdata` do EssentialsX |
| `/ibe import playerpoints rubies` | PlayerPoints para a moeda rubies |
| `/ibe import vault <plugin>` | qualquer economia registrada no Vault (inclusive quando o plugin antigo guarda o dinheiro em MySQL) |

3. Confira a prévia e confirme com `/ibe confirm` em até 30 segundos. Dá para indicar moeda e mapa: `/ibe import cmi dollars survival`.
4. Remova o plugin antigo (ou desligue a economia dele) e reinicie.

<a id="economy-provider"></a>
### Quem guarda o dinheiro

Uma única configuração, `economy-provider`, decide quem guarda a moeda **principal**:

| Valor | O que acontece |
|---|---|
| `ibeconomy` | O IB Economy guarda o dinheiro, se registra no Vault e assume `/balance`, `/pay`, `/baltop`. **Recomendado.** |
| `CMI`, `Essentials`, `XConomy`... | Esse plugin guarda a moeda principal. O IB Economy trabalha com ela pelo Vault, não registra seus próprios `/balance` e `/pay`, e ainda oferece moedas extras, banco, cédulas, recompensas e placeholders. |
| `auto` | Outro plugin de economia, se encontrado; senão, o IB Economy. |

<a id="network"></a>
### Rede de servidores (BungeeCord, Velocity)

Um servidor sozinho não precisa de nada aqui. Para vários servidores com dinheiro compartilhado:

1. Crie um banco MySQL ou MariaDB.
2. Em cada servidor: `storage.type: mysql` com a mesma conexão, `network.enabled: true` e um `network.server-name` próprio.
3. Os mesmos arquivos `currencies/` e `world-groups` em todos.
4. `network.run-global-tasks: true` em **exatamente um** servidor — ele cuida de impostos, loteria, depósitos e verificação de empréstimos.
5. Reinicie. `/ibe info` mostra "Network: on".

Cada mudança de saldo é uma instrução atômica no banco, então o dinheiro não some nem é gasto duas vezes, mesmo em dois servidores ao mesmo tempo. `sync: database` não precisa de nada, `sync: redis` é instantâneo. Nada é instalado no proxy. → [Configurações](CONFIG.pt.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Moedas e mapas

<a id="currencies"></a>
### Moedas

Cada arquivo em `currencies/` é uma moeda; o nome do arquivo é o id dela (`dollars`, `rubies`). Copie um arquivo para adicionar uma moeda — de doação, fichas, gemas.

<details>
<summary><b>Exemplo: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # um saldo para o servidor todo
starting-balance: 0
max-balance: -1            # -1 = sem limite
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # um wipe precisa de --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Exatamente uma moeda tem `primary: true` — Vault, lojas e empregos usam essa.
- `per-world-group: true` — um saldo próprio em cada mapa; `false` — um só para o servidor todo.
- Admins: `/rubies give|take|set <jogador> <valor>` — cada moeda pode ter seu próprio comando. → [Todas as configurações de moeda](CONFIG.pt.md#currency-files)

<a id="maps"></a>
### Mapas

Os mundos são agrupados em mapas. Cada mapa tem seu próprio saldo e seu próprio nome:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Sobrevivência"
  anarchy_group:          # um nome por idioma
    en: "Anarchy"
    pt: "Anarquia"
```

- Os jogadores veem `group-names` no chat, nos menus, nas cédulas e nos placeholders. Mude quando quiser.
- Mundos fora da lista pertencem ao mapa `default`.
- **Não renomeie o id de um grupo** (`survival_group`) quando já houver dinheiro nele — o dinheiro é salvo sob esse id.

> [!IMPORTANT]
> **O dinheiro fica no seu mapa.** `/pay`, pedidos de pagamento, o banco e as contas compartilhadas funcionam no mesmo mapa, e uma cédula só é descontada no mapa onde foi emitida. O que se ganha na anarquia não se gasta na sobrevivência.

<a id="map-limits"></a>
### Hub e mapas fechados: o que funciona onde

O que funciona num mapa é decidido por dois tipos de ajustes. Em ambos, um mapa pode ser escrito como grupo (`survival_group`), nome curto (`survival`) ou nome do mundo.

**1. `no-income-maps` — um ajuste para o plugin inteiro** (no topo do `config.yml`, `[hub]` por padrão). Nesses mapas não se ganha dinheiro do mapa (dólares) de jeito nenhum: `/sell` e sell all, placas de venda, comerciantes sem mapa próprio, mobs e minério, câmbio para dólares, empréstimos, troca de cheques, códigos promo em dólares, o banco e os depósitos a prazo. Rubis e outras moedas globais não são limitados.

**2. `disabled-maps` — na seção de cada função.** Decide se a própria função abre num mapa:

| Função | Ajuste | Padrão | Num mapa da lista |
|---|---|---|---|
| Leilão | `auction.disabled-maps` | `[hub]` | o leilão não abre, o jogador recebe botões de mapas no chat; o correio abre, os itens são pegos no mapa deles |
| Missões | `quests.disabled-maps` | `[hub]` | as missões não contam; `/quests` oferece botões de mapas |
| Passe de temporada | `pass.disabled-maps` | `[hub]` | sem passe próprio; botões de mapas (com `mode: server` o jogador escolhe para onde vai o dinheiro) |
| Cassino | `casino.disabled-maps` | `[hub]` | ninguém pode jogar pelo dinheiro deste mapa |
| Caixas | `cases.disabled-maps` | `[hub]` | as caixas não funcionam para este mapa; uma caixa posta com mapa (`/ibcase create <id> <caixa> <mapa>`) paga para esse mapa |
| Loja de doações | `donation-shop.disabled-maps` | `[hub]` | a loja não abre, a não ser que o mapa tenha sua seção em `shop.yml` (`shops.hub`) |
| Recompensa por tempo | `playtime-rewards.disabled-maps` | `[hub]` | o tempo de jogo não conta |
| Recompensas | `bounty.disabled-maps` | `[hub]` | não dá para pôr recompensas |
| Recompensa diária | `daily.disabled-maps` | `[]` | funciona: no hub o jogador escolhe o mapa com botões no chat; mapas da lista nunca aparecem nos botões |
| /sell | `sell.disabled-maps` | `[]` | no hub a venda já é fechada por `no-income-maps` |
| Mobs e minério | `earnings.disabled-maps` | `[survival]` | outro sentido: mobs e minério nunca pagam neste mapa (um mapa normal sem essa renda) |
| Imposto de renda | `income-tax.disabled-maps` | `[]` | sem imposto de renda |

**Por que dois ajustes.** `no-income-maps` é uma rede de segurança: aconteça o que acontecer, não surgem dólares no hub. `disabled-maps` é por conveniência e vai por função, porque os mapas são diferentes: no Survival os mobs podem não pagar e o leilão continuar aberto; a loja de doações pode estar aberta no hub e o cassino não.

**Se o seu hub ou lobby tem outro nome** (por exemplo `lobby`):

1. `no-income-maps: [lobby]` — lá não se ganha dinheiro.
2. Em cada função que deve ficar fechada lá, troque `hub` por `lobby` em `disabled-maps`: `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> Se fizer só o passo 1, o leilão, as missões, o passe e o cassino continuam abrindo no lobby. Ninguém recebe dinheiro lá, mas os jogadores veem menus e missões que lá não contam.

<a id="exchange"></a>
### Câmbio de moedas

`/exchange rubies dollars 5` pelas suas taxas, só nas direções permitidas:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 rubi = 100 dólares, só nesta direção
```

Não permita câmbio nos dois sentidos entre uma moeda por mapa e uma moeda do servidor todo, senão o dinheiro passa de um mapa a outro por ela.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — taxas de câmbio</sub></p>

<a id="map-transfer"></a>
### Dinheiro entre mapas

Os jogadores levam **o próprio** dinheiro para outro mapa por rotas permitidas. A taxa vai para o tesouro.

| Comando | O que faz |
|---|---|
| `/mapmoney` | mostra as rotas |
| `/mapmoney survival 5000` | do mapa atual para Sobrevivência |
| `/mapmoney anarchy virus 5000` | de qualquer mapa |

```yaml
map-transfer:
  no-return: true     # depois de Anarquia → Sobrevivência, nunca Sobrevivência → Anarquia
  once: false         # true = cada rota só uma vez
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = qualquer mapa
```

Sem rota, sem transferência. → [Configurações](CONFIG.pt.md#seasons-maps-realty)

<a id="seasons"></a>
### Temporadas e hall da fama

Um wipe de mapa é um comando: `/ibe reset dollars anarchy 0` (ou `all` para todos os mapas). Antes do wipe o plugin:

- faz backup de **todos** os saldos em `backups/` (`/ibe restore <arquivo>` os traz de volta);
- salva o top do mapa como temporada — temporada 1, 2, 3...

Tops antigos: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. No placar: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Pagar e negociar

<a id="pay"></a>
### /pay, pedidos e menu de cabeças

- `/pay <jogador> <valor> [moeda]`; `/pay * <valor>` — para todos online.
- Valores a partir de `pay.confirm-above` (10 000) exigem um clique no menu de confirmação.
- `/pay` **sem argumentos** abre as cabeças dos jogadores online → botões de valor ou "Outro valor" → confirmação. Um botão troca a moeda.
- `/payrequest <jogador> <valor>` — pedir dinheiro com botões **Pagar / Recusar**. `/paytoggle` — bloquear pagamentos recebidos.
- Ao entrar, o jogador vê quanto dinheiro chegou enquanto esteve fora.
- Limite diário de `/pay` por moeda: `pay-limit` (desligado por padrão).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Confirmação de um pagamento grande · /history</sub>
</p>

<a id="trade"></a>
### /trade seguro

1. `/trade <jogador>` envia um pedido com botões **[Aceitar] / [Recusar]** (60 segundos).
2. Na janela compartilhada cada um tem sua metade: clicar num item do inventário o coloca, clicar na sua metade o retira. Dinheiro — os botões `+valor` ou um valor próprio.
3. A lã vermelha/verde é a sua confirmação; qualquer mudança reinicia as duas.
4. A troca acontece só quando **os dois** confirmam. Fechar a janela, sair ou parar o servidor devolve a cada um o que é seu.

O dinheiro é verificado de novo na hora da troca; valem as mesmas proteções do `/pay`. `trade.max-distance: 32` (0 — em qualquer lugar, o dinheiro exige o mesmo mapa).

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Pedido com botões, as duas metades da janela, os dois confirmam</sub></p>

<a id="signs"></a>
### Placas de loja

Escritas como no EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- linha 1
1          16         4                          <- quantidade
diamond    wheat      hand                       <- id do item ou hand = item na mão
100        5          B 100 : S 60               <- preço
```

| Placa | Quem cria | O que faz |
|---|---|---|
| `[Buy]` / `[Sell]` | admins (`ibeconomy.sign.create.buy` / `.sell`) | comprar do servidor / vender ao servidor, sem baú |
| `[Trade]` | jogadores | uma loja num baú ou barril: clique direito compra, clique esquerdo vende; o dono recebe ou paga o dinheiro |
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | vende o inventário todo pelos preços de `prices.yml`; linha 2 vazia = tudo, ou um item. Funciona mesmo com `/sell` desligado |

- Depois do preço pode vir uma moeda: `100 rubies`.
- O dono vê o estoque com um clique e remove a placa com **Shift + clique esquerdo**.
- As placas são enceradas; outros não conseguem abrir, quebrar, explodir nem esvaziar com funil um baú de loja.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Placa [Buy] do servidor · loja [Trade] de jogador num baú</sub></p>

<a id="shared-accounts"></a>
### Contas compartilhadas e bancos de clã

- `/account create <nome>`, `add <jogador>`, `deposit`, `withdraw` — uma conta de clã, cidade ou equipe com dono e membros (até `shared-accounts.max-per-player` por dono).
- `/clanbank` — um banco de clã ou cidade para **qualquer** plugin de clãs via PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Só os líderes sacam; imposto periódico de clã opcional.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — contas compartilhadas</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Banco e ferramentas de dinheiro

<a id="bank"></a>
### Banco com juros

`/bank` — poupança separada da carteira. Lojas e `/pay` não podem gastá-la.

- Juros a cada `interest-interval-minutes`: poupança × `interest-percent`, mas não mais que `max-interest`.
- Jogadores AFK não recebem nada, então fazendas AFK não funcionam. Com os valores padrão, o nível 3 paga no máximo 400 por hora.
- `/bank upgrade` compra o próximo nível (mais capacidade, mais juros).

```yaml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — menu do banco</sub></p>

<a id="banknotes"></a>
### Cédulas e moedas

| | Cédula `/withdraw` | Moedas `/coins` |
|---|---|---|
| O que é | um item de papel com valor fixo | dinheiro como itens de ouro empilháveis |
| Descontar | clique direito | `/coins deposit [hand\|all]` ou clique direito |
| Anti-duplicação | cada cédula funciona uma vez | o servidor conta as moedas emitidas e nunca aceita mais |
| Padrão | ligado | desligado |

- **Cédula nominal:** `/withdraw <valor> [moeda] <jogador>` — só esse jogador pode descontá-la.
- Ambas só são descontadas no mapa onde foram criadas.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Depósitos a prazo com botão [Encerrar antes] · cédula nominal</sub></p>

<a id="loans"></a>
### Empréstimos e depósitos

**Empréstimos do servidor** — `/loan take <valor>`, `/loan repay [valor|all]`. Dívida = valor + `interest-percent`. Em atraso: uma multa, `/pay` e cédulas bloqueados, a dívida é cobrada da carteira automaticamente. Níveis de banco mais altos permitem empréstimos maiores; `from-treasury: true` empresta o dinheiro do tesouro.

**Depósitos a prazo** — `/termdeposit open week 5000`: o dinheiro fica preso alguns dias e volta com juros. `close <id>` antes do prazo — sem juros.

**Empréstimos entre jogadores** — `/lend Steve 1000 10 7` oferece a Steve 1000 a 10% por 7 dias (ele devolve 1100).

1. Steve responde com **[Aceitar] / [Recusar]** ou `/lend accept|deny` em até 2 minutos.
2. `/lend` lista as dívidas nos dois sentidos com um botão **[Pagar]**; `/lend repay <número> [valor]` paga em partes.
3. Depois do vencimento a dívida é cobrada sozinha; até lá o devedor não pode enviar dinheiro.

<a id="insurance"></a>
### Seguro

`/insurance buy 7` — com seguro, morrer não custa dinheiro (veja [Perda ao morrer](#death-loss)) ou custa menos com `cover-percent`. O prêmio vai para o tesouro.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · /lend entre jogadores</sub></p>

→ [Configurações: empréstimos, depósitos, seguro](CONFIG.pt.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Ganhar dinheiro

**Sem dólares no hub.** `no-income-maps: [hub]` no `config.yml` — nesses mapas não se ganha dinheiro por mapa: `/sell` e sell all, placas de venda, comerciantes sem mapa próprio, mobs e minério, câmbio para dólares, empréstimos, troca de cheques, códigos promo em dólares, o banco e os depósitos a prazo. Rubis (moeda global) não são limitados. `[]` — sem limite. No hub `/exchange` oferece botões de mapas no chat (`exchange.credit-maps`). → [Hub e mapas fechados](#map-limits)

<a id="playtime-reward"></a>
### Recompensa por tempo de jogo

A cada `interval-minutes` de jogo **ativo** o jogador recebe dinheiro. Ficar parado mais de `afk-minutes` não conta.

```yaml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = só a maior recompensa; all = todas as que se aplicam
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Cada recompensa: permissão (vazia — todos), moeda, valor, comandos de console (`%player%`) e mapas.

<a id="daily-reward"></a>
### Recompensa diária

`/daily` — uma recompensa com bônus de sequência (+50 por dia seguido, até 7 dias) e multiplicadores por permissão (`ibeconomy.daily.vip: 1.5`).

- Com uma moeda por mapa, a recompensa vai para o mapa onde o jogador está.
- **No hub** não há onde gastar, então `/daily` mostra um botão para cada mapa e o jogador escolhe. `/daily <mapa>` envia direto.
- `reward-maps` limita os mapas; `choose-map: false` diz "indisponível aqui" no lugar.

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>No hub, /daily pergunta o mapa · loteria, recompensa diária e /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Dinheiro por mobs e minério

Desligado por padrão. Dinheiro por mob e por minério, pago uma vez por minuto como uma linha do histórico; a barra de ação mostra `+valor`.

- **Nunca paga:** modo criativo, mobs de spawners/ovos/reprodução, golems, slimes divididos, minério colocado por jogador, toque suave.
- `chunk-kill-limit: 30` a cada 10 minutos — fazendas de mobs e farm AFK param de pagar.
- `hourly-cap: 2000`, `ores-only-in-mines`, mapas onde paga, bônus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Minas que se renovam

Uma caixa que se enche sozinha de minério, por exemplo no hub da anarquia. Só para admins (`ibeconomy.mine.admin`).

**1. Selecione a área** — do jeito que preferir:

| Forma | Como |
|---|---|
| `/ibmine wand` | um machado de ouro: clique esquerdo — canto 1, clique direito — canto 2 |
| WorldEdit `//wand` | a seleção dele é usada sozinha |
| `/ibmine pos1` / `pos2` | o bloco para o qual você está olhando |

**2. Crie a mina** (a primeira palavra depois de `create` é o nome dela):

```text
/ibmine create hub                      # mistura padrão de mines.default-blocks
/ibmine create iron iron_ore            # só ferro
/ibmine create ores iron_ore gold_ore   # metade e metade
/ibmine create mix stone:70 iron_ore:30 # proporções próprias
/ibmine create rubies modid:ruby_ore    # minérios de mods também funcionam
/ibmine create hub copy                 # modo cópia — uma mina construída à mão
```

**3. Configure a renovação:**

```text
/ibmine interval hub 15        # a cada 15 minutos (0 = sem timer)
/ibmine percent hub 70         # ou quando 70% for minerado
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Modo cópia** — construa a mina à mão (quaisquer blocos, mods também), selecione e rode `/ibmine create hub copy`. Cada renovação restaura a mesma imagem. Mudou o design? Reconstrua e `/ibmine copy hub`. O ar dentro de uma mina cópia continua ar e não conta como bloco.

- A mina se enche logo ao ser criada; jogadores dentro são levados para cima antes de cada renovação.
- **Coleta automática:** os drops vão direto para o inventário de quem quebrou o bloco — ninguém por perto pode pegá-los; o que não cabe fica no chão só para ele.
- Placeholders: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Coloque uma [placa](#signs) `[SellAll]` ao lado da mina — um clique vende o minério.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Mina mista · mina de um único bloco</sub>
</p>

→ [Configurações: ganhos e minas](CONFIG.pt.md#earnings-and-mines)

<a id="sell"></a>
### /sell e /worth

`/sell hand|all|<item>`, `/worth [item]` — vender itens ao servidor. Desligado por padrão.

- Preços em `prices.yml`: preços gerais e preços próprios de cada mapa (`0` — não é comprado nesse mapa).
- Itens com nome ou encantados não são comprados; `daily-limit` limita o dinheiro por dia.
- **Preços flutuantes** (desligados por padrão): cada `step` itens vendidos baixa o preço em `drop-percent`, nunca abaixo de `min-percent`; os preços se recuperam a cada hora.
- **Cada mapa tem seu próprio preço flutuante** (1.4.0, `floating.per-map: true`): trigo vendido na Anarquia fica mais barato só na Anarquia. Um [evento econômico](#economy-events) pode subir os preços do `/sell` (`sell-multiplier`).

<a id="referrals"></a>
### Indicações e códigos promocionais

- **Indicações:** um jogador novo digita `/referral <quem_convidou>` na primeira hora. Depois de 2 horas de jogo, os dois recebem uma recompensa e seus comandos rodam. Contas do mesmo IP não podem se convidar.
- **Códigos promocionais** (desligados por padrão): `/promo START2027` — valor, usos, por jogador, validade, permissão, comandos. → [Configurações](CONFIG.pt.md#more-features)

<a id="top-rewards"></a>
### Prêmios do top da semana e do mês

A cada 7 dias os três jogadores que mais **ganharam** num mapa recebem 5000 / 3000 / 1000; a cada 30 dias, 15000 / 9000 / 3000. Separadamente em cada mapa.

- **Ganho** = vendas, mobs e minério, recompensa diária, recompensas, loteria, recompensas por cabeça, juros, indicações. Pagamentos de jogadores não contam, então não dá para comprar uma posição. `by: balance` ordena pelo dinheiro no fim do período.
- Os prêmios saem **do tesouro** — se faltar, o prêmio diminui. Recarregue: `/treasury add 20000 dollars anarchy`.
- Mais posições: `rewards: [10000, 5000, 3000, 1000, 500]`; um prêmio diário: `day: {days: 1, rewards: [500]}`; comandos por posição dão cargos ou itens.
- `/toprewards` — períodos, prêmios e tempo restante; `/toprewards payout week` paga agora (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Exemplo: top-rewards</b></summary>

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
      commands:            # uma lista por posição: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Proteções por bloco

> Requer **WorldGuard 7**. Comandos: `/privat`, `/phome`.

Um jogador coloca um bloco de proteção e surge em volta uma região do WorldGuard com ele como dono (prioridade 10). Cada mapa em `private-blocks.maps` tem suas próprias configurações e mundos; em outros lugares o bloco é um bloco comum.

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Proteções de todos os tipos: dono, tamanho, durabilidade em corações, estado anti-raid, número</sub></p>

### Anarquia e sobrevivência

| | Anarquia | Sobrevivência |
|---|---|---|
| Tamanho | um cubo: 5×5×5 ... 31×31×31 | toda a altura do mundo |
| Explosões | a TNT quebra blocos dentro (raids) | nada quebra dentro |
| Durabilidade | corações, cada explosão próxima tira 1 | nenhuma — as proteções são permanentes |
| Alerta de raid, escudo, proteção oculta | ligados | desligados |
| Flags do WorldGuard | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Cada extra (`shield`, `hide`, `effects`, durabilidade) liga ou desliga por mapa.

### Tamanho e altura

O bloco é o centro. `size` é a largura e o comprimento: o bloco mais `(size − 1) / 2` blocos para cada lado. `height` funciona igual para cima e para baixo:

| Tipo | `size` | `height` | Abaixo + bloco + acima | Região |
|---|---|---|---|---|
| ferro | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| ouro | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| diamante | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| esmeralda | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| netherite | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

`height: 0` — da bedrock até o céu (sobrevivência). Adicione seus próprios tipos de bloco com tamanhos e preços. Um tamanho novo vale para proteções novas.

### Colocar e jogar

- **Agachado** — coloca um bloco comum. Dentro da sua própria proteção o bloco é sempre comum (para construir). `/privat toggle` — proteções desligadas para você.
- Uma proteção nunca se sobrepõe a outras nem a regiões com prioridade 10+ (dê ao spawn e ao hub 10 ou mais). Ela cabe em zonas de prioridade menor.
- **Clique no bloco** — o menu da proteção (formulários no Bedrock).
- **Mensagem de entrada e saída** das suas proteções — no chat ou na barra de ação.

### Durabilidade e raids (anarquia)

- Uma explosão de `damaged-by` dentro de `damage-radius` (4) do bloco tira 1. Em zero o bloco some (sem drop) e a região é removida.
- O bloco em si nunca é quebrado pela explosão, pistões, withers ou endermen.
- Um acerto inicia um **raid** de 2 minutos: dono e membros recebem título, som e uma mensagem com coordenadas; até acabar, não dá para remover, consertar nem ligar o escudo.
- `/privat repair` e `/privat upgrade` — por dinheiro, para o tesouro.

### Escudo, proteções ocultas, efeitos

| Comando | O que dá |
|---|---|
| `/privat shield 6` | escudo anti-raid: por 6 horas as explosões não fazem nada (pago, com espera entre escudos) |
| `/privat hide` | proteção oculta: só os membros veem o holograma e as informações (por rubis) |
| `/privat effects` | invisibilidade, resistência (rubis), pressa, velocidade, regeneração, visão noturna (dinheiro) — por 1 hora dentro da proteção |
| `/privat add\|remove <jogador>` | membros |
| `/phome [n]` · `/privat sethome` | teleporte para sua proteção (5 s parado) |
| `/privat shop` | comprar blocos de proteção, por exemplo no hub da anarquia |
| `/privat give <jogador> <tipo>` | admin: dar blocos de proteção |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · menu da proteção · escudo anti-raid · mensagem de entrada e saída</sub></p>

### Linhas do holograma

`hologram.lines` por mapa: `type, owner, size, durability, shield, id`. Durabilidade e escudo só aparecem onde o mapa os tem. Sem `lines` — automático.

<a id="privat-cleanup"></a>
### Limpeza de proteções de jogadores inativos (1.4.4)

O mapa é grande e as proteções de jogadores que sumiram há muito ocupam espaço. O admin não precisa procurar os blocos — um comando encontra todos.

```text
/privat cleanup                 # proteções de jogadores ausentes há 180+ dias (meio ano) — só uma lista
/privat cleanup 90              # ausentes há 90+ dias — uma lista
/privat cleanup 365 survival    # ausentes há um ano+, só no Survival — uma lista
/privat cleanup 180 confirm     # remover de verdade
```

- **Primeiro uma lista, depois a remoção.** Sem `confirm` nada é removido: dá para ver quantas proteções, de quem, onde (mundo e coordenadas) e há quantos dias o dono sumiu. Clique no comando no fim da lista para remover.
- **O que é removido:** o bloco, sua região do WorldGuard e o registro — mesmo em chunks não carregados. Jogadores online e os que o servidor nunca viu não são tocados.
- **Relatório:** cada proteção removida vai para `plugins/IBEconomy/cleanup/privates.log`.
- **Limpeza automática** — desligada por padrão. `private-blocks.cleanup.auto: true` — uma vez por dia são removidas as proteções de jogadores ausentes há `auto-days` dias (365 = um ano).
- Permissão: `ibeconomy.privat.admin`.

```yaml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup sem dias = 180
    auto: false          # true — limpeza automática uma vez por dia
    auto-days: 365       # automática: proteções de jogadores ausentes há um ano
```

→ [Todas as configurações de proteções](CONFIG.pt.md#block-privates)

---

<a id="region-shop"></a>
## 7. Loja de regiões

> Requer **WorldGuard 7** (WorldEdit para selecionar).

Venda ou alugue regiões prontas (casas) pelo dinheiro do mapa delas:

```text
//wand                                    (selecione a casa)
/rg define house1
/realty add house1 sale 50000             # venda definitiva
/realty add house2 rent 5000 7            # aluguel: 5000 por 7 dias
/realty add house3 sale 300 rubies        # outra moeda
```

| Quem | Comandos |
|---|---|
| Jogadores | `/realty` — menu (verde — à venda, amarelo — para alugar, verde-limão — sua); `/realty list`; `buy\|rent\|extend <região>`; `my`, `info`, `tp`, `sell` |
| Admins | `/realty free <região>` — despejar; `/realty remove <região>` — tirar do mercado |

- O comprador vira o único dono no WorldGuard; a proteção normal do WG funciona.
- O aluguel termina sozinho; `warn-hours` antes chega um aviso. O dinheiro de vendas e aluguéis vai para o tesouro.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>Menu /realty · /realty list e info</sub>
</p>


<a id="realty-cleanup"></a>
### Casas de donos inativos (1.4.4)

Uma casa comprada é do dono para sempre. Mas se o dono não entra há meio ano ou mais, o admin pode retomá-la e colocá-la à venda de novo — o dono recebe parte do preço de volta.

```text
/realty cleanup                 # casas compradas de donos ausentes há 180+ dias — só uma lista
/realty cleanup 365             # ausentes há um ano+ — uma lista
/realty cleanup 200 virus       # 200+ dias, só no Virus — uma lista
/realty cleanup 180 confirm     # retomar de verdade
/realty cleanup 90              # recusado: no mínimo min-days (180)
```

- **Não menos de meio ano.** O comando recusa menos de `min-days` (180) dias.
- **Primeiro uma lista, depois a retomada.** Sem `confirm` dá para ver a região, o dono, os dias ausente e o reembolso.
- **O que acontece:** a casa volta à venda pelo seu preço, o dono deixa de ser dono da região do WorldGuard e **`refund-percent` % do preço (75 por padrão)** vai para o saldo dele no mapa da casa. `refund-percent: 50`, `40`, `0` — qualquer número.
- **Casas alugadas não são tocadas** — o aluguel termina sozinho.
- **Relatório:** `plugins/IBEconomy/cleanup/realty.log`.
- **Limpeza automática** — desligada por padrão. `realty.cleanup.auto: true` — uma vez por dia são retomadas as casas de donos ausentes há `auto-days` dias (365 = um ano).
- Permissão: `ibeconomy.realty.admin`.

```yaml
realty:
  cleanup:
    command-days: 180    # /realty cleanup sem dias = 180
    min-days: 180        # menos não pode
    refund-percent: 75   # quanto % do preço o dono recebe de volta (0 — nada)
    auto: false          # true — limpeza automática uma vez por dia
    auto-days: 365       # automática: casas de donos ausentes há um ano
```

---

<a id="treasury-and-taxes"></a>
## 8. Tesouro e impostos

<a id="treasury"></a>
### Tesouro

Impostos, taxas e perdas vão para o tesouro em vez de sumir. Dele se pagam prêmios e empréstimos.

| Comando | O que faz |
|---|---|
| `/treasury` | dinheiro do tesouro em cada mapa |
| `/treasury give <jogador> <valor>` | pagar um prêmio (admin) |
| `/treasury take <valor>` | retirar dinheiro (admin) |
| `/treasury add <valor> [moeda] [mapa]` | colocar dinheiro (admin) |

`collect.<fonte>: false` — esse dinheiro simplesmente sai da economia. → [Configurações](CONFIG.pt.md#treasury-and-taxes)

<a id="taxes"></a>
### Impostos

| Imposto | Como funciona | Padrão |
|---|---|---|
| **Sobre renda** | uma porcentagem de ganhos escolhidos (mobs, minério, vendas...) | desligado |
| **Sobre riqueza** | uma porcentagem da parte acima de um limite (1 000 000 a 0.5% → saldo de 3 000 000 paga 10 000) | desligado |
| **Por inatividade** | quem não entra há 60 dias perde 5% por dia, nunca abaixo de 1000 | desligado |
| **Sobre transferências** | por moeda, `pay.tax-percent` | 0% |

Isenção: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Perda de dinheiro ao morrer

Desligada por padrão, só nos mapas indicados (anarquia!). O jogador perde `percent` da carteira: para o **assassino**, como **cédula** no chão, para o **tesouro** ou para ninguém. Não perdem: `ibeconomy.deathloss.exempt` e quem tem seguro.

---

<a id="games-and-community"></a>
## 9. Jogos e comunidade

<a id="bounties"></a>
### Recompensas por cabeça

`/bounty set <jogador> <valor>` — quem matar o alvo leva a recompensa. Uma taxa vai para o tesouro; recompensas não resgatadas voltam a quem as colocou depois de 7 dias. `/bounty list` — um menu.

<a id="lottery"></a>
### Loteria e cara ou coroa

- **Loteria** — `/lottery buy [quantidade]`, um sorteio a cada 24 horas, um prêmio por mapa, uma parte para o tesouro. Menos de 2 jogadores — o prêmio acumula.
- **Cara ou coroa** — desde a 1.3.3 está no [cassino](#casino): um quadro de apostas, desafios e ainda jackpot, crash, roleta e mais.

<a id="server-goals"></a>
### Metas do servidor

Os jogadores contribuem juntos: `/goal` mostra barras de progresso, `/goal give fountain 500` contribui. Ao atingir a meta, todos recebem uma mensagem e seus comandos rodam.

```text
/goal create fountain 100000 &bFonte no spawn
/goal addcmd fountain broadcast A fonte foi construída! Obrigado!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Lojas e doações

<a id="donation-shop"></a>
### Loja de doações

`/donateshop` — um menu de `shop.yml`. Cada item: slot, ícone, nome, descrição (`%price%`), preço, moeda, comandos de console (`%player%`, `%uuid%`), permissão e `once` (uma compra por jogador). Textos no idioma do jogador: `{t:chave}` — uma linha de `lang/*.yml`, `{key:<modelo>}` — o nome da chave dessa caixa. As chaves de caixas na loja são físicas (`... 1 item`).

**Uma loja por mapa (1.3.4).** `shops:` no `shop.yml` guarda uma loja por mapa: `shops.hub` — só cargos (VIP, VIP+, Premium, Deluxe, Legend, Ultra por rubis, entregues na hora), `shops.default` — chaves e kits para todo mapa sem seção própria, com o nome do mapa no título; adicione `shops.virus:` etc. para um mapa próprio. O dinheiro é cobrado no mapa da loja. `/donateshop virus`, um botão `shop:virus` ou `/ibholo create shop virus` abrem a loja do Virus de qualquer lugar; o que for comprado no hub para outro mapa espera o jogador entrar nele (`delivery: map`, cargos — `delivery: now`). `donation-shop.disabled-maps: [hub]` — ali `shops.default` não abre. Um `shop.yml` antigo (só `items`) é convertido sozinho ao iniciar: seus itens vão para `shops.default`, a loja do hub é adicionada e o arquivo antigo fica como `shop-old.yml`.

**Lojas próprias, itens por cargo e descontos (1.3.5).** Além das lojas de mapa, `shops:` aceita lojas com qualquer nome: `shops.vip:` com `map: anarchy` é uma segunda loja no Anarchy (sem `map:` — o mapa onde o jogador está). Abre com `/donateshop vip`, um botão ou NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, do Citizens `ibe open %player% shop:vip`) ou um holograma `/ibholo create shop vip`. O Tab sugere só as lojas que o jogador pode abrir.
- `permission` / `permission-name` na loja — quem pode abri-la; os outros veem «Esta loja é só para VIP».
- `permission` / `permission-name` num item — o item aparece com «🔒 Só para Legend» na descrição e não pode ser comprado. `hide-locked: true` na loja esconde esses itens (desligado por padrão).
- `owned-permission: "group.vip"` — quem já tem vê «✔ Você já tem» e não paga duas vezes (os cargos do hub usam).
- `once: true` — após a compra o item mostra «✔ Comprado».
- `discounts: {"group.vip": 5, "group.legend": 15}` na loja ou no item — vale o maior desconto do jogador, o preço antigo aparece riscado. No hub é um desconto no próximo cargo.
O novo `shop.yml` traz exemplos: `vip` (só VIP, com um item só para Legend), `legend` (itens de uma vez), `mixed` (para todos, itens para VIP, Premium, Legend, descontos por cargo). Os exemplos são adicionados sozinhos uma vez também a um `shop.yml` existente (`vip` e `mixed` em `anarchy`, `legend` em `survival` — troque `map:` pelos seus mapas ou remova); suas lojas ficam, exemplos apagados não voltam. A loja do hub também recebe uma vez o desconto no próximo cargo e «Você já tem», se vende os cargos padrão; seus preços ficam.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Loja de cargos: um item para cada cargo</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Modelos de holograma shop-vip, shop-legend e shop-mixed</sub></p>

**Sua própria loja em 4 passos (1.3.6).**
1. No `shop.yml` copie qualquer loja com nome (por exemplo `mixed`) dentro de `shops:` e dê seu nome, por exemplo `prizes:`; defina `map:`, `title: "&aPrêmios · %map%"` e seus itens.
2. `/ibe reload` — o plugin cria sozinho o modelo de holograma `shop-prizes` no `holograms-templates.yml` (o título vem da loja, o clique a abre). Mude ali cores, ícone e linhas como em qualquer modelo.
3. Coloque: `/ibholo create shop-prizes`.
4. Uma loja sem seu próprio `map:` abre no mapa onde o jogador está. Para vendê-la do hub para um mapa escolhido, adicione o mapa: `/ibholo create shop-prizes anarchy` — o holograma mostra a Anarquia e abre a loja com dinheiro da Anarquia (o comprado é entregue na Anarquia). O mesmo com `/donateshop prizes anarchy` ou um botão `shop:prizes:anarchy`.
4. Ou ligue a loja de outro jeito: botão `/ibholo create button shop:prizes` (mostra «Prêmios»), NPC `/ibtrader set <id> action shop:prizes`, Citizens e outros plugins de NPC — comando de console `ibe open %player% shop:prizes`, ou `/donateshop prizes`.
O modelo é criado uma vez: apagado, não volta (lista `shop-templates-made` no fim do `holograms-templates.yml`; tire o nome para criar de novo).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Loja de doações · empréstimos</sub></p>

**Promoções (1.4.0).** Num item de `shop.yml`:

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — promoção até essa hora (sem `until` — sempre); a descrição mostra "Promoção -30% (termina em …)".
- `stock: 100` — só 100 unidades para o servidor todo; a descrição mostra "Restam: 37/100", depois "Esgotado".

Numa loja: `daily-deal: {percent: 20}` — todo dia um item da loja (o mesmo para todos) é a **oferta do dia** com 20% de desconto.

O jogador recebe o maior entre: desconto do cargo, promoção, oferta do dia, `shop-discount` de um [evento econômico](#economy-events).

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
### Recarga pelo site

Sua loja (Tebex, EasyDonate, site próprio) vende só a moeda de doação; cargos e kits são comprados no jogo em `/donateshop`. Defina o comando de console:

```text
ibtopup {player} {amount} {payment_id}
```

- Só o console ou RCON podem executá-lo; ninguém tem `ibeconomy.topup`, nem os OPs.
- O mesmo id de pagamento **nunca é entregue duas vezes**.
- `bonus: {1000: 10, 5000: 20}` — +10% a partir de 1000, +20% a partir de 5000.
- Alternativa: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Pagamentos recorrentes

A cada `every-days` dias, jogadores com `permission` (vazio — todos) pagam `amount` + `per-unit` × um número de um placeholder — por exemplo um **imposto por cada proteção de bloco** (`%ibeco_privat_count%`, funciona sem PlaceholderAPI) ou uma taxa VIP. Nada a pagar (0 proteções) — nada é cobrado e não há mensagem. Sem dinheiro suficiente — o jogador recebe uma mensagem no seu idioma, os comandos `on-fail` rodam (por exemplo tirar um rank) e tenta-se de novo após `retry-hours`. `name: "{t:sub-name-privat-tax}"` — o nome do lang no idioma do jogador («Imposto de proteção»), ou o seu próprio. `/subscriptions` mostra o que será cobrado. Proteções são compradas para sempre — é um imposto opcional, desligado por padrão.

<details>
<summary><b>Exemplo: imposto sobre proteções de bloco</b></summary>

```yaml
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
50$ por semana por cada proteção de bloco do jogador; sem proteções — nada a pagar.
</details>

**1.4.3: qual mapa paga.** No hub (`no-income-maps`) nada é cobrado e não aparece «não pago» — o pagamento espera o jogador entrar num mapa. `maps: [survival]` — sempre cobrar do saldo de Survival, esteja o jogador onde estiver. Com dois mapas (`maps: [survival, anarchy]`) a cobrança continua única: do mapa onde o jogador está, senão do primeiro. Proteções diferentes em mapas diferentes com preços diferentes — crie dois pagamentos, cada um com seu mapa:

<details>
<summary><b>Exemplo: imposto diferente em dois mapas</b></summary>

```yaml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Imposto de proteção (Survival)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Imposto de proteção (Anarchy)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
A cada 7 dias são cobrados 100$ do saldo de Survival e 50$ do de Anarchy, separadamente.
</details>

---

<a id="tops-and-screens"></a>
## 11. Top, hologramas e telas

<a id="top"></a>
### Top

`/baltop [moeda] [mapa]` — um menu com cabeças (ou `text` no chat). Os melhores da semana e do dia estão nos [hologramas](#holograms).

> [!TIP]
> **Esconder admins do top:** dê `ibeconomy.top.exempt` — eles somem de `/baltop`, dos placeholders e do painel web; o dinheiro deles não é tocado. `*` inclui essa permissão, então um dono com `*` a define como `false` explicitamente para continuar no top.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Hologramas

Integrados (TextDisplay, sem plugin de hologramas), quantos quiser, em qualquer mapa. Fique no lugar desejado e escolha um modelo.

<a id="hologram-templates"></a>
**Modelos** — `/ibholo templates` mostra todos:

| Modelo | Mostra | Exemplo |
|---|---|---|
| `top` · `week` · `day` | os mais ricos · quem mais ganhou na semana · no dia | `/ibholo create top` |
| `tops` | alterna entre os três a cada 8 segundos | `/ibholo create tops anarchy` |
| `mine` | minério restante com barra, cronômetro de recarga | `/ibholo create mine hub` |
| `goal` | uma meta do servidor: barra, arrecadado, restante | `/ibholo create goal fountain` |
| `lottery` | prêmio e cronômetro do sorteio; clique — comprar bilhete | `/ibholo create lottery` |
| `casino` | top 3 vencedores: sem mapa — todos os mapas, com mapa — esse mapa (`/ibholo create casino virus`); clique — menu do cassino | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | jogos do cassino: apostas, pote, multiplicador, timer do giro ([mais](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | a loja de doações; com mapa — a loja desse mapa de qualquer lugar (o hub também), clique — abrir | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | as lojas de exemplo do `shop.yml` em suas cores: VIP dourada, Legend roxa, para todos azul; clique — essa loja (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | prêmios da semana e do mês, tempo até o pagamento | `/ibholo create toprewards` |
| `halloffame` | top 3 da última temporada | `/ibholo create halloffame anarchy` |
| `bounties` | as 5 maiores recompensas | `/ibholo create bounties` |
| `treasury` · `economy` | o tesouro · todo o dinheiro, o mais rico, ganho hoje | `/ibholo create economy` |
| `exchange` · `realty` | taxas de câmbio · casas à venda | `/ibholo create realty` |
| `event` | uma contagem regressiva, depois «Começou!» | `/ibholo create event 2026-12-31 20:00 Ano Novo` |
| `info` | suas próprias linhas: regras, novidades | `/ibholo create rules info Regras` |
| `custom` | holograma próprio: só seu título e suas linhas, quaisquer cores, animações e fundos | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | placas prontas sobre portais: Sobrevivência verde · Anarquia vermelha, textos em todos os idiomas | `/ibholo create surv world-survival` |
| `world-hub` | placa **pessoal** do hub: saudação, jogadores online no total e por mapa | `/ibholo create hubinfo world-hub` |
| `balance` · `daily` · `welcome` | **pessoais**: cada um vê seu dinheiro, sua sequência, seu nick | `/ibholo create balance` |
| `button` | um botão que abre um menu | `/ibholo create button shop` |

Todos os botões usam este modelo; o texto vem da ação (`casino:jackpot` → «Jackpot», `shop:prizes` → o nome da loja), o ícone é escolhido sozinho (`icon: auto`). Mude `button` no `holograms-templates.yml` e todos mudam; para um botão com outro estilo copie `button` com outro nome (`button-gold`, `needs: action`) e coloque com `/ibholo create button-gold casino:jackpot`.

Exemplo — um botão dourado: adicione isto em `templates:` no `holograms-templates.yml`, `/ibe reload`, depois `/ibholo create button-gold casino:jackpot` (ou qualquer outra ação).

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

**Seu próprio texto em qualquer holograma (1.3.6).** Sem mexer no modelo:
- `/ibholo text <nome> title <texto>` — substitui a primeira linha (funcionam as cores `&6`, `&#FFD700` e `{anim:...}`), ex. `/ibholo text button-12 title &6&lCaixa lendária &7· Anarchy`; `/ibholo text <nome> title` sem texto — volta à linha do modelo.
- `/ibholo text <nome> add <texto>` — uma linha abaixo do título; `set <n> <texto>`, `remove <n>`, `clear` — mudar ou remover.
Botões de uma caixa ou jogo para um mapa adicionam o mapa sozinhos: `case:legendary:anarchy` → «Caixa lendária · Anarchy».

- Nome próprio primeiro: `/ibholo create spawn_top top dollars survival`. Um top pode mostrar qualquer mapa — até o top da Anarquia no hub.
- Hora do evento: `2026-12-31 20:00`, `20:00` (a próxima), `+2h30m`, `+1d`.
- Linhas do quadro: `/ibholo text rules add &fSem griefing`, depois `set 2 <texto>`, `remove 2`, `clear`, `title <texto>`. Cores e qualquer placeholder funcionam.
- Alterar um: `/ibholo set <nome> map|currency|size|template|arg|time <valor>`; também `move <nome>`, `delete <nome>`, `list`, `refresh`. Nome ocupado não atrapalha: o novo holograma recebe um livre (`top-3`), então os mesmos hologramas e botões podem ficar em quantos lugares e mapas quiser.

<a id="hologram-look"></a>
**Aparência e animações**

Cada modelo tem um título em degradê, uma linha separadora, um item girando no topo, um fundo e um tamanho. Animações: `shimmer` (um brilho percorre o texto), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (máquina de escrever), `scroll`; `tops` vira páginas, os cronômetros andam a cada segundo, o item gira (`spin`), sobe e desce (`bob`) ou balança (`swing`).

```text
/ibholo set mine-1 animation off            # este holograma sem animações
/ibholo set mine-1 scale 1.5                # maior
/ibholo set mine-1 background #B0000000     # ou none / default
/ibholo set mine-1 icon DIAMOND             # ou none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # linhas mais largas
/ibholo set mine-1 box-width 300          # fundo fixo de 300 px: o texto quebra a linha, o fundo não pula
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # altura fixa em linhas e margem interna
/ibholo set mine-1 icon-offset 0.3        # ícone mais alto (-0.3 — mais baixo)
/ibholo set mine-1 scale default            # voltar ao modelo
```

**Hologramas próprios e fundos (1.4.1).** Sem CMI nem DecentHolograms:

```text
/ibholo create old custom                               # um holograma vazio para o seu texto
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # quantas linhas quiser
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # jogadores na Sobrevivência
/ibholo text old add &7Online: &a%ibeco_online%           # jogadores online no total
/ibholo set old background #A0202020                     # cor (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — um fundo, lines — uma faixa por linha, none — sem fundo
/ibholo set old line-spacing 0.2                         # o espaço entre faixas (modo lines), em partes de linha
/ibholo set old padding-top 0.5                          # aceita frações: 0.3, 0.5, 1.5 (padding-bottom também)
```

`world-survival`, `world-anarchy` e `world-hub` são placas prontas sobre portais: título animado, fundo colorido, textos no idioma do servidor. `world-hub` é pessoal: cumprimenta cada jogador pelo nome e mostra quem está online no total e em cada mapa (`%ibeco_online_maps%`). Copie qualquer uma em `holograms-templates.yml` com seu próprio nome para o seu mundo. No modo `lines` cada linha é uma faixa separada; hologramas pessoais sempre usam um fundo.

**Várias linhas de uma vez e um holograma fixo (1.4.2).** `/ibholo text virus add &fExplore um mundo novo!\n&eTrens • Barcos • Transporte\n&aSuas aventuras começam aqui!` adiciona três linhas num comando (`\n` entre elas). Vários ajustes num comando: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Uma mensagem de chat cabe 256 caracteres — divida uma lista longa em dois comandos. Por padrão o holograma vira para cada jogador; `/ibholo set <nome> facing fixed` congela-o de frente para onde você está (fique na frente e digite o comando), `facing north|south|east|west` ou graus — pelos pontos cardeais, `facing vertical` — vira só para os lados, `facing player` — volta a seguir.

Todas as animações desligadas: `holograms.animations: false`. Textos, cores, ícones e seus próprios modelos estão em `holograms-templates.yml` — cada linha pode usar `{anim:…}`, `{bar:…}`, `{if:…}` e `%placeholders%`; o arquivo explica tudo.

<a id="personal-holograms"></a>
**Hologramas pessoais**

`balance`, `daily`, `welcome` e qualquer modelo com `personal: true` mostram a cada jogador os próprios números: um holograma, e cada um vê seu saldo, sua sequência e seu nick. Qualquer placeholder de jogador funciona, inclusive os do PlaceholderAPI de outros plugins.

<a id="hologram-buttons"></a>
**Hologramas clicáveis e botões**

Clique direito abre um menu: o holograma `top` abre o top, `lottery` — um bilhete, `daily` — a recompensa. Qualquer holograma: `/ibholo set <nome> click <ação>`; um botão separado: `/ibholo create button <ação>`. Um top abre o top do mapa que mostra (o top da Anarquia no hub abre o top da Anarquia). Cliques em câmbio, meta, loteria, seguro e recompensas também enviam botões no chat que colocam o comando na linha do chat — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —; o jogador completa e aperta Enter.

Ações: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<comando do jogador>`, `console:<comando de console com %player%>`. As mesmas ações abrem menus a partir de NPCs de outros plugins: `ibe open %player% <ação>`.

> [!NOTE]
> Jogadores Bedrock (Geyser) talvez não consigam clicar em hologramas — coloque um [comerciante](#traders) ao lado como alternativa.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Modelos de hologramas: saldo pessoal, economia, evento, câmbio, meta, hall da fama, quadro, loteria, mina, imóveis, tops, tesouro, boas-vindas</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Botões: convidar amigo, vender tudo, loja de doações, seguro, enviar dinheiro, blocos de proteção, recompensas, histórico, contas compartilhadas, banco</sub></p>

<a id="join-greeting"></a>
### Boas-vindas ao entrar

Ao entrar (com AuthMe, depois do `/login`) o jogador vê sua cabeça desenhada com blocos e ao lado: dinheiro em cada mapa, moedas globais, banco, posição no top, um empréstimo em aberto, a recompensa do dia e botões **[Banco] [Diária] [Histórico]**. `/ibe welcome [jogador]` mostra sem reconectar.

> [!NOTE]
> **Usa CMI?** Mantenha só uma boas-vindas. A nossa: `Motd: none` no `config.yml` do CMI e `/cmi reload`. A do CMI: `join-message.enabled: false` e `%ibeco_balances%` no `welcomeMessage` do CMI.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Boas-vindas ao entrar</sub></p>

<a id="public-top"></a>
### Top público e notificações

- **Top público** — `http://<ip-do-servidor>:8156/` para jogadores: top de todos os tempos, da semana e do dia, abas de moedas e mapas, cabeças. Sem login, só nomes e valores.
- **Notificações** — `+500$` acima da barra de itens e um som quando chega dinheiro.
- **NPCs e botões** — `ibe open %player% bank|top|shop|daily` como comando de console do Citizens, FancyNpcs ou DecentHolograms.

<a id="bedrock"></a>
### Menus para Bedrock

Com Geyser + Floodgate, jogadores no celular e console veem cada menu — banco, `/pay`, top, histórico, lojas, `/realty`, proteções, menu de admin — como um formulário com botões. Nada a configurar.

<a id="placeholders"></a>
### Placeholders

A lista completa está no [README](README.pt.md#placeholders). Regras para todos:

- Qualquer placeholder de dinheiro aceita `_formatted` ou `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<moeda>` — `dollars`, `rubies`; `<mapa>` — `survival_group`, `survival` ou um mundo; `<n>` — uma posição do top.
- `%ibeco_balances%` — o dinheiro de todos os mapas numa linha: `Sobrevivência: $12,450 · Anarquia: $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Jogadores online: total · cada mapa numa linha (sem `no-income-maps`) · num mapa.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Placeholders num placar</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Proteção e ferramentas de admin

<a id="alt-protection"></a>
### Anti-contas alternativas e anomalias

- **Limite de tempo de jogo** — um jogador novo só pode dar dinheiro depois de `pay.min-playtime-minutes` (60) de jogo. Contas alternativas não conseguem juntar o dinheiro inicial numa conta principal.
- **Mesmo IP** — pagamentos, trocas, empréstimos e indicações entre contas do mesmo IP avisam os admins (`mode: notify`) ou são recusados (`block`). Isenção: `ibeconomy.alts.bypass`.
- **Anomalias** — se alguém recebe mais que o limite em 10 minutos, dispara um alerta; `freeze: true` congela até `/ibe unfreeze`.
- Tudo é gravado em `admin-actions.log`.

<a id="undo-and-stats"></a>
### Desfazer e estatísticas

- `/eco history <jogador>` mostra `#id` em cada linha — clique ou `/eco undo <id>` desfaz (um pagamento volta ao remetente).
- `/eco stats 7` — dinheiro criado e removido por tipo; o painel web tem gráficos por dia, semana, mês e semestre.
- `/ibe menu` — menu de admin: jogadores, saldos, histórico, dar e tirar com um clique.
  - O valor por clique é `admin-menu.step` (100 por padrão): clique esquerdo — dar, clique direito — tirar, com Shift — ×10.
  - Botão **Mapa** (canto inferior direito, 1.4.4): em qual mapa os dólares e outro dinheiro por mapa são dados e tirados. Clique esquerdo — próximo mapa, clique direito — anterior; a descrição marca o escolhido. Os saldos do menu são desse mapa.
  - O hub (`no-income-maps`) nunca é oferecido: se o jogador está no hub, o primeiro mapa com dinheiro é escolhido. Rubis e outras moedas globais são iguais em todos os mapas.
  - Exemplo: o jogador está no hub e precisa de 1000$ no Anarchy → `/ibe menu` → a cabeça dele → **Mapa** até «Anarchy» → Shift + clique esquerdo nos dólares.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — clique para desfazer · /ibe menu</sub>
</p>

<a id="backups"></a>
### Backups

Os saldos são salvos em `backups/*.csv` a cada 24 horas (os últimos 7 ficam) e antes de cada wipe de mapa.

| Comando | O que faz |
|---|---|
| `/ibe backup` | fazer um backup agora |
| `/ibe backups` | lista de backups |
| `/ibe restore <arquivo>` | restaurar — o estado atual é salvo antes; confirme com `/ibe confirm` |

Um backup contém os saldos. O resto (proteções, minas, histórico) fica em `data.db` — para reverter tudo, pare o servidor e substitua `data.db`.

<a id="update-check"></a>
### Verificação de atualizações

10 segundos após iniciar e depois a cada hora, o plugin procura uma versão nova (Spigot, depois GitHub). Os admins recebem ao entrar uma mensagem com botão **[Baixar]**. `/ibe update` verifica agora. Nada é instalado sozinho.

---

<a id="discord-and-web"></a>
## 13. Discord e painel web

**Webhook do Discord** — pagamentos grandes, ações de admin, compras, recompensas por cabeça e vencedores da loteria vão para um canal. Configurações do canal → Integrações → Webhooks → copiar URL → `discord.webhook-url`. Não precisa de bot.

**Bot do Discord** (requer DiscordSRV) — `!balance`, `!balance <jogador>`, `!top`, `!top <moeda> <mapa>`. Use um canal separado.

**Painel web** — `web-panel.enabled: true`, reinicie, o token fica em `web-token.txt`, abra `http://<servidor>:8765/`. Só leitura: totais, top, busca de jogador, histórico, gráficos. Para acesso pela internet, coloque HTTPS na frente ou `bind: 127.0.0.1` com um túnel SSH.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Webhook do Discord · !balance e !top via DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Idiomas, comandos, API

- **Idiomas:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. Com `use-player-language: true` cada jogador vê o idioma do seu cliente. Todos os textos estão em `lang/*.yml`.
- **Comandos próprios:** qualquer comando pode ser renomeado, desligado ou ganhar apelidos — seção `commands` ou `command` / `aliases` na seção de uma função. → [Nomes dos comandos](CONFIG.pt.md#command-names)
- **Para desenvolvedores:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Eventos: `IBTransactionEvent` (cancelável) e `IBBalanceChangeEvent`.


<a id="template-texts"></a>
### Textos dos modelos e chaves `{t:…}`

Os modelos de hologramas, comerciantes e caixas mostram textos por chaves como `{t:ht-top-title}`. Uma chave é uma linha de `lang/<idioma>.yml` no idioma do servidor (`language`; hologramas pessoais — no idioma do jogador), então trocar o idioma traduz tudo de uma vez. Nos arquivos de modelos, cada chave tem uma dica com seu texto: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Chaves | Onde |
|---|---|
| `ht-*` | hologramas (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | nomes dos comerciantes, subtítulos e a linha "clique" (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | nomes das caixas, raridades, totens mágicos (`cases-templates.yml`) |

- **Mudar em todo lugar:** procure a chave em `plugins/IBEconomy/lang/<idioma>.yml`, edite o texto, `/ibe reload`. Todos os hologramas, comerciantes e caixas com essa chave mudam.
- **Mudar em um só lugar:** escreva seu próprio texto no modelo em vez da chave, por exemplo `name: "&e&lMinerador Zé"`. Um texto próprio é igual em qualquer idioma.
- Atualizações nunca sobrescrevem seus textos: o plugin só adiciona chaves novas que faltam.

---

<a id="traders"></a>
## 15. Comerciantes (NPC)

Comerciantes próprios, sem Citizens nem outros plugins: um mob — um aldeão de qualquer profissão e bioma, um comerciante ambulante, um piglin... — fica parado, vira-se para os jogadores, é invulnerável e tem um nome animado acima da cabeça. Um clique abre sua janela. Jogadores Bedrock clicam normalmente.

Os comerciantes aparecem mesmo onde o WorldGuard ou outra proteção proíbe mobs (`mob-spawning deny` no hub). Não podem ser movidos, empurrados nem feridos; se algo deslocar um, ele volta ao lugar. Qualquer mob pode ser comerciante (`/ibtrader create <id> <mob>`, o Tab mostra a lista inteira: zombie, witch, pig, panda...), menos chefes e suportes de armadura. Um comerciante não queima no sol (zumbis, esqueletos), não vira outro mob (zumbi em afogado, piglin em zumbi, aldeão em bruxa) e não se teleporta (endermen).

**O rótulo sobre um comerciante** (1.4.1) é um modelo de holograma — `trader` em `holograms-templates.yml`, lá cada ajuste é explicado. Mude-o e todos os comerciantes mudam: linhas, cores, animações, largura, fundo, tamanho, moldura, até linhas pessoais com placeholders. Um visual próprio para alguns: copie o bloco `trader`, renomeie (`trader-vip`), `/ibe reload` e `/ibtrader set <id> label trader-vip` (`label default` — voltar, `label off` — o rótulo simples). Nas linhas: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. A dica de baixo: `/ibtrader set <id> hint off` — nenhuma, `hint <texto>` — própria, `hint on` — pelo modo. O modelo de todos — `traders.label-template` no `config.yml`.

```text
/ibtrader create miner ore-buyer       # um comprador de minério, já com itens
/ibtrader set miner name &b&lMineiro Zé  # nome próprio
/ibtrader create shop1 VILLAGER        # um comerciante vazio sem itens — depois additem / addcommand / addtrade / set
```

Modelos (`/ibtrader presets`):

| Modelo | O que faz | Modo |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | compra minério, colheitas, peixes, drops de mobs (com limites diários) | shop |
| `lumberjack` · `blacksmith` | compra e vende madeira · vende ferramentas e armaduras | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | abre o banco, o câmbio, `/realty`, blocos de proteção, a loteria | action |
| `croupier` | abre o menu do [cassino](#casino) (ou um jogo: `action casino:<jogo>`) | action |
| `coin-merchant` | itens por [moedas](#banknotes) na janela de aldeão | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | abre o [leilão](#auction), o [correio](#mail), as [missões](#quests), o [passe de temporada](#season-pass), a [lista de eventos](#economy-events); com mapa: `/ibtrader set <id> action auction:anarchy` | action |
| `shop-clerk` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | abre a loja de doações, uma caixa (`case:common` — troque pela sua), `/sell`, recompensas, o seguro, a recompensa diária | action |

Com um mapa no final, o atendente abre logo o menu desse mapa: `/ibtrader create auk auctioneer anarchy` (também quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Loja — compra e vende por dinheiro

Segure um item: `/ibtrader additem <id> <preço de venda> <preço de compra> [quantidade] [estoque]` (`0` — não vende / não compra; o item é salvo inteiro, com nome e encantamentos). `/ibtrader addcommand <id> <preço> <comando>` vende um comando — cargo, kit; o ícone é o item na mão.

- Clique esquerdo compra um lote, Shift — 8 de uma vez; clique direito vende, Shift — tudo. O botão de baixo alterna comprar / vender (útil no Bedrock).
- Um comprador (`ore-buyer`, `hunter`...) só compra: o jogador vende seu minério ou drop com clique direito; um clique esquerdo nesse item avisa isso.
- Dinheiro do mapa onde o comerciante está. As compras vão para o tesouro (`buy-to-treasury`); o que ele compra é dinheiro novo ou pago pelo tesouro (`sell-from-treasury`).
- Por item em `traders.yml`: `stock` e `restock-minutes`, `daily-limit` por jogador, `permission`, preço de compra variável (`price-drop-percent` a cada `price-drop-step` vendidos, nunca abaixo de `price-min-percent`, recupera a cada hora).

<a id="trader-merchant"></a>
### Janela de aldeão — item por item

Segure o que o jogador vai receber: `/ibtrader addtrade <id> <preço> [preço2] [limite]`. Um preço é `DIAMOND:2`, `EMERALD:5` ou moedas do IB Economy `coin:10x5` — 5 moedas de 10 do mapa do comerciante. **As moedas só valem no mapa do comerciante** (1.4.1): um comerciante de moedas aceita as moedas do mapa (grupo de mapas) onde está, então `/ibtrader create` não precisa de mapa. Em `no-income-maps` (o hub) e com `coins.enabled: false` as trocas por moedas não abrem, o jogador vê em quais mapas o comerciante funciona; o admin recebe um aviso ao colocá-lo lá. Coloque os comerciantes de moedas nos mapas. As moedas dadas a um comerciante saem da contagem de moedas emitidas, assim a proteção contra dupe continua exata.

<a id="trader-clerks"></a>
### Atendentes — abrem um menu

`/ibtrader set <id> action bank` — um clique abre o banco (qualquer [ação](#hologram-buttons)): banqueiro, cambista, corretor de imóveis, vendedor de loteria.


```text
/ibtrader create casedonate villager                # um NPC que abre a caixa de doação
/ibtrader set casedonate action case:donate
```

### Aparência e gestão

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Linha sob o nome
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [jogador]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Um holograma ou botão pode abrir um comerciante: `/ibholo set <nome> click trader:<id>`. Comerciantes colocados são salvos em `traders.yml`, modelos em `traders-templates.yml`, o estoque em `traders-state.yml`. → [Configurações](CONFIG.pt.md#traders) · [Textos dos modelos](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Comerciantes dos modelos: lojas, atendentes, comerciante de moedas — nomes no idioma do jogador</sub></p>

---

<a id="cases"></a>
## 16. Caixas e totens

Caixas próprias, sem CrateReloaded nem outros plugins. Olhe para qualquer bloco — um baú, um baú do End, um shulker, um barril — e transforme-o em caixa. Acima aparecem o nome e o preço, ao redor partículas. Um clique direito abre um menu com **todos os prêmios e chances** e botões «abrir com chave», «abrir por dinheiro», «abrir grátis».

```text
/ibcase create spawn1 donate          # o bloco para o qual você olha vira uma caixa de doação
/ibcase create spawn2 common          # modelos: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 chaves virtuais; com item no fim — chaves como item
/ibcase delete spawn1   ·   list   ·   additem <modelo> <raridade> <peso>   ·   givetotem <jogador> <totem> [dias]
```

| Modelo | Como abre | Conteúdo |
|---|---|---|
| `daily` | grátis uma vez por dia | comida, dinheiro, minério, às vezes uma chave |
| `common` · `rare` | chave ou dinheiro do jogo | minério, dinheiro, totem da imortalidade, Vip por 1–3 dias, uma chave de doação |
| `donate` | chave ou rubis | Vip, Vip+, Premium, Deluxe por 3–7 dias, totens mágicos, rubis de volta |
| `legendary` | chave ou rubis | Premium, Deluxe, Legend, Ultra; Legend para sempre com pouca chance |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Cinco caixas incluídas: texto acima, partículas ao redor — cada uma com as suas</sub></p>

**Qual mapa.** O preço e os prêmios em dinheiro de uma caixa vão para o mapa onde ela está. Uma caixa no hub pode pagar para outro mapa: `/ibcase create spawn1 donate virus` — aberta no hub, preço e dinheiro vão para «Virus». `cases.disabled-maps: [hub]` — as caixas não funcionam para esses mapas: uma caixa antiga no hub sem mapa avisa os jogadores, e o admin vê como recolocá-la (`/ibcase delete spawn1`, depois `/ibcase create spawn1 donate virus`). `/ibcase list` mostra o mapa de cada caixa. Um botão ou NPC também abre uma caixa por um mapa: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab sugere os mapas). Itens, totens, XP e comandos dessa caixa esperam o jogador entrar nesse mapa (os inventários são separados); o dinheiro chega lá na hora.

<a id="case-animations"></a>
### Animações

O `config.yml` guarda o **padrão** para todas as caixas: `cases.animation` em um bloco, `cases.menu-animation` sem bloco (holograma, NPC, `/ibe open`). Cada caixa pode ter **a sua** `animation:` em `cases-templates.yml` — então vale ela, e as outras caixas mantêm o padrão. As caixas incluídas: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Sem bloco, `roulette`, `wheel`, `blind` e `quad` também funcionam; `circle`, `spin` e `beam` viram `menu-animation`. Prêmios épicos e lendários têm fogos de artifício e anúncio no chat e no Discord.

| Animação | O que os jogadores veem |
|---|---|
| `circle` (padrão) | os prêmios giram sobre o bloco e somem um a um; o sorteado sobe ao centro |
| `spin` | o item sobre o bloco muda rápido, desacelera e para no prêmio |
| `beam` | uma coluna de luz sobe da caixa, o prêmio voa para cima com um clarão |
| `quad` | 4 baús aparecem em volta do jogador e abrem um após o outro; o prêmio está no último |
| `roulette` | um menu de roleta como no CS:GO (padrão para `menu-animation`) |
| `wheel` | os prêmios ficam em círculo no menu, uma luz gira e para no prêmio |
| `blind` | 7 cartas fechadas — o jogador escolhe uma (após 20 segundos abre sozinha) |

Durante uma animação no bloco, a tampa do baú, baú do End, shulker ou barril abre e fecha de novo.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menus das caixas, a roda, escolher carta, abertura no bloco, chaves físicas na loja e /ibcase keys</sub></p>

<a id="case-look"></a>
### A aparência de uma caixa

Cada ajuste abaixo está na seção `cases` do `config.yml` (padrão para todas as caixas) e pode ser definido para uma caixa em `cases-templates.yml`. A linha da caixa vale; sem linha — o padrão do `config.yml`. Os dois arquivos não se sobrepõem de outra forma.

| Ajuste | Valores |
|---|---|
| `effect` | partículas ao redor da caixa: `helix` (espiral) · `ring` (anel) · `vortex` (redemoinho) · `beacon` (coluna) · `sparkle` (faíscas) · `flame` · `none`. Padrão `ring`; as incluídas: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | cor das partículas `"#RRGGBB"`; vazio — a cor própria do efeito |
| `above` | o que flutua sobre a caixa: `none` (só o texto, padrão) · `key` (a chave) · `preview` (prêmios em sequência) |
| `hologram` | o texto sobre a caixa: `true` (padrão) / `false` |
| `animation` | a animação de abertura, veja a tabela acima |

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
### Uma caixa como botão-holograma ou NPC

Uma caixa não precisa de bloco: um botão-holograma, um comerciante ou o NPC de outro plugin abre o menu dela. Uma caixa por dólares e outra por rubis são simplesmente dois modelos:

```text
/ibholo create case-dollars button case:common      # um botão para a caixa por dólares
/ibholo create case-donate button case:donate       # um botão para a caixa de doação
/ibtrader create casedollars villager               # um NPC que abre a caixa por dólares
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # um NPC que abre a caixa de doação
/ibtrader set casedonate action case:donate
/ibe open <jogador> case:donate                     # para NPCs de outros plugins (Citizens, ZNPCs…)
```

O botão e o NPC mostram o nome da sua caixa ("Caixa comum", "Caixa de doação") no idioma do servidor; um nome próprio com `/ibholo set <nome> title …` ou `/ibtrader set <id> name …`. O dinheiro do jogo é tirado do mapa onde o jogador está.

<a id="case-editing"></a>
### Editar caixas

- Todo o conteúdo fica em `cases-templates.yml`, seção `cases`: `price` e `currency` (`dollars` ou `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` e a lista `rewards`. Depois — `/ibe reload`.
- Uma caixa nova — copie um modelo com outro nome (`vip-case:`), altere e coloque: `/ibcase create spawn3 vip-case`.
- Adicionar um item da mão com nome e encantamentos: `/ibcase additem <modelo> <raridade> <peso>`; quanto maior o peso, mais vezes sai — os jogadores veem as porcentagens no menu.
- Caixas colocadas ficam em `cases.yml` (mundo, bloco, modelo); `/ibcase delete <id>` remove a caixa, o bloco volta a ser normal.

<a id="case-own"></a>
### A sua própria caixa

1. Copie qualquer modelo em `cases-templates.yml` (seção `cases`) com um id novo, por exemplo `vip-case:`. O id é o que você digita em comandos e placeholders; `name` é o que os jogadores veem.
2. Defina `name`, `icon`, como ela abre (`key`, `price` + `currency`, `free-every-hours`) e, se quiser, sua própria `animation`, `effect`, `above`. Depois `/ibe reload`.
3. Olhe para **qualquer bloco** a até 6 blocos — um baú, um shulker, um barril, um sinalizador, um bloco decorativo — e digite `/ibcase create vipspawn vip-case`.
4. Pegue **qualquer item** na mão — encantado, renomeado, com descrição, melhorado — e digite `/ibcase additem vip-case epic 5`. O item é salvo inteiro; repita para cada prêmio. Dinheiro, cargos, chaves, totens e comandos são escritos em `rewards` à mão.
5. Chaves: `/ibcase givekey <jogador> vip-case 1 item`, na loja — `ibcase givekey %player% vip-case 1 item`. Os placeholders usam o mesmo id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Ou monte a caixa inteira no jogo, sem abrir o arquivo — tudo é salvo na hora em `cases-templates.yml`, sem recarregar:

```text
/ibcase template create vip-case                                                               # uma caixa vazia
/ibcase template create vip-case donate                                                        # uma cópia de donate
/ibcase template set vip-case name &d&lVIP case                                                # o que os jogadores veem
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # ícone, preço, chave, animação, partículas...
/ibcase template set vip-case animation default                                                # voltar ao valor do config.yml
/ibcase template info vip-case                                                                 # ajustes e prêmios numerados
/ibcase template removeitem vip-case 3                                                         # remover o prêmio nº 3 (admins também veem os números no menu da caixa)
/ibcase template delete vip-case                                                               # apagar (só se não estiver em nenhum bloco)
```

```yaml
cases:
  vip-case:                      # id: letras, números, - e _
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

Os nomes `items` e `total` são dos placeholders: o comando os recusa, e uma caixa com esse nome escrita à mão no arquivo é renomeada para `items1` / `total1` ao iniciar (as caixas colocadas a acompanham). Uma caixa pode ficar em vários blocos: `/ibcase create vipspawn2 vip-case`. Uma caixa vazia não abre até ter prêmios.

<a id="case-prize-types"></a>
### O que dá para colocar numa caixa

Qualquer caixa — por dólares ou por rubis — pode ter qualquer coisa desta lista. Uma linha em `rewards` é um prêmio; `weight` é a chance, `rarity` a cor e o anúncio:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # um item (ou da mão: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # dinheiro de qualquer moeda
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # um rank por 7 dias (sem time — para sempre)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # uma chave de outra caixa
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # um totem mágico por 3 dias
  - {rarity: rare, weight: 8, xp: 15}                              # níveis de XP
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # quaisquer comandos de console com nome e ícone próprios
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # várias coisas num prêmio
```

Seus totens mágicos vão na seção `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), seus ranks em `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Chaves

- Chaves **virtuais** ficam no banco de dados: não se perdem nem são roubadas. Chaves **item** podem ser dadas, vendidas e guardadas num baú; não podem ser colocadas nem falsificadas.
- `/ibcase keys` — suas chaves, `/ibcase history` — seus últimos prêmios. Um clique direito na caixa com a chave dela na mão abre na hora.
- **A loja de doações vende chaves físicas** de todas as caixas com chave: `ibcase givekey %player% <modelo> 1 item` no `shop.yml`. O nome da chave e os textos da loja seguem o idioma do jogador (`{key:donate}`, `{t:shop-price}`). Sem `item`, o comando dá uma chave virtual — útil para admins, prêmios do top, códigos promocionais e recargas no site.
- Uma chave ganha numa caixa é **virtual**: o chat diz «chave virtual» e mostra onde ela está (`/ibcase keys`, o menu da caixa).
- Um botão, holograma ou NPC abre o menu de uma caixa: `/ibholo set <nome> click case:donate`, `/ibe open <jogador> case:donate`.

<a id="case-prizes"></a>
### Prêmios, ranks e justiça

- Um prêmio é um item (salvo da mão com nome e encantamentos), dinheiro de qualquer moeda, um rank por um tempo (`{rank: vip, time: 7d}`), uma chave de outra caixa, um totem mágico, níveis de XP ou quaisquer comandos.
- Os ranks são grupos do LuckPerms em `cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra com pesos 30–55. Renomeie-os e adicione os seus; um rank temporário usa `parent addtemp ... accumulate` e prolonga o que o jogador já tem.
- Se sair um rank **menor** que o do jogador, o prêmio é sorteado de novo (`lower-rank: reroll`, padrão). Com `lower-rank: compensate` o jogador recebe de volta o que gastou — a chave ou o dinheiro — e pode abrir de novo.
- Desde 1.3.6 o mesmo vale para um cargo que o jogador **já tem**: nunca sai duas vezes. No menu da caixa esse cargo mostra «✔ Você já tem» (ou «✔ Você tem um cargo maior») e «No lugar sai outro prêmio» (com `compensate` — a chave ou o dinheiro volta).
- Garantia (`pity`): depois de N aberturas seguidas sem prêmio épico, a próxima é épica ou melhor. `daily-limit` — aberturas por dia, `free-every-hours` — uma abertura grátis.
- O prêmio é salvo antes da animação: se o jogador sair ou o servidor parar, ele o recebe na próxima entrada.

<a id="totems"></a>
### Totens

O **totem da imortalidade** comum é um prêmio simples. **Totens mágicos** funcionam enquanto estão na mão secundária e somem quando acabam seus dias (`totems` em `cases-templates.yml`):

| Totem | Efeito |
|---|---|
| `luck` | Sorte e **+20% de dinheiro** no `/sell` |
| `miner` | Pressa II |
| `night` | Visão noturna |
| `speed` | Velocidade II e super pulo |
| `keeper` | em qualquer lugar do inventário: ao morrer, itens e XP ficam, o totem quebra |

Totens não podem ser jogados nem colocados. Dar manualmente: `/ibcase givetotem <jogador> luck 3`.

Caixas colocadas são salvas em `cases.yml`; conteúdo e preços, em `cases-templates.yml`. → [Configurações](CONFIG.pt.md#cases) · [Textos dos modelos](#template-texts)

---

<a id="casino"></a>
## 17. Cassino

Nove jogos em um menu: `/casino` abre uma janela com um ícone bonito para cada jogo — um clique abre o jogo. O cassino vem **desligado** (`casino.enabled: false`): são jogos de azar, ligue só onde suas regras permitem. Cada jogo pode ser desligado sozinho e tem seu comando, aliases, moeda, limites de aposta e botões de aposta rápida.

<a id="casino-games"></a>
### Os jogos

| Jogo | Comando | Contra | Como funciona |
|---|---|---|---|
| **Cara ou coroa** | `/coinflip` (`/cf`) | jogadores | Um quadro de apostas abertas: `/cf 1000 heads` põe uma aposta, qualquer um pode aceitá-la em `/cf`. Desafio direto: `/cf <jogador> <valor>`, o outro recebe **[Aceitar] [Recusar]**. 50/50, a moeda gira num menu. |
| **Jackpot** | `/jackpot` (`/jp`) | jogadores | Todos põem dinheiro num pote do seu mapa. Quando entra o segundo jogador, começa um timer (`duration-seconds`, 60). Sua chance = sua parte do pote: 750 de 1000 — 75%. Uma roda de cabeças escolhe o vencedor. |
| **Pedra, papel, tesoura** | `/rps <jogador> <valor>` | jogadores | Desafio → aceitar → os dois escolhem num menu (`pick-seconds`, senão aleatório). Empate devolve as duas apostas. |
| **Crash** | `/crash` | servidor | Apostas por `betting-seconds` (10), depois o multiplicador sobe ×1.00, ×1.20, ×2.50… Saque com o botão ou `/crash cashout` antes de cair. `/crash 1000 2` — saque automático em ×2. |
| **Roleta** | `/roulette` | servidor | Um giro a cada `round-seconds` (30). 15 casas: 7 vermelhas ×2, 7 pretas ×2, 1 verde ×14. Aposte no menu ou `/roulette red 500`. |
| **Minas** | `/mines` | servidor | Um campo 5×5, de 1 a 24 minas (`/mines 500 5`). Cada casa segura aumenta o multiplicador; saque quando quiser. Uma mina — a aposta é perdida. Fechar o menu saca. |
| **Torre** | `/tower` | servidor | 5 andares; em cada um, uma placa é armadilha. Fácil — 4 placas, médio — 3, difícil — 2 (topo ×32 antes da vantagem). Saque após qualquer andar. |
| **Caça-níqueis** | clique numa máquina | servidor | Três rolos, pagam três iguais ou um par (a tabela está no menu). As máquinas ficam em blocos: olhe para um bloco, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | servidor | Pedir, parar, dobrar. O dealer compra até 17. Vitória paga ×2, blackjack 3:2, empate devolve a aposta. |

Todo comando sem argumentos abre o menu do jogo com botões de aposta rápida (`quick-bets`) e «Seu valor…» — o valor é digitado no chat.

<a id="casino-limits"></a>
### Limites, taxa e justiça

- **Qual mapa.** Apostas e prêmios vão para o mapa onde o jogador está. Um holograma, botão, NPC ou máquina com mapa joga por esse mapa mesmo no hub: `/ibholo create casino virus`, `/ibholo create jackpot virus`, ação de botão ou NPC `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. O menu do cassino mostra o mapa. `casino.disabled-maps: [hub]` fecha o cassino para esses mapas.
- **Jogadas por dia.** Cada jogo contra o servidor tem `daily-plays: 10` — 10 rodadas por dia por jogador. `0` — sem limite. Jogos entre jogadores têm `0` por padrão. `ibeconomy.casino.unlimited` tira o limite de um jogador ou grupo.
- **Limite diário de perdas.** `casino.daily-loss-limit` — quanto um jogador pode perder por dia em todos os jogos juntos. `0` (padrão) — desligado.
- **Taxa.** Em jogos entre jogadores o vencedor recebe o pote menos `fee-percent` (5%); a taxa vai ao [tesouro](#treasury) (`treasury.collect.coinflip` para cara ou coroa, `treasury.collect.casino` para jackpot e PPT).
- **Vantagem do servidor.** `house-edge` (10%) no crash, minas e torre; a roleta paga por `payout-red|black|green`; a tabela de caça-níqueis devolve ≈ 94,8% no longo prazo (o número aparece no menu). Símbolos e prêmios em `casino.slots.symbols`.
- **Moedas.** Só a moeda principal por padrão. Rubis e outras moedas extras só com `casino.allow-extra-currencies: true` e a moeda em `currency` do jogo.
- **Contas alternativas.** `block-alts: true` — não dá para jogar contra a sua segunda conta (mesmo IP).
- **Grandes prêmios.** Um prêmio maior que `broadcast-win` (10 000) é anunciado no chat.
- **Segurança.** A aposta é cobrada antes da rodada, o prêmio pago na hora. Se o servidor parar no meio da rodada, a aposta volta na próxima entrada. O dinheiro do cassino aparece no histórico como `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (jogadores) e `HOUSE_BET`, `HOUSE_WIN` (servidor).

<a id="casino-slots"></a>
### Caça-níqueis

1. Coloque qualquer bloco onde ficará a máquina: ejetor, bloco musical, vaso decorado.
2. Olhe para ele e digite `/slots create lucky1`. Os jogadores clicam com o botão direito e jogam.
3. `/slots list` — todas as máquinas, `/slots delete lucky1` — remover. Enquanto a máquina existe, o bloco não pode ser quebrado. Salvas em `casino-slots.yml`.

`play-by-command: true` — os jogadores abrem o caça-níqueis com `/slots` em qualquer lugar.

<a id="casino-holograms"></a>
### Hologramas, botões e NPCs

| Modelo | Mostra | Exemplo |
|---|---|---|
| `casino` | top 3 vencedores: sem mapa — todos os mapas, com mapa — esse mapa (`/ibholo create casino virus`); clique — menu do cassino | `/ibholo create casino` |
| `coinflip` | apostas abertas e a maior; clique — quadro | `/ibholo create coinflip` |
| `jackpot` | pote, jogadores e timer de um mapa, último vencedor; clique — entrar | `/ibholo create jackpot anarchy` |
| `crash` | multiplicador agora e últimos resultados; clique — jogar | `/ibholo create crash survival` |
| `roulette` | tempo até o giro e últimas cores; clique — apostar | `/ibholo create roulette survival` |

- **Um botão para qualquer jogo:** `/ibholo create crashbtn button casino:crash` — o título vira o nome do jogo no idioma do jogador. `casino` sem jogo — o menu todo.
- **Um NPC crupiê:** `/ibtrader create dealer croupier` — o modelo `croupier` abre o menu do cassino. Para um jogo: `/ibtrader set dealer action casino:blackjack` — o crupiê passa a ter o nome do jogo no idioma do jogador (a menos que você tenha dado um nome próprio).
- **Outros plugins** (Citizens, FancyNpcs, menus): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Comandos, permissões, placeholders

| Comando | O que faz |
|---|---|
| `/casino` · `/casino <jogo>` | Menu do cassino · abrir um jogo |
| `/casino stats [jogador]` | Jogadas, vitórias, derrotas, apostado, lucro em cada jogo |
| `/coinflip [<valor> [heads\|tails]] \| <jogador> <valor> [lado] \| accept\|deny <jogador> \| cancel \| toggle \| stats` | Cara ou coroa; `cancel` — pegar suas apostas de volta, `toggle` — recusar desafios |
| `/jackpot [valor]` · `/rps <jogador> <valor>` · `accept\|deny <jogador>` | Jackpot, pedra-papel-tesoura |
| `/crash [valor [auto]] \| cashout` · `/roulette [<red\|black\|green> <valor>]` | Crash, roleta |
| `/mines [valor [minas]]` · `/tower [valor [easy\|medium\|hard]]` · `/blackjack [valor]` | Minas, torre, blackjack |
| `/slots create <id> [mapa]` · `delete <id>` · `list` | Caça-níqueis (admin) |

Permissões: `ibeconomy.casino` — o menu; `ibeconomy.casino.<jogo>` — um jogo (todos `true` por padrão; para cara ou coroa vale também o antigo `ibeconomy.coinflip`); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (ninguém) — sem limite diário.

Placeholders (`<jogo>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Placeholder | Valor |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Todos os jogos: rodadas, vitórias, derrotas, % de vitórias |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Todos os jogos: dinheiro apostado, lucro (pode ser negativo) |
| `%ibeco_casino_<jogo>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | O mesmo para um jogo |
| `%ibeco_casino_<jogo>_plays_left%` | Jogadas restantes hoje (`∞` — sem limite) |
| `%ibeco_casino_loss_left%` | Quanto ainda pode perder hoje (`∞` — sem limite) |
| `%ibeco_casino_top_<jogo\|all>_<n>_name%` · `_value` | Top por lucro, posição `n` |
| `%ibeco_casino_top_map_<mapa\|all>_<n>_name%` · `_value` | Top de um mapa por lucro (todos os jogos); `all` — todos os mapas |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Apostas abertas no quadro, a maior |
| `%ibeco_jackpot_pot[_<mapa>]%` · `_players` · `_left` · `_chance` | Jackpot de um mapa (ou do seu): pote, jogadores, segundos, sua chance % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Último vencedor e pote |
| `%ibeco_crash_multiplier[_<mapa>]%` · `_state` · `_players` · `_left` | Crash: multiplicador, estado, jogadores, segundos até o início |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: últimos resultados, último ponto de queda |
| `%ibeco_roulette_left[_<mapa>]%` · `_players` | Roleta: segundos até o giro, jogadores |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roleta: últimos números, último número e cor |

Placeholders de dinheiro aceitam `_formatted` e `_short`. → [Configurações](CONFIG.pt.md#casino)

> [!NOTE]
> **Vindo da 1.3.2.** A antiga seção `coinflip:` é movida para `casino.coinflip` na primeira inicialização (comando, moeda, limites, taxa, aliases). Se cara ou coroa estava ligado, o cassino é ligado só com cara ou coroa; ligue os outros jogos você mesmo.

<a id="auction"></a>
## 18. Leilão e correio

`/ah` (também `/auction`) — o mercado dos jogadores, como o GlobalMarketPlus, mas **cada mapa tem seu próprio leilão**: lotes da Anarquia são vendidos por dinheiro da Anarquia e só na Anarquia, a taxa vai para o [tesouro](#treasury) desse mapa. No hub (`auction.disabled-maps: [hub]`) o leilão não abre — o jogador vê em quais mapas ele funciona.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>O leilão de um mapa: categorias, ordem, meus lotes, correio</sub></p>

<a id="auction-selling"></a>
### Vender

Segure o item na mão e escreva:

| Comando | O que acontece |
|---|---|
| `/ah sell 500` | O item é anunciado por 500 da primeira moeda de `currencies` (dólares) por `duration-hours` (48). |
| `/ah sell 500 32` | Só 32 da pilha na mão. |
| `/ah sell 40 rubies` · `/ah sell 40 16 rubies` | Por rubis (qualquer moeda de `auction.currencies`). |
| `/ah bid 1000` · `/ah bid 10 rubies` | Um leilão com lances: preço inicial 1000, dura `bid-duration-hours` (24). |

- **O preço** vai de `price-limits.<moeda>.min` a `max` (`0` — sem limite).
- **A taxa de anúncio** `listing-fee-percent` (0 por padrão) é paga ao anunciar e ao mudar o preço; vai para o tesouro.
- **A taxa de venda** é tirada do dinheiro do vendedor pela [escada de cargos](#auction-ranks).
- **Itens proibidos** — `blacklist` (bedrock, barreiras, blocos de comando, geradores etc.). Também não podem ser enviados por correio.
- **Lotes grandes no chat:** `announce: true` e `announce-from: 1000` — um lote a partir de 1000 é anunciado no seu mapa.

<a id="auction-buying"></a>
### Comprar e dar lances

`/ah` abre o mercado do mapa onde você está. Os lotes ficam no meio, os botões em volta:

| Onde | Botão | O que faz |
|---|---|---|
| em cima à esquerda | livro | Como funciona, sua taxa e seu limite |
| em cima no meio | categoria · ordem · busca | Categoria: tudo, blocos, ferramentas, armas, armadura, comida, poções, encantado, outros (clique — próxima, clique direito — anterior). Ordem: mais novos, mais baratos, mais caros, terminam logo. Busca — escreva parte do nome no chat; clique direito — limpar. |
| em cima à direita | barreira | Fechar |
| embaixo | setas | Páginas; Shift+clique — primeira ou última |
| embaixo | sua cabeça | Meus lotes |
| embaixo no meio | papel | Página e número de lotes; clique — atualizar |
| embaixo | carrinho | Correio (carrinho com baú e moldura verde quando algo espera) |

- **Preço fixo:** clique no lote → confirmar → o dinheiro sai, o item vai para o inventário (se cheio — para o correio). O vendedor recebe na hora, menos a taxa, mesmo offline.
- **Lances:** clique num lote com lances — o menu oferece o próximo lance (`bid-step-percent`, 5% a mais); clique direito — seu próprio lance no chat. O dinheiro do lance fica retido; se alguém cobrir, ele volta na hora com uma mensagem.
- **Anti-snipe:** um lance nos últimos `anti-snipe-seconds` (60) estende o leilão por esse tempo.
- **Fim do leilão:** o vencedor recebe o item no correio desse mapa, o vendedor o dinheiro menos a taxa. Sem lances — o item volta ao correio do vendedor.
- `/ah player <nome>` — lotes de um jogador, `/ah search <texto>` — busca por nome.

<a id="auction-my"></a>
### Meus lotes

`/ah my` (ou o botão da cabeça) — todos os seus lotes em todos os mapas. Clique — retirar o lote (o item vai para o correio), Shift+clique — novo preço (só preço fixo). Um lote com lances não pode ser retirado nem ter o preço mudado.

<a id="auction-ranks"></a>
### Limites e taxa por cargo

`limits` (quantos lotes de uma vez) e `tax` (%) são escadas de permissões. Qualquer permissão ou grupo funciona, não só os padrões: um jogador com vários recebe o **maior** limite e a **menor** taxa; `default` é para todos os outros.

```yaml
auction:
  limits:
    default: 5
    "group.vip": 7
    "group.vipplus": 9
    "group.premium": 11
    "group.deluxe": 13
    "group.legend": 16
    "group.ultra": 20
    "group.mycustom": 30     # seu próprio grupo
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Chaves com ponto vão entre aspas. `group.<nome>` é a permissão de grupo do LuckPerms; qualquer outra permissão também serve (`"myserver.trader": 10`).

<a id="mail"></a>
### Correio e pacotes

`/mail` (também `/parcels`) — a caixa de correio. Chegam aqui compras que não couberam, lotes retirados e expirados, leilões ganhos e pacotes. Cada item pertence a um mapa: só pode ser pego lá (no hub você vê onde ele espera). Clique — pegar, o funil — pegar tudo, um bilhete o clique direito joga fora. Ao entrar, o jogador vê quantos itens esperam.

`/mail send <jogador> [bilhete]` — enviar o item da mão a um jogador (também offline) no mapa onde você está. `parcels: false` desliga os pacotes.

<a id="auction-admin"></a>
### Admin, hologramas e NPCs

| Comando | O que faz |
|---|---|
| `/ah admin list [jogador]` | Lotes (com números) |
| `/ah admin remove <id>` | Retirar um lote: o item volta ao correio do vendedor, os lances são devolvidos |
| `/ah admin clear <jogador>` | Retirar todos os lotes de um jogador |

- **Holograma:** `/ibholo create auction` — lotes no mapa, seus lotes e limite, correio; clique — `/ah`.
- **Botão / NPC / outros plugins:** ação `auction` (mercado) ou `mail` (correio): `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- Lotes e correio ficam em `auction-data.yml`; o dinheiro vai ao histórico como `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`.

Permissões: `ibeconomy.auction` (todos) — `/ah` e `/mail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Placeholder | Valor |
|---|---|
| `%ibeco_auction_lots%` | Seus lotes agora |
| `%ibeco_auction_limit%` | Seu limite de lotes |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Itens no correio · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lotes no seu mapa · em todos os mapas |

**O leilão de outro mapa a partir do hub.** `/ah anarchy`, um holograma `/ibholo create auction anarchy`, uma ação de botão ou NPC `auction:anarchy` abrem o leilão da Anarquia de qualquer lugar: ver, comprar e dar lances com dinheiro da Anarquia; o comprado vai para o correio da Anarquia. Anunciar só no próprio mapa. No hub `/ah` mostra botões de mapas no chat. O holograma com mapa mostra os lotes dele (`%ibeco_auction_total_anarchy%`), sem mapa — todos.

**Holograma dos melhores vendedores:** `/ibholo create auction-top anarchy` — os melhores vendedores da Anarquia este mês (lotes vendidos), clique — o leilão da Anarquia. Nos seus modelos: `{stats:auction-month:5}` ou `{stats:auction-all:10}` (todo o tempo).

→ [Configurações](CONFIG.pt.md#auction)

<a id="quests"></a>
## 19. Missões

`/quests` (também `/tasks`) — todo dia um jogador recebe `daily-count` (3) missões e toda semana `weekly-count` (2) do conjunto em `config.yml`. Cada jogador tem as suas; elas não mudam durante o dia ou a semana. Uma missão concluída paga na hora: dinheiro no mapa onde foi feita, comandos e XP do passe de temporada.

| Tipo | Conta | `filter` |
|---|---|---|
| `sell-money` | dinheiro ganho com `/sell` | — |
| `sell-items` | itens vendidos com `/sell` | — |
| `mine` | minério minerado (blocos que pagam) | material, ex. `DIAMOND` (qualquer minério de diamante) |
| `kill` | mobs mortos (que pagam) | mob, ex. `ZOMBIE` |
| `case-open` | caixas abertas | id da caixa |
| `auction-sell` · `auction-buy` | vendido · comprado no leilão | — |
| `casino-play` · `casino-win` | rodadas de cassino jogadas · ganhas | jogo: `crash`, `mines`… |
| `daily` | recompensa diária pega | — |

```yaml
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
      name: "Minere 8 diamantes"  # ou {t:chave} do lang
      icon: DIAMOND
      maps: [anarchy, survival] # vazio — qualquer mapa
      reward:
        money: 400            # no mapa onde foi feita
        currency: ""          # "" — quests.currency ou a principal
        xp: 25                # XP do passe de temporada
        commands: ["ibcase givekey %player% rare 1"]
```

- As missões não contam em `disabled-maps` (hub) nem fora de seus `maps`.
- O menu mostra barras de progresso, recompensas e quando chegam as novas; o botão de estrela abre o [passe de temporada](#season-pass).
- Holograma `/ibholo create quests`, ação de botão ou NPC `quests`.
- O dinheiro vai ao histórico como `QUEST`. Permissão `ibeconomy.quests` (todos).

| Placeholder | Valor |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Diárias feitas · dadas |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Semanais feitas · dadas |

**Cada mapa tem suas próprias missões.** Um jogador tem um conjunto e progresso separados em cada mapa: missões da Anarquia contam só na Anarquia, o dinheiro é pago na Anarquia. `quests.maps` — mapas com missões (vazio — todos), `disabled-maps` — sem (hub). Uma missão com `maps:` só é dada nesses mapas. `/quests anarchy`, um holograma `/ibholo create quests anarchy` ou a ação `quests:anarchy` abrem as missões do mapa a partir do hub; no hub `/quests` oferece botões de mapas. Placeholders aceitam um mapa no final: `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — o nome do mapa.

**Holograma dos melhores em missões:** `/ibholo create quests-top anarchy` — quem fez mais missões da Anarquia este mês, clique — as missões da Anarquia. Nos seus modelos: `{stats:quests-month:5}` ou `{stats:quests-all:10}` (todo o tempo). Sem mapa o holograma mostra o mapa onde está.

→ [Configurações](CONFIG.pt.md#quests)

<a id="season-pass"></a>
## 20. Passe de temporada

`/pass` (também `/battlepass`) — o XP das missões sobe o nível do passe: a cada `xp-per-level` (100) XP um nível. Cada nível tem duas recompensas: a **grátis** para todos e a **premium** para jogadores com `premium-permission` (`group.vip` — VIP e todo cargo que o herda). Uma temporada dura um mês (`reset: monthly`, também `weekly` ou `never`); depois o XP e as recompensas pegas recomeçam.

**Como um jogador sobe o passe, passo a passo:**
1. Faz missões no mapa (`/quests`): cada missão dá XP do passe (`reward.xp`); um evento com `quest-xp-multiplier` dá mais.
2. A cada `xp-per-level` XP, um nível novo; o menu e o holograma mostram o nível e o XP.
3. Abre `/pass` (ou a estrela no menu de missões) e clica numa recompensa alcançada. A grátis é para todos, a premium só com `premium-permission`: os outros a veem bloqueada e podem pegá-la depois, ao comprar o rank, enquanto a temporada durar.
4. Cada recompensa é pega uma vez por temporada. Numa nova temporada, o XP e as recompensas recomeçam.

```yaml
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

- Uma recompensa: `money` + `currency` (`""` — a principal), `commands` (console, `%player%`), `text` (como aparece no menu, `{t:chave}` e `{key:<caixa>}` funcionam), `icon`.
- As recompensas são pegas com um clique no menu. Para onde vai o dinheiro depende de `pass.mode` (abaixo).
- `/pass addxp <jogador> <xp>` — dar XP (admin; ex. de um item da loja ou de um plugin de votos).
- Holograma `/ibholo create pass`, ação de botão ou NPC `pass`. O dinheiro vai ao histórico como `PASS`.

Permissões: `ibeconomy.pass` (todos), `ibeconomy.pass.admin` (op).

| Placeholder | Valor |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Nível · último nível |
| `%ibeco_pass_xp%` | XP da temporada |
| `%ibeco_pass_season%` | Temporada (`2026-12`) |

**Por mapa ou um para o servidor** (`pass.mode`):

- `per-map` (padrão) — cada mapa de `pass.maps` (vazio — todos menos `disabled-maps`) tem seu próprio passe: seu XP (só de missões desse mapa), suas recompensas pegas, dinheiro desse mapa. Só na Anarquia — `maps: [anarchy]`. Recompensas próprias para um mapa: `map-levels.anarchy.<nível>.free/premium` (senão os `levels` comuns).
- `server` — um passe: XP de missões de qualquer mapa; o dinheiro vai para o mapa onde o jogador clica na recompensa, no hub ele escolhe o mapa com um botão do chat.

`/pass anarchy`, um holograma `/ibholo create pass anarchy` ou a ação `pass:anarchy` abrem o passe do mapa a partir do hub. `/pass addxp <jogador> <xp> [mapa]` — sem mapa, o mapa atual do jogador. Placeholders aceitam um mapa no final: `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Missões e passe de temporada de um mapa · a lista de eventos em menu e no chat</sub></p>

→ [Configurações](CONFIG.pt.md#season-pass)

<a id="economy-events"></a>
## 21. Eventos econômicos

Eventos agendados: em dias e horas definidos valem multiplicadores. O início e o fim são anunciados no chat. Os exemplos em `config.yml` estão desligados — ligue os que quiser.

| Configuração de um evento | O que faz |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… vazio — todo dia |
| `from` · `to` | `"18:00"` · `"22:00"` (hora do servidor; `"22:00"`–`"02:00"` passa da meia-noite) |
| `earnings-multiplier` | dinheiro por mobs e minério ×N |
| `sell-multiplier` | preços do `/sell` ×N |
| `quest-xp-multiplier` | XP do passe por missões ×N |
| `shop-discount` | desconto % na loja de doações (vale o maior desconto do jogador) |
| `casino-edge-minus` | a vantagem da casa do cassino cai tantos % ("happy hour") |
| `maps` | só estes mapas; vazio — todos |

```yaml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Fim de semana em dobro"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Promoção de sexta"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Holograma `/ibholo create eco-event` — o evento em andamento e seu tempo, ou o próximo.

| Placeholder | Valor |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | O evento em andamento (vazio se não houver) · `true`/`false` |
| `%ibeco_event_left%` | Tempo até o fim |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | O próximo evento · tempo até ele |

**A lista de eventos:** `/events` (`/ecoevents`, permissão `ibeconomy.events`), um clique no holograma `eco-event` ou a ação `events` mostram todos os eventos: qual está em andamento e quanto falta, dias, horas, mapas e bônus. `economy-events.click: chat` — no chat, `menu` — um menu com ícones.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Hologramas: o leilão de dois mapas, o passe de temporada, missões, um evento econômico, os melhores em missões e os vendedores do mês</sub></p>

→ [Configurações](CONFIG.pt.md#economy-events)

<a id="main-menu"></a>
## 22. Menu principal

`/ibmenu` abre todas as funções numa janela: banco, depósitos a prazo, transferência, histórico, loja, leilão, missões, passe de temporada, cassino, top, recompensa diária, correio, imóveis, câmbio, recompensas por cabeça, loteria. No topo ficam o saldo e o mapa; botões de funções desligadas ficam ocultos. Também no menu: seguro, contas compartilhadas, metas, /sell, eventos, dinheiro entre mapas, indicações, prêmios do top, hall da fama.

**O que os jogadores veem**
- **Servidor e cliente 1.21.6 ou mais novos** — uma janela real do Minecraft (diálogo) com botões em colunas. **Transferir dinheiro** abre um formulário com os campos «Nome do jogador» e «Quantia» e o botão **Confirmar**. Não precisa de pacote de recursos.
- **Os demais** — servidor abaixo de 1.21.6, cliente antigo via ViaVersion, jogador Bedrock — recebem um menu de baú com os mesmos botões. Um botão com campos coloca o comando na linha do chat.
- Funciona em Paper, Purpur, Folia, Spigot e híbridos (Youer, Mohist, Arclight): a janela abre com o comando vanilla `/dialog`.

**Janelas das funções.** No 1.21.6+ os botões também abrem janelas: **banco** (nível, poupança, juros, depositar / sacar com campo de quantia, tudo, subir nível), **depósitos** (planos, abrir — plano de uma lista e quantia, fechar), **câmbio** (par de uma lista e quantia), **loteria**, **seguro**, **recompensas**, **contas compartilhadas**, **metas**, **recompensa diária**, **top**. `/bank` também abre a janela do banco. Telas com itens continuam baús. `menu.dialog-screens: false` — menus antigos.

**Seção de admin** — `/ibmenu admin` ou o botão **Gerenciar** embaixo (permissão `ibeconomy.menu.admin`, OPs têm): jogadores, dar / tirar / definir dinheiro (formulário), histórico do jogador, tesouro, hologramas, comerciantes, backup, atualizações, recarregar. Cada botão precisa ainda da própria permissão.

**Botão «≡ Menu principal» (1.4.4).** Os menus baú abertos a partir do menu principal — banco, histórico, a lista de jogadores do menu de admin, lojas, listas — têm uma bússola no canto inferior esquerdo: um clique e você volta ao menu principal, na mesma seção (normal ou **Gerenciar**) de onde veio. Exemplo: **Gerenciar** → **Jogadores** → cabeças → bússola → de volta à seção de admin. Na janela de saldos do jogador a seta continua levando à lista de jogadores. O botão só ocupa um espaço livre; desligue com `menu.home-button: false`.

**Botões de admin e permissões.** Primeiro o jogador precisa de `ibeconomy.menu.admin` (sem ela não há botão **Gerenciar** e `/ibmenu admin` não abre), depois cada botão tem sua permissão — sem permissão, sem botão. `ibeconomy.admin` inclui todas (como um OP).

| Botão | Permissão |
|---|---|
| Jogadores, Backup, Verificar atualizações, Recarregar config | `ibeconomy.admin` |
| Dar, Tirar, Definir saldo | `ibeconomy.eco` |
| Histórico do jogador | `ibeconomy.eco.history` |
| Tesouro | `ibeconomy.treasury` |
| Hologramas | `ibeconomy.holo` |
| Comerciantes | `ibeconomy.trader.admin` |

Exemplo: um moderador que só pode dar dinheiro e ver o histórico (LuckPerms):
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
Ele vê **Gerenciar** e nele só Dar / Tirar / Definir saldo e Histórico do jogador. Para testar, tire o OP (`deop <nome>` no console) e dê as permissões a si mesmo. A permissão de um botão muda em `menu.admin.buttons.<botão>.permission`.

**Botões próprios** — em `config.yml` → `menu.buttons` (e `menu.admin.buttons`):
```yaml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&aPara o spawn"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dPresentear dinheiro"
```

**Botões só para VIP** — adicione `permission` ao botão (por exemplo `permission: "group.vip"` e dê com LuckPerms: `/lp group vip permission set group.vip true`): sem a permissão o botão não aparece na janela nem no baú. NPCs de outros plugins (Citizens, ZNPCs...) abrem o menu com o comando de console `ibe open %player% menu`.
`action` — qualquer ação de clique (como nos hologramas), `command` — um comando do jogador, `inputs` — campos da janela. `style: chest` — baú para todos. Hologramas, comerciantes ou NPCs abrem o menu com a ação `menu`. O pacote de recursos é opcional.

Mais curto? `menu.command: menu` ou `menu.aliases: [menu, m]` — então `/menu` também funciona (se outro plugin não usar).

→ [Opções](CONFIG.pt.md#main-menu)

---

<p align="center"><a href="#contents">↑ Voltar ao sumário</a> · <a href="CONFIG.pt.md">Guia de configuração</a> · <a href="README.pt.md">README</a></p>
