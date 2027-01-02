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
| [Instalação](#installation) · [Onde ficam os ajustes](#settings-files) · [Migração](#moving-in) | **7. [Loja de regiões](#region-shop)** | [Top](#top) · [Hologramas](#holograms) · [Boas-vindas](#join-greeting) |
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
| **22. [Menu principal](#main-menu)** · **23. [Menus próprios (substitui o DeluxeMenus)](#custom-menus)** | **24. [Profissões](#jobs)** · **25. [Boosters](#boosters)** | **26. [Estátuas do top](#top-statues)** · **27. [Itens de menu](#menu-items)** · **28. [Kits: ao entrar, por comando e por clique](#join-kits)** |
| **29. [Assistente de configuração](#setup-wizard)** · **30. [Editor no jogo](#editor)** | **31. [Pedidos de compra](#orders)** · **32. [Bolsa e histórico de preços](#market)** | **33. [Lojas: vitrine e busca](#player-shops)** · **34. [Baú vendedor e varinha](#sell-chests)** |
| **35. [Comandos pagos](#command-costs)** · **36. [Recompensas por votos](#votes)** | **37. [Autobalanceamento](#auto-balance)** | **38. [Detecção de dupe](#dupe-watch)** |
| **39. [Conquistas](#achievements)** · **40. [Coleções](#collections)** | **41. [Contratos do servidor](#contracts)** · **42. [Leilão ao vivo](#live-auction)** | **43. [Minhas estatísticas](#my-stats)** · **44. [Presentes da loja de doações](#gifts)** |
| **45. [Caixas com o mouse](#case-editor)** · **46. [Verificar as configurações](#doctor)** | **47. [Lojas do ShopGUI+ e EconomyShopGUI](#shop-import)** · **48. [Gerência pelo site e relatório no Discord](#web-manage)** | **49. [Wipe de dinheiro agendado](#wipe-schedule)** · **50. [Arquivos em pastas, hologramas, placeholders](#v151-files)** |
| **51. [Todos os comandos, permissões e placeholders](#all-lists)** | **52. [Mercado de doações, top de abates e tempo, etiquetas](#v152)** | **53. [Clãs](#clan-system)** |
| **54. [Todos os hologramas e seus comandos](#all-holograms)** | **55. [Todos os comandos com exemplos](#command-examples)** · **56. [Todas as permissões: quem tem o quê](#all-permissions)** | **57. [Placeholders e tags: onde escrever](#where-placeholders)** |
| **58. [Novidades da 1.5.4: lojas, ranks, serraria, comprador, depósito](#v154)** | **59. [TAB, CMI e LuckPerms: o que escrever e onde](#tab-cmi-lp)** | **60. [1.5.4: todos os comandos, permissões, placeholders, ações e aldeões](#v154-lists)** |
| **61. [Caminho do novato](#newbie-path)** | [Menus e o relógio do slot 9 com o mouse](#editor-menus) · [Janelas em vez de comandos](#windows) · [Loja de doações e loja de proteção com o mouse](#editor-shops) · [Missões, trabalhos, privilégios e prêmios com o mouse](#editor-rewards) | [Vários hubs iguais: copiar um mapa](#editor-copy) · [Buscar nos ajustes](#editor-search) · [Mudar o tamanho de uma casa, mina ou serraria](#editor-resize) |
| **62. [Transferir itens entre Anarquias](#item-transfer)** | [Exemplo: 4 Anarquias do começo ao fim](#item-transfer-example) · [O machado dourado do plugin: como pegar](#golden-axe) | |
| **63. [Novo na 1.6.0: por onde começar](#v160)** | [Primeiro marque os mapas](#work-maps) · [Editor, página 2](#editor-page-2) · [Visual próprio das janelas novas](#window-looks) | **73. [1.6.0: comandos, permissões, placeholders, hologramas e aldeões](#v160-lists)** |
| **64. [Arenas PvP](#pvp-arena)** | [Fazer uma arena em um minuto](#arena-make) · [Todos os botões da arena](#arena-settings) · [O placar da arena e o TAB](#arena-board) · [Top, hologramas e estátuas](#arena-tops) | **65. [Duelos com aposta](#duels)** · [Três duelos](#duel-modes) · [Kits de duelo](#duel-kits) |
| **66. [Modo combate](#combat-mode)** | [Trocar o DeluxeCombat](#replace-deluxecombat) | **72. [Cópia de segurança completa](#full-backup)** |
| **67. [Eventos: airdrop](#airdrop)** · **68. [Eventos: mercador secreto](#secret-trader)** | **69. [Eventos: competições](#contests)** · **70. [Eventos: chefe](#boss)** · [Horário: igual para airdrop, mercador, competições e chefe](#event-schedule) | **71. [Entregador](#courier)** |

> [!TIP]
> Cada função é ligada e desligada em `config.yml` (`enabled: true/false`). Desde a 1.6.1 os ajustes das funções grandes ficam em arquivos próprios: [o que está onde](#settings-files). Mude um valor e depois `/ibe reload`. Uma função desativada não registra seus comandos.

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

<a id="settings-files"></a>
### Onde ficam os ajustes

Desde a 1.6.1 o `config.yml` tem cerca de um terço do tamanho antigo. Nele ficam os ajustes gerais, as funções pequenas e os interruptores. Cada função grande tem seu arquivo em uma pasta:

| Pasta | O que há |
|---|---|
| `economy/` | banco, empréstimos, depósitos, tesouro e impostos, dinheiro entre mapas, comandos pagos, ganhos |
| `shops/` | `/sell`, bolsa, leilão, mercado de doação, pedidos, placas, comerciantes, preços e itens |
| `game/` | profissões, missões, passe de temporada, prêmio diário, boosters, minas, cassino, votos, kits |
| `land/` | blocos de proteção e casas |
| `interface/` | aparência dos menus, botões do `/ibmenu`, itens de menu |
| `holograms/` | hologramas, tops, estátuas, prêmios do top |
| `cases/` | caixas |
| `clans/` | clãs |
| `admin/` | painel web, vigia de duplicação, wipe agendado, saudação, nomes dos comandos |

A lista completa, arquivo por arquivo: [referência de ajustes](CONFIG.pt.md#config-files). A mesma lista fica ao lado do plugin em `FILES.txt`.

**Exemplo: mudar os juros do banco**

1. Abra `plugins/IBEconomy/config.yml` e encontre `bank:`. Acima, depois da seta, está o caminho: `→ economy/bank.yml`.
2. `enabled: true` ou `false` ali mesmo liga ou desliga o banco.
3. Todo o resto está em `plugins/IBEconomy/economy/bank.yml`. Mude o número e salve o arquivo.
4. Execute `/ibe reload`.

**Sem mexer em arquivos:** `/ibe editor` muda os mesmos ajustes com o mouse, e `/ibe search bank` encontra um ajuste e diz em qual arquivo ele está.

- **Atualizando de uma versão antiga?** Não faça nada: na primeira inicialização o plugin distribui seus ajustes pelos arquivos. Todos os seus valores ficam. O arquivo antigo inteiro fica em `backups/config/`.
- **Acostumado a escrever tudo no `config.yml`?** Ainda funciona: um ajuste escrito ali tem prioridade e vai para o seu arquivo na próxima mudança ou inicialização.
- **Voltando para a 1.6.0?** Pare o servidor, pegue o `config-v53-<data>.yml` mais novo de `backups/config/` e coloque no lugar do `config.yml`. A versão 1.6.0 não lê os arquivos novos.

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

Um só servidor não precisa de nada aqui. Se seus mapas estão em servidores diferentes (o hub em um, a Anarquia em outro), dinheiro, leilão, `/ibmail`, pedidos, contratos, leilão ao vivo, preços do mercado, presentes e prêmios podem ser comuns por meio de um banco MySQL. Do hub os jogadores veem o leilão e os contratos de qualquer mapa, compram e dão lances; o item espera no seu mapa.

**[O guia detalhado da rede, passo a passo](NETWORK.pt.md)**: onde conseguir MySQL, o que escrever em cada servidor (exemplos prontos para hub, Anarquia e Survival), como mover os dados antigos, como verificar e o que significam os erros.

Verifique no jogo: `/ibe network` mostra todos os servidores, `/ibe doctor` encontra erros. → [CONFIG](CONFIG.pt.md#basics)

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

<a id="several-anarchies"></a>
### Várias Anarquias: dinheiro próprio em cada uma ou comum

Servidores grandes abrem Anarquia 1, 2 e 3 para dividir os jogadores. A regra é simples: **uma linha em `world-groups` é um mapa com dinheiro próprio.** À esquerda fica o nome do mapa, entre colchetes os seus mundos.

**Dinheiro próprio em cada Anarquia: cada uma em sua linha**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**Dinheiro comum em todas as Anarquias: todos os mundos em uma linha**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Linhas separadas | Uma linha |
|---|---|---|
| Dinheiro do jogador | próprio em cada uma | comum |
| Banco, depósito e casa do clã | próprios em cada uma | comuns |
| Base do clã | uma em cada | uma para todas |
| Ataques, guerras e pontos em `clans/clans.yml` | `anarchy1`, `anarchy2` são reconhecidas pela palavra `anarchy` | basta `anarchy` |

Se os mapas se chamam `anarchy`, `anarchy2`, `anarchy3` (o primeiro sem número), escreva-os você mesmo em `clans/clans.yml`, pois o nome exato vem primeiro:

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Depois `/ibe reload`. Decida antes de os jogadores chegarem: o dinheiro ganho em mapas separados não se soma ao juntá-los, e um mapa renomeado começa com saldos vazios. Não há ajuste à parte para clãs: eles seguem `world-groups`. Moedas com `per-world-group: false` (rubis) já são comuns a todo o servidor.

**Itens de uma Anarquia para outra (1.5.8).** Os jogadores os transferem por rubis com um aldeão: [Transferência de itens](#item-transfer) · [Exemplo: 4 Anarquias do começo ao fim](#item-transfer-example).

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
| Loja de doações | `donation-shop.disabled-maps` | `[hub]` | não há loja própria: o jogador escolhe antes o mapa que recebe a compra |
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
# plugins/IBEconomy/economy/map-transfer.yml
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
- Limite diário de `/pay` por moeda: `pay-limit` (ligado por padrão).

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

O dinheiro é verificado de novo na hora da troca; valem as mesmas proteções do `/pay`. `trade.max-distance: 32` (`0` — em qualquer lugar do mesmo mapa).

`trade.same-map: true` — os dois jogadores precisam estar no mesmo mapa. Se um for para outro mapa, a troca é cancelada e os itens voltam no próprio mapa.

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
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | vende o inventário todo pelos preços de `shops/prices.yml`; linha 2 vazia = tudo, ou um item. Funciona mesmo com `/sell` desligado |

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

<a id="windows"></a>
### Janelas em vez de comandos (1.5.7)

Antes alguns comandos respondiam no chat: "agora digite este comando". Agora um comando sem palavras abre uma janela e tudo se escolhe com um clique. Os comandos continuam: quem prefere digitar, digita como antes.

| Comando | Na janela | O mesmo no chat |
|---|---|---|
| `/termdeposit` | prazos e seus depósitos, o valor, retirar antes | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | escolher as moedas e o valor, ver quanto recebe | `/exchange rubies dollars 5` |
| `/loan` | pegar um empréstimo, pagar | `/loan take 1000` · `/loan repay all` |
| `/lend` | emprestar a um jogador, aceitar, pagar | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | o prêmio, comprar 1, 5 ou 10 bilhetes | `/lottery buy 5` · `/lottery info` |
| `/insurance` | o preço de cada número de dias | `/insurance buy 7` |
| `/account` | contas, membros, depositar, sacar | `/account create fam` · `/account deposit fam 100` |
| `/goal` | contribuir; um admin também cria, zera e apaga metas aqui | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | o botão "Pôr recompensa": cabeça → valor | `/bounty set Steve 500` |
| `/referral` | dizer quem convidou você, ver seus prêmios | `/referral Steve` |
| `/mapmoney` | de onde, para onde e quanto chega | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | temporadas passadas; prêmios e o tempo que falta | `/halloffame survival 2` |
| `/coins` · `/withdraw` | transformar dinheiro em moedas ou nota e de volta | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | o jogador é escolhido com um clique na cabeça | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | suas proteções: ir para casa, amigos, comprar bloco | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | o top com períodos e mapas | `/topkills week server` |
| `/treasury` · `/eco` | admins: pagar do tesouro, jogadores e seus saldos | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | pede o código no chat | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Janelas: metas do servidor, convidar amigos, dinheiro entre mapas, tesouro, minhas proteções" width="700"></a><br><sub>Janelas: metas do servidor, convidar amigos, dinheiro entre mapas, tesouro, minhas proteções</sub></p>

**Como escolher o valor.** Há valores prontos: o mínimo, um quarto, a metade e tudo. Outro: "Outro valor", escreva o número no chat. `-` cancela. O jogador está offline e fora da lista: "Escrever o nome".

- **O mapa** continua sendo escolhido com botões no chat, como em `/daily` e em `/exchange` no hub: ali é mais rápido.
- **Botões para seus menus.** `/ibe editor` → "Menus" → um botão → "Qualquer clique": os novos são `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` e `privats` (minhas proteções).
- **Amigos da proteção** também são adicionados com um clique: `/privat` → clique direito na proteção, ou "Membros" no menu dela.
- **Não quer janelas?** `menu.windows: false` em `interface/menu.yml` e `/ibe reload`: as respostas voltam ao chat.

<a id="bank-or-deposit"></a>
### Banco ou depósito a prazo?

| | Banco `/bank` | Depósito a prazo `/termdeposit` |
|---|---|---|
| Para quê | guardar: não se perde ao morrer | ganhar mais |
| Retirar | quando quiser | no fim; antes dá, mas sem o bônus |
| Juros | pequenos, a cada hora, enquanto o jogador joga e não está AFK | grandes, uma vez, no fim: +3% por semana, +15% por mês |
| Quanto cabe | pelo nível: 10.000 · 50.000 · 250.000 | semana: até 100.000, mês: até 500.000; três depósitos ao mesmo tempo |

A janela do banco mostra os juros e o próximo rendimento. **Banco cheio não rende nada**: não há espaço para os juros, então melhore-o ou saque um pouco. O relógio embaixo à direita leva aos depósitos.

<a id="bank"></a>
### Banco com juros

`/bank` — poupança separada da carteira. Lojas e `/pay` não podem gastá-la.

- Juros a cada `interest-interval-minutes`: poupança × `interest-percent`, mas não mais que `max-interest`.
- Jogadores AFK não recebem nada, então fazendas AFK não funcionam. Com os valores padrão, o nível 3 paga no máximo 400 por hora.
- `/bank upgrade` compra o próximo nível (mais capacidade, mais juros).

```yaml
# plugins/IBEconomy/economy/bank.yml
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

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Depósito a prazo: quanto volta e quando · cédula nominal</sub></p>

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

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · /lend entre jogadores</sub></p>

→ [Configurações: empréstimos, depósitos, seguro](CONFIG.pt.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Ganhar dinheiro

**Sem dólares no hub.** `no-income-maps: [hub]` no `config.yml` — nesses mapas não se ganha dinheiro por mapa: `/sell` e sell all, placas de venda, comerciantes sem mapa próprio, mobs e minério, câmbio para dólares, empréstimos, troca de cheques, códigos promo em dólares, o banco e os depósitos a prazo. Rubis (moeda global) não são limitados. `[]` — sem limite. No hub `/exchange` oferece botões de mapas no chat (`exchange.credit-maps`). → [Hub e mapas fechados](#map-limits)

<a id="playtime-reward"></a>
### Recompensa por tempo de jogo

A cada `interval-minutes` de jogo **ativo** o jogador recebe dinheiro. Ficar parado mais de `afk-minutes` não conta.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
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

**Bônus de sequência (1.4.5).** `daily.milestones` — prêmios extras no dia N da sequência, além do normal: por padrão 7 dias — 1000, 14 dias — 3000, 30 dias — 50 rubis e um anúncio. Cada dia: `amount`, `currency` (vazio — a moeda do /daily), `commands` (`%player%`, `%streak%`), `broadcast: true`. Perdeu mais que `reset-after-hours` — a sequência volta a 1 e os bônus podem ser ganhos de novo. Placeholder `%ibeco_daily_next_milestone%` — o dia do próximo bônus.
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
<sub>No hub, /daily pergunta o mapa · loteria, recompensa diária e /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Dinheiro por mobs e minério

Ligado por padrão. Dinheiro por mob e por minério, pago uma vez por minuto como uma linha do histórico; a barra de ação mostra `+valor`.

- **Nunca paga:** modo criativo, mobs de spawners/ovos/reprodução, golems, slimes divididos, minério colocado por jogador, toque suave.
- `chunk-kill-limit: 30` a cada 10 minutos — fazendas de mobs e farm AFK param de pagar.
- `hourly-cap: 2000`, `ores-only-in-mines`, mapas onde paga, bônus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Minas que se renovam

Uma caixa que se enche sozinha de minério, por exemplo no hub da anarquia. Só para admins (`ibeconomy.mine.admin`).

**Mais fácil com o mouse (1.5.6):** `/ibe editor`, também dentro de um hub protegido. [Passo a passo](#editor-mines)

**1. Selecione a área** — do jeito que preferir:

| Forma | Como |
|---|---|
| `/ibmine wand` | [o machado dourado](#golden-axe) do plugin: clique esquerdo — canto 1, clique direito — canto 2 |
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

`/sell hand|all|<item>`, `/worth [item]` — vender itens ao servidor. Ligado por padrão.

- Preços em `shops/prices.yml`: preços gerais e preços próprios de cada mapa (`0` — não é comprado nesse mapa).
- **1.4.8: preços para todos os itens do Minecraft.** `shops/prices.yml` tem cerca de 1200 itens: tábuas, blocos, comida, ferramentas, móveis. Os preços partem das matérias-primas (tronco 0.5, ferro 4, ouro 5, diamante 50): um item fabricado vale 90% dos ingredientes, então fabricar e vender mais caro não dá. O que as fazendas produzem fácil (pedra, bambu, linha, ossos, pérolas) paga pouco. Blocos de comando, ovos de geração, poções, livros encantados e shulkers não são comprados. Na atualização, o `shops/prices.yml` antigo é trocado por esta lista automaticamente (uma vez); o arquivo antigo fica como `prices.yml.before-1.4.8`.
- **Itens gastos** (1.4.8, `sell.damaged-items`): `scaled` — preço × durabilidade restante, `full` — como novo, `none` — não comprados. Shulker ou saco com itens dentro não é comprado.
- Itens com nome ou encantados não são comprados; `daily-limit` limita o dinheiro por dia.
- **Preços flutuantes** (desligados por padrão): cada `step` itens vendidos baixa o preço em `drop-percent`, nunca abaixo de `min-percent`; os preços se recuperam a cada hora.
- **Cada mapa tem seu próprio preço flutuante** (1.4.0, `floating.per-map: true`): trigo vendido na Anarquia fica mais barato só na Anarquia. Um [evento econômico](#economy-events) pode subir os preços do `/sell` (`sell-multiplier`).

<a id="referrals"></a>
### Indicações e códigos promocionais

- **Indicações:** um jogador novo digita `/referral <quem_convidou>` na primeira hora. Depois de 2 horas de jogo, os dois recebem uma recompensa e seus comandos rodam. Contas do mesmo IP não podem se convidar.
- **Códigos promocionais** (ligados por padrão, sem códigos até você adicionar): `/promo START2027` — valor, usos, por jogador, validade, permissão, comandos. → [Configurações](CONFIG.pt.md#more-features)

<a id="top-rewards"></a>
### Prêmios do top da semana e do mês

> [!TIP]
> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Missões, trabalhos, prêmios" → Prêmios dos tops. [Passo a passo](#editor-rewards).

A cada 7 dias os três jogadores que mais **ganharam** num mapa recebem 5000 / 3000 / 1000; a cada 30 dias, 15000 / 9000 / 3000. Separadamente em cada mapa.

- **Ganho** = vendas, mobs e minério, recompensa diária, recompensas, loteria, recompensas por cabeça, juros, indicações. Pagamentos de jogadores não contam, então não dá para comprar uma posição. `by: balance` ordena pelo dinheiro no fim do período.
- Os prêmios saem **do tesouro** — se faltar, o prêmio diminui. Recarregue: `/treasury add 20000 dollars anarchy`.
- Mais posições: `rewards: [10000, 5000, 3000, 1000, 500]`; um prêmio diário: `day: {days: 1, rewards: [500]}`; comandos por posição dão cargos ou itens.
- `/toprewards` — períodos, prêmios e tempo restante; `/toprewards payout week` paga agora (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Exemplo: top-rewards</b></summary>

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
      commands:            # uma lista por posição: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Proteções por bloco

> Requer **WorldGuard 7**. Comandos: `/privat`, `/phome`.

Um jogador coloca um bloco de proteção e surge em volta uma região do WorldGuard com ele como dono (prioridade 10). Cada mapa em `private-blocks.maps` tem suas próprias configurações e mundos; em outros lugares o bloco é um bloco comum.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Proteções de todos os tipos: dono, tamanho, durabilidade em corações, estado anti-raid, número</sub></p>

### Anarquia e sobrevivência

| | Anarquia | Sobrevivência |
|---|---|---|
| Tamanho | um cubo: 5×5×5 ... 71×71×71 | toda a altura do mundo |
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
| netherite | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**O que é vendido.** Num servidor novo (1.5.7), em `/privat shop` o ferro custa 500, o ouro 1500, o diamante 5000 e a esmeralda 15000 no dinheiro do mapa; os fabricados e minerados também valem. **Um servidor que atualiza mantém seus preços**: lá esses blocos têm preço 0 e ficam cinza no editor até você definir um preço — [com o mouse](#editor-shops). O de netherite (71×71) só se compra por 20 rubis em `/privat shop`; o fabricado é um bloco normal. Os mapas são ligados em `/ibe editor` → Funções → Privados: Anarchy / Survival. Os nomes dos mundos ficam em `worlds`.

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
| `/privat holo off` · `on` | Remover ou mostrar o texto acima do seu bloco. `/privat holo` — janela para escolher as linhas (dono, tamanho, corações...) |
| `/privat effects` | invisibilidade, resistência (rubis), pressa, velocidade, regeneração, visão noturna (dinheiro) — por 1 hora dentro da proteção |
| `/privat add\|remove <jogador>` | membros |
| `/phome [n]` · `/privat sethome` | teleporte para sua proteção (5 s parado). Ao lado do bloco de proteção, mesmo debaixo da terra: na mesma sala (1.5.7). `/privat sethome` — seu próprio ponto |
| `/privat shop` | comprar blocos de proteção, por exemplo no hub da anarquia. Do hub: escolha um mapa, o bloco espera no `/ibmail` dele |
| `/privat give <jogador> <tipo>` | admin: dar blocos de proteção |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Loja de privados · menu do privado · linhas do letreiro · abrir ao clã · anti-raid</sub></p>

> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Menus" → "Loja de blocos de proteção". [Passo a passo](#editor-shops).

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
# plugins/IBEconomy/land/private-blocks.yml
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

**Mais fácil com o mouse (1.5.6):** marque a casa com [o machado dourado do plugin](#golden-axe) e escolha o preço no editor, sem comandos do WorldGuard. [Passo a passo](#editor-realty)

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
# plugins/IBEconomy/land/realty.yml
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

> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Menus" → "Loja de doações". [Passo a passo](#editor-shops).

`/donateshop` — um menu de `shops/shop.yml`. Cada item: slot, ícone, nome, descrição (`%price%`), preço, moeda, comandos de console (`%player%`, `%uuid%`), permissão e `once` (uma compra por jogador). Textos no idioma do jogador: `{t:chave}` — uma linha de `lang/*.yml`, `{key:<modelo>}` — o nome da chave dessa caixa. As chaves de caixas na loja são físicas (`... 1 item`).

**Uma loja por mapa (1.3.4).** `shops:` no `shops/shop.yml` guarda uma loja por mapa: `shops.default` — chaves e kits para todo mapa sem seção própria, com o nome do mapa no título; adicione `shops.virus:` etc. para um mapa próprio. O dinheiro é cobrado no mapa da loja. `/donateshop virus`, um botão `shop:virus` ou `/ibholo create shop virus` abrem a loja do Virus de qualquer lugar; o que for comprado no hub para outro mapa espera o jogador entrar nele (`delivery: map`, cargos — `delivery: now`). `donation-shop.disabled-maps: [hub]` — ali `shops.default` não abre. Um `shops/shop.yml` antigo (só `items`) é convertido sozinho ao iniciar: seus itens vão para `shops.default`, a loja do hub é adicionada e o arquivo antigo fica como `shop-old.yml`.

**Lojas próprias, itens por cargo e descontos (1.3.5).** Além das lojas de mapa, `shops:` aceita lojas com qualquer nome: `shops.vip:` com `map: anarchy` é uma segunda loja no Anarchy (sem `map:` — o mapa onde o jogador está). Abre com `/donateshop vip`, um botão ou NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, do Citizens `ibe open %player% shop:vip`) ou um holograma `/ibholo create shop vip`. O Tab sugere só as lojas que o jogador pode abrir.
- `permission` / `permission-name` na loja — quem pode abri-la; os outros veem «Esta loja é só para VIP».
- `permission` / `permission-name` num item — o item aparece com «🔒 Só para Legend» na descrição e não pode ser comprado. `hide-locked: true` na loja esconde esses itens (desligado por padrão).
- `owned-permission: "group.vip"` — quem já tem vê «✔ Você já tem» e não paga duas vezes (os cargos do hub usam).
- `once: true` — após a compra o item mostra «✔ Comprado».
- `discounts: {"group.vip": 5, "group.legend": 15}` na loja ou no item — vale o maior desconto do jogador, o preço antigo aparece riscado. No hub é um desconto no próximo cargo.
O novo `shops/shop.yml` traz exemplos: `vip` (só VIP, com um item só para Legend), `legend` (itens de uma vez), `mixed` (para todos, itens para VIP, Premium, Legend, descontos por cargo). Os exemplos são adicionados sozinhos uma vez também a um `shops/shop.yml` existente (`vip` e `mixed` em `anarchy`, `legend` em `survival` — troque `map:` pelos seus mapas ou remova); suas lojas ficam, exemplos apagados não voltam. A loja do hub também recebe uma vez o desconto no próximo cargo e «Você já tem», se vende os cargos padrão; seus preços ficam.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Loja de cargos: um item para cada cargo</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Modelos de holograma shop-vip, shop-legend e shop-mixed</sub></p>

**Sua própria loja em 4 passos (1.3.6).**
1. No `shops/shop.yml` copie qualquer loja com nome (por exemplo `mixed`) dentro de `shops:` e dê seu nome, por exemplo `prizes:`; defina `map:`, `title: "&aPrêmios · %map%"` e seus itens.
2. `/ibe reload` — o plugin cria sozinho o modelo de holograma `shop-prizes` no `holograms/holograms-templates.yml` (o título vem da loja, o clique a abre). Mude ali cores, ícone e linhas como em qualquer modelo.
3. Coloque: `/ibholo create shop-prizes`.
4. Uma loja sem seu próprio `map:` abre no mapa onde o jogador está. Para vendê-la do hub para um mapa escolhido, adicione o mapa: `/ibholo create shop-prizes anarchy` — o holograma mostra a Anarquia e abre a loja com dinheiro da Anarquia (o comprado é entregue na Anarquia). O mesmo com `/donateshop prizes anarchy` ou um botão `shop:prizes:anarchy`.
4. Ou ligue a loja de outro jeito: botão `/ibholo create button shop:prizes` (mostra «Prêmios»), NPC `/ibtrader set <id> action shop:prizes`, Citizens e outros plugins de NPC — comando de console `ibe open %player% shop:prizes`, ou `/donateshop prizes`.
O modelo é criado uma vez: apagado, não volta (lista `shop-templates-made` no fim do `holograms/holograms-templates.yml`; tire o nome para criar de novo).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Loja de doações · empréstimos</sub></p>

**Promoções (1.4.0).** Num item de `shops/shop.yml`:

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
50$ por semana por cada proteção de bloco do jogador; sem proteções — nada a pagar.
</details>

**1.4.3: qual mapa paga.** No hub (`no-income-maps`) nada é cobrado e não aparece «não pago» — o pagamento espera o jogador entrar num mapa. `maps: [survival]` — sempre cobrar do saldo de Survival, esteja o jogador onde estiver. Com dois mapas (`maps: [survival, anarchy]`) a cobrança continua única: do mapa onde o jogador está, senão do primeiro. Proteções diferentes em mapas diferentes com preços diferentes — crie dois pagamentos, cada um com seu mapa:

<details>
<summary><b>Exemplo: imposto diferente em dois mapas</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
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

➡ [Todos os hologramas e seus comandos](#all-holograms)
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
| `shop-vip` · `shop-legend` · `shop-mixed` | as lojas de exemplo do `shops/shop.yml` em suas cores: VIP dourada, Legend roxa, para todos azul; clique — essa loja (`shop:vip` …) | `/ibholo create shop-vip` |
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
| `market` | preços da bolsa de 5 itens: compra, venda e variação do dia; com um mapa — os preços dele até no hub; clique — a bolsa | `/ibholo create prices market anarchy` |
| `orders` | os 5 pedidos mais valiosos de um mapa e quantos há; clique — os pedidos desse mapa, também do hub | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **pessoais**: cada um vê seu dinheiro, sua sequência, seu nick | `/ibholo create balance` |
| `button` | um botão que abre um menu | `/ibholo create button shop` |

Todos os botões usam este modelo; o texto vem da ação (`casino:jackpot` → «Jackpot», `shop:prizes` → o nome da loja), o ícone é escolhido sozinho (`icon: auto`). Mude `button` no `holograms/holograms-templates.yml` e todos mudam; para um botão com outro estilo copie `button` com outro nome (`button-gold`, `needs: action`) e coloque com `/ibholo create button-gold casino:jackpot`.

Exemplo — um botão dourado: adicione isto em `templates:` no `holograms/holograms-templates.yml`, `/ibe reload`, depois `/ibholo create button-gold casino:jackpot` (ou qualquer outra ação).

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
/ibholo set old line-spacing 0.2                         # faixa transparente entre as linhas (modo lines); 0.1 — sem espaço
/ibholo set old hint off                                # sem a linha «Clique para abrir», o clique funciona (1.5.6)
/ibholo set old two-sided on                            # um holograma parado legível dos dois lados (1.5.6)
/ibholo set old padding-top 0.5                          # aceita frações: 0.3, 0.5, 1.5 (padding-bottom também)
```

`world-survival`, `world-anarchy` e `world-hub` são placas prontas sobre portais: título animado, fundo colorido, textos no idioma do servidor. `world-hub` é pessoal: cumprimenta cada jogador pelo nome e mostra quem está online no total e em cada mapa (`%ibeco_online_maps%`). Copie qualquer uma em `holograms/holograms-templates.yml` com seu próprio nome para o seu mundo. No modo `lines` cada linha é uma faixa separada; hologramas pessoais sempre usam um fundo.

**Várias linhas de uma vez e um holograma fixo (1.4.2).** `/ibholo text virus add &fExplore um mundo novo!\n&eTrens • Barcos • Transporte\n&aSuas aventuras começam aqui!` adiciona três linhas num comando (`\n` entre elas). Vários ajustes num comando: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Uma mensagem de chat cabe 256 caracteres — divida uma lista longa em dois comandos. Por padrão o holograma vira para cada jogador; `/ibholo set <nome> facing fixed` congela-o de frente para onde você está (fique na frente e digite o comando), `facing north|south|east|west` ou graus — pelos pontos cardeais, `facing vertical` — vira só para os lados, `facing player` — volta a seguir.

**Holograma pessoal e a cabeça do jogador (1.4.5).** `/ibholo set <name> personal on` — cada jogador vê o holograma no seu idioma (textos `{t:chave}`) e com os próprios valores do PlaceholderAPI. `off` — um para todos, `default` — como no modelo. Com `icon PLAYER_HEAD` cada um vê **a própria cabeça** acima. Uma placa de boas-vindas no spawn:
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — fica parado olhando para onde você está ao digitar o comando. Textos prontos em `lang/<idioma>.yml`: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — altere-os ou adicione suas chaves.

Todas as animações desligadas: `holograms.animations: false`. Textos, cores, ícones e seus próprios modelos estão em `holograms/holograms-templates.yml` — cada linha pode usar `{anim:…}`, `{bar:…}`, `{if:…}` e `%placeholders%`; o arquivo explica tudo.

<a id="personal-holograms"></a>
**Hologramas pessoais**

`balance`, `daily`, `welcome` e qualquer modelo com `personal: true` mostram a cada jogador os próprios números: um holograma, e cada um vê seu saldo, sua sequência e seu nick. Qualquer placeholder de jogador funciona, inclusive os do PlaceholderAPI de outros plugins.

**1.4.5: qualquer holograma pode ser pessoal** — `/ibholo set <nome> personal on` (`off` — um para todos, `default` — como no modelo). Cada um o vê no seu idioma e com seus placeholders. Com `icon PLAYER_HEAD` cada jogador vê **a própria cabeça** com sua skin. O ícone se move por `icon-motion` mesmo com `animation: false`. Textos prontos para o spawn em 10 idiomas: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Hologramas clicáveis e botões**

Clique direito abre um menu: o holograma `top` abre o top, `lottery` — um bilhete, `daily` — a recompensa. Qualquer holograma: `/ibholo set <nome> click <ação>`; um botão separado: `/ibholo create button <ação>`. Um top abre o top do mapa que mostra (o top da Anarquia no hub abre o top da Anarquia). Cliques em câmbio, meta, loteria, seguro e recompensas também enviam botões no chat que colocam o comando na linha do chat — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —; o jogador completa e aperta Enter.

Ações: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<comando do jogador>`, `console:<comando de console com %player%>`. As mesmas ações abrem menus a partir de NPCs de outros plugins: `ibe open %player% <ação>`.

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

**Cabeça com a skin real em servidores offline (1.4.5).** A cabeça da saudação usa a skin do jogador no servidor (CMI, SkinsRestorer) — chega de Steve. A saudação espera a skin até `join-message.head.wait-seconds` (5) segundos; sem skin — a imagem de `join-message.head.url`, depois Steve.

<a id="public-top"></a>
### Top público e notificações

- **Top público** — `http://<ip-do-servidor>:8156/` para jogadores: top de todos os tempos, da semana e do dia, abas de moedas e mapas, cabeças. Sem login, só nomes e valores.
- **Notificações** — `+500$` acima da barra de itens e um som quando chega dinheiro.
- **NPCs e botões** — `ibe open %player% bank|top|shop|daily` como comando de console do Citizens, FancyNpcs ou DecentHolograms.
- **Cabeças na página do top (1.4.5)** — `public-top.head-source: skin`: rostos pelas skins, servidos pela própria página (`/head/<uuid>.png`) e guardados em `heads.yml`. `url` — só `head-url`, como antes.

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

- `/history` (1.6.1): o dinheiro que entrou aparece em verde com + e o que saiu em vermelho com −. O funil embaixo escolhe o que mostrar: transferências, banco, lojas, trabalhos e prêmios, jogos, admin, impostos. O mesmo por comando: `/history shop`.
- `/eco history <jogador>` mostra `#id` em cada linha — clique ou `/eco undo <id>` desfaz (um pagamento volta ao remetente).
- `/eco stats 7` — dinheiro criado e removido por tipo; o painel web tem gráficos por dia, semana, mês e semestre.
- `/ibe players` — menu de admin: jogadores, saldos, histórico, dar e tirar com um clique.

No chat uma operação ocupa uma linha: data, valor com sinal, tipo, com quem e saldo depois. Aponte para ver o resto: mapa, nota, número. Embaixo: voltar, próxima e o que mostrar.

**De onde veio o dinheiro? `/eco audit` (1.6.2)**

`/eco history` mostra um jogador, `/eco audit` mostra todos de uma vez. Só mostra, não muda nada.

```
/eco audit                 # tudo do último dia
/eco audit 7d admin        # o que os admins deram e tiraram em uma semana
/eco audit 24h >100000     # só valores altos
/eco audit top 7d          # quem mais recebeu do servidor
/eco history Steve shop 2  # um jogador; tipo e página
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit: as últimas operações de todos os jogadores" width="640"></a><br><sub>/eco audit: as últimas operações de todos os jogadores</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="/eco history no chat e os filtros: lojas, transferências, banco, trabalhos, jogos, admin, impostos" width="800"></a><br><sub>/eco history no chat e os filtros: lojas, transferências, banco, trabalhos, jogos, admin, impostos</sub></p>

  - O valor por clique é `admin-menu.step` (100 por padrão): clique esquerdo — dar, clique direito — tirar, com Shift — ×10.
  - Botão **Mapa** (canto inferior direito, 1.4.4): em qual mapa os dólares e outro dinheiro por mapa são dados e tirados. Clique esquerdo — próximo mapa, clique direito — anterior; a descrição marca o escolhido. Os saldos do menu são desse mapa.
  - O hub (`no-income-maps`) nunca é oferecido: se o jogador está no hub, o primeiro mapa com dinheiro é escolhido. Rubis e outras moedas globais são iguais em todos os mapas.
  - Exemplo: o jogador está no hub e precisa de 1000$ no Anarchy → `/ibe players` → a cabeça dele → **Mapa** até «Anarchy» → Shift + clique esquerdo nos dólares.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — clique para desfazer · /ibe players</sub>
</p>

<a id="backups"></a>
### Backups

> [!TIP]
> [Cópia de segurança completa](#full-backup) (1.6.0): todo o banco de dados e todos os arquivos em um só pacote.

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

**[Para desenvolvedores: API](API.md)**


<a id="template-texts"></a>
### Textos dos modelos e chaves `{t:…}`

Os modelos de hologramas, comerciantes e caixas mostram textos por chaves como `{t:ht-top-title}`. Uma chave é uma linha de `lang/<idioma>.yml` no idioma do servidor (`language`; hologramas pessoais — no idioma do jogador), então trocar o idioma traduz tudo de uma vez. Nos arquivos de modelos, cada chave tem uma dica com seu texto: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Chaves | Onde |
|---|---|
| `ht-*` | hologramas (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | nomes dos comerciantes, subtítulos e a linha "clique" (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | nomes das caixas, raridades, totens mágicos (`cases/cases-templates.yml`) |

- **Mudar em todo lugar:** procure a chave em `plugins/IBEconomy/lang/<idioma>.yml`, edite o texto, `/ibe reload`. Todos os hologramas, comerciantes e caixas com essa chave mudam.
- **Mudar em um só lugar:** escreva seu próprio texto no modelo em vez da chave, por exemplo `name: "&e&lMinerador Zé"`. Um texto próprio é igual em qualquer idioma.
- Atualizações nunca sobrescrevem seus textos: o plugin só adiciona chaves novas que faltam.

---

<a id="traders"></a>
## 15. Comerciantes (NPC)

Comerciantes próprios, sem Citizens nem outros plugins: um mob — um aldeão de qualquer profissão e bioma, um comerciante ambulante, um piglin... — fica parado, vira-se para os jogadores, é invulnerável e tem um nome animado acima da cabeça. Um clique abre sua janela. Jogadores Bedrock clicam normalmente.

Os comerciantes aparecem mesmo onde o WorldGuard ou outra proteção proíbe mobs (`mob-spawning deny` no hub). Não podem ser movidos, empurrados nem feridos; se algo deslocar um, ele volta ao lugar. Qualquer mob pode ser comerciante (`/ibtrader create <id> <mob>`, o Tab mostra a lista inteira: zombie, witch, pig, panda...), menos chefes e suportes de armadura. Um comerciante não queima no sol (zumbis, esqueletos), não vira outro mob (zumbi em afogado, piglin em zumbi, aldeão em bruxa) e não se teleporta (endermen).

**O rótulo sobre um comerciante** (1.4.1) é um modelo de holograma — `trader` em `holograms/holograms-templates.yml`, lá cada ajuste é explicado. Mude-o e todos os comerciantes mudam: linhas, cores, animações, largura, fundo, tamanho, moldura, até linhas pessoais com placeholders. Um visual próprio para alguns: copie o bloco `trader`, renomeie (`trader-vip`), `/ibe reload` e `/ibtrader set <id> label trader-vip` (`label default` — voltar, `label off` — o rótulo simples). Nas linhas: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. A dica de baixo: `/ibtrader set <id> hint off` — nenhuma, `hint <texto>` — própria, `hint on` — pelo modo. O modelo de todos — `traders.label-template` no `shops/traders-settings.yml`.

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
| `builder` · `home-goods` (1.4.8) | vende blocos de construção · tudo para a casa (móveis, luz, bancadas); recompra pelos preços do `/sell` | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | abre o banco, o câmbio, `/realty`, blocos de proteção, a loteria | action |
| `croupier` | abre o menu do [cassino](#casino) (ou um jogo: `action casino:<jogo>`) | action |
| `coin-merchant` | itens por [moedas](#banknotes) na janela de aldeão | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | abre o [leilão](#auction), o [correio](#mail), as [missões](#quests), o [passe de temporada](#season-pass), a [lista de eventos](#economy-events); com mapa: `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | abre a loja do mapa (`/shop`); o nome mostra o mapa: «Loja · Anarchy» | action |
| `shop-clerk` · Loja `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | abre a loja de doações, uma caixa (`case:common` — troque pela sua), `/sell`, recompensas, o seguro, a recompensa diária | action |

**Um modelo sem NPC** — por botão de menu, holograma ou seu próprio NPC (1.4.8: construtor e casa):

```text
[action] trader:builder                        # botão de um menu próprio
/ibholo set shopsign click trader:home-goods   # holograma
/ibtrader create build builder                 # NPC construtor
```

Com um mapa no final, o atendente abre logo o menu desse mapa: `/ibtrader create auk auctioneer anarchy` (também quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Loja — compra e vende por dinheiro

Segure um item: `/ibtrader additem <id> <preço de venda> <preço de compra> [quantidade] [estoque]` (`0` — não vende / não compra; o item é salvo inteiro, com nome e encantamentos). `/ibtrader addcommand <id> <preço> <comando>` vende um comando — cargo, kit; o ícone é o item na mão.

- Clique esquerdo compra um lote, Shift — 8 de uma vez; clique direito vende, Shift — tudo. O botão de baixo alterna comprar / vender (útil no Bedrock).
- Um comprador (`ore-buyer`, `hunter`...) só compra: o jogador vende seu minério ou drop com clique direito; um clique esquerdo nesse item avisa isso.
- Dinheiro do mapa onde o comerciante está. As compras vão para o tesouro (`buy-to-treasury`); o que ele compra é dinheiro novo ou pago pelo tesouro (`sell-from-treasury`).
- Por item em `shops/traders.yml`: `stock` e `restock-minutes`, `daily-limit` por jogador, `permission`, preço de compra variável (`price-drop-percent` a cada `price-drop-step` vendidos, nunca abaixo de `price-min-percent`, recupera a cada hora).
- **1.4.5:** o preço de venda sobe quando compram muito: `price-rise-percent` a cada `price-rise-step` comprados, até `price-max-percent` (200 % por padrão), voltando a cada hora. `traders.floating-prices: false` — todos os preços dos comerciantes fixos.
- **1.4.8: uma só economia.** Os compradores pagam 1.3 × o preço do `/sell` em `shops/prices.yml`; a venda a jogadores nunca fica abaixo de `/sell` × 2. Na atualização para 1.4.8 todos os modelos e todos os comerciantes colocados são recalculados uma vez (arquivos antigos: `*.before-1.4.8`).
- **1.4.8: uma loja, várias entradas.** Um NPC criado a partir de um modelo não copia as ofertas: ele aponta para o modelo. Todos os NPCs, botões de menu e hologramas desse modelo abrem a mesma loja: as mesmas ofertas e preços, um limite diário comum, um estoque comum. A loja funciona mesmo sem NPC colocado; editar as ofertas de qualquer NPC dela muda para todos (salvo em `shops/traders-templates.yml`). NPCs colocados antes com as mesmas ofertas são ligados sozinhos na atualização (arquivo antigo: `traders.yml.before-shops`).
- **Pelo menu — para todos (1.5.4).** Qualquer jogador abre um comerciante por botão de menu (`trader:ore-buyer`) sem ir ao NPC. Só para ranks? Escreva no `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (uma loja: `ibeconomy.trader.remote.ore-buyer`) e dê ao grupo. Clique esquerdo compra, direito vende.
- **1.4.8: o menu Comerciantes** — `menus/traders.yml` (`/ibmenus open traders`, um botão em `/menu`): todos os comerciantes do servidor num menu. Um comerciante aberto de um menu tem o botão **Voltar**; no `/ibmenu` o botão Comerciantes substituiu Prêmios do top (continuam em `/top`).

**Exemplo: um comprador de minérios em todo lugar.** Cada linha abre a mesma loja — ofertas, preços e limites diários compartilhados. Um NPC com skin de jogador (Citizens, FancyNpcs…) executa o comando do console ao clicar; NPCs e hologramas não precisam de permissão. O pagamento é na moeda do mapa onde o jogador negocia.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 restaura uma vez os menus padrão.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` e `shops/traders.yml` voltam ao padrão da 1.4.8, assim como os botões do `/ibmenu` (`menu.buttons`, `menu.admin.buttons` no `config.yml`). Arquivos antigos: `menus/before-1.4.8/` e `config.yml.before-1.4.8`. Seus menus com outros nomes não são tocados; depois da atualização tudo pode ser editado de novo.

**Exemplo: um NPC com ofertas próprias (não uma loja compartilhada).** Crie o comerciante **sem modelo** — `villager`, `zombie`, `piglin` ou qualquer outro mob. As ofertas ficam em `shops/traders.yml` e são só desse NPC. Segure o item na mão e adicione; mantenha o preço de recompra no máximo `/sell` × 1.3 para a economia continuar justa. Limites diários, reposição e preços flutuantes são definidos por oferta em `shops/traders.yml`.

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

Um holograma ou botão pode abrir um comerciante: `/ibholo set <nome> click trader:<id>`. Comerciantes colocados são salvos em `shops/traders.yml`, modelos em `shops/traders-templates.yml`, o estoque em `traders-state.yml`. → [Configurações](CONFIG.pt.md#traders) · [Textos dos modelos](#template-texts)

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

O `cases/cases-settings.yml` guarda o **padrão** para todas as caixas: `cases.animation` em um bloco, `cases.menu-animation` sem bloco (holograma, NPC, `/ibe open`). Cada caixa pode ter **a sua** `animation:` em `cases/cases-templates.yml` — então vale ela, e as outras caixas mantêm o padrão. As caixas incluídas: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Sem bloco, `roulette`, `wheel`, `blind` e `quad` também funcionam; `circle`, `spin` e `beam` viram `menu-animation`. Prêmios épicos e lendários têm fogos de artifício e anúncio no chat e no Discord.

| Animação | O que os jogadores veem |
|---|---|
| `circle` (padrão) | os prêmios giram sobre o bloco e somem um a um; o sorteado sobe ao centro |
| `spin` | o item sobre o bloco muda rápido, desacelera e para no prêmio |
| `beam` | uma coluna de luz sobe da caixa, o prêmio voa para cima com um clarão |
| `quad` | 4 baús aparecem em volta da caixa e abrem um após o outro; o prêmio está no mais próximo do jogador. Sem bloco: em volta do jogador |
| `roulette` | um menu de roleta como no CS:GO (padrão para `menu-animation`) |
| `wheel` | os prêmios ficam em círculo no menu, uma luz gira e para no prêmio |
| `blind` | 7 cartas fechadas — o jogador escolhe uma (após 20 segundos abre sozinha) |

Durante uma animação no bloco, a tampa do baú, baú do End, shulker ou barril abre e fecha de novo.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menus das caixas, a roda, escolher carta, abertura no bloco, chaves físicas na loja e /ibcase keys</sub></p>

<a id="case-look"></a>
### A aparência de uma caixa

Cada ajuste abaixo está na seção `cases` do `config.yml` (padrão para todas as caixas) e pode ser definido para uma caixa em `cases/cases-templates.yml`. A linha da caixa vale; sem linha — o padrão do `config.yml`. Os dois arquivos não se sobrepõem de outra forma.

| Ajuste | Valores |
|---|---|
| `effect` | partículas ao redor da caixa: `helix` (espiral) · `ring` (anel) · `vortex` (redemoinho) · `beacon` (coluna) · `sparkle` (faíscas) · `flame` · `none`. Padrão `ring`; as incluídas: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | cor das partículas `"#RRGGBB"`; vazio — a cor própria do efeito |
| `above` | o que flutua sobre a caixa: `none` (só o texto, padrão) · `key` (a chave) · `preview` (prêmios em sequência) |
| `hologram` | o texto sobre a caixa: `true` (padrão) / `false` |
| `animation` | a animação de abertura, veja a tabela acima |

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

**O texto sobre uma caixa.** Toda caixa nova é colocada com o texto. Para tirar de uma: Shift + clique direito na caixa → o botão do texto. Para tirar de todas de um tipo: `/ibe editor` → caixas → o tipo → a placa embaixo à direita, Shift + clique.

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

- Todo o conteúdo fica em `cases/cases-templates.yml`, seção `cases`: `price` e `currency` (`dollars` ou `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` e a lista `rewards`. Depois — `/ibe reload`.
- Uma caixa nova — copie um modelo com outro nome (`vip-case:`), altere e coloque: `/ibcase create spawn3 vip-case`.
- Adicionar um item da mão com nome e encantamentos: `/ibcase additem <modelo> <raridade> <peso>`; quanto maior o peso, mais vezes sai — os jogadores veem as porcentagens no menu.
- Caixas colocadas ficam em `cases/cases.yml` (mundo, bloco, modelo); `/ibcase delete <id>` remove a caixa, o bloco volta a ser normal.

<a id="case-own"></a>
### A sua própria caixa

1. Copie qualquer modelo em `cases/cases-templates.yml` (seção `cases`) com um id novo, por exemplo `vip-case:`. O id é o que você digita em comandos e placeholders; `name` é o que os jogadores veem.
2. Defina `name`, `icon`, como ela abre (`key`, `price` + `currency`, `free-every-hours`) e, se quiser, sua própria `animation`, `effect`, `above`. Depois `/ibe reload`.
3. Olhe para **qualquer bloco** a até 6 blocos — um baú, um shulker, um barril, um sinalizador, um bloco decorativo — e digite `/ibcase create vipspawn vip-case`.
4. Pegue **qualquer item** na mão — encantado, renomeado, com descrição, melhorado — e digite `/ibcase additem vip-case epic 5`. O item é salvo inteiro; repita para cada prêmio. Dinheiro, cargos, chaves, totens e comandos são escritos em `rewards` à mão. Ou com o comando `/ibcase addprize`, veja [o exemplo](#case-maps).
5. Chaves: `/ibcase givekey <jogador> vip-case 1 item`, na loja — `ibcase givekey %player% vip-case 1 item`. Os placeholders usam o mesmo id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Ou monte a caixa inteira no jogo, sem abrir o arquivo — tudo é salvo na hora em `cases/cases-templates.yml`, sem recarregar:

```text
/ibcase template create vip-case                                                               # uma caixa vazia
/ibcase template create vip-case donate                                                        # uma cópia de donate
/ibcase template set vip-case name &d&lVIP case                                                # o que os jogadores veem
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # ícone, preço, chave, animação, partículas...
/ibcase template set vip-case animation default                                                # voltar ao valor do cases/cases-settings.yml
/ibcase template info vip-case                                                                 # ajustes e prêmios numerados
/ibcase template removeitem vip-case 3                                                         # remover o prêmio nº 3 (admins também veem os números no menu da caixa)
/ibcase template delete vip-case                                                               # apagar (só se não estiver em nenhum bloco)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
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

<a id="case-maps"></a>
### Uma caixa, prêmios próprios em cada mapa (1.5.0)

A caixa e a chave são as mesmas em todo lugar, mas cada mapa pode ter seus próprios prêmios. O jogador compra uma chave de doação e decide onde abrir: no Survival sai uma coisa, no Anarchy outra. Não é preciso um segundo modelo. Só admins com `ibeconomy.case.admin` podem fazer isso (operadores por padrão).

**Copie e teste.** Primeiro no Survival:

```text
/ibcase template map donate here empty               # vá ao Survival e dê a ele uma lista própria, vazia por enquanto
/ibcase addprize donate common 40 money 5000         # dinheiro do mapa
/ibcase addprize donate common 25 item DIAMOND:16    # um item
/ibcase addprize donate rare 15 money 50 rubies      # rubis
/ibcase addprize donate rare 10 rank vip 7d          # um rank por 7 dias
/ibcase addprize donate epic 6 totem keeper 7        # um totem mágico por 7 dias
/ibcase addprize donate epic 3 key legendary 1       # uma chave de outra caixa
/ibcase create survival1 donate                      # olhe para um baú: ele vira a caixa (se já existe, pule)
```

Depois no Anarchy:

```text
/ibcase template map donate here empty               # vá ao Anarchy: a mesma caixa, outros prêmios
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # níveis de XP
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # um comando do console; depois de | vem o nome no menu
/ibcase create anarchy1 donate
```

Confira:

```text
/ibcase givekey Steve donate 2                       # dê duas chaves a si mesmo e abra os dois baús
```

- Quando um mapa tem lista própria, os comandos mudam a lista **do mapa em que você está**. Para indicar o mapa, acrescente no fim `@anarchy`, `@here` (este mapa) ou `@all` (prêmios comuns). Assim dá para configurar tudo pelo hub.
- `/ibcase template map donate here copy` — começar com uma cópia dos prêmios comuns em vez de uma lista vazia; `reset` — remover a lista do mapa e voltar aos comuns.
- `/ibcase template info donate` — prêmios numerados deste mapa; `/ibcase template removeitem donate 3` — remover o prêmio 3; `/ibcase additem donate epic 5` — adicionar o item da mão com nome e encantamentos.
- Mapas sem lista própria (ou com a lista vazia) usam os prêmios comuns de `rewards`.
- Preço, chave, aparência, garantia e limite diário são comuns a todos os mapas. Uma caixa no hub colocada para um mapa (`/ibcase create hub1 donate anarchy`) dá os prêmios desse mapa; os itens chegam quando o jogador entra nele.
- As mudanças valem na hora, sem recarregar.

**O mesmo no arquivo** `cases/cases-templates.yml`. Os comandos escrevem exatamente isto e você pode editar à mão, depois `/ibe reload`:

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
    rewards:             # para mapas que não estão em maps
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

Na atualização, cada caixa recebe uma única vez a linha `maps: {}`. Vazio significa prêmios comuns em todo lugar, como antes; seus prêmios e preços não mudam e o arquivo antigo fica como `cases-templates.yml.before-1.5.0`.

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
- **A loja de doações vende chaves físicas** de todas as caixas com chave: `ibcase givekey %player% <modelo> 1 item` no `shops/shop.yml`. O nome da chave e os textos da loja seguem o idioma do jogador (`{key:donate}`, `{t:shop-price}`). Sem `item`, o comando dá uma chave virtual — útil para admins, prêmios do top, códigos promocionais e recargas no site.
- Uma chave ganha numa caixa é **virtual**: o chat diz «chave virtual» e mostra onde ela está (`/ibcase keys`, o menu da caixa).
- Um botão, holograma ou NPC abre o menu de uma caixa: `/ibholo set <nome> click case:donate`, `/ibe open <jogador> case:donate`.

<a id="case-prizes"></a>
### Prêmios, ranks e justiça

- Um prêmio é um item (salvo da mão com nome e encantamentos), dinheiro de qualquer moeda, um rank por um tempo (`{rank: vip, time: 7d}`), uma chave de outra caixa, um totem mágico, níveis de XP ou quaisquer comandos.
- Os ranks são grupos do LuckPerms em `cases/cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra com pesos 30–55. Renomeie-os e adicione os seus; um rank temporário usa `parent addtemp ... accumulate` e prolonga o que o jogador já tem.
- Se sair um rank **menor** que o do jogador, o prêmio é sorteado de novo (`lower-rank: reroll`, padrão). Com `lower-rank: compensate` o jogador recebe de volta o que gastou — a chave ou o dinheiro — e pode abrir de novo.
- Desde 1.3.6 o mesmo vale para um cargo que o jogador **já tem**: nunca sai duas vezes. No menu da caixa esse cargo mostra «✔ Você já tem» (ou «✔ Você tem um cargo maior») e «No lugar sai outro prêmio» (com `compensate` — a chave ou o dinheiro volta).
- Garantia (`pity`): depois de N aberturas seguidas sem prêmio épico, a próxima é épica ou melhor. `daily-limit` — aberturas por dia, `free-every-hours` — uma abertura grátis.
- O prêmio é salvo antes da animação: se o jogador sair ou o servidor parar, ele o recebe na próxima entrada.

<a id="totems"></a>
### Totens

O **totem da imortalidade** comum é um prêmio simples. **Totens mágicos** funcionam enquanto estão na mão secundária e somem quando acabam seus dias (`totems` em `cases/cases-templates.yml`):

| Totem | Efeito |
|---|---|
| `luck` | Sorte e **+20% de dinheiro** no `/sell` |
| `miner` | Pressa II |
| `night` | Visão noturna |
| `speed` | Velocidade II e super pulo |
| `keeper` | em qualquer lugar do inventário: ao morrer, itens e XP ficam, o totem quebra |

Totens não podem ser jogados nem colocados. Dar manualmente: `/ibcase givetotem <jogador> luck 3`.

Caixas colocadas são salvas em `cases/cases.yml`; conteúdo e preços, em `cases/cases-templates.yml`. → [Configurações](CONFIG.pt.md#cases) · [Textos dos modelos](#template-texts)

---

<a id="casino"></a>
## 17. Cassino

Nove jogos em um menu: `/casino` abre uma janela com um ícone bonito para cada jogo — um clique abre o jogo. O cassino vem **ligado** (`casino.enabled: true`): são jogos de azar, desligue (`false`) onde suas regras não permitem. Cada jogo pode ser desligado sozinho e tem seu comando, aliases, moeda, limites de aposta e botões de aposta rápida.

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
| `/dmarket sell 40` · `/dmarket sell 40 16` | [Vender por rubis o item na mão](#donation-market) |
| `/ah bid 1000` | Um leilão com lances: preço inicial 1000, dura `bid-duration-hours` (24). |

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

`/ibmail` (também `/mail`, `/parcels`) — a caixa de correio. Chegam aqui compras que não couberam, lotes retirados e expirados, leilões ganhos e pacotes. Cada item pertence a um mapa: só pode ser pego lá (no hub você vê onde ele espera). Clique — pegar, o funil — pegar tudo, um bilhete o clique direito joga fora. Ao entrar, o jogador vê quantos itens esperam.

`/ibmail send <jogador> [bilhete]` — enviar o item da mão a um jogador (também offline) no mapa onde você está. `parcels: false` desliga os pacotes.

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

Permissões: `ibeconomy.auction` (todos) — `/ah` e `/ibmail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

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

> [!TIP]
> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Missões, trabalhos, prêmios" → Missões. [Passo a passo](#editor-rewards).

`/quests` (também `/tasks`) — todo dia um jogador recebe `daily-count` (3) missões e toda semana `weekly-count` (2) do conjunto em `game/quests.yml`. Cada jogador tem as suas; elas não mudam durante o dia ou a semana. Uma missão concluída paga na hora: dinheiro no mapa onde foi feita, comandos e XP do passe de temporada.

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
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [O que fazer](#newbie-path) | — |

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

Eventos agendados: em dias e horas definidos valem multiplicadores. O início e o fim são anunciados no chat. Os exemplos em `economy/economy-events.yml` estão desligados — ligue os que quiser.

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
# plugins/IBEconomy/economy/economy-events.yml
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

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="O menu /ibmenu, as duas páginas" width="800"></a><br><sub>O menu <code>/ibmenu</code>, as duas páginas</sub></p>

**O que os jogadores veem**
- **Servidor e cliente 1.21.6 ou mais novos** — uma janela real do Minecraft (diálogo) com botões em colunas. **Transferir dinheiro** abre um formulário com os campos «Nome do jogador» e «Quantia» e o botão **Confirmar**. Não precisa de pacote de recursos.
- **Os demais** — servidor abaixo de 1.21.6, cliente antigo via ViaVersion, jogador Bedrock — recebem um menu de baú com os mesmos botões. Um botão com campos coloca o comando na linha do chat.
- Funciona em Paper, Purpur, Folia, Spigot e híbridos (Youer, Mohist, Arclight): a janela abre com o comando vanilla `/dialog`.

**Janelas das funções.** No 1.21.6+ os botões também abrem janelas: **banco** (nível, poupança, juros, depositar / sacar com campo de quantia, tudo, subir nível), **depósitos** (planos, abrir — plano de uma lista e quantia, fechar), **câmbio** (par de uma lista e quantia), **loteria**, **seguro**, **recompensas**, **contas compartilhadas**, **metas**, **recompensa diária**, **top**. `/bank` também abre a janela do banco. Telas com itens continuam baús. `menu.dialog-screens: false` — menus antigos.

**Seção de admin** — `/ibmenu admin` ou o botão **Gerenciar** embaixo (permissão `ibeconomy.menu.admin`, OPs têm): jogadores, dar / tirar / definir dinheiro (formulário), histórico do jogador, tesouro, hologramas, comerciantes, backup, atualizações, recarregar. Cada botão precisa ainda da própria permissão.

**O botão "Voltar" (1.5.4).** Embaixo de cada janela há um só botão: voltar à janela anterior, passo a passo. Aberta por comando ou NPC: ao menu principal do mapa ou, se não houver, ao de economia. De janelas de admin, à seção de admin. Desligar: `menu.home-button: false`.

**Ordem dos botões e páginas (1.4.5).** Não há números de espaço: os botões seguem a ordem de `menu.buttons` (e `menu.admin.buttons`), os ocultos não ocupam lugar. Quer seu botão em terceiro? Coloque-o em terceiro na lista. A janela de diálogo mostra todos os botões e rola. O baú mostra 28 botões por página (4 fileiras de 7); com mais, aparecem páginas: «← Página anterior» no canto inferior esquerdo, «Próxima página →» no inferior direito, o número da página no título. Com 28 ou menos não há setas. Exemplo: 25 botões padrão + 5 seus = 30 → a página 1 tem 28, a página 2 tem 2.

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

**Botões próprios** — em `interface/menu.yml` → `menu.buttons` (e `menu.admin.buttons`):
```yaml
# plugins/IBEconomy/interface/menu.yml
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

**Janelas ou baús?** Desde 1.5.5 todos os menus são baús normais: `menu.style: chest`. Quer as janelas de diálogo do Minecraft (1.21.6+) — `menu.style: auto` ou `/ibe editor` → «Janelas de diálogo».

**Servidor novo com um só mundo.** Acabou de instalar o plugin e só tem `world`: o relógio no espaço 9 e `/ibm` abrem o menu do hub, ANARCHY e SURVIVAL abrem os menus desses mapas, e `/shop`, `/ibkit`, `/storage`, `/smith` funcionam também no seu mundo para ver tudo. O chat avisa que o mapa ainda não existe. Quando estiver pronto:

1. Crie os mundos, p. ex. `/mv create survival normal` (plugin Multiverse).
2. Escreva-os em `world-groups` no `config.yml`: `survival: [survival, survival_nether, survival_the_end]`.
3. Os seus mapas têm outros nomes — escreva-os na linha `maps:` de `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml`.
4. `/ibe reload`. A partir daqui tudo funciona só nos seus mapas.

Vai ficar só um mundo? Coloque-o em `maps` de `menus/survival.yml` e da loja de Sobrevivência: `maps: [world]`. Não precisa da prévia — `menu.one-world-preview: false`.

Mais curto? `menu.command: menu` ou `menu.aliases: [menu, m]` — então `/menu` também funciona (se outro plugin não usar).

→ [Opções](CONFIG.pt.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Menus próprios (substitui o DeluxeMenus)

> [!TIP]
> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Menus". [Passo a passo](#editor-menus).

Menus próprios são janelas de baú que você mesmo desenha: qual item em qual espaço, o que está escrito, o que um clique faz. O DeluxeMenus não é mais necessário — **os arquivos dele funcionam aqui como estão**.

**Onde ficam.** Na pasta `plugins/IBEconomy/menus/`. Um arquivo = um menu, nome do menu = nome do arquivo: `menus/donate.yml` → menu `donate`. Subpastas funcionam: `menus/shop/ores.yml` → menu `ores`. Na primeira inicialização da 1.4.5 aparecem quatro menus prontos:

| Arquivo | O que é | Como abrir |
|---|---|---|
| `hub.yml` | Menu do hub: VIRUS, OLD, PARTY GAMES são um exemplo: troque nomes e mundos ou apague os blocos; ANARCHY e SURVIVAL abrem a [escolha do servidor](#map-menus). O relógio do hub o abre. | `/hubmenu` |
| `shop-example.yml` | Exemplo de loja em 2 páginas: minérios, comida, um item por rubis. | `/ibmenus open shop-example` |
| `example.yml` | **Um tutorial**: cada opção comentada em inglês e russo. Comece por ele. | `/ibexample` |

**Os menus prontos são seus modelos.** O plugin os coloca em `menus/` uma vez; depois são arquivos normais — mude como quiser. Após cada mudança — `/ibmenus reload`.
- **Tirar um botão** — apague o bloco inteiro: a linha com o nome (ex. `lottery:`) e todas as linhas recuadas abaixo.
- **Mover** — mude `slot:` (0–53, fileira de cima 0–8).
- **Mudar um texto** — escreva o seu no lugar de `{t:chave}` ou mude a chave em `lang/<idioma>.yml`.
- **Mudar o ícone** — `material: DIAMOND` ou uma cabeça `basehead-...`.
- **Adicionar um botão** — copie um, dê nome novo e um `slot` livre.
- **Menu próprio** — arquivo novo em `menus/` (passos abaixo) ou cópia de `example.yml`.

**Como o plugin acompanha os menus prontos (arquivo `menus/.installed`).** Lista de serviço, não mexa. Um menu **não alterado** se atualiza sozinho com o plugin; um **alterado** nunca mais é mexido; um **apagado** não volta. Voltar ao original: apague o arquivo e sua linha em `.installed`, depois `/ibmenus reload`.

**Permissões em menus e botões (LuckPerms ou qualquer plugin de permissões).**
- **O menu inteiro** — `permission: menu.vip` no arquivo: só quem tem a permissão abre (`/lp group vip permission set menu.vip true`). `permission-message` — seu texto de recusa.
- **Um botão** — `permission:` no botão: só aparece com a permissão. Com `!` — o contrário, só **sem** ela.
- **Requisitos** — mostrar o botão, permitir o clique ou abrir o menu por dinheiro, itens, XP, placeholders.
- Admins abrem qualquer menu com `/ibmenus open <menu> [jogador]` (`ibeconomy.menus.admin`).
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

| Comando | O que faz | Permissão |
|---|---|---|
| `/ibmenus open <menu>` | abrir um menu para você | o `permission:` do menu |
| `/ibmenus open <menu> <jogador>` | abrir um menu para um jogador (console, NPCs de outros plugins) | `ibeconomy.menus.admin` |
| `/ibmenus list` | menus e seus comandos | `ibeconomy.menus.admin` |
| `/ibmenus reload` | recarregar os arquivos depois de editar (e registrar comandos novos) | `ibeconomy.menus.admin` |

Holograma, NPC comerciante, botão do `/ibmenu`: a ação `open:<menu>` — ex. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. NPCs do Citizens: o comando de console `ibmenus open donate %player%`.

**Passo 1. Um menu vazio.** Crie `menus/donate.yml`:
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
Digite `/ibmenus reload` e depois `/donate` — abre uma janela vazia com moldura.

**Passo 2. Um botão.** Os espaços contam a partir de zero: linha de cima 0–8, segunda 9–17, terceira 18–26 e assim até 53.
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
Rubis insuficientes — o jogador recebe uma mensagem e nada é executado.

**Cliques diferentes.** Em `actions:`: `left`, `right`, `shift-left`, `shift-right`, `middle` (roda do mouse) e `any` (todo o resto):
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Todas as ações**

| Ação | O que faz |
|---|---|
| `[player] comando` | comando como o jogador |
| `[console] comando` | comando como console (`%player%` — o nome) |
| `[message] texto` · `[broadcast] texto` | mensagem ao jogador · a todos |
| `[actionbar] texto` · `[title] título;subtítulo` | texto acima da barra · na tela |
| `[sound] SOM [volume] [tom]` | um som (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] menu` | abrir outro menu (igual a `[openguimenu]` no DeluxeMenus) |
| `[back]` | voltar ao menu anterior |
| `[next-page]` · `[prev-page]` | página seguinte · anterior |
| `[close]` · `[refresh]` | fechar · redesenhar (atualizar saldos) |
| `[action] ação` | qualquer ação do IB Economy: `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<profissão>`, `menu`... |
| `[takemoney] 500 [moeda] [mapa]` · `[givemoney] 500 [moeda] [mapa]` | tirar · dar dinheiro (sem moeda — a principal, sem mapa — o do jogador) |
| `[giveexp] 100` · `[takeexp] 5L` | experiência (`L` — níveis) |
| `[chat] texto` | o jogador escreve no chat |

Antes de uma ação: `<delay=20>` (esperar 20 ticks = 1 segundo) e `<chance=50>` (executa com 50 % de chance): `"<delay=40><chance=10>[givemoney] 1000"`.

**Placeholders.** Em nomes, descrições e ações funcionam `%player%` e qualquer placeholder do PlaceholderAPI. Os nossos `%ibeco_…%` funcionam **mesmo sem PlaceholderAPI**: `%ibeco_balances%`, `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... Textos `{t:chave}` vêm de `lang/<idioma>.yml` no idioma do jogador — um menu em 10 idiomas de uma vez. `update-interval: 10` — redesenhar a cada 10 segundos.

**Itens e cabeças**
- `material: DIAMOND` — qualquer item; `amount: 16` — quantidade.
- `head-self` — a cabeça do próprio jogador **com a skin dele** (também em servidor offline), `head-Notch` — por nome, `basehead-<base64>` — de um site de cabeças (minecraft-heads.com, campo «Value»), `texture-<id>` — por id de textura.
- `enchantments: ["sharpness;5"]`, `glow: true`, `hide-attributes: true`, `hide-flags: true`, `model-data: 1001` (CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — um ícone em vários espaços (molduras, faixas).

**Quem vê um botão**
- `permission: group.vip` — só com a permissão; `permission: "!group.vip"` — só **sem** ela (ex. «Comprar VIP», que some após a compra).
- `feature: jobs` — só se essa função do IB Economy estiver ligada no config.yml.
- Dois ícones no mesmo espaço — mostra o primeiro que serve, `priority` define a ordem (menor — primeiro). Veja `daily-ready` e `daily-wait` no `example.yml`.

**Requisitos (como no DeluxeMenus).** `view-requirement` — mostrar o ícone ou não, `click-requirement` (ou `left-click-requirement`...) — se pode clicar, `open-requirement` — se pode abrir o menu:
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
Tipos: `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, comparações `>=` `<=` `==` `!=` `>` `<` (campos `input` e `output`). `!` antes do tipo inverte: `"!has permission"`. `deny-commands` — ao negar, `success-commands` — ao passar, `optional: true`, `minimum-requirements: 2`.

**Itens de loja.** Um ícone com `shop:` vira item de loja sozinho — as linhas de preço entram na descrição sozinhas:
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
Clique esquerdo — comprar 1, Shift+esq. — comprar um pack (`stack`, 64 por padrão), clique direito — vender 1, Shift+dir. — vender um pack, clique do meio — vender **tudo** do inventário. `buy: 0` — não vende, `sell: 0` — não compra. O dinheiro é o do mapa do jogador ou o saldo comum (rubis). Itens com nome ou encantados não são comprados.

**Preços flutuantes** (`custom-menus.dynamic-prices.enabled: true`): a cada `step` (64) unidades compradas o preço sobe `change-percent` (5 %), até `max-percent` (200 %); a cada 64 vendidas cai, até `min-percent` (50 %). A cada hora volta `recover-percent-per-hour` (10 %). A descrição mostra «▲ Preço +10% (muito procurado)». `per-map: true` — cada mapa com seu preço.

**Páginas.** Um ícone com `page: 2` fica na página 2, `page: 0` — em todas. Os botões de página usam `[prev-page]` e `[next-page]`. `{page}` e `{pages}` no título. Exemplo pronto — `shop-example.yml`.

**Migrar do DeluxeMenus — 3 passos**
1. Copie os arquivos de `plugins/DeluxeMenus/gui_menus/` para `plugins/IBEconomy/menus/`.
2. Remova o DeluxeMenus (senão os dois querem os mesmos comandos) e reinicie (ou `/ibmenus reload`).
3. Abra os menus com os comandos de sempre (`open_command`). Suportado: `menu_title`, `open_command`, `size`, `items`, `material` (e `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. Desde 1.4.6 também funcionam `args` e `[connect]`. Não suportado: só requisitos `javascript` — troque por requisitos normais. Dica: troque os «compradores» feitos com `[takemoney]`/`[console] give`/`checkitem` por `shop: {buy, sell}` — 1 linha em vez de 60.

**Compradores sem NPC.** A ação `trader:<modelo>` abre a loja de um modelo de comerciante direto de um menu, sem NPC, no mapa do jogador: `[action] trader:ore-buyer`, `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Preços e itens de `shops/traders-templates.yml`.

**Voltar, verificação de comandos e atualização dos menus prontos.** `[back]` volta ao menu de onde você veio, também após virar páginas; aberto por comando — ao Menu principal (`menu.home-menu`). O requisito `type: has command` + `command: hub` mostra um botão só se o servidor tiver esse comando — por exemplo, mostrar um botão de warps só se existir `/warp`.

**Spawn, hub e mundos sem outros plugins.** `[action] spawn` — o comando `/spawn` se existir (CMI, EssentialsX), senão o ponto de surgimento do mundo atual (`/setworldspawn`). `[action] hub` — `/hub` se existir, senão teleporte para o mundo de `menu.hub-world` (padrão `hub`, sem diferenciar maiúsculas). `[action] world:survival` — para qualquer mundo; assim funcionam os botões do `hub.yml`. Comando inexistente — admins veem uma dica no chat. Menus prontos não editados se atualizam com o plugin; editados e apagados ficam. `example` e `shop-example` abrem só para admins (`ibeconomy.menus.admin`).

**Argumentos de menu (1.4.6) — um menu em vez de dez.** Um argumento é uma palavra que o jogador digita após o comando do menu. Ela entra no menu no lugar de `{nome}`: título, nomes e descrições dos botões, ações e requisitos. Um arquivo para muitos menus iguais: `/shop ore-buyer`, `/shop farmer`.
- `args: [category]` — a lista de nomes. `/shop farmer` → `{category}` = `farmer`.
- Vários: `args: [target, amount]` → `/gift Steve 100`. O último pega o resto da linha.
- Faltam palavras — o jogador vê o uso certo; `args-usage-message` — sua mensagem.
- Abrir com argumentos: `[open] shop farmer`, `open:shop farmer` num holograma ou NPC, `open: shop farmer` num item de menu, `/ibmenus open shop <jogador|-> farmer`.
- Páginas e `[back]` lembram os argumentos. Não chame um argumento de `player` — `{player}` já é o nome do jogador.
- **Cuidado:** o jogador pode digitar qualquer coisa. Use argumentos em `[console]` só em menus de admin ou verifique com um requisito (`regex matches`).

Exemplo 1 — uma loja para todos os compradores:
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

Exemplo 2 — um menu com dois argumentos (só admins):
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

**Para outro servidor da rede (1.4.6).** `[connect] lobby` num menu (ou a ação `connect:lobby` num holograma, NPC, item de menu) manda o jogador para o servidor `lobby` da sua rede BungeeCord ou Velocity. Nada a configurar.

**Exemplo: NPCs no spawn que abrem menus.** Três NPCs em volta do spawn: um zumbi abre o menu de warps (`menus/warps.yml`), um creeper o menu principal (`main`), um aldeão a loja (`menus/shop.yml`).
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
- Fique no lugar e olhe para o centro do spawn — o NPC olha igual. `look off` — não vira a cabeça.
- Mover: `/ibtrader move <id>`. Dica sobrando — `/ibtrader set <id> hint off`.
- NPC com skin de jogador — Citizens ou FancyNpcs com o comando de clique `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- Holograma no lugar do NPC: `/ibholo set <nome> click open:shop`; kit por clique: `action kit:daily`.

**Bedrock.** Jogadores Bedrock (Geyser) recebem os mesmos menus como formulário com botões.

**Um menu para a economia e um por mapa.** Desde a 1.5.4 não há mais "Menu principal" comum (`menus/main.yml`). `/ibmenu` — todas as funções de economia. `/ibm` — o menu do mapa onde você está (Anarquia, Sobrevivência ou o seu com `hand-item: true`); se não houver, o menu do hub. Seu `main.yml` antigo está em `menus/before-1.5.4/`: para recuperá-lo, mova-o para `menus/` com outro nome, por exemplo `my.yml`, e escreva `home-menu: my` no `config.yml`. Botões com `[open] main` continuam funcionando: abrem o menu do mapa ou o do hub.

**Um botão só em alguns mundos.** `worlds: [anarchy, anarchy_nether]` no botão — aparece só ali; `if-world: anarchy_hub` — só se esse mundo existir. Dois botões podem dividir o slot: vence a menor `priority`. `[action] world:anarchy_hub 5` — teleporte após 5 segundos parado; mover-se ou sofrer dano cancela.

**Hub e dinheiro.** Em mapas sem ganhos (`no-income-maps`, geralmente o hub) os menus não pagam dinheiro desse mapa: `[givemoney]` sem mapa e a venda de itens `shop:` avisam «aqui não dá para ganhar». Para um mapa específico: `[givemoney] 100 dollars virus`.

**Nomes no idioma do jogador.** Escreva `{t:chave}` no menu — o texto vem de `lang/<idioma>.yml`. Chaves prontas: `cmx-main`, `cmx-classic`, `cmx-title-modes`, `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map`, `cmx-title-warps`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-go-world`, `cmx-click-go`, `cmx-back`, `cmx-close`... (lista completa no fim de `lang/pt.yml`, linhas `cmx-`).

→ [Configurações](CONFIG.pt.md#custom-menus)

<a id="jobs"></a>
## 24. Profissões

> [!TIP]
> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Missões, trabalhos, prêmios" → Trabalhos. [Passo a passo](#editor-rewards).

O jogador arruma uma profissão e ganha dinheiro e XP de profissão jogando normalmente: cortando árvores, minerando, colhendo, caçando, pescando. O pagamento sobe com o nível.

**Profissões prontas**

| Profissão | Paga por | Exemplo |
|---|---|---|
| Lenhador (`woodcutter`) | quebrar troncos, caules, madeira | carvalho 1.5$ |
| Minerador (`miner`) | pedra, ardósia, todos os minérios | minério de diamante 20$, de ardósia 25$, detritos 50$ |
| Fazendeiro (`farmer`) | colher plantações **maduras**: trigo, cenoura, batata, beterraba, fungo do Nether, cacau, abóbora, melancia, cana | abóbora 1.5$ |
| Caçador (`hunter`) | matar mobs hostis | enderman 8$, invocador 25$, outros 1$ |
| Pescador (`fisher`) | pescar com vara | peixe tropical 12$ |
| Construtor (`builder`) (1.5.4) | Construa com tábuas, tijolos, vidro e concreto. O mesmo lugar paga só uma vez. | `BRICKS` 0.3$ |
| Escavador (`terraformer`) (1.5.4) | Cave terra, areia, cascalho e argila. | `CLAY` 0.6$ |
| Armeiro (`weaponsmith`) (1.5.4) | Fabrique espadas, arcos, ferramentas e armaduras. | `DIAMOND_SWORD` 12$ |
| Encantador (`enchanter`) (1.5.4) | Encante itens na mesa de encantamentos. Quanto mais níveis ela pede, maior o pagamento. | 1 nível 0.4$ |

**Como o jogador arruma emprego**
- `/jobs` — o menu de profissões: quanto paga, seu nível. **Clique esquerdo** — entrar, **clique direito** na sua — sair.
- `/jobs join miner`, `/jobs quit miner`.
- **Num NPC.** O admin coloca um empregador (de pé no lugar): `/ibtrader create forester job-woodcutter` (também `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). O jogador clica no NPC — contratado. Clica de novo — vê o nível e «clique de novo em 6 segundos para sair». `/ibtrader create jobs job-center` — uma «Agência de empregos» que abre o menu de todas as profissões. NPC próprio: `/ibtrader set <id> action job:farmer`.

**Dinheiro e níveis**
- O dinheiro é na moeda `jobs.currency` (vazio — a principal) no mapa onde se trabalha. Pago uma vez por minuto numa linha do histórico (e ao sair); acima da barra aparece `Minerador +20$ | XP 120/300`.
- XP: cada 1$ de pagamento dá `xp-per-money` XP. O nível 2 pede `xp-base` (100), depois `xp-base × nível^xp-power`. Máximo `max-level` (50).
- Cada nível dá **+5 %** de pagamento (`level-bonus-percent`): no nível 11 o minerador ganha 50 % a mais.
- Recompensas de nível são comandos:
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Boosters (`applies-to: jobs`) e eventos «dinheiro ×2» também valem para profissões.

**Limites e proteção**
- `max-jobs: 1` — profissões ao mesmo tempo; mais por permissão: `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — depois de sair, nova profissão só em 30 minutos.
- `keep-level: true` — saiu e voltou — o nível fica.
- Não paga: blocos colocados por jogadores, plantação verde, mobs de spawner e ovos, criativo, mapas em `disabled-maps` (hub).

**Sua profissão** — adicione em `jobs.list`:
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
Tipos de trabalho: `break`, `harvest`, `kill`, `fish`, `place`. A chave é item/bloco/mob; `*_LOG` — uma máscara, `*` — todo o resto.

Placeholders: `%ibeco_jobs%`, `%ibeco_job_miner_level%`, `%ibeco_job_miner%` (true/false).

→ [Configurações](CONFIG.pt.md#jobs)

<a id="boosters"></a>
## 25. Boosters

Um booster é «ganhos ×2 por 30 minutos». Vale para dinheiro de mobs e minérios, `/sell` e profissões (`applies-to: [earnings, sell, jobs]`).

**Jogadores:** `/booster` — um menu: o que está ativo, todos os boosters com preço e tempo, clique para comprar. `/booster buy x2`.

**Boosters prontos:**

| id | Multiplicador | Tempo | Preço |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 min | 5000 de dinheiro normal |
| `x2` | ×2 | 30 min | 15000 de dinheiro normal |
| `x2-rubies` | ×2 | 60 min | 30 rubis |

**Seu booster** — em `boosters.list`:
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
**Regras:** o mesmo multiplicador de novo — o tempo soma; um maior — substitui; um menor não pode ser comprado enquanto um maior estiver ativo. `stack: true` — pessoal e global se multiplicam (×2 × ×2 = ×4), `false` — vale o maior. `to-treasury: true` — o dinheiro vai para o tesouro.

**Admins:** `/booster give <jogador> <id> [minutos]` — dar (prêmio de voto, doação), `/booster clear <jogador>` — remover.

Placeholders: `%ibeco_booster%`, `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Holograma, NPC, botão: a ação `boosters`.

→ [Configurações](CONFIG.pt.md#boosters)

<a id="top-statues"></a>
## 26. Estátuas do top

Suportes de armadura com as skins dos jogadores mais ricos e uma legenda: posição, nome, valor. Atualizam sozinhas quando o top muda.

**Colocar um pódio de três estátuas**
1. Fique onde será o **1º lugar** e **olhe para onde os jogadores chegam** (as estátuas vão olhar igual).
2. Digite `/ibstatue podium spawn`.
3. Aparecem três estátuas: 1º onde você está (armadura de ouro), 2º à esquerda dele (ferro), 3º à direita (bronze), vistas de frente. Distância — `podium-spacing` (2 blocos), altura de cada uma — `podium-heights: [0.5, 0.25, 0]`.

**Outros comandos** (permissão `ibeconomy.statues.admin`)

| Comando | O que faz |
|---|---|
| `/ibstatue podium <nome> [moeda] [mapa\|-] [stand\|head]` | três estátuas de uma vez (`<nome>-1`, `-2`, `-3`) |
| `/ibstatue set <nome> <posição> [moeda] [mapa\|-] [stand\|head]` | uma estátua de qualquer posição: `/ibstatue set fourth 4` |
| `/ibstatue move <nome>` | mover a estátua para onde você está |
| `/ibstatue remove <nome>` | remover a estátua (pódio — as três) |
| `/ibstatue list` · `/ibstatue update` | a lista · atualizar agora |

Exemplos: `/ibstatue podium rich rubies` — top de rubis; `/ibstatue podium anarchy dollars anarchy` — top de dólares da anarquia mesmo com as estátuas no hub; `/ibstatue podium heads - - head` — cabeças grandes em vez de suportes.

**Aparência** (`top-statues` no holograms/top-statues.yml): `style: stand` ou `head` (`head-scale`), `armor: false` — sem armadura, `lines` — a legenda (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — cor de cada posição. As skins vêm do `heads.yml` — o plugin guarda a skin quando o jogador entra, então servidores offline também mostram rostos reais. Posição vazia — caveira e «ninguém ainda».

**Uma estátua no hub.** Num mapa sem dinheiro próprio (hub), diga qual top mostrar: `/ibstatue podium spawn dollars virus`. Sem mapa, o comando lista os mapas.

**Quantos pódios quiser, em qualquer mapa.** Cada trio tem seu nome; os novos nunca removem os antigos (como hologramas). O mais simples, sem nome: `/ibstatue podium` — nome e dinheiro do mapa onde você está. No hub diga qual mapa mostrar e ponha `-` no lugar do nome: `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`. Nome ocupado — as novas ganham um número (`virus_2`), as antigas ficam; o plugin diz o novo nome. Mover: `/ibstatue move <nome>`; remover: `/ibstatue remove <nome>`; lista: `/ibstatue list`.

<a id="whole-server"></a>
**Estátuas e tops de todos os mapas de uma vez (1.5.7).** O botão do mapa, no alto das janelas "Colocar estátuas do top" e "Colocar holograma ou botão", alterna: onde você está → **servidor inteiro** → cada mapa. No hub, "servidor inteiro" já vem escolhido.

- **Servidor inteiro:** os dólares de todos os mapas se somam; mortes, tempo de jogo e clãs também. O que só sabe mostrar um mapa (o tesouro dele, os preços do mercado, o jackpot…) fica cinza: escolha um mapa para isso.
- **Onde você está**, no hub: fica cinza o que não existe ali, como os dólares.
- **Os rubis** e qualquer moeda com um só saldo para o servidor (`per-world-group: false`) sempre mostram o servidor inteiro, onde quer que a estátua esteja.
- **A estátua já está lá:** `/ibe editor` → "Estátuas do top" → clique nela → mapa. O pódio todo muda de uma vez.
- Por comando: `/ibstatue podium rich dollars all`.

→ [Configurações](CONFIG.pt.md#top-statues)


---

<a id="menu-items"></a>
## 27. Itens de menu (substituto do ItemJoin)

> [!TIP]
> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Menus" → "O item do menu na mão". [Passo a passo](#editor-menus).

O IB Economy dá aos jogadores um item na barra que abre um menu, como o plugin ItemJoin. Cada mapa pode ter o seu: no hub um relógio abre o menu do hub, no survival o do survival, na anarquia o da anarquia. Clique direito, esquerdo ou no inventário abre o menu. Depois você pode remover o ItemJoin.

**O que funciona na hora, sem configurar**
- Nos mundos `hub`, `lobby`, `spawn` o jogador tem no último espaço (9º) um relógio **«Menu do hub»**, que abre `menus/hub.yml` (`/hubmenu`).
- Nos mapas de Anarquia, um relógio **"Anarquia"**; nos de Sobrevivência, **"Sobrevivência"** (1.5.4): abrem `menus/anarchy.yml` e `menus/survival.yml`. Ao atualizar, são adicionados ou trocados sozinhos; os itens dos seus outros mapas não mudam.
- Em todos os outros mundos — um relógio que abre o menu do hub.
- **É dado** ao entrar, ao mudar de mundo e ao renascer. Se o jogador já o tem, não vem outro: fica onde ele o deixou, em qualquer mapa e também após a morte.
- **Pode ser movido** no próprio inventário. Não vai para baús, bancada ou moldura, nem é colocado no chão. No inventário, o clique direito abre o menu.
- **Q o oculta**, na mão ou no inventário: o item some, o espaço fica livre, nada cai no chão. O menu continua abrindo com `/ibm`, e o item volta sozinho a cada entrada em um mapa (1.5.6).
- **O espaço 9 está ocupado?** Vai para qualquer espaço livre. Sem espaço, as coisas do jogador ficam como estão: só ele recebe uma mensagem no chat, e o item aparece sozinho assim que um espaço ficar livre (1.5.6).
- Nomes e descrições no idioma do jogador (`{t:chave}`).

Assim está no `interface/menu-items.yml` (a seção `menu-items` é adicionada sozinha ao atualizar para 1.4.5):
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

**Passo 1. Descubra os nomes dos mundos.** Os itens ficam ligados a **mundos**, não a mapas do IB Economy. O nome do mundo é o da sua pasta (`hub`, `world`, `survival_nether`...). Para ver: `/mv list` (Multiverse), as pastas do servidor, ou clique num botão de mundo inexistente — o plugin lista todos. Um mapa costuma ter 3 mundos: normal, `_nether` e `_the_end`; escreva os três. Desde a 1.5.4 basta o nome do mapa: `worlds: [anarchy]` inclui o Nether, o End e o hub dele.

**Passo 2. Um item próprio para cada mapa.** Exemplo para um servidor com hub, survival e anarquia. Cada item é um bloco em `items:`; o nome do bloco é livre. Os menus `survival` e `anarchy` são arquivos prontos em `menus/`.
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
Salve e digite `/ibe reload` (ou reinicie): os jogadores recebem os itens novos na hora.

**Como o plugin escolhe o item**
- Para cada espaço, primeiro um item cujo `worlds` cita o mundo do jogador.
- Se não houver, o item com `worlds: ["*"]` do mesmo espaço. `"*"` significa «todos os outros mundos».
- `except-worlds`: nunca nesses mundos.
- Itens em espaços diferentes não se atrapalham.
- Ao mudar de mundo, o antigo sai e o do novo mundo é dado.

**Ajustes de um item (`menu-items.items.<nome>`)**

| Ajuste | O que faz |
|---|---|
| `worlds` | mundos; `"*"` — os outros |
| `except-worlds` | mundos sem item |
| `slot` | 0–8 — barra (8 — o último), 9–35 — inventário |
| `material` | `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | nome e descrição: cores `&`, `&#FF8800`, `{t:chave}`, placeholders |
| `glow` · `model-data` | brilho · CustomModelData |
| `open` | qual menu: nome de arquivo de `menus/` sem `.yml` |
| `action` | em vez de `open`, qualquer ação: `menu`, `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | só com esta permissão |
| `enabled` | `false` — desligar por enquanto |

**Ajustes gerais (`menu-items`)**

| Ajuste | Padrão | O que faz |
|---|---|---|
| `enabled` | `true` | ligar/desligar |
| `give-on` | `[join, world-change, respawn]` | quando dar |
| `delay-ticks` | `4` | atraso após entrar (20 = 1 s) |
| `held-slot` | `-1` | espaço a selecionar (`-1` — não) |
| `protect` | `true` | não vai para baús nem é colocado; não se perde na morte |
| `movable` | `true` | pode ser movido no próprio inventário; `false` — sempre no seu espaço |
| `hide-on-drop` | `true` | a tecla Q oculta o item, nada cai no chão; `false` — não dá para jogar fora |
| `hidden-until` | `world-change` | quando o item oculto volta: `world-change` — a cada entrada em um mapa, `join` — só na próxima conexão (1.5.6) |
| `left-click` | `true` | clique esquerdo também abre |
| `open-from-inventory` | `true` | clique direito no item do inventário abre o menu (`movable: false` — qualquer clique) |
| `replace-old-items` | `true` | substitui o item antigo do ItemJoin nesse espaço |
| `disabled-gamemodes` | `[SPECTATOR]` | modos sem itens |

**Mais exemplos (adicione em `items:`).** Uma bússola com comando de warps, um baú só para VIP, um lingote de ouro com o menu de economia em todo lugar menos no mundo de eventos:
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

**O que do ItemJoin é substituído.** Os itens de menu por completo (esta seção). Itens comuns que ficam com o jogador (kits na primeira entrada, presentes diários) — desde 1.4.6 nos [kits de entrada](#join-kits). **Não substitui:** recargas e funções raras do ItemJoin.

**Migrar do ItemJoin, passo a passo**
1. Abra `plugins/ItemJoin/items.yml` e crie um bloco em `menu-items.items` para cada item (tabela abaixo).
2. Copie os menus que o ItemJoin abria (DeluxeMenus) para `plugins/IBEconomy/menus/`; funcionam como estão.
3. Remova o ItemJoin e reinicie. As estrelas antigas são substituídas sozinhas (`replace-old-items`).

O que vai onde: `id` → `material`; `slot` → `slot`; `name` → `name`; `lore` → `lore`; `enabled-worlds` → `worlds`; `interact` com comando de abrir menu → `open: <menu>`; outro comando → `action: "command: <comando>"`; `permission-node` → `permission`; `itemflags` — já ativos (`protect: true`).

Antes no ItemJoin → agora no IB Economy:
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

**Perguntas frequentes**
- **O item não apareceu.** Confira o nome do mundo em `worlds`, `menu-items.enabled: true`, e digite `/ibe reload`. Espectadores não recebem.
- **O espaço já tem algo.** Não é mexido; o item vai para o primeiro espaço livre.
- **O menu não abre.** O nome em `open` deve bater com um arquivo de `menus/`. Lista: `/ibmenus list`.
- **Dois itens num mundo.** `slot` diferentes.
- **Tirar num mundo.** Adicione o mundo a `except-worlds`.
- **Desligar tudo.** `menu-items.enabled: false`.

→ [Configurações](CONFIG.pt.md#menu-items)


---

<a id="join-kits"></a>
## 28. Kits: ao entrar, por comando e por clique

Itens comuns que **ficam com o jogador**: kit inicial, diário, VIP, pago. Os kits ficam num arquivo próprio `plugins/IBEconomy/game/kits.yml` (cada opção descrita, 4 exemplos desligados). No `config.yml` (`join-kits`) só o geral. Depois de editar — `/ibkits reload`.

**Três formas de pegar um kit**
- **Sozinho ao entrar** — `on-join: true`.
- **Por comando** `/ibkit <kit>`; `/ibkit` — lista e espera. Permissão `ibeconomy.kit`.
- **Por clique** num holograma, NPC ou botão de menu — ação `kit:<kit>` (`/ibholo set welcome click kit:daily`).

**Ajustes do kit**
- `repeat-hours` — recarga: `0` — uma vez, `24` — diário, `-1` — sem limite.
- `per-map` — separado em cada mapa.
- `price` + `currency` — preço (dinheiro do mapa, para o tesouro).
- `permission`, `worlds`, `except-worlds`, `on-join`, `claim`.
- `items` — como botões de menu, mais `color` para armadura de couro e `unbreakable`.
- `actions`, `message`. A marca fica no banco do plugin.

**Exemplo `game/kits.yml`**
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

**Placeholder de contagem.** `%ibeco_kit_<kit>%` — tempo restante, «Pronto» ou «Recebido»; `%ibeco_kit_<kit>_ready%` — true/false. Exemplo de holograma:
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**Migrar dos kits do CMI**
1. `/ibkits import cmi` — encontra `plugins/CMI/Kits` sozinho (ou `/ibkits import cmi <caminho>`).
2. Cada kit do CMI vira um kit: itens, encantamentos, cores, `Delay` → `repeat-hours`, `MoneyCost` → `price`, permissão, comandos → ações.
3. Os existentes não são sobrescritos; substituir — `overwrite`.
4. Nos hologramas: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Comandos de admin (`ibeconomy.kits.admin`)**
- `/ibkits list`, `/ibkits reload`.
- `/ibkits give <jogador> <kit>`.
- `/ibkits reset <jogador> <kit>`.
- `/ibkits import cmi [arquivo] [overwrite]`.

**Atualizar da 1.4.6.** Os kits do `config.yml` (`join-kits.kits`) passam sozinhos para `game/kits.yml` no primeiro início da 1.4.7.

→ [Configurações](CONFIG.pt.md#join-kits)

<a id="setup-wizard"></a>
## 29. Assistente de configuração: `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Assistente de configuração, editor no jogo, interruptores, kits, comandos pagos (1.5.0)" width="800"></p>

O plugin tem muitas opções, mas para começar não é preciso ler todas. **O assistente faz sete perguntas em uma janela** e você responde com o mouse.

| Nº | Pergunta | Respostas | O que é gravado |
|---|---|---|---|
| 1 | Moeda | $ dólares, € euros, ₽, ₴, moedas ou a sua (clique direito) | nome e símbolo em `currencies/dollars.yml` |
| 2 | Dinheiro do novato | 0, 100, 500, 1000, 5000 ou seu número | `starting-balance` |
| 3 | Saldo | um para o servidor / próprio em cada mapa | `per-world-group`; os mundos se agrupam sozinhos em mapas |
| 4 | Impostos | nenhum / leves (2% nas transferências) / rígidos (5% + renda e riqueza) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | qual mundo é o hub, ou nenhum | `no-income-maps`: lá não se ganha dinheiro |
| 6 | Idioma | cada um o seu (como no Minecraft dele) / um de 10 para todos | `use-player-language`, `language` |
| 7 | Funções | lista de mais de 60 funções, cada uma explicada: clique — ligar ou desligar. Cassino, leilão, profissões, dinheiro ao morrer… | `enabled` das funções escolhidas; se nenhum mapa de `death-loss.maps` existir, a perda vale em todos |

**É seguro:**
- nada muda até você clicar em **«Pronto»**; **«Cancelar»** não muda nada;
- a lista de funções abre em janela própria: a escolha fica guardada, **«Voltar»** retorna às perguntas e só é gravada após **«Pronto»** (no `/ibe editor` o interruptor vale na hora);
- toda pergunta começa em **«Deixar como está»** — a que você pular mantém a opção;
- antes de gravar, `config.yml` e o arquivo da moeda são copiados para `backups/setup-<data>/`;
- se os jogadores já têm dinheiro, a pergunta 3 fica bloqueada: depois da troca os saldos pareceriam perdidos.

**Exemplo.** Um servidor novo com os mundos `hub`, `survival`, `survival_nether`, `survival_the_end`. Respostas: 3 — próprio em cada mapa, 5 — `hub`. Depois de «Pronto» a config terá:

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**Como funciona o dinheiro próprio em cada mapa.** O servidor tem Survival e Anarchy, cada um com seu nether e end. Você escolhe «próprio em cada mapa» e clica em «Pronto» — o plugin olha os mundos e grava:

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

Agora o mundo normal, o nether e o end do Anarchy dividem uma carteira, e o Survival tem outra. Quem tem 5000 no Survival chega ao Anarchy com o dinheiro inicial, não com 5000.

- O plugin **não cria mundos**, só agrupa os que existem e estão carregados. Sem `anarchy_nether`, ele não estará na lista.
- O nether e o end são reconhecidos **pelo nome**: `_nether`, `_the_end`, `_end`. Se o nether do Anarchy se chama `hell`, vira um mapa à parte, `hell_group`; coloque-o à mão em `anarchy_group` e use `/ibe reload`.
- O hub vira um mapa próprio, `hub_group`. Para que lá não se ganhe nada, escolha-o na pergunta 5.
- Escolha exatamente **«próprio em cada mapa»**. Com «Deixar como está» nenhum grupo é gravado e todos os mundos contam como um mapa.
- Se `world-groups` já está preenchido, o assistente não mexe nele.

Após a primeira instalação os admins veem uma dica sobre o assistente ao entrar. Você pode abri-lo de novo quando quiser. Permissão: `ibeconomy.admin`.

<a id="editor"></a>
## 30. Editor no jogo: `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="O editor e Desfazer: as últimas ações, um clique desfaz a última" width="800"></a><br><sub>O editor e Desfazer: as últimas ações, um clique desfaz a última</sub></p>

Preços, produtos e kits **com o mouse, sem arquivos yml**. As mudanças valem na hora e os comentários dos arquivos ficam. O botão também está em `/ibmenu admin`. Permissão: `ibeconomy.admin`.

**O jeito rápido** (1.5.6). Olhe para um holograma, um aldeão, uma estátua ou uma caixa, segure **Shift** e clique com o direito: a ficha abre na hora. Sempre o botão direito, com qualquer coisa na mão: hologramas, botões, aldeões, estátuas, caixas e placas de casas. Se excluir algo assim, a janela simplesmente fecha. Só OP e quem tem `ibeconomy.quickedit` podem; para os jogadores nada muda. Para desligar: `config.yml` → `quick-edit.enabled: false`.

| Seção | O que dá para fazer |
|---|---|
| Preços de venda | Todos os itens do jogo com busca. Clique — novo preço, clique direito — não comprar, Shift+clique direito — remover a linha. O botão do mapa alterna entre «todos os mapas» e os preços de um |
| Produtos dos comerciantes | Lojas modelo e comerciantes com produtos próprios: preços, unidades, estoque, reposição, limite, permissão. «Adicionar o item da mão» já põe o dobro do preço do `/sell`. Os próprios aldeões ficam em "Todos os comerciantes" |
| Todos os comerciantes (1.5.6) | Todos os comerciantes e ajudantes colocados: mapa, coordenadas e distância, os mais próximos primeiro. Clique — a ficha: teleporte, mover para cá, nome, mob, loja, excluir. O botão lima no topo coloca um novo. Permissão `ibeconomy.trader.admin` |
| Hologramas (1.5.6) | Todos os hologramas com mapa, coordenadas e distância, os mais próximos primeiro. Clique — abrir: teleportar até ele, Shift+clique — trazer para cá ou apagar. A mesma lista: `/ibholo menu`; em `/ibholo list` cada linha tem o botão [✖ apagar]. Permissão `ibeconomy.holo` |
| Estátuas do top (1.5.6) | Todas as estátuas com lugar, mapa, coordenadas e distância. Clique — abrir: teleportar até ela, Shift+clique — apagar uma ou o pódio inteiro. Permissão `ibeconomy.statues.admin`. Também podem ser movidas para cá: Shift+clique esquerdo — o pódio inteiro, Shift+clique direito — uma estátua |
| Colocar holograma ou botão (1.5.6) | Todos os hologramas prontos e depois todos os botões (moldura de outra cor, ícone de botão). Fique no lugar certo e use Shift+clique esquerdo — aparece acima de você, o nome é criado sozinho: `top-1`, `top-2`. Estão por seções, cada uma numa fileira nova com um ícone à esquerda: dinheiro, abates e tempo de jogo, clãs, missões, minas, lojas, leilão, economia, cassino, placas e RTP. O botão do mapa, no topo, escolhe qual mapa mostrar: clique esquerdo — próximo, direito — anterior. Passe o cursor para ler o que cada um faz |
| Colocar um comerciante (1.5.6) | Todos os comerciantes e ajudantes prontos. Fique no lugar certo, olhe para onde o aldeão deve olhar e use Shift+clique esquerdo. O nome é criado sozinho: `farmer-1`, `farmer-2`. Passe o cursor para ler o que cada um faz |
| Colocar estátuas do top (1.5.6) | Um pódio de três (1º, 2º, 3º lugar): os jogadores mais ricos em cada moeda, clãs por nível, dinheiro, abates e guerras vencidas. Fique no lugar certo e olhe para onde elas devem olhar: Shift+clique esquerdo — figuras, Shift+clique direito — cabeças grandes. O botão do mapa, no topo, escolhe qual top mostrar |
| Mudar um holograma (1.5.6) | Todos os botões em ordem: [a ficha do holograma](#editor-holo), [linhas próprias e estilos](#editor-lines), [receitas prontas](#editor-recipes) |
| Mudar um aldeão (1.5.6) | Todos os botões em ordem: [a ficha do aldeão](#editor-villager) |
| Caixas no mapa e Colocar caixa (1.5.6) | Olhe para um baú ou qualquer bloco, abra "Colocar caixa", Shift+clique esquerdo — o bloco vira a caixa, o nome é criado sozinho: `donate-1`. Na lista: teleporte, outra caixa, o mapa cujo dinheiro ela usa, mover para outro bloco, remover. Permissão `ibeconomy.case.admin` |
| Minas e serrarias (1.5.6) | Pegue [o machado dourado do plugin](#golden-axe), marque dois cantos, "Nova mina" → mistura pronta, cópia da sua construção ou serraria, Shift+clique esquerdo. Depois, com cliques: encher agora, o tempo, a porcentagem minerada, os minérios e suas partes (clique em um bloco do inventário para adicioná-lo), excluir. Permissão `ibeconomy.mine.admin` |
| Imóveis (1.5.6) | Marque dois cantos com [o machado dourado do plugin](#golden-axe), escolha venda ou aluguel, preço e moeda. Lista de todas as casas com teleporte, dono, preço e prioridade: [passo a passo](#editor-realty) |
| Copiar um mapa para cá (1.5.7) | Vários hubs iguais: tudo o que está em um aparece no outro com um clique, também em outro servidor — [passo a passo](#editor-copy) |
| Transferência de itens (1.5.8) | Os jogadores levam os itens para outra Anarquia por rubis. Aqui você adiciona os mapas, os preços e o aldeão — [passo a passo](#item-transfer) |
| Menus (1.5.7) | Menus dos mapas e o relógio do slot 9: mover um botão, mudar ícone, nome e ação, adicionar o seu — [passo a passo](#editor-menus) |
| Missões, trabalhos, prêmios (1.5.7) | Missões, trabalhos, privilégios, prêmios dos tops e o caminho do novato — [passo a passo](#editor-rewards) |
| Buscar nas configurações (1.5.7) | Escreva uma palavra e veja todos os ajustes sobre ela; mude com um clique — [detalhes](#editor-search) |
| Mudar o tamanho (1.5.7) | Cantos novos com [o machado dourado do plugin](#golden-axe) para uma casa, mina ou serraria pronta — [passo a passo](#editor-resize) |
| O que há por perto (1.5.6) | Tudo a 15, 30, 60 ou 120 blocos de você em uma lista: hologramas, comerciantes, estátuas, caixas, minas. Um clique abre o que precisa |
| Desfazer (1.5.6) | O relógio no topo recupera o que foi excluído, movido, alterado ou colocado, com o mouse ou por comandos. Até 30 últimas ações, cada admin tem sua lista, lembrada até reiniciar o servidor. Depois de excluir há também o botão [↩ Recuperar] no chat, igual a `/ibe editor undo`. Não recupera os blocos substituídos por uma mina nova nem mudanças nos itens de uma loja. Onde o clique direito remove algo (legenda, preço, permissão, item sobre o holograma), outro clique direito traz de volta |
| Kits | Clique num item do seu inventário: ele entra no kit com encantamentos e nome, e você fica com ele. Num item do kit: clique +1, clique direito −1, Shift+clique — número, Shift+clique direito — remover. Ou o inventário inteiro com armadura. Preço, recarga, permissão, «ao entrar», «separado em cada mapa» |
| Caixas | Prêmios, chances e raridade, prêmios próprios por mapa, preço e chave — [botão a botão](#case-editor) |
| Contratos | Criar, começar já, salvar como modelo, parar — [detalhes](#contracts) |
| Coleções | Conjuntos próprios e os prontos — [detalhes](#collections) |
| Produtos da bolsa | Adicionar, remover, definir o preço base |
| Comandos pagos | Preço de qualquer comando: `50` ou `5 rubies` |
| Funções: lig. / desl. | Todas as funções do plugin com interruptor |
| Idioma do plugin | Cada um o seu (como no Minecraft dele) ou um de 10 para todos, com um clique. Por comando: `/ibe language pt`, voltar — `/ibe language auto` |
| Verificar ajustes | `/ibe doctor`: encontra erros, não muda nada |
| Próxima página (1.6.0) | passe, eventos, conquistas, clãs, cassino e tudo que é novo: [Editor, página 2](#editor-page-2) |

**Exemplo: um kit VIP em um minuto.** Vista a armadura e pegue os itens → `/ibe editor` → Kits → Novo kit → escreva `vip` → Shift+clique em «Pegar todo o meu inventário» → permissão `group.vip` → recarga `24`. Os jogadores pegam com `/ibkit vip`. Encantamentos e nomes são mantidos.

Quando o plugin pedir um número, escreva no chat; `cancel` deixa tudo como estava.

**Atrás e adiante (1.5.7).** No botão "Desfazer", o clique esquerdo dá um passo atrás e o direito um passo à frente: refaz o que você acabou de desfazer. A dica mostra os dois. Uma ação nova apaga o caminho adiante. No chat: `/ibe editor undo` e `/ibe editor redo`.

<a id="editor-place"></a>
### Colocar: passo a passo (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Hologramas, comerciantes, estátuas do top e caixas, por seções" width="800"></a><br><sub>Hologramas, comerciantes, estátuas do top e caixas, por seções</sub></p>

1. Digite `/ibe editor` e escolha o que colocar: um holograma ou botão, um comerciante, uma estátua do top, uma caixa.
2. Passe o cursor sobre um ícone e leia o que ele faz. O botão do mapa em cima escolhe de qual mapa são o dinheiro e os tops; útil no hub.
3. Fique onde ele deve estar. O aldeão e a estátua olham para onde você olha; para uma caixa, olhe antes para um baú ou qualquer bloco.
4. **Shift+clique esquerdo** no ícone. Aparece na hora e o nome é criado sozinho: `top-1`, `farmer-1`.
5. Agora olhe para ele, segure **Shift** e clique com o direito: a ficha abre. Lugar errado? Na ficha há «Trazer para cá» e «Teleportar».
6. Errou? «Desfazer», o relógio no topo do editor, traz tudo de volta.

> **O servidor inteiro (1.5.7):** No hub, escolha "servidor inteiro" com o botão do mapa: os tops contam todos os mapas juntos. [→](#whole-server)

> **O que não serve aqui fica cinza (1.5.7).** No hub você vê na hora quais aldeões e botões não fazem nada ali: não há dólares, leilão nem caixas. Escolha um mapa no botão de cima (por exemplo, Anarquia) e leilão, missões, passe, caixas, cassino e loteria ficam ativos: um clique no hub abre os da Anarquia. Comerciantes, banqueiro, depósito e ferreiro continuam cinza: eles trabalham com o dinheiro e os itens do mapa onde estão, então coloque-os nesse mapa.

<a id="editor-lists"></a>
### Como as listas são organizadas (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="Todos os comerciantes e &quot;O que há por perto&quot;" width="800"></a><br><sub>Todos os comerciantes e "O que há por perto"</sub></p>

- Cada seção começa numa nova fileira. O ícone na borda esquerda é o nome dela: passe o mouse. Uma seção longa continua na fileira seguinte com o mesmo ícone; as setas embaixo mudam a página.
- Os tops do dia, da semana e de todos os tempos ficam lado a lado.
- No topo de "Hologramas: colocar": a etiqueta mostra os hologramas, o botão de madeira mostra os botões e o mapa escolhe de qual mapa são o dinheiro e os tops do novo holograma.
- "Hologramas" são os que já estão colocados. O funil no topo muda a ordem: "os mais próximos primeiro" ou "por seções".
- "Estátuas do top": o 1º, o 2º e o 3º lugar do mesmo pódio ficam juntos, com o nome do top.
- "Todos os comerciantes" e "O que há por perto" mostram primeiro os mais próximos. A bússola no topo de "O que há por perto" muda a distância: 15, 30, 60 ou 120 blocos.
- Passe o mouse em qualquer ícone e leia o que ele faz e o nome curto para os comandos, por exemplo `online-top-week`.

**Hologramas**

| Seção | O que há nela |
|---|---|
| Tops de dinheiro | Os mais ricos `top` · Ganhos do dia `day` · Ganhos da semana `week` · Top de dinheiro: 3 páginas `tops` · Prêmios do top de dinheiro `toprewards` · Hall da fama `halloffame` · Hall da fama do servidor `halloffame-server` |
| Abates e tempo de jogo | Top de abates: 3 páginas `kills-top` · Top de abates: hoje `kills-top-day` · Top de abates: semana `kills-top-week` · Top de abates: total `kills-top-all` · Recompensas por cabeças `bounties` · Prêmios dos tops `awards` · Top de tempo de jogo: 3 páginas `online-top` · Top de tempo de jogo: hoje `online-top-day` · Top de tempo de jogo: semana `online-top-week` · Top de tempo de jogo: total `online-top-all` |
| Clãs | Clãs: por nível `clans-top` · Clãs: os mais ricos `clans-money` · Clãs: por abates `clans-kills` · Clãs: por guerras vencidas `clans-wins` · Guerras de clãs em andamento `clan-wars` · Clãs: melhores da última temporada `clans-fame` |
| Missões e recompensas | Recompensa diária `daily` · Missões `quests` · Melhores em missões `quests-top` · Passe de temporada `pass` · Contratos `contracts` · Top de conquistas `achievements` |
| Minas e serrarias | Mina `mine` · Mina com nível do jogador `mine-level` · Serraria `sawmill` |
| Lojas de doações | Loja de doações `shop` · Loja VIP `shop-vip` · Loja Legend `shop-legend` · Loja para todos `shop-mixed` · Itens de combate `shop-battle` |
| Leilão e bolsa | Leilão `auction` · Melhores vendedores do leilão `auction-top` · Leilão ao vivo `liveauction` · Preços da bolsa `market` · Ordens de compra `orders` · Mercado de doações `dmarket` |
| Economia e casas | Seu dinheiro `balance` · Economia do mapa `economy` · Tesouro `treasury` · Taxas de câmbio `exchange` · Casas à venda `realty` · Meta do servidor `goal` · Evento econômico `eco-event` |
| Cassino e loteria | Cassino: melhores jogadores `casino` · Cara ou coroa `coinflip` · Jackpot `jackpot` · Crash `crash` · Roleta `roulette` · Loteria `lottery` |
| Placas, portais, RTP | Teleporte aleatório (RTP) `rtp` · Placa do hub `world-hub` · Portal: Sobrevivência `world-survival` · Portal: Anarquia `world-anarchy` · Boas-vindas `welcome` · Quadro de avisos `info` · Contagem para o evento `event` |
| Seus próprios | Seu próprio holograma `custom` |

**Botões**

| Seção | O que há nela |
|---|---|
| Dinheiro e banco | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Lojas | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Leilão e bolsa | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Tops e estatísticas | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Missões e recompensas | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Trabalhos | `jobs` · `job` |
| Caixas | `case` |
| Cassino e loteria | `casino` · `lottery` |
| Menus e teleportes | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Lojas dos comerciantes | `trader` |
| Seus próprios | `command` · `console` |

**Comerciantes**

| Seção | O que há nela |
|---|---|
| Lojas com produtos | Comprador de minério `ore-buyer` · Fazendeiro `farmer` · Pescador `fisher` · Caçador `hunter` · Lenhador `lumberjack` · Ferreiro `blacksmith` · Construtor `builder` · Tudo para a casa `home-goods` |
| Abrem um menu | Banqueiro `banker` · Cambista `exchanger` · Corretor `realtor` · Blocos de proteção `privat-seller` · Loteria `lottery` · Crupiê `croupier` · Mercador de moedas `coin-merchant` · Leiloeiro `auctioneer` · Carteiro `postman` · Guia `guide` · Clãs `clan-keeper` · Privilégios `rank-seller` · Transferência de itens `item-mover` (1.5.8) · Missões `quest-giver` · Passe de temporada `pass-keeper` · Arauto `event-herald` · Loja de doações `shop-clerk` · Loja `store-seller` · Guardião das caixas `case-keeper` · Comprador `buyer` · Comprador de recursos `resource-buyer` · Almoxarife `storekeeper` · Ferreiro `enchanter-smith` · Barman `bartender` · Caçador de recompensas `bounty-hunter` · Corretor de seguros `insurance-agent` · Presente diário `daily-gift` · Arena PvP `arena-keeper` · Saída `arena-exit` · Duelos `duelist` · Eventos `event-keeper` · Entregador `courier` (1.6.0) |
| Dão missões | Mineiro Gleb `quest-miner` · Guarda-florestal Yefim `quest-forester` · Fazendeira Marfa `quest-farmer` · Pescador Nazar `quest-fisher` · Caçador Zakhar `quest-hunter` |
| Dão trabalho | Agência de empregos `job-center` · Guarda-florestal `job-woodcutter` · Capataz da mina `job-miner` · Dono da fazenda `job-farmer` · Guarda de caça `job-hunter` · Velho pescador `job-fisher` · Mestre de obras `job-builder` · Mestre escavador `job-terraformer` · Mestre da forja `job-weaponsmith` · Velho mago `job-enchanter` |

<a id="editor-holo"></a>
### A ficha do holograma: todos os botões (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="A ficha do holograma e a do aldeão" width="800"></a><br><sub>A ficha do holograma e a do aldeão</sub></p>

Os botões também são hologramas e têm a mesma ficha. Um clique muda o valor para a frente; o clique direito, para trás.

| Botão | O que faz |
|---|---|
| Texto | Mudar o título, adicionar, editar, mover e excluir linhas. Em um top ficam abaixo do título. Clique — abrir |
| Linhas no top | Quantos lugares mostrar, de 1 a 30. Só para tops e listas. Clique — mais, direito — menos |
| Tamanho | O holograma todo maior ou menor, de 0.3 a 5. Normal: 1. Clique — mais, direito — menos |
| Mapa | De qual mapa são o dinheiro e os tops. Clique — próximo, direito — anterior |
| Moeda | Para tops de dinheiro: qual moeda mostrar. Clique — próximo, direito — anterior |
| Item acima | Clique em um item do inventário — ele flutuará sobre o texto. Clique — como no modelo; Clique direito — sem item; Outro clique direito — trazer de volta |
| Ao clicar | O que abre ao clicar no holograma. Clique — escolher na lista; Clique direito — como no modelo; Shift+clique direito — nada; Outro clique direito — trazer de volta |
| O botão abre | O que acontece quando o jogador clica. Clique — escolher na lista |
| Olha | Vira para o jogador, fica parado ou olha para norte, sul, leste ou oeste. Fixo — olha para onde você está agora. Clique — próximo, direito — anterior; Shift+clique — parado de imediato |
| Texto dos dois lados | Um holograma parado não aparece por trás. Ligue e o texto também será lido corretamente por trás. Clique — alternar |
| Estilo do título | Brilho, degradê, onda, arco-íris ou nada. Para o título pronto e para o seu. Clique — escolher na lista |
| Cor do fundo | Escuro, azul, vermelho, verde, roxo ou nenhum. Clique — próximo, direito — anterior |
| Tipo de fundo | Inteiro — um fundo sob todo o texto. Por linhas — cada linha tem sua faixa, da largura do texto. Hologramas pessoais só inteiro. Clique — próximo, direito — anterior |
| Espaço entre linhas | Uma faixa transparente entre as linhas, em partes de linha. O melhor: 0.1–0.2. Clique — próximo, direito — anterior |
| Margem dos lados | Fundo vazio à esquerda e à direita do texto, em pixels. Clique — próximo, direito — anterior |
| Margem em cima | Sobe o fundo acima do texto, em linhas. 0.3 cobre os acentos das letras altas: Á, É, Ã. Clique — próximo, direito — anterior |
| Margem embaixo | Continua o fundo abaixo do texto, em linhas. Clique — próximo, direito — anterior |
| Movimento do item | O que o item sobre o texto faz. Clique — próximo, direito — anterior |
| Cores animadas | Títulos cintilantes e outra animação de texto. Clique — alternar |
| Dica «clique» | A linha «Clique para abrir» embaixo. O clique continua funcionando. Clique — alternar |
| Hora do evento | Até quando vai a contagem regressiva. Clique — escrever no chat |
| Mostra | Qual mina ou meta do servidor. Clique — próximo, direito — anterior |
| Trazer para cá | Ficará onde você está agora. Shift+clique — mover |
| Apagar o holograma | Some do mapa. Dá para recuperar com "Desfazer". Shift+clique — excluir |
| Desfazer | Hologramas, comerciantes, estátuas, caixas, minas. Lembra até reiniciar o servidor. Clique — desfazer o último |

<a id="editor-lines"></a>
### Linhas próprias, cores e estilos (1.5.6)

- Abra a ficha → «Texto». «Adicionar linha» adiciona uma linha: escreva-a no chat. A linha adicionada pode ser mudada, subida e apagada; a dica nela diz como.
- **As cores** são escritas no texto: `&aVerde`, `&c&lVermelho negrito`, `&#FF8800Laranja`. O formato vem depois da cor: `&e&l`, não `&l&e`.
- **Várias linhas de uma vez:** `Primeira linha\nSegunda linha`.
- **Um estilo para uma linha:** clique com o direito nela e escolha: branco simples, ouro, gelo, fogo, arco-íris, o pulso vermelho da Anarquia e outros. Cada linha tem o seu.
- Uma linha mostra as suas cores ou um estilo. Se escrever um texto novo com cores, ficam as cores.
- O título é a primeira linha; o estilo dele muda em «Estilo do título».

<a id="editor-villager"></a>
### A ficha do aldeão: todos os botões (1.5.6)

Os botões de fundo, margens, tamanho e direção funcionam como na ficha do holograma.

| Botão | O que faz |
|---|---|
| Nome | O nome pronto é traduzido para cada jogador, o seu é igual em todos os idiomas. Clique — escrever no chat |
| Abaixo do nome | A linha abaixo do nome, sobre a cabeça. Clique — escrever no chat; Clique direito — remover; Outro clique direito — trazer de volta |
| Mob | Aldeão, piglin, raposa — qualquer mob. Clique — escolher na lista |
| Profissão | Só a roupa, os itens continuam iguais. Clique — escolher na lista |
| Roupa do bioma | Planície, deserto, selva, neve e outros. Clique — próximo, direito — anterior |
| Filhote | Um aldeão ou mob pequeno. Clique — alternar |
| Olha para os jogadores | Vira a cabeça para o jogador mais próximo. Clique — alternar |
| Sobre a cabeça | Todo o letreiro; só o nome com brilho e fundo; a etiqueta do jogo (uma cor, sem fundo) ou nada. Clique — próximo, direito — anterior |
| Dica "clique" | A última linha sobre a cabeça. Clique — alternar |
| Estilo do nome | Brilho, gradiente, onda, arco-íris ou nada. Serve para o nome pronto e para o seu. Clique — escolher na lista |
| Abre | O que acontece ao clicar no aldeão. Clique — escolher na lista |
| Trazer para cá | Ficará onde você está agora. Shift+clique — mover |
| Desfazer | Hologramas, comerciantes, estátuas, caixas, minas. Lembra até reiniciar o servidor. Clique — desfazer o último |

<a id="editor-recipes"></a>
### Receitas prontas (1.5.6)

- **Uma placa no meio da praça, legível dos dois lados.** «Olha» → para o norte → «Texto dos dois lados» → ligado.
- **Um quadro de regras.** Coloque o holograma `info` → «Texto» → escreva o título e as linhas, por exemplo `&eSem grief\n&eSeja educado` → clique com o direito numa linha para dar um estilo.
- **Só um nome bonito sobre o aldeão.** Ficha do aldeão → «Sobre a cabeça» → clique até aparecer «só o nome, com estilo» → «Estilo do nome».
- **Uma faixa por linha com espaço entre elas.** «Tipo de fundo» → por linhas → «Espaço entre linhas» → 0.1 ou 0.2 → «Margem dos lados» → 4.
- **Letras saem do fundo ou o texto encosta na borda.** «Margem em cima» → 0.3, «Margem dos lados» → 8.
- **Sem a linha «Clique para abrir».** «Dica «clique»» → desligado. O clique continua funcionando.
- **Três tops de tempo de jogo lado a lado.** Coloque `online-top-day`, `online-top-week` e `online-top-all`.
- **Três tops de abates lado a lado (1.5.7).** Coloque `kills-top-day`, `kills-top-week` e `kills-top-all`.
- **Um segundo hub igual (1.5.7).** Entre nele → "Copiar um mapa para cá" → o primeiro hub → Shift+clique. [Detalhes](#editor-copy).
- **Uma mina com um comprador ao lado.** [O machado dourado](#golden-axe) → dois cantos → [Mina ou serraria] → uma mistura, Shift+clique esquerdo. Fique onde a placa deve ficar: a ficha da mina → "Colocar holograma". Depois fique ao lado da mina: "Colocar um comerciante" → "Comprador de recursos". Os jogadores mineram e vendem ali mesmo.
- **Uma praça com tops.** Coloque `top`, `kills-top`, `online-top` e, entre eles, `awards`: mostra o que os primeiros lugares ganham. Em cada ficha "Olha" → o lado certo. Depois "Colocar estátuas do top": um pódio na frente de cada painel.
- **Uma zona de teleporte aleatório (RTP).** Fique acima do buraco ou perto do portal e coloque `rtp`. É só uma placa: o teleporte é feito pelo seu plugin de RTP.
- **O top de outro mapa no hub.** "Colocar holograma ou botão" → o mapa no topo → escolha o mapa → Shift+clique esquerdo. O holograma fica no hub e mostra o dinheiro e os tops do mapa escolhido.
- **Achar um holograma perdido.** "Hologramas" → o funil → "por seções" → clique nele → "Teleportar até ele".

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="Pódios dos mais ricos e dos clãs; tops e seus prêmios" width="800"></a><br><sub>Pódios dos mais ricos e dos clãs; tops e seus prêmios</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="A placa do hub, um comerciante na barraca, a zona RTP" width="800"></a><br><sub>A placa do hub, um comerciante na barraca, a zona RTP</sub></p>

<a id="editor-mines"></a>
### Minas e serrarias: passo a passo (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="Uma mina com um comprador; hologramas da mina e da serraria com o nível de cada jogador" width="800"></a><br><sub>Uma mina com um comprador; hologramas da mina e da serraria com o nível de cada jogador</sub></p>

<a id="golden-axe"></a>
> **O machado dourado do plugin: como pegar.** Dois jeitos, o machado é o mesmo:
>
> - o mais rápido: digite `/ibmine wand`;
> - ou com o mouse: `/ibe editor` → "Minas e serrarias" ou "Imóveis" → "Pegar o machado dourado do plugin".
>
> Ele se chama "Machado de marcação · IB Economy". Um machado comum de madeira ou de ouro tirado de um baú não marca nada: só este põe os cantos. **Clique esquerdo** num bloco: canto 1, **clique direito**: canto 2. A seleção do WorldEdit também serve. Quem pode pegar: operadores, ou dê a permissão `ibeconomy.mine.admin` para o comando e `ibeconomy.admin` para o editor. Outra aparência: `mines.wand-item` em `game/mines-settings.yml`.

1. `/ibe editor` → Pegue [o machado dourado do plugin](#golden-axe): com o comando `/ibmine wand` ou aqui em "Minas e serrarias" → "Pegar o machado dourado do plugin". O clique esquerdo num bloco marca um canto e o direito o oposto. Os dois cantos formam uma caixa: tudo entre eles vira a mina.
2. Com os dois cantos marcados, o chat pergunta o que colocar: clique em [Mina ou serraria]. A mesma janela está no editor: "Nova mina".
3. Passe o mouse numa mistura e leia o que há nela. **Shift+clique esquerdo** cria a mina, o nome é escolhido sozinho: `mine-1`.
4. Construiu a mina à mão? Escolha a cópia: cada bloco é lembrado e reposto exatamente igual.
5. Para uma serraria marque o lugar **onde as árvores já estão** e escolha a floresta. O plugin acha as árvores sozinho.
6. A lista mostra todas as minas e serrarias, a distância e quanto resta. O botão "Mostrar" deixa só minas ou só serrarias. Um clique abre a ficha.
7. O teleporte coloca você em chão firme, 2 blocos ao lado, de frente para ela.

**O hub ou spawn é protegido pelo WorldGuard?** Não é preciso configurar nada à mão. Uma mina dentro de outra região abre só a si mesma: os jogadores podem quebrar blocos na mina, mas não colocar, e tudo em volta continua protegido. O plugin cria a região `ibe-mine-<nome>` com prioridade maior que a da região em volta. Já havia ali uma mina que não funcionava: abra a ficha e ligue "Funciona em área protegida". A serraria funciona sozinha em qualquer área protegida. Não quer: `mines.open-in-regions: false` no `game/mines-settings.yml`.

| Botão | O que faz |
|---|---|
| Encher agora | Repõe todo o minério, quem está dentro vai para cima. |
| Colocar holograma (1.5.6) | Shift+clique esquerdo — um holograma desta mina aparece onde você está: minério restante, timer e o nível do próprio jogador. Shift+clique direito — o mesmo sem o nível. A ficha da serraria tem o mesmo botão |
| Enche a cada, min | 0 — nunca por tempo. Clique — +5, direito — −5; Com Shift — de 1 em 1 |
| Enche quando minerado | Junto com o tempo: o que vier antes. 0 — só pelo tempo. Clique — +5, direito — −5; Com Shift — de 1 em 1 |
| Minérios e blocos | Do que a mina é feita e quanto de cada. Clique — abrir |
| Lembrar de novo | Mudou a mina à mão? O plugin lembra como está agora. Shift+clique |
| Funciona em área protegida | Sim — os jogadores quebram blocos nesta mina mesmo com o hub ou spawn protegido. Colocar é proibido, em volta nada muda. Clique — alternar |
| Prioridade | Deve ser maior que a da região em volta. Clique — +5, direito — −5; Com Shift — de 1 em 1 |
| Excluir a mina | Os blocos ficam, só para de encher. Dá para recuperar com "Desfazer". Shift+clique — excluir |

<a id="editor-realty"></a>
### Imóveis: venda e aluguel com o mouse (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="Uma casa nova à venda e a placa na parede" width="800"></a><br><sub>Uma casa nova à venda e a placa na parede</sub></p>

1. É preciso o plugin WorldGuard 7: ele protege a casa e só deixa o comprador construir nela.
2. Pegue [o machado dourado do plugin](#golden-axe) (`/ibmine wand`) e marque dois cantos opostos da casa. Um apartamento, do chão ao teto; para um terreno bastam dois cantos no chão, depois ponha "Altura" em "do fundo ao céu".
3. No chat clique em [Imóvel], ou `/ibe editor` → "Criar imóvel".
4. Escolha venda ou aluguel. No aluguel defina também os dias: o preço vale por todos eles.
5. Escolha a moeda: dólares, rubis ou outra sua. Cada moeda tem aqui seu próprio preço, então 10.000 dólares nunca viram 10.000 rubis.
6. Mude o preço com os botões vermelho e verde. "Passo do preço" é quanto muda um clique: 1, 5, 10, 50, 100, 500, 1000 e mais. Shift+clique são dez passos. Ou clique no preço e escreva um número.
7. Clique no bloco verde para criar. Os jogadores veem a casa na hora em `/realty` e compram ali.
8. Para mudar depois: `/ibe editor` → "Imóveis" → a casa. Até você clicar em "Salvar", os jogadores veem o preço antigo.

- **"À venda" de cada lado.** Uma casa nova recebe sozinha quatro placas: no meio de cada lado, viradas para fora, na altura do segundo bloco, com o nome e o preço. Se a parede do vizinho atrapalha, a placa se desloca. O clique de um jogador compra ou aluga, Shift+clique direito de um admin abre a ficha. Enquanto a casa está ocupada, não há placas. Uma casa: "Placas nos lados" na ficha; todas: a placa no topo da lista. Casas anteriores à 1.5.6 só as recebem quando você ligar. Lados, altura e aparência: `land/realty.yml` → `realty.label`, modelo `house` em `holograms-templates.yml`.
- **Dentro de outra área protegida** (hub, cidade, terreno de alguém). Com prioridade 0 ele não entra ali: a janela mostra qual região atrapalha e que número basta. Aumente "Prioridade" e ele fica dentro. Um clique vale 5, com Shift 1.
- **Apartamentos num prédio.** O prédio pode continuar uma região protegida comum com prioridade 25, sem estar à venda. Marque um apartamento do chão ao teto, ponha prioridade 30 e crie, depois o próximo: preço, moeda e prioridade ficam. O comprador constrói só no seu apartamento.
- **Já foi comprado.** O preço de uma casa comprada para sempre não muda mais. "Tomar de" a deixa livre; o dinheiro não volta sozinho.
- **Excluir** também remove a região do WorldGuard feita pelo editor. Os blocos e suas próprias regiões ficam. "Desfazer" traz tudo de volta.

| Botão | O que faz |
|---|---|
| Venda ou aluguel | Venda — comprado uma vez, para sempre. Aluguel — pago por alguns dias, depois fica livre de novo. Clique — alternar |
| Moeda | Cada moeda tem aqui seu próprio preço. Clique — próximo, direito — anterior |
| Preço | Mude com os botões ao lado ou escreva seu número. Clique — escrever no chat |
| Passo do preço | Quanto muda um clique: 1, 5, 10, 50, 100, 500, 1000, 5000… Clique — mais, direito — menos |
| Aluguel por | O preço vale por todos esses dias. O jogador pode prorrogar. Clique — +1, direito — −1; Com Shift — de 7 em 7 |
| Prioridade | Qual região manda se houver várias: a de número maior. Clique — +5, direito — −5; Com Shift — de 1 em 1 |
| Altura | Como marcado — para apartamento ou andar. Do fundo ao céu — para um terreno: bastam dois cantos no chão. Clique — alternar |
| Nome | Os jogadores o veem na lista. Escolhido sozinho, ou escreva o seu. Clique — escrever no chat |
| Placas nos lados | "À venda" e o preço no meio de cada lado, virado para fora. Um clique compra. Ocupada — somem, livre — voltam. Clique — alternar |
| Tomar de | A casa fica livre de novo. O dinheiro não é devolvido: se precisar, dê você — /eco give. Shift+clique |
| Salvar | Até clicar, os jogadores veem o preço antigo. |
| Excluir | Somem o anúncio e sua região do WorldGuard, os blocos ficam. Dá para desfazer. Shift+clique — excluir |

<a id="editor-resize"></a>
### Mudar o tamanho de uma casa, mina ou serraria (1.5.7)

Deixou a casa mais alta ou a mina mais larga? Não precisa excluir e criar de novo.

1. `/ibe editor` → "Imóveis" ou "Minas e serrarias" → a casa ou mina desejada → "Mudar o tamanho". O machado dourado do plugin já está na sua mão.
2. Marque dois cantos opostos **novos**: clique esquerdo, o primeiro; clique direito, o segundo.
3. No chat aparece o botão **[Mudar o tamanho: …]**. Clique e o tamanho muda. O mesmo pela ficha: Shift+clique esquerdo em "Mudar o tamanho".

| O quê | O que fica e o que muda |
|---|---|
| Casa | Ficam o nome, o preço, o dono, o prazo do aluguel e as flags do WorldGuard. As placas "À venda" passam sozinhas para as paredes novas. Se a casa estiver ocupada, o terreno do dono também muda |
| Mina de uma mistura pronta | Tudo dentro dos cantos novos vira minério. O que ficou de fora não é tocado |
| Mina que copia sua construção | Memoriza os blocos dentro dos cantos novos como estão agora |
| Serraria | Procura de novo as árvores dentro dos cantos novos |

- Diz que outra região atrapalha? Suba "Prioridade" da casa acima da dela, clique em "Salvar" e repita.
- Mudou de ideia? "Desfazer", o relógio no topo do editor.
- Desfazer o tamanho novo de uma mina também devolve os blocos: tudo fica como antes.

<a id="editor-copy"></a>
### Vários hubs iguais: copiar um mapa (1.5.7)

Um hub está pronto e ao lado há mais dois iguais e vazios? Hologramas, botões, mercadores, estátuas, caixas, minas e serrarias aparecem lá com um clique.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Qual hub copiar · O quê e onde" width="700"></a><br><sub>Qual hub copiar · O quê e onde</sub></p>

**Em um mesmo servidor**

1. Entre no hub **vazio**, onde tudo deve ficar.
2. `/ibe editor` → "Copiar um mapa para cá". Escolha o hub de origem: embaixo de cada um está escrito quanto há lá.
3. Não precisa de alguma coisa? Clique no ícone e ela desliga.
4. "Onde": escolha como as construções combinam (tabela abaixo).
5. **Shift+clique** em "Colar em …". Pronto.

| Onde pôr | Quando escolher |
|---|---|
| "as mesmas coordenadas" | O mundo do segundo hub foi copiado como pasta: tudo tem as mesmas coordenadas |
| "de spawn a spawn" | A construção é a mesma, mas colada em outro lugar, e o spawn fica no mesmo ponto dela |
| "de onde você está" | O spawn é outro. Fique onde está o spawn do primeiro hub, só que na construção nova, e abra a janela |

**Os nomes se adaptam sozinhos.** Você copia `Anarchy_Hub` para `Anarchy_Hub3`: um holograma ligado a `Anarchy_Hub` passa a ser ligado a `Anarchy_Hub3`, e um botão "ir para o mundo" também. Os tops e o dinheiro comuns da Anarquia continuam comuns: ali está escrito um grupo de mapas, não o hub. Para os comandos o plugin pega o próximo nome livre: `top-1` → `top-2`.

- O que já está no mesmo lugar do hub novo não é colocado duas vezes. Adicionou algo no primeiro hub? Clique de novo, sem medo.
- Casas não são copiadas: elas têm donos.
- Uma serraria não coloca árvores: ela acha as que já estão no hub novo. Se não houver, o plugin avisa e não cria a serraria.
- "Desfazer" tira a cópia inteira de uma vez. Onde estavam as minas voltam os blocos de antes, até os baús com os itens. Funciona até o servidor reiniciar.
- São necessárias as cinco permissões: `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Hubs em servidores diferentes** (rede com Velocity ou BungeeCord)

1. No servidor do hub pronto, fique nele, abra a mesma janela e faça **Shift+clique** em "Salvar uma cópia de … em arquivo". Surge o arquivo `plugins/IBEconomy/copies/<mundo>.yml`.
2. Leve esse arquivo para a pasta `plugins/IBEconomy/copies` do segundo servidor. Se ela não existir, crie. Não precisa reiniciar.
3. No segundo servidor entre no hub novo e abra "Copiar um mapa para cá". O arquivo está na lista, depois dos mundos.
4. O resto é igual: escolha-o, o que copiar, onde pôr e cole.

- Os dois servidores precisam da versão 1.5.7 ou mais nova.
- Tem caixas ou modelos de hologramas **próprios**? Leve também `cases/cases-templates.yml` e `holograms/holograms-templates.yml`; senão o plugin diz no chat o que não achou e pula só isso.
- Tops e dinheiro são comuns se os servidores usam o mesmo banco de dados: [como fazer](NETWORK.pt.md).

<a id="editor-menus"></a>
### Menus e o relógio do slot 9 com o mouse (1.5.7)

Não é mais preciso abrir os arquivos da pasta `menus/`.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="O menu do hub no editor, seus ajustes, a cor do título e o fundo das casas vazias" width="700"></a><br><sub>O menu do hub no editor, seus ajustes, a cor do título e o fundo das casas vazias</sub></p>

1. `/ibe editor` → "Menus". Todos estão aqui: `hub`, `anarchy`, `survival`, a escolha de servidor e os seus. Clique: editar; clique direito: abrir como jogador.
2. O menu abre **do jeito que os jogadores veem**. Mude ali mesmo:

| Ação | O que acontece |
|---|---|
| Clique em um botão | A ficha dele |
| Clique em uma casa vazia | Botão novo nesse lugar |
| Shift+clique em um botão e depois clique em outra casa | Mover. Se já houver um botão, eles trocam de lugar |
| Shift+clique direito | Tirar o botão desta casa |
| "O próprio menu" | Título, Linhas, [Onde este menu abre](#menu-maps), Moldura, Fundo das casas vazias |
| "Ver como jogador" | O menu real, para conferir |

3. Na ficha do botão: "Nome", "Linhas sob o nome", "Ícone", "Qualquer clique", "Permissão", "Quantidade", "Brilha". Para trocar o ícone, **clique em um item do seu inventário** embaixo da janela.
4. "Qualquer clique" é o que o botão faz: uma lista de todas as ações do plugin com descrição. A primeira é "Um comando próprio": ali vai um comando de qualquer plugin. O ícone, o nome e a descrição vêm com a ação: [em detalhes](#menu-buttons).
5. "Um menu novo": escreva um nome curto em letras latinas e você tem um menu vazio. Abre com `/ibmenus open <nome>`, ou com qualquer botão, holograma ou aldeão com a ação `open:<nome>`.

**Exemplo: um botão de warp.** Clique em uma casa vazia → clique em uma espada de diamante do seu inventário → "Nome": `&cArena` → "Qualquer clique" → "Um comando próprio" → `warp pvp`. O menu fecha sozinho quando o jogador clica.

**O relógio do slot 9.** "Menus" → "O item do menu na mão": cada mapa tem o seu item. Dá para mudar o ícone, o slot, o nome, em quais mapas é dado e qual menu abre. "Ajustes gerais": se Q o esconde, se pode ser movido e aberto com o clique esquerdo.

- Tudo funciona um segundo depois do último clique, os comentários dos arquivos ficam e "Desfazer" desfaz qualquer passo.
- Um menu de seis linhas não cabe inteiro: o botão "As linhas de baixo" mostra o resto.
- Uma casa pode ter vários botões para permissões e mapas diferentes: um clique mostra a lista. Linha vermelha: agora você não vê esse botão.
- Produtos com preço dentro dos seus menus (`shop:`) e condições (`requirement`) só se editam no arquivo. Permissão: `ibeconomy.menus.admin`.
- **Cópia de um menu pronto.** Depois do nome de um menu novo escolha "Menu vazio" ou qualquer menu da lista. Dentro de um menu há também o botão "Copiar de outro menu": botões, título, linhas e moldura ficam como lá; os mapas, o comando e o item na mão continuam próprios.
- **Apagar um menu.** Shift+clique direito na lista apaga um menu que você adicionou. Os do plugin (`hub`, `anarchy`, `survival`, a escolha de servidor, `traders`, os exemplos) só podem ser editados.
- **Mapas com um clique.** A linha "Onde este menu abre" mostra todos os mapas do servidor: um clique escolhe, outro remove. O mapa não está na lista: "Valor próprio".

<a id="menu-buttons"></a>
#### Um botão do plugin já vem com ícone, nome e descrição (1.5.8)

1. `/ibe editor` → "Menus" → seu menu → clique em uma casa vazia.
2. "Qualquer clique" → escolha o que o botão abre, por exemplo "Boosters".
3. Pronto: o botão tem um frasco de experiência, o nome "Boosters" e uma descrição. Não precisa escrever nada.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="Um botão novo, as linhas que o plugin traduz e &quot;Visual como no plugin&quot;" width="700"></a><br><sub>Um botão novo, as linhas que o plugin traduz e "Visual como no plugin"</sub></p>

**O nome e a descrição estão em 10 idiomas.** Quem joga em português vê `Boosters`, em russo `Бустеры`, em espanhol `Potenciadores`. A ficha marca essa linha com "✔ Texto do plugin". Uma linha sem marca é sua, e todos a veem como você escreveu.

**Quer do seu jeito?** Mude o que quiser na mesma ficha:

| O que mudar | Como |
|---|---|
| Ícone | Clique em qualquer item do seu inventário, abaixo da janela |
| Nome | "Nome" → escrever no chat |
| Descrição | "Linhas sob o nome" → clique em uma linha → escrever no chat. Um texto longo se divide sozinho em linhas |

- O seu próprio texto aparece igual para todos os jogadores, no idioma em que você escreveu. Quer traduzi-lo também? Adicione a sua chave em `lang/pt.yml` (`my-pyramid: "Estação Pirâmide"`), em `lang/en.yml` (`my-pyramid: "Pyramid station"`) e nos outros idiomas, rode `/ibe reload` e ponha `{t:my-pyramid}` na linha do botão.
- Se você escolher outra ação para o botão, muda só o que o plugin colocou. O seu nome, a sua descrição e o seu ícone ficam.
- **"Visual como no plugin"**, embaixo na ficha, põe de novo o ícone, o nome e a descrição do plugin. Serve também para botões que você nomeou à mão antes: abra o botão, clique, e ele fala todos os idiomas. O relógio (desfazer) devolve o visual anterior.
- Um botão do plugin que antes abria outra coisa (você copiou o menu da Anarquia e trocou os empregos pelos boosters) muda por completo: o ícone e o texto.
- Para "Um comando próprio" o plugin não conhece um nome: ponha você mesmo o ícone e o nome.

**No arquivo do menu** são duas marcas. Também dá para escrevê-las à mão, com qualquer ação da lista: `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:ação}` é o nome, `{action-about:ação}` é a descrição.

<a id="menu-maps"></a>
#### Em quais mapas um menu abre

Menu → "O próprio menu" → "Onde este menu abre". Este ajuste evita que o menu de um mapa seja aberto em outro. No menu da Anarquia ficam o RTP da Anarquia e o mercado de doações, que não têm o que fazer no Survival.

| Escolhido | Onde abre |
|---|---|
| Nenhum mapa | Em todo lugar. Deixe assim se não quiser limitar |
| Anarquia | Só na Anarquia |
| Anarquia e o hub | Nos dois |

- Nos outros mapas nada abre o menu: nem comando, nem relógio, nem botão, nem holograma, nem aldeão. O jogador lê no chat em quais mapas ele funciona.
- **Um ícone é um grupo inteiro de mapas** de `world-groups` no `config.yml`: o hub desse mapa, o próprio mapa, o Nether e o End dele. Um mundo avulso só é escolhido se não estiver em nenhum grupo.
- Um clique escolhe o mapa (ele fica verde), outro clique remove.
- **Exemplo.** Você tem um menu `old` para o mapa Old: escolha Old. Se um botão do hub geral também o abre, escolha o hub também.
- Qual menu o relógio na mão abre se ajusta em outro lugar: "Menus" → "O item do menu na mão".

<a id="menu-frame"></a>
#### A moldura, o fundo e os textos neles (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="A loja de doações, os cargos e a escolha do mapa, decorados no editor. É um exemplo, deixe os seus como quiser" width="700"></a><br><sub>A loja de doações, os cargos e a escolha do mapa, decorados no editor. É um exemplo, deixe os seus como quiser</sub></p>

Não precisa pôr vidro casa por casa. Menu → "O próprio menu":

| Botão | Clique | Shift+clique direito |
|---|---|---|
| "Cor do título" | Escolher uma de 16 cores ou a sua | Voltar à anterior |
| "Moldura": vidro nas bordas da janela | Escolher uma de 16 cores | Remover |
| "Fundo das casas vazias": vidro nas casas sem botão | Escolher uma de 16 cores | Remover |
| "Texto da moldura" | Linha por linha | — |
| "Texto das casas vazias" | Linha por linha | — |

**Exemplo: uma moldura vermelha com texto.** "Moldura" → "Vermelho". Depois "Texto da moldura" → "Uma linha nova" → no chat `&6&lMeu servidor`, de novo "Uma linha nova" → `&7Promoções toda sexta`. Ao apontar para a moldura aparece o título e o texto abaixo.

- **"Cor do título"** muda só a cor: as palavras e as 10 traduções ficam. O nome em si é "Título": clique e escreva no chat, por exemplo `&4Meu menu`. Um nome próprio aparece igual para todos.
- A primeira linha é o título, as outras ficam abaixo, quantas quiser. Um texto longo se divide sozinho em linhas.
- Os botões ficam no lugar: a moldura e o fundo ocupam só casas vazias. Ponha um botão novo direto no vidro.
- Em vez de vidro serve qualquer item: na lista de cores clique em algo do seu inventário.
- Cada menu tem a sua moldura. A loja de doações, a loja de blocos de proteção e as janelas "qual mapa?" do hub têm os mesmos ajustes; para elas há o botão "Janela de escolha do mapa" no alto da lista de lojas e da lista de mapas. Na janela de cargos é o botão "Decoração", embaixo; um clique em uma casa preenchida adiciona ali um cargo na hora.
- Nos menus da Anarquia e do Survival os cantos coloridos são um botão comum, não uma moldura. Clique em um canto para mudar o ícone ou o texto; Shift+clique direito o remove.
- No arquivo: `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lMeu servidor", "&7Texto"]`, `fill-lore: []`. Vazio: sem vidro e sem texto.

<a id="editor-shops"></a>
### Loja de doações e loja de proteção com o mouse (1.5.7)

As duas lojas são as primeiras da lista `/ibe editor` → "Menus". Permissão: `ibeconomy.admin`.

**Loja de doações.** "Menus" → "Loja de doações". Na lista estão a comum (para mapas sem loja própria), as dos mapas e as que têm nome (`vip`, `legend`…). Clique e ela abre como os jogadores a veem.

| Ação | O que acontece |
|---|---|
| Clique num item | A ficha: qual chave, preço, moeda, nome, linhas, ícone, comando, promoção |
| Clique numa casa vazia | Novo item: a chave de qualquer caixa da lista ou "Item próprio com um comando" |
| Shift+clique num item e depois em outra casa | Mover. Se já houver algo ali, os dois trocam de lugar |
| Shift+clique direito | Tirar da loja |
| "A loja em si" | Título, linhas, desconto do dia, quem pode abrir a loja |

- **Outra chave:** ficha → "Qual chave" → escolha a caixa. O comando e o nome mudam sozinhos. Shift+clique no mesmo lugar: duas ou três chaves de uma vez.
- **Preço:** clique +10, clique direito −10, Shift+clique para escrever o número. Ao lado, "Moeda": rubis, dólares ou qualquer outra sua.
- **Ícone:** abra a ficha e clique em qualquer coisa do seu inventário, embaixo.
- **Loja própria para um mapa:** "Loja própria para um mapa" na lista de lojas. Começa como cópia da comum e depois você muda à parte.

**Loja de blocos de proteção.** "Menus" → "Loja de blocos de proteção" → escolha o mapa. Todos os blocos estão aqui. **Cinza é preço 0: não está à venda.**

1. Clique num bloco cinza, por exemplo o de ferro.
2. "Preço": Shift+clique e escreva `500`. Volte: o bloco ficou colorido e os jogadores já o veem em `/privat shop`.
3. "Moeda": sem mudar, é o dinheiro normal do mapa (dólares). A netherita é vendida por rubis.
4. "O que serve de proteção": "qualquer bloco" — valem o comprado e o fabricado; "só comprado" — só o da loja.

Para tirar um bloco da venda, ponha o preço em 0. Cada mapa tem seus preços: Anarquia e Sobrevivência mudam separadamente.

- Tamanho e corações valem para proteções novas; as que já existem ficam como estavam. O bloco em si só muda no `config.yml`: as proteções com o bloco antigo parariam de funcionar.
- Qualquer passo se desfaz com "Desfazer".

**Mais sobre os blocos de proteção:**

- **Seu próprio bloco.** "Bloco de proteção próprio", no alto da lista: escolha um pronto ou clique em qualquer bloco inteiro do seu inventário (de mods também), escreva o nome e defina o preço. Ele só protege se for comprado na loja, então os tijolos de pedra de uma parede continuam comuns. Shift+clique direito apaga um tipo enquanto não houver proteções dele no mapa.
- **Uma proteção grátis que se fabrica.** Clique no seu bloco e mude "O que serve de proteção" para "qualquer bloco", preço 0: ele não aparece na loja, mas quem fabricar ou minerar esse bloco e colocá-lo ganha uma proteção. Para construir segure Shift e um bloco comum é colocado. Melhor um bloco com que ninguém constrói, como fardo de feno ou esponja.
- **A janela de escolha do mapa** é ajustada à parte: o botão "Janela de escolha do mapa" no topo da lista de mapas, com título, moldura e preenchimento. As cores de um mapa ficam só na janela dele. O botão embaixo no centro é "Fechar" se um aldeão ou holograma abriu a loja, e "Voltar" se o jogador veio de um menu.
- **Os mesmos preços em outro mapa.** Abra o mapa que deve mudar → "Como em outro mapa" → escolha o que você já configurou. Clique: só preços, e os blocos que faltam são adicionados. Shift+clique: tudo, também tamanhos, altura, corações e a janela.
- **A janela da loja.** "A janela da loja": Shift+clique num bloco e depois numa casa, e ele se move. "Linhas, moldura, título": de 1 a 6 linhas, moldura de vidro, preenchimento, título próprio.
- **Falta um mapa?** Mapas sem proteções aparecem cinza: clique e escolha de qual mapa copiar os ajustes. Para desligar um mapa: "Ajustes gerais" → "Proteções neste mapa".
- **Muitos mapas iguais** (anarchy1, anarchy2…) ficam sob um só botão, para você e para os jogadores no hub; os outros têm o seu. Grupo próprio: "Junto com os mapas" em "Ajustes gerais".

**Um botão do editor num menu.** Ficha do botão → "Qualquer clique" → "Editor do IB Economy": a permissão `ibeconomy.menu.admin`, o nome e o ícone são definidos sozinhos, e os jogadores não o veem.

**A loja de doações e os cargos são coisas diferentes (1.5.7).** "Loja de doações": chaves de todas as caixas e conjuntos; o inicial é grátis e uma única vez, os de minerador, construtor, fazendeiro e guerreiro custam rubis. "Privilégios": a janela de todos os cargos (`game/ranks.yml`, `/ranks`). Cada uma tem seu botão, holograma (`shop` e `ranks`), aldeão (`shop-clerk` e `rank-seller`) e sua entrada em `/ibe editor` → "Menus".

**No hub** não há dólares, então a loja pergunta primeiro para qual mapa vai a compra; ela espera o jogador lá. Com um só mapa a loja abre na hora.

**Editar cargos.** Shift+clique move um; um clique numa casa vazia adiciona o seu: escreva o nome, crie o grupo do LuckPerms com os comandos do chat, defina o preço e o que dá.

**Qual loja está onde.** A comum abre em cada mapa sem loja própria. `vip`, `legend` e `mixed` são exemplos extras: não estão em lugar nenhum sozinhos e só abrem com um holograma, botão ou aldeão com a ação `shop:vip`, ou com `/donateshop vip`. Não precisa? Apague com Shift+clique direito. Ao adicionar um item, seus kits de `game/kits.yml` também aparecem na lista.

**Depois de atualizar.** Os menus do hub, da Anarquia e da Sobrevivência ficam novos para todos; os seus ficam em `menus/before-1.5.7/`, e as linhas `maps`, `command` e `hand-item` são mantidas. A loja do hub com os cargos de fábrica some, seus preços ficam (cópia: `shops/shop-before-1.5.7.yml`).

**Loja não em todos os mapas.** "Menus" → "Loja de doações" → "Em quais mapas há loja": um clique desliga um mapa. Não haverá loja lá e o hub não o oferece. No arquivo: `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Missões, trabalhos, privilégios e prêmios com o mouse (1.5.7)

`/ibe editor` → "Missões, trabalhos, prêmios".

| Seção | O que muda |
|---|---|
| Missões | O que fazer, quantas vezes, todo dia ou semana, em quais mapas e o prêmio: dinheiro, moeda, comandos, XP do passe. "Ajustes gerais": quantas missões por dia e por semana |
| Trabalhos | Nome, descrição, ícone e o pagamento por bloco, mob, colheita e peixe. "Ajustes gerais": trabalhos ao mesmo tempo, nível máximo, bônus por nível |
| Privilégios | Preço, moeda, dias, salário, quantas proteções, lotes, casas e trabalhos, taxa do leilão, desconto do ferreiro, as linhas "o que dá", comandos da compra |
| Prêmios dos tops | Quanto cada lugar recebe: os mais ricos da semana e do mês, abates e tempo do dia, da semana e do wipe |
| Caminho do novato | Primeiros passos dos novos jogadores — [capítulo próprio](#newbie-path) |

**Como funciona uma ficha.** Número: clique, mais; clique direito, menos; Shift+clique, escrever o seu. O texto vai no chat e o antigo entra com um botão. Ícone: clique em um item do seu inventário. Listas (comandos, mapas, linhas) abrem linha por linha: reescrever, subir, tirar, adicionar. "Adicionar" cria uma entrada, Shift+clique direito na lista exclui.

- **Sua missão "Corte 20 árvores".** Missões → "Adicionar" → `wood-20` → "O que fazer": "Cortar na serraria" → "Quantos": 20 → "Prêmio: dinheiro": 500 → "Nome".
- **Pagar mais ao minerador pelos diamantes.** Trabalhos → o minerador → "Pagamento por quebrar" → clique no minério de diamante. Falta o bloco? Clique nele no seu inventário. Para um mob, no ovo gerador dele.
- **Privilégio de 60 dias em vez de 30.** Mude "Dias" **e** o prazo no comando da compra: `… addtemp vip 60d`.
- **Prêmios por abates.** Prêmios dos tops → o período → "Por abates, por lugar" → escreva com espaços `5000 3000 1000`: primeiro, segundo e terceiro lugar. Quantos números, tantos lugares.
- Quem tem o privilégio é decidido pelo grupo do LuckPerms: o grupo precisa existir.

Permissão: `ibeconomy.admin`.

<a id="editor-search"></a>
### Buscar nos ajustes (1.5.7)

Há muitos ajustes e achar um no arquivo demora. `/ibe editor` → "Buscar nas configurações" ou direto `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax: ajustes de impostos" width="560"></a><br><sub>/ibe search tax: ajustes de impostos</sub></p>

1. Escreva uma palavra em inglês ou russo: `tax`, `auction`, `hologram`. Duas também valem: `auction tax`.
2. Abre uma lista: nome do ajuste, o que faz, valor atual e padrão, em qual arquivo está.
3. Um clique liga e desliga ou pede um valor novo. O clique direito devolve o padrão. Funciona na hora.

- Senhas, links e webhooks aparecem com pontos e só mudam no arquivo.
- O banco de dados e a rede também só no arquivo: precisam de reinício.
- Errou? "Desfazer". Mais curto: `/ibe find`. Permissão: `ibeconomy.admin`; os jogadores não veem a busca.

<a id="orders"></a>
## 31. Pedidos de compra: `/orders`

Um leilão ao contrário: o jogador escreve **o que precisa e por quanto**, e outros trazem. Útil para construtores («preciso de 2000 tijolos de pedra») e para novatos, que veem com o que ganhar.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. A primeira linha: «compro 64 diamantes a 60 cada». O plugin pede confirmação e **congela 3840** — por isso o vendedor sempre recebe.
2. Alguém abre `/orders`, clica no pedido e entrega 10 diamantes. Recebe na hora 600 menos o imposto, mesmo com o comprador offline.
3. Os 10 diamantes vão para o `/ibmail` do comprador. Faltam 54.
4. Shift+clique no próprio pedido o fecha: volta o dinheiro do que não foi entregue. O mesmo ocorre sozinho após `duration-hours` (7 dias).

- `hand` pede exatamente o item da sua mão, com encantamentos e nome.
- Cada mapa tem seus pedidos. Do hub, `/orders anarchy` os abre: dá para ver e criar um pedido, mas entregar itens só no próprio mapa. O menu tem ordenação, busca e «Meus pedidos»; há um botão também em `/ah`.
- `orders.tax` e `orders.limits` são [escadas de permissões](#auction-ranks) como no leilão. O imposto vai para o tesouro.
- Um admin (`ibeconomy.orders.admin`) fecha qualquer pedido com Shift+clique; o dinheiro volta ao comprador.

**Holograma dos pedidos (1.5.0):** `/ibholo create pedidos orders` num mapa ou `/ibholo create pedidos orders anarchy` no hub. Cinco pedidos com a maior soma, por exemplo «Steve compra 64 × Diamante a 60$», e o total. Um clique abre a lista. Nos seus modelos: `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Hologramas: preços da bolsa e pedidos de um mapa, também a partir do hub (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Bolsa e histórico de preços: `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Bolsa, pedidos de compra, busca de lojas, histórico de preços e vitrine (1.5.0)" width="800"></p>

**A bolsa** — o servidor compra e vende itens a um preço vivo: muitos compram, sobe; muitos vendem, cai; depois volta aos poucos ao normal. O menu mostra preço, variação em um dia e gráfico; clique num produto para comprar ou vender 1, 16, 64 ou tudo.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` — o preço base é o do `/sell` × `market.sell-price-multiplier` (1.65). Um número é o seu preço base.
- Um item com preço próprio no `/shop` do mapa nunca é mais barato no mercado (1.6.0): se 16 pérolas custam 2 200 na loja, uma custa 137.50 no mercado. Vender ao mercado continua no preço antigo, senão as fazendas de mobs imprimiriam dinheiro. Chave: `market.shop-floor` ou o botão em `/ibe editor` → «Produtos da bolsa».
- `step` — quantas unidades movem o preço em `market.move-percent` (5%). `min-percent` / `max-percent` — até onde ele pode se afastar do base.

**Por que ela não imprime dinheiro:** os preços de compra e venda diferem em `spread-percent`, então comprar e vender na hora sempre dá prejuízo. Ela nunca vende abaixo do preço `/sell` do próprio jogador, nem com booster. `daily-sell-limit` limita o ganho diário. Com as opções padrão ela vende mais caro do que os comerciantes compram e compra mais barato do que eles vendem. Se usar preços seus, compare com seus comerciantes.

**Exemplo.** O ferro vale 4 no `/sell`, então a base é 6.60. Os jogadores compram 512 barras para uma grande obra: o preço sobe para cerca de 7.28, e quem guardou ferro vende mais caro. Alguns dias depois volta a perto de 6.60.

**O histórico de preços** fica no leilão: o botão do relógio em `/ah` ou `/ah prices diamond`. Mostra por quanto os itens foram realmente vendidos em 1, 7 e 30 dias, e cada lote traz o preço normal por unidade. Só contam itens simples, sem nome nem encantamento.

**Holograma da bolsa (1.5.0):** `/ibholo create prices market` num mapa ou `/ibholo create prices market anarchy` no hub. Mostra o preço de compra e venda e a seta do dia. Seus itens, no modelo `market`: `{market:DIAMOND,EMERALD,COAL}` ou `{market:5}` — os cinco que mais mudaram. Um clique abre a bolsa desse mapa **até do hub**: você paga com o dinheiro desse mapa e os itens chegam no `/ibmail` dele. Vender só no próprio mapa, para que itens de um mapa não virem dinheiro de outro. Sem holograma: `/market anarchy`, ação `market:anarchy`.

<a id="player-shops"></a>
## 33. Lojas dos jogadores: vitrine e busca

Uma loja continua sendo uma placa `[Trade]` num baú ([placas de loja](#signs)):

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` — o dono vende 64 diamantes por 500, `S` — compra 64 por 400. Novo na 1.5.0:

- **Vitrine** — o produto flutua sobre o baú com o preço. Loja vazia não aparece. Várias placas no mesmo baú se revezam.
- `/findshop diamond` — onde vendem diamantes neste mapa: primeiro as baratas e com estoque, com quantidade, coordenadas e distância. `/findshop hand` — para o item da mão.
- `/myshops` — suas lojas e quanto resta; as vazias primeiro.
- **Placas do servidor** — as `[Buy]` e `[Sell]` dos admins também aparecem no `/findshop`, marcadas **Loja do servidor**, com mapa e coordenadas. Desligar: `player-shops.server-signs: false`. Uma placa antiga entra na lista após um clique.

Lojas de antes da atualização entram na lista quando alguém clica na placa pela primeira vez. O teleporte vem desligado: em mapas PvP seria uma rota de fuga.

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Dê também `ibeconomy.findshop.teleport` aos jogadores. O plugin procura um lugar seguro perto da loja.

<a id="sell-chests"></a>
## 34. Baú vendedor e varinha de venda

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="A seção de admin e a janela do baú vendedor (1.5.0)" width="800"></p>

**O baú vendedor** vende o conteúdo uma vez por minuto pelos preços do `/sell`. Coloque os itens à mão ou com funis. **A varinha de venda** vende com clique direito o conteúdo de qualquer baú que você possa abrir. Os dois só funcionam com o dono online.

`/sellchest` (ou o botão no `/ibmenu`) abre uma janela: como funciona, quanto ainda dá para ganhar hoje, e o baú e a varinha para comprar com um clique. `/sellchest info` mostra o limite no chat.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` é para admins (`ibeconomy.sellchest.admin`); o número são baús ou usos da varinha, `0` — varinha infinita.

**O limite diário é rígido.** Todos os baús e a varinha do jogador o dividem, e de propósito não existe «sem limite»: senão uma fazenda de ferro desvalorizaria o dinheiro em uma noite. O que passar do limite fica no baú até amanhã.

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

**Exemplo.** Uma fazenda dá 3000 barras por dia a 4 cada: 12000. Com limite de 10000 o baú vende 2500 barras e 500 esperam o dia seguinte. Um VIP vende tudo.

- Só o dono abre e quebra o baú; explosões não o danificam. Quebrado, cai de novo como baú vendedor.
- **A varinha não serve para roubar baús alheios.** Em áreas protegidas (blocos privados e regiões do WorldGuard) ela só funciona para o dono: `wand.claims: owner`. Outros valores: `members` — também membros, `never` — em nenhuma área, `any` — só o plugin de proteção decide. Também não funciona em baú que você não pode abrir, loja ou baú vendedor de outro; num baú duplo as duas metades são verificadas. Vale também para admins.
- **A varinha exige a permissão** `ibeconomy.sellwand.use`, para comprar e usar; por padrão só operadores. Exemplo para doadores: `/lp group vip permission set ibeconomy.sellwand.use true`.
- Boosters não aumentam essa renda (`use-boosters: false`); mesmo permitidos, o limite continua.
- Os preços mudam no [editor](#editor) ou em `shops/prices.yml`.

<a id="command-costs"></a>
## 35. Comandos pagos

Cobre por comandos de **qualquer plugin**: `/home`, `/rtp`, `/fly`, `/repair`... Cerca de 60 comandos populares já estão na lista com preço 0, ou seja, grátis. Coloque um valor e o comando passa a ser pago.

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

- `100` — moeda principal, `"5 rubies"` — outra, pelo nome do arquivo em `currencies/`.
- `"kit vip"` cobra só por `/kit vip`; os outros kits seguem grátis.
- Outros nomes do mesmo comando são reconhecidos: o preço de `tpa` vale para os aliases.
- Sem dinheiro, o comando não roda. Sem permissão para o comando, nada é cobrado.
- `confirm-from: 1000` — para um comando caro, primeiro mostra o preço e pede para repetir.
- O plugin do comando pode recusar depois do pagamento (recarga, por exemplo); esse dinheiro não volta, então evite preços altos em comandos com recarga longa.
- Botões de menu que executam comando como jogador não são cobrados: ponha o preço no próprio menu.
- Grátis para alguns: `ibeconomy.commandcost.bypass` — tudo, `ibeconomy.commandcost.free.home` — um comando.

Os jogadores veem a lista com `/cmdprices`. O mais fácil é mudar os preços no [editor](#editor).

<a id="votes"></a>
## 36. Recompensas por votos

Os jogadores votam no servidor em listas de servidores e ganham presentes. É preciso **Votifier** ou **NuVotifier**, que recebe os votos dos sites. Instale, informe a chave e a porta no site, e o IB Economy se conecta sozinho.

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

- `money` e `commands` — por voto. `streak` — presente extra por dias seguidos. `party` — meta comum: 50 votos juntos e todos online ganham um presente.
- Jogador offline — a recompensa espera por ele.
- `/vote` — sites clicáveis, seus votos e sequência; `/vote top` — os melhores.
- **Teste sem site:** `/vote test <nome>` (permissão `ibeconomy.vote.admin`).
- Com VotingPlugin instalado, `/vote` continua com ele.

<a id="auto-balance"></a>
## 37. Autobalanceamento (desligado por padrão)

Num servidor antigo o dinheiro se acumula e os preços sobem. O autobalanceamento olha uma vez por dia a velocidade com que o dinheiro cresce e muda um pouco a **renda**: preços do `/sell`, profissões, dinheiro por mobs e minérios. Nunca mexe nos saldos.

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

**Exemplo.** A meta é crescer 1% ao dia, mas o dinheiro cresceu 4%. Amanhã a renda é 95%, depois 90.3%, e assim até o crescimento voltar ao normal, nunca abaixo de 60%. Se faltar dinheiro, sobe até 130%.

Comece com `report-only: true`: por alguns dias só haverá relatório (`/autobalance`), nada muda. Se os números parecem certos, ponha `false`. `/autobalance run` — calcular agora, `/autobalance reset` — voltar a 100%.

<a id="dupe-watch"></a>
## 38. Detecção de dupe

Diamantes duplicados matam uma economia em um dia. A cada dois minutos o plugin conta os itens valiosos: inventário, baú do ender, shulkers e bolsas dentro deles. Se o jogador ganhou mais do que poderia vir do chão, de baús, do leilão, de comerciantes e lojas, a equipe vê um alerta com coordenadas.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

O número é quantas unidades «do nada» já são suspeitas. Um bloco de diamante conta como 9 diamantes.

- `/dupecheck` — últimos alertas, `/dupecheck <nome>` — quantos itens valiosos o jogador tem.
- **Um alerta é motivo para olhar, não uma prova.** Itens de lojas e kits de outros plugins também podem causá-lo. O plugin não tira nada sozinho.
- Os alertas vão para quem tem `ibeconomy.protection.alerts`. `freeze: true` também congela o dinheiro até `/ibe unfreeze`.
- Ele não vê tudo: itens duplicados no chão e depois recolhidos parecem uma coleta comum.
- `mark-items` põe um número oculto em élitros, tridentes e equipamento de netherita; dois itens com o mesmo número são dupe com certeza. Vem desligado: outro plugin que compara itens inteiros pode deixar de reconhecer um marcado.

<a id="v150-actions"></a>
### Botões, hologramas e NPCs para as novidades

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

As oito primeiras linhas são para [menus próprios](#custom-menus); depois, um holograma e um NPC do Citizens. Os menus padrão `/ibm` e `/ibmenu` recebem os botões novos sozinhos; suas versões antigas ficam em `menus/before-1.5.0/` e `config.yml.before-1.5.0`.

<a id="v150-placeholders"></a>
### Placeholders dos novos recursos

| Placeholder | O que mostra |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Seus pedidos · pedidos do mapa · todos |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Preço de um item, variação em um dia, compra e venda |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Suas lojas · vazias · todas |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Baú vendedor: resta hoje, limite, vendido (também `_formatted`, `_short`), número de baús |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votos · dias seguidos · meta comum: agora, meta, faltam |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Preço de um comando · renda após o autobalanceamento, % |

Para TAB, placar, hologramas e menus. Exemplo:

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Conquistas: `/achievements` (1.5.1)

Metas únicas com recompensa, **separadas em cada mapa**: o que é feito na Anarquia não conta no Survival, e no hub nada conta. Dez já vêm prontas e ligadas; o prêmio chega na hora. A lista está em `game/achievements.yml`:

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

- `type` — o que conta: `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Transferências, comércio entre jogadores e cassino não são ganhos. `filter: DIAMOND` conta só esse minério, mob ou caixa.
- `reward` — dinheiro deste mapa, `currency`, `items: ["DIAMOND:5"]` e comandos do console `commands` (`%player%`, `%map%`); `text` é o nome deles no menu. Jogador offline ou em outro mapa: o dinheiro chega na hora, itens e comandos quando ele entra neste mapa.
- `title` — um título: o jogador o usa pelo menu e `%ibeco_title%` o mostra no chat, no tab ou sobre a cabeça pelo seu plugin de chat.
- Só conta o que for feito depois da atualização. `/achievements reset Steve anarchy` reinicia um jogador; `reset-on-wipe: true` reinicia todos após o wipe de dinheiro do mapa.

<a id="collections"></a>
## 40. Coleções: `/collections` (1.5.1)

Junte um conjunto de itens, entregue (em partes, se quiser) e receba dinheiro e uma chave de caixa. Há cinco prontas para Anarquia (saqueador, minérios, Nether, monstros, End) e cinco para Survival (peixes, colheita, flores, minérios, madeira). A sua, em `game/collections.yml`:

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **Como conta:** não conta sozinha. O jogador abre a coleção e aperta «Entregar tudo» (ou um item): os itens saem do inventário e contam, os que sobram ficam. O progresso é salvo: hoje 20, amanhã 44. Completa, o dinheiro e a chave chegam na hora. Uma recompensa por mapa. (As conquistas são o contrário: contam sozinhas e não tiram nada.)
- **Com o rato:** `/ibe editor` → Coleções → Nova coleção. Clica em itens do teu inventário: são adicionados com a quantidade (ficas com eles); num item: clique +1, clique direito −1, Shift+clique — número, Shift+clique direito — remover. Em cima: nome, mapa, ícone, dinheiro e chave. Guardar — visível logo. As coleções prontas também se alteram, desligam e apagam ali.
- Um clique num item entrega só ele; "Entregar tudo" pega tudo o que falta. Só itens comuns são aceitos: nada encantado ou renomeado vai por engano.
- Do hub, `/collections survival` mostra as coleções desse mapa, mas a entrega é no próprio mapa.
- Não tem mapas `anarchy` e `survival`? No primeiro início as coleções do Survival valem para todos os mapas.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Conquistas e coleções (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Contratos do servidor: `/contracts` (1.5.1)

"Entregar 5000 de ferro em 24 horas": o mapa todo colabora e a recompensa é dividida por contribuição. Exemplo: recompensa 30000, Alex trouxe 3000 de ferro e Steve 2000 — Alex recebe 18000 e Steve 12000. A partir de 5% há também o bônus, uma chave.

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

- **Com o mouse:** `/ibe editor` → Contratos → Novo contrato. Clique num item do seu inventário, defina quantidade, horas, recompensa e mapa, depois "Iniciar agora" ou "Salvar como modelo".
- **Sozinhos:** uma hora depois do fim, o plugin pega um modelo aleatório de `game/contracts.yml` para o mapa. Desligar: `contracts.auto.enabled: false`.
- `money: auto` — preço `/sell` × quantidade × 1,5: entregar aqui sempre rende mais do que vender.
- O tempo acabou? A parte entregue é paga (`pay-partial`). Um contrato parado por um admin é pago do mesmo jeito.
- Jogadores: clique — entregar 64, Shift+clique — tudo. `max-share-percent: 40` impede que um só faça o contrato inteiro.

**Exemplo: o primeiro leva a recompensa.** Um admin quer um livro encantado Afiação V e oferece 50 000:

1. Coloque no inventário um livro exatamente igual: é a amostra, você fica com ele.
2. `/ibe editor` → Contratos → Novo contrato → clique no livro do seu inventário.
3. Quantidade — Shift+clique → `1`. Defina as horas, o mapa e a recompensa `50000`.
4. "Iniciar agora". O primeiro que entregar o livro em `/contracts` recebe toda a recompensa.

O item precisa ser exatamente igual: um livro com Afiação V e mais um encantamento não serve. O item entregue desaparece. Não dá para salvá-lo como modelo, só começar na hora.

**Quer o item para você ou pagar com rubis?** Isso é um [pedido de compra](#orders): segure a amostra e digite `/orders create hand 1 100 rubies`. 100 rubis saem da sua conta e ficam à espera; o primeiro que trouxer o mesmo item os recebe, e o item chega ao seu `/ibmail`. Jogadores comuns também podem criar pedidos.

<a id="live-auction"></a>
## 42. Leilão ao vivo: `/bid` (1.5.1)

Uma vez por hora o próprio servidor põe um lote raro num mapa aleatório com pelo menos dois jogadores. Os lances aparecem no chat; o `/ah` comum não muda. Os lotes estão em `shops/live-auction.yml`:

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

- A janela abre com `/bid` ou um clique no holograma: botões de lance (mínimo, +10%, +25%, +50%) e valor próprio. Também do hub (`auction.live.bids-from-hub`): o dinheiro é do mapa do leilão, o prémio é entregue assim que o vencedor entra nesse mapa.
- O lance desconta o dinheiro na hora; assim que alguém cobre, ele volta. O dinheiro do vencedor vai para o tesouro, então o leilão tira dinheiro de circulação.
- Um lance nos últimos 10 segundos prolonga o leilão: ninguém ganha no clique final.
- `weight` — frequência do lote (`0` — só à mão), `maps` — onde. Um lote pode ser itens ou comandos: chave, rank, pet.
- O servidor caiu no meio? O lance é devolvido no próximo início.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Contratos, leilão ao vivo, presentes (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. Minhas estatísticas: `/mystats` (1.5.1)

De onde veio e para onde foi o dinheiro: hoje, 7 ou 30 dias, com barras e as maiores fontes e gastos. Os botões mudam moeda e mapa. Cada operação continua em `/history`.

- Devoluções não são renda: um lance superado ou pedido fechado só reduz o gasto.
- Admins veem qualquer um: `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="Minhas estatísticas: dia, semana e mês (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Presentes da loja de doações (1.5.1)

Clique direito num item de `/donateshop` ou "Presentear um amigo" na janela de compra; depois escolha uma cabeça ou digite o nome. Você paga, o amigo recebe.

- Amigo offline: o presente chega ao entrar. Item ligado a um mapa: espera lá.
- Se ele já tem o rank ou o item não é para o rank dele, o dinheiro volta para quem deu.
- O que não pode ser presente: `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Caixas com o mouse: `/ibe editor` → Caixas (1.5.1)

Todas as suas caixas abrem na hora; o editor grava no mesmo `cases/cases-templates.yml` dos comandos. **Exemplo:** abra a caixa → botão do mapa em cima → Anarquia → "Prêmios próprios: começar vazio" → clique numa barra de netherite do seu inventário → "+ Dinheiro" → `5000`. A Anarquia tem agora dois prêmios próprios; chave e preço são comuns.

- Um clique num item do seu inventário o adiciona com encantamentos e nome; você fica com ele.
- Num prêmio: clique +1, clique direito −1 no peso, Shift+clique — outra raridade, Shift+clique direito — número exato ou excluir. A chance real em % aparece na hora.
- Botões de cima: dinheiro, rank, chave, totem, níveis, comando. Embaixo: preço sem chave e se a chave é necessária.
- Caixa nova também se cria ali; para pôr num bloco: `/ibcase create spawn1 event`.

**O botão do mapa em palavras simples.** Imagine que a caixa tem uma folha com os prêmios. Normalmente há uma só para o servidor inteiro: na janela ela se chama **"todos os mapas"**. Mudou a folha, mudaram os prêmios em todo lugar. Se você não precisa de prêmios diferentes por mapa, não mexa neste botão.

Mas um mapa pode ter a própria folha. **Exemplo:** a caixa tem um diamante e um élitro, e na Anarquia você quer TNT.

1. Abra a caixa e aperte o botão do mapa até aparecer "Anarquia". A moldura fica cinza: ela ainda não tem folha, sai o mesmo que em todo lugar.
2. Aperte embaixo "Prêmios próprios para Anarquia: começar vazio". A moldura fica roxa: esta folha vale só para a Anarquia.
3. Clique na TNT do seu inventário. Pronto.

| Onde a caixa é aberta | O que sai |
|---|---|
| Anarquia | TNT |
| Sobrevivência, Virus e todos os outros | o diamante ou o élitro |

A chave e o preço são os mesmos em todos os mapas.

**Tirar um prêmio só em um mapa.** Por exemplo, a maçã dourada não deve sair em Virus, mas continua nos outros mapas:

1. Abra a caixa e aperte o botão do mapa até aparecer "Virus".
2. Aperte embaixo o botão verde "Prêmios próprios para Virus: pegar uma cópia". Virus agora tem os mesmos prêmios, mas eles mudam à parte; a moldura fica roxa.
3. Shift+clique direito na maçã → "Excluir" (Shift+clique).
4. Pronto, feche a janela. **Não é preciso salvar: cada clique é gravado na hora.** Confira: em Virus não há maçã, em "todos os mapas" ela continua.

Qual botão escolher: o **verde "pegar uma cópia"** — para mudar ou tirar alguns prêmios; **"começar vazio"** — quando o mapa precisa de prêmios bem diferentes.

**Todos os botões da janela da caixa**

| Botão | O que faz |
|---|---|
| **Mapa** | De quem é a folha aberta. **Todos os mapas** — os mesmos prêmios em todo lugar; um mapa pelo nome — só nele. Clique — o próximo; depois do último, "todos os mapas" de novo |
| **Prêmios próprios: pegar uma cópia / começar vazio** (moldura cinza) | Dá ao mapa a própria folha: com os mesmos prêmios, para mudar alguns, ou vazia. Enquanto vazia, sai o mesmo que em todo lugar |
| **De novo os mesmos prêmios de todo lugar** | Shift+clique apaga a folha própria do mapa |
| **+ Dinheiro, + Rank, + Chave, + Totem, + Níveis, + Comando** | Adiciona um prêmio que não é item; o valor vai no chat: `500`, `25 rubies`, `7d`. Um comando pode ter nome depois da barra: `give %player% diamond 5 \| &b5 diamantes` |
| **Um prêmio** | O peso e a chance real: 60 + 30 + 10 dão 60%, 30% e 10% |
| **Preço sem chave** | Quanto custa abrir sem chave. `0` — não abre com dinheiro |
| **Abre com chave: sim** | Uma chave abre a caixa, e dinheiro também se houver preço |
| **Abre com chave: não** | Chaves não servem: só dinheiro ou grátis por tempo (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="O editor e as caixas com o mouse (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Verificar as configurações: `/ibe doctor` (1.5.1)

Lê suas configurações e diz o que está errado e como corrigir. **Não muda nada.** Também é um botão do editor.

- Ciclos de dinheiro: um item custa menos do que se vende, em cada mapa, entre comerciantes, menus e `/sell`, também por crafting.
- Mundos sem mapa, nomes de mapa errados em listas, arquivos yml quebrados com o número da linha.
- Prêmios e recompensas que não funcionam: falta a chave, rank, moeda, item ou comando.

<a id="shop-import"></a>
## 47. Lojas do ShopGUI+ e EconomyShopGUI (1.5.1)

Coloque a pasta deles em `plugins/` (o plugin pode ser removido) e rode o comando: primeiro uma prévia, nada é gravado antes de confirmar. Cada seção vira um menu com páginas em `menus/`, mais um menu com todas.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Os preços são calculados por unidade e arredondados contra o jogador. O que se vende por mais do que custa aparece em vermelho: corrija antes de abrir.
- Itens encantados ou com nome, poções, spawners e comandos são ignorados e listados.
- Seu `prices.yml`, comerciantes e menus não mudam. Para abrir com `/shop`, adicione `command: shop` em `menus/shopgui.yml`.

<a id="web-manage"></a>
## 48. Gerência pelo site e relatório no Discord (1.5.1)

**Ambos vêm desligados.** `web-panel.manage.enabled: true` adiciona ao painel a página "Gerenciar": dar ou tirar dinheiro, mudar preços `/sell`, ligar funções.

- Quem souber o token pode mudar a economia: use HTTPS ou firewall. `max-amount` limita cada operação.
- Cada ação fica em `admin-actions.log` com o IP e no `/history` do jogador.

**Relatório diário** (`daily-report.enabled: true`, precisa do webhook do Discord): uma vez por dia — quanto dinheiro há, quanto foi criado e destruído, fontes principais e os mais ricos. `/ibe report` mostra agora, `/ibe report discord` envia.

<a id="wipe-schedule"></a>
## 49. Wipe de dinheiro agendado (1.5.1)

**Desligado por padrão. Zera saldos, não mundos nem itens.** É o mesmo wipe do `/ibe reset`: backup, temporada salva no hall da fama (o holograma das temporadas passadas continua), zeragem e só então os prêmios.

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

- Os jogadores são avisados um dia, uma hora, 10 minutos e um minuto antes (`warn-minutes`).
- Não dá para passar dinheiro: pedidos, lances, depósitos e recompensas por cabeça são devolvidos antes e zerados com o resto, e cheques antigos do mapa perdem a validade (`seasons.clear-frozen`). Vale também para `/ibe reset` manual.
- Se o servidor estava desligado na hora, o wipe acontece se passaram menos de 6 horas; senão, espera a próxima data.
- Teste antes numa cópia do servidor. A data aparece em `%ibeco_wipe_date%` e `%ibeco_wipe_time%`.

<a id="v151-files"></a>
## 50. Arquivos em pastas, hologramas, placeholders

Desde a 1.5.1 os arquivos ficam em pastas. **Eles se mudam sozinhos** no primeiro início e o conteúdo não muda; `FILES.txt` diz onde está cada coisa.

**Nada a fazer à mão e nada se perde.** Você troca o jar e liga o servidor; o plugin cria as pastas e coloca cada arquivo no lugar. Seus preços, comerciantes, caixas, kits, hologramas e todas as linhas editadas ficam como você escreveu — só muda o lugar. Os saldos (`data.db`), `config.yml`, `currencies/`, `lang/` e `menus/` não se movem. Daqui em diante edite os arquivos no novo lugar.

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

Um arquivo posto no lugar antigo também é movido. Se existir nos dois, vale o novo e o console avisa. Para voltar à 1.5.0, restaure uma cópia da pasta.

Novos hologramas e botões. No hub acrescente um mapa: o holograma mostra e abre esse mapa:

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Hologramas: contratos, conquistas, leilão ao vivo (1.5.1)" width="800"></p>

| Placeholder | O que mostra |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Conquistas obtidas e total; com um mapa no fim, as desse mapa |
| `%ibeco_title%` · `%ibeco_title_<map>%` | O título escolhido |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | O primeiro contrato em andamento: item, entregue, quantidade, porcentagem, tempo, recompensa, sua parte (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Leilão ao vivo: lote, lance, líder, tempo, mapa, tempo até o próximo |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Dinheiro do dia, semana ou mês: `in`, `out`, `net` (também `_formatted`, `_short`) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Data do próximo wipe agendado e o tempo até ele |

<a id="all-lists"></a>
## 51. Todos os comandos, permissões e placeholders

As listas completas do plugin num só lugar.

<details>
<summary><b>Comandos de jogadores</b></summary>

| Comando | Apelidos | O que faz | Permissão |
|---|---|---|---|
| `/balance [jogador] [moeda]` | `bal`, `money` | Saldo no mapa atual; com moeda, em todos os mapas | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <jogador> <valor> [moeda]` | | Transferência. Valores grandes pedem confirmação | `ibeconomy.pay` |
| `/pay * <valor>` | | Pagar todos os jogadores online | `ibeconomy.pay.all` |
| `/baltop [moeda] [mapa] [página] [text]` | `balancetop`, `moneytop` | Jogadores mais ricos (menu ou chat). Em qualquer ordem: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — no chat em vez do menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Aceitar ou recusar transferências | `ibeconomy.paytoggle` |
| `/withdraw <valor> [moeda]` | `banknote` | Emitir um cheque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <valor\|all>\|upgrade\|info]` | | Banco; sem argumentos abre o menu | `ibeconomy.bank` |
| `/exchange <de> <para> <valor> [mapa]` | `convert` | Trocar moedas | `ibeconomy.exchange` |
| `/payrequest <jogador> <valor> [moeda]` | `requestmoney` | Pedir um pagamento (botões Pagar / Recusar) | `ibeconomy.payrequest` |
| `/history [moeda] [página] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Seu histórico num menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Contas compartilhadas: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Comando de uma moeda extra (definido no arquivo dela) | `ibeconomy.balance` |
| `/withdraw <valor> [moeda] <jogador>` | | Cheque nominal: só esse jogador pode descontá-lo | `ibeconomy.banknote.personal` |
| `/loan [take <valor>\|repay [valor\|all]]` | `credit` | Empréstimo | `ibeconomy.loan` |
| `/termdeposit [open <plano> <valor>\|close <n.º>]` | `term` | Depósitos a prazo | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Menu principal com todas as funções (janela no 1.21.6+, senão baú) · Seção de admin do menu principal | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | Menus próprios de `menus/`: open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Profissões: menu, entrar, sair | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Boosters de ganhos: menu, comprar; admin give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Estátuas do top: podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Pegar um kit; sem nome — seus kits | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Kits: list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Recompensa diária | `ibeconomy.daily` |
| `/lottery [buy [quantidade] [mapa]]` | `lotto` | Loteria | `ibeconomy.lottery` |
| `/bounty [list\|set <jogador> <valor>\|<jogador>]` | `hunt` | Recompensas por cabeça | `ibeconomy.bounty` |
| `/casino [<jogo>\|stats [jogador]]` | | O menu do cassino: nove jogos, um clique abre um; `stats` — seus resultados | `ibeconomy.casino` |
| `/coinflip [<valor> [heads\|tails]]` · `<jogador> <valor>` · `accept\|deny <jogador>` · `cancel` · `toggle` · `stats` | `cf` | Cara ou coroa: quadro de apostas e desafios | `ibeconomy.casino.coinflip` |
| `/jackpot [valor]` · `/rps <jogador> <valor>` · `accept\|deny <jogador>` | `jp` | Jackpot (pote comum), pedra-papel-tesoura | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [valor [auto]]` · `cashout` · `/roulette [<red\|black\|green> <valor>]` | | Crash, roleta | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [valor [minas]]` · `/tower [valor [easy\|medium\|hard]]` · `/blackjack [valor]` | `bj` | Minas, torre, blackjack contra o servidor | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<item>]` · `/worth [item]` | | Vender itens ao servidor, ver preços | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [mapa|loja [mapa]]` | `dshop` | Loja de doação | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Seus pagamentos recorrentes | `ibeconomy.subscriptions` |
| `/coins withdraw <valor>` · `deposit [hand\|all]` | `coin` | Moedas físicas | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <valor>]` | `cbank` | Banco do clã (saque: só o líder) | `ibeconomy.clanbank` |
| `/pay` |  | Sem argumentos: menu com as cabeças dos jogadores online → quantia → confirmação | `ibeconomy.pay` |
| `/trade <jogador>` · `accept` · `deny` | `ibtrade` | Troca segura de itens e dinheiro | `ibeconomy.trade` |
| `/halloffame <mapa> [temporada]` · `/baltop <mapa> season [n]` | `hof`, `seasons` | Tops de temporadas passadas | `ibeconomy.halloffame` |
| `/mapmoney [<origem>] <destino> <quantia>` | `movemoney` | Mover seu dinheiro para outro mapa (taxa, um sentido) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <região>` | `estate`, `houses` | Comprar ou alugar regiões do WorldGuard | `ibeconomy.realty` |
| `/goal` · `give <meta> <quantia>` | `goals`, `crowdfund` | Metas do servidor | `ibeconomy.goal` |
| `/referral <jogador>` | `ref`, `invitedby` | Indicar quem te convidou | `ibeconomy.referral` |
| `/insurance [buy <dias>]` | `insure` | Seguro contra perda na morte | `ibeconomy.insurance` |
| `/lend <jogador> <quantia> <porcentagem> <dias>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Empréstimos entre jogadores | `ibeconomy.lend` |
| `/promo <código>` | `promocode` | Usar um código promocional | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Suas chaves de caixas e últimos prêmios | `ibeconomy.case.use` |
| `/ah` | `auction` | O leilão do seu mapa (menu) | `ibeconomy.auction` |
| `/ah sell <preço> [quantidade] [moeda]` · `/ah bid <início> [moeda]` | | Anunciar o item da mão · leilão com lances | `ibeconomy.auction` |
| `/ah player <nome>` · `/ah search <texto>` · `/ah my` · `/ah help` | | Lotes de um jogador · busca · seus lotes · ajuda | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <jogador> [bilhete]` | `mail`, `parcels` | Correio · enviar o item da mão | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Pedidos de compra: menu · criar · seus · buscar | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Bolsa com gráficos · comprar · vender | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Clãs: menu, criar, entrar, cargos, banco, depósito, casa, tag, tops | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Chat do clã | `ibeconomy.clan` |
| `/ac <text>` | — | Mensagem ao clã e aos aliados | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Mercado de doações: itens por rubis | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | Vender por rubis o item na mão | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | Top de abates · top de tempo | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Histórico de preços do leilão | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Achar loja no seu mapa · suas lojas | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Seu limite e baús · comprar baú ou varinha | `ibeconomy.sellchest` |
| `/cmdprices` |  | Comandos pagos e preços | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Sites de voto, seus votos · os melhores | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Metas com recompensa no seu mapa | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Coleções do seu mapa: entregar itens | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Contratos do servidor no seu mapa | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | Leilão ao vivo: abrir, dar lance | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Suas entradas e gastos com barras | `ibeconomy.mystats` |
| `/quests` | `tasks` | Missões diárias e semanais | `ibeconomy.quests` |
| `/path [mapa]` (1.5.7) | `newbie` | O caminho do novato: passos e prêmios | `ibeconomy.path` |
| `/moveitems [mapa]` (1.5.8) | `itemmove` | Transferir itens entre Anarquias | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | janela das arenas; `/arena pvp-1` — direto nesta | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | sair da arena | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | top dos lutadores da arena | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | o mesmo que `/arena`: janela das arenas; `/pvp pvp-1` — direto nesta, `/pvp leave` — sair | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | duelos: a janela ou o desafio direto | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | duelo com kit do servidor: as próprias coisas são guardadas e voltam | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | duelo por dinheiro com as próprias coisas, os dois mantêm o inventário | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | duelo vale tudo: a aposta e todo o inventário do perdedor | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | aceitar o desafio, recusar | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | o admin testa sozinho a arena de duelos: pontos e painel, sem apostas; sair: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | se você está em luta, proteção de novato | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | desligar e ligar o próprio PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | eventos do mapa: o que há agora e quando vem o próximo | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | começar ou parar um evento | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | teleporte até o lugar, a cerca de 10 blocos dele | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | competição atual e seus pontos | `ibeconomy.contest` |
| `/courier` (1.6.0) | | pegar uma encomenda | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | a lista de itens de combate e suas receitas | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | dar um item a um jogador | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | a receita e como usar a armadilha | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | dar a armadilha a um jogador | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | trazer de volta uma cópia completa; cancelar | `ibeconomy.admin` |
| `/ibe restore mysql [nome]` (1.6.0) | | recuperar os arquivos da cópia no MySQL; sem nome — a lista | `ibeconomy.admin` |
| `/pass` | `battlepass` | Passe de temporada | `ibeconomy.pass` |
| `/events` | `ecoevents` | Eventos econômicos: em andamento, horário, bônus | `ibeconomy.events` |
| `/ah <mapa>` · `/quests <mapa>` · `/pass <mapa>` | | Abrir o leilão, missões, passe desse mapa (também do hub) | |

</details>

<details>
<summary><b>Comandos de admins</b></summary>

| Comando | O que faz |
|---|---|
| `/eco give\|take\|set <jogador> <valor> [moeda] [mapa]` | Alterar um saldo. Adicione `order:<id>` para lojas de doação: o mesmo pedido nunca é entregue duas vezes |
| `/eco reset <jogador> [moeda] [mapa]` | Voltar ao saldo inicial |
| `/eco history <jogador> [pay\|bank\|shop\|earn\|game\|admin] [página] [moeda]` | Histórico |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | As últimas operações de **todos os jogadores**: por tempo, de um tipo (`pay` `bank` `shop` `earn` `game` `admin` `other`), a partir de um valor. Um clique abre o histórico do jogador |
| `/eco audit top [24h] [currency]` (1.6.2) | Quem mais recebeu dinheiro do servidor |
| `/rubies give\|take\|set <jogador> <valor>` | O mesmo para uma moeda extra |
| `/ibeconomy reload` | Recarregar configuração, moedas e textos |
| `/ibeconomy info` · `currencies` · `groups` | Estado, lista de moedas, lista de mapas |
| `/ibeconomy network` | A rede: quais servidores estão ligados |
| `/ibeconomy reset <moeda> <mapa\|all> <valor> [--force]` | Wipe de uma moeda num mapa. Moedas protegidas exigem `--force` |
| `/ibeconomy startbalance <moeda> <mapa> <valor\|default>` | Saldo inicial de novos jogadores num mapa |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Importar saldos (CMI, XConomy e TNE do banco SQLite deles) |
| `/ibeconomy import sqlite` | Mover tudo de `data.db` para o MySQL |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Iniciar ou parar contrato ou leilão ao vivo; reiniciar conquistas |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Verificar configurações; relatório da economia; importar lojas |
| `/ibeconomy hide\|unhide <jogador>` | Ocultar um jogador do top |
| `/ibeconomy players` | Menu de admin: jogadores → saldos, clique para dar ou tirar; «← Voltar» retorna à lista de jogadores; o botão de mapa escolhe para onde vão os dólares (nunca o hub) |
| `/ibeconomy menu` (1.6.2) | Abrir o menu do mapa onde você está, igual a `/ibm` |
| `/ibeconomy update` | Procurar uma nova versão agora |
| `/ibeconomy welcome [jogador]` | Mostrar a saudação ao entrar |
| `/ibeconomy backup` · `backups` · `restore <arquivo>` | Backups |
| `/ibeconomy freeze\|unfreeze <jogador>` · `frozen` | Proteção: congelar o dinheiro de um jogador |
| `/ibeconomy confirm` · `cancel` | Confirmar ou cancelar um wipe, importação ou restauração |
| `/eco undo <n.º>` | Desfazer uma operação (`#n.º` do `/eco history`); uma transferência volta ao remetente. `/eco undo <jogador>` mostra as últimas operações do jogador; as linhas do `/eco history` são clicáveis |
| `/eco stats [dias]` | Estatísticas da economia: totais, dinheiro criado e removido por tipo |
| `/treasury` · `give <jogador> <valor> [moeda] [mapa]` · `take <valor> [moeda] [mapa]` · `add <valor> [moeda] [mapa]` | Tesouro do servidor |
| `/toprewards` | Prêmios do top: períodos, prêmios, tempo restante |
| `/toprewards payout <período>` | Pagar os prêmios do top agora e começar um novo período |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | Etiqueta sobre NPC, caixa ou estátua já colocados |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Gerenciar qualquer clã |
| `/privat` · `info` · `add\|remove <jogador>` · `list` · `view` · `menu` · `toggle` | Proteções por bloco |
| `/privat repair` · `upgrade` · `shield <horas>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Proteção: reparar, escudo, oculta, efeitos, loja |
| `/phome [n]` · `/privat home [n]` | Teleporte para sua proteção |
| `/privat give <jogador> <tipo> [quantidade]` · `delete` · `list <jogador>` · `cleanup [180] [map] [confirm]` | Admin: proteções |
| `/lottery draw` | Sortear a loteria agora |
| `/loan info <jogador>` · `forgive <jogador>` | Ver ou perdoar o empréstimo de um jogador |
| `/ibeconomy open <jogador> <ação>` | Abrir um menu para um jogador: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<jogo>`, `command:...` e mais (NPCs de outros plugins, botões) |
| `/ibholo create [nome] <modelo> [argumento]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | Hologramas de 67 modelos: tops, mina, meta, loteria, tesouro, evento, quadro, saldo pessoal, botões; animações, tamanho, fundo, ação ao clicar (também `/ibe holo`) |
| `/ibtrader create <id> [modelo\|mob] [mapa]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | Comerciantes NPC: loja por dinheiro, janela de aldeão, atendentes que abrem menus |
| `/ibcase create <id> <template> [mapa]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Caixas: colocar num bloco, dar chaves e totens, adicionar prêmios |
| `/slots create <id>` · `delete <id>` · `list` | Caça-níqueis: o bloco que você olha vira uma máquina |
| `ibtopup <jogador> <quantia> [id-pagamento]` | Recarga de doação pelo console ou site; o mesmo id de pagamento nunca é entregue duas vezes |
| `/ibeconomy reset ...` (1.2.0) | Antes do reset: backup de todos os saldos e top do mapa salvo como temporada |
| `/realty add <região> sale <preço> [moeda] [mundo]` · `add <região> rent <preço> <dias> ...` · `remove\|free <região>` · `cleanup [180] [map] [confirm]` | Colocar regiões do WorldGuard no mercado, retirar, despejar |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Minas que se recarregam |
| `/goal create <id> <quantia> [nome]` · `addcmd <id> <comando>` · `clearcmd` · `delete` · `reset <meta>` | Iniciar uma meta pelo jogo (game/goals.yml), adicionar comandos, apagar, recomeçar |
| `/ah admin list [jogador]` · `/ah admin remove <id>` · `/ah admin clear <jogador>` | Lotes do leilão: lista · retirar um · retirar todos de um jogador |
| `/pass addxp <jogador> <xp>` | Dar XP do passe |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Assistente de configuração · editor |
| `/ibe search <palavra>` · `/ibe find` (1.5.7) | Buscar nos ajustes |
| `/path start\|stop [jogador]` (1.5.7) | Começar o caminho de novo ou tirar |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Dar baú vendedor · varinha (0 — infinita) |
| `/vote test <player>` | Voto de teste |
| `/autobalance` · `run` · `reset` | Autobalanceamento: relatório · calcular agora · voltar a 100% |
| `/dupecheck` · `/dupecheck <player>` | Alertas de dupe · itens valiosos de um jogador |

`/ibeconomy` também pode ser escrito `/ibe` ou `/ibeco`. Toda ação de admin é gravada em `admin-actions.log`.

</details>

<details>
<summary><b>Todas as permissões</b></summary>

| Permissão | Padrão | Significado |
|---|---|---|
| `ibeconomy.balance` | todos | `/balance` |
| `ibeconomy.balance.others` | todos | Ver saldos de outros |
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
| `ibeconomy.eco` | op | `/eco` e subcomandos de admin dos comandos de moeda |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` e tudo acima |
| `ibeconomy.protection.alerts` | op | Receber avisos de proteção |
| `ibeconomy.protection.bypass` | ninguém | Nunca congelado automaticamente |
| `ibeconomy.bypass.tax` | ninguém | Sem taxa de transferência |
| `ibeconomy.bypass.cooldown` | ninguém | Sem espera entre transferências |
| `ibeconomy.bypass.playtime` | op | Pode enviar dinheiro antes de `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | ninguém | Nunca aparece no top |
| `ibeconomy.banknote.personal` | todos | Cheques nominais |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | todos | Comandos de jogador 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | todos | Comandos de jogador 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Ver e gerenciar o tesouro |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | ninguém | Sem imposto sobre fortuna |
| `ibeconomy.deathloss.exempt` | ninguém | Sem perda de dinheiro ao morrer |
| `ibeconomy.bounty.exempt` | ninguém | Ninguém pode pôr recompensa pela cabeça |
| `ibeconomy.bypass.paylimit` | ninguém | Sem limite diário de transferências |
| `ibeconomy.daily.vip` · `daily.premium` | ninguém | Multiplicadores da recompensa diária (`daily.multipliers`, qualquer permissão pode ser adicionada) |
| `ibeconomy.trade` | todos | `/trade` |
| `ibeconomy.sign.use` | todos | Usar placas de loja |
| `ibeconomy.sign.create.trade` | todos | Criar a própria placa `[Trade]` |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Criar placas do servidor `[Buy]` e `[Sell]` |
| `ibeconomy.sign.create.sellall` | op | Criar placas `[SellAll]` (vender tudo com um clique) |
| `ibeconomy.sign.admin` | op | Abrir e quebrar baús e placas de loja de outros |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8: abrir comerciantes por botões de menu sem ir ao NPC (`…remote.<loja>` — uma loja) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | todos | Negociar com comerciantes NPC |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | todos | Abrir caixas |
| `ibeconomy.casino` · `casino.<jogo>` | todos | O menu do cassino e cada jogo (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`); o antigo `ibeconomy.coinflip` continua valendo |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | ninguém | Sem limite diário no cassino |
| `ibeconomy.jobs.vip` | ninguém | Mais empregos ao mesmo tempo |
| `ibeconomy.dupewatch.bypass` | ninguém | Não verificado pela proteção contra duplicação |
| `ibeconomy.update.notify` | op | Aviso ao entrar sobre nova versão do IB Economy |
| `ibeconomy.topup` | ninguém | `ibtopup` por um jogador (só com `donations.console-only: false`); o console nunca precisa |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | todos | Comandos de jogador da 1.2.0 e ganhos |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | todos | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | todos | `/clan`, `/cc` — clãs e chat do clã |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — gerenciar qualquer clã, ler os chats |
| `ibeconomy.dmarket` | todos | `/dmarket` — mercado de doações |
| `ibeconomy.playertops` | todos | `/topkills`, `/toponline` — top de abates e de tempo online |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | todos | proteções, `/phome` |
| `ibeconomy.privat.admin` | op | dar, apagar, abrir e quebrar qualquer proteção |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | ninguém | mais proteções: `privat.limit.5` — 5 por mapa |
| Qualquer permissão de `playtime-rewards.rewards.<nome>.permission` (exemplo `ibeconomy.reward.vip`) | ninguém | Essa recompensa por tempo de jogo (com `mode: best` vale a maior) |
| `ibeconomy.earn.vip` | ninguém | Bônus no dinheiro de mobs e minérios (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | ninguém | Não checado pela proteção contra contas alt |
| `ibeconomy.realty.unlimited` | ninguém | Sem limite de regiões |
| `ibeconomy.referral.late` | ninguém | `/referral` depois de `claim-within-minutes` |
| `ibeconomy.auction` | todos | `/ah` e `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Fechar pedidos de outros |
| `ibeconomy.findshop.teleport` | op | Teleporte para uma loja pelo `/findshop` |
| `ibeconomy.sellchest` | todos | Comprar e usar o baú vendedor e a varinha |
| `ibeconomy.sellwand.use` | operadores | Comprar e usar a varinha de venda |
| `ibeconomy.sellchest.admin` | op | Dar, abrir e quebrar qualquer baú vendedor |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | Todos os comandos grátis · um comando grátis |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Votos de teste · autobalanceamento · detecção de dupe |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | todos | Comandos da 1.5.1 para jogadores |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Contratos, reiniciar conquistas, estatísticas de outros |
| `ibeconomy.quests` | todos | `/quests` |
| `ibeconomy.path` | todos | `/path` |
| `ibeconomy.moveitems` | todos | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | ninguém | `/moveitems`: sem limite diário, ninguém tem |
| `ibeconomy.arena` | todos | arenas: entrar, sair, top |
| `ibeconomy.arena.bypass` | ninguém | entrar em uma arena fechada sem a entrada |
| `ibeconomy.duel` | todos | duelos com aposta |
| `ibeconomy.pvp` | todos | `/pvpmode`: luta e proteção de novato |
| `ibeconomy.pvp.toggle` | ninguém | `/pvpmode on` e `/pvpmode off`, precisa também de `toggle.enabled` |
| `ibeconomy.combat.bypass` | admins | os comandos funcionam na luta |
| `ibeconomy.mapevents` | todos | janela de eventos |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` e `tp`, o botão de teleporte no chat |
| `ibeconomy.contest` | todos | janela da competição |
| `ibeconomy.courier` | todos | pegar encomendas |
| `ibeconomy.battleitems` | todos | fabricar, ver e usar itens de combate |
| `ibeconomy.battleitems.admin` | admins | dar itens de combate |
| `ibeconomy.trap` | todos | fabricar, ver e usar a armadilha |
| `ibeconomy.trap.admin` | admins | dar a armadilha |
| `ibeconomy.pass` | todos | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | todos | `/events` |

`ibeconomy.protection.alerts` (op) também recebe alertas de contas alt; `ibeconomy.tax.exempt` também isenta do imposto de renda.

Todas as permissões de admin da 1.1 estão incluídas em `ibeconomy.admin`. Exemplos para LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (desativar um comando para jogadores), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Jogadores comuns não podem alterar saldos de outros: todo comando que faz isso exige `ibeconomy.eco` ou `ibeconomy.admin`.

**Esconder admins do top.** Dê `ibeconomy.top.exempt` a um jogador ou grupo e ele some de todos os tops: `/baltop`, o menu do top, os placeholders do top e o painel web. O dinheiro dele não é alterado e os próprios comandos de saldo funcionam normalmente. Exemplo para LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Remova a permissão (ou defina como `false`) e o jogador volta ao top assim que entrar ou abrir `/baltop`. Atenção: `*` também inclui esta permissão, então um owner com `*` fica escondido; para continuar no top, defina explicitamente: `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>Todos os placeholders</b></summary>

| Placeholder | Valor | Exemplo |
|---|---|---|
| `%ibeco_balance%` | Moeda principal no mapa atual | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<moeda>%` | Outra moeda, ex. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<moeda>_<mapa>%` | Saldo num mapa específico | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<moeda>_<n>_name%` · `_value` · `_value_formatted` | Posição `n` do top | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<moeda>_position%` | Posição do jogador | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<moeda>_symbol%` · `_name` · `_plural` | Nomes da moeda | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Mapa atual | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<moeda>%` | Todo o dinheiro de uma moeda no servidor | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Se aceita transferências | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<moeda>[_<mapa>]%` | Dinheiro no tesouro | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<período>_left%` | Tempo até o pagamento dos prêmios do top (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Proteções: quantidade, limite, raid agora | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | A proteção onde o jogador está | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Empréstimo: dívida, tempo restante, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Depósitos a prazo: quantidade e total | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Recompensa pela cabeça do jogador | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Recompensa diária | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loteria | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banco do clã | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<moeda>]%` | Quanto ainda pode ser enviado hoje | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<moeda>%` | Dinheiro de cada mapa em uma linha (sem `join-message.hide-maps`) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Jogadores online: total · cada mapa numa linha (sem `no-income-maps`) · num mapa | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Poupança no banco | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<mapa>%` · `%ibeco_hof_<mapa>_<posição>_name%` · `_value` | Temporadas: último número; top da última temporada | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<mina>_reset%` · `%ibeco_mine_<mina>_left%` | Mina: tempo até recarregar, % que resta | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | Ganho com mobs e minérios nesta hora | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<meta>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Meta do servidor | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Convidados, contados | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | Todas as chaves virtuais / chaves físicas no inventário / ambas; `_<modelo>` no fim — uma caixa: `%ibeco_case_keys_legendary%`. Caixas abertas | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Seguro: tempo restante, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Devido a jogadores, devido a você | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Regiões próprias, ofertas livres | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Cassino, todos os jogos: rodadas, vitórias, derrotas, % de vitórias, apostado, lucro | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<jogo>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | O mesmo para um jogo | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<jogo>_plays_left%` · `%ibeco_casino_loss_left%` | Jogadas restantes hoje · quanto ainda pode perder hoje (`∞` — sem limite) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<jogo\|all>_<n>_name%` · `_value` | Top do cassino por lucro | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<mapa\|all>_<n>_name%` · `_value` | Top de um mapa por lucro (todos os jogos); `all` — todos os mapas | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Apostas abertas de cara ou coroa, a maior | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<mapa>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot: pote, jogadores, segundos até o sorteio, sua chance %; último vencedor e pote | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<mapa>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: multiplicador, estado, jogadores, segundos até o início; últimos resultados | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<mapa>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roleta: segundos até o giro, jogadores; últimos números, último número e cor | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | Seus lotes · seu limite | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Tag no estilo escolhido; com um espaço depois; sem cores | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Nome, cargo, nível, membros, online, XP, posição, abates e rubis do clã | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | Guerras vencidas e perdidas, aliados, inimigo atual, placar, reforço, nível e resistência da base, pontos | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | posição 1 de um top: `level`, `money`, `kills`, `wins`; no fim um mapa ou `all` | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Seus lotes no mercado de doações · seu limite · lotes no mapa (com um mapa no fim, o dele; `all`, todos) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Seus abates e tempo: `day`, `week`, `wipe`, `all` (no fim pode ir um mapa) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | Um lugar no top: nome ou valor (no fim pode ir um mapa) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Itens no correio · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lotes no seu mapa · em todos os mapas | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Missões feitas · dadas (dia, semana) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Passe: nível · último nível · XP · temporada | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Evento econômico: em andamento · `true`/`false` · tempo restante · próximo · tempo até ele | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<mapa>%` · `%ibeco_auction_map_<mapa>%` · `%ibeco_quests_daily_done_<mapa>%` · `%ibeco_pass_level_<mapa>%` (também `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | O mesmo para um mapa dado; o nome do mapa | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Seus pedidos · pedidos do mapa · todos | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Preço de um item, variação em um dia, compra e venda | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Suas lojas · vazias · todas | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Baú vendedor: resta hoje, limite, vendido (também `_formatted`, `_short`), número de baús | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votos · dias seguidos · meta comum: agora, meta, faltam | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Preço de um comando · renda após o autobalanceamento, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Seus empregos · nível no emprego · `true` se você o tem | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Seu booster, tempo restante · o do servidor · multiplicador total | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Tempo até poder pegar o kit · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | O próximo dia com bônus de sequência | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Conquistas obtidas e total; com um mapa no fim, as desse mapa | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | O título escolhido | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | O primeiro contrato em andamento: item, entregue, quantidade, porcentagem, tempo, recompensa, sua parte (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Leilão ao vivo: lote, lance, líder, tempo, mapa, tempo até o próximo | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Dinheiro do dia, semana ou mês: `in`, `out`, `net` (também `_formatted`, `_short`) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Data do próximo wipe agendado e o tempo até ele | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Placeholders de dinheiro também aceitam `_formatted` e `_short` no fim.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Mercado de doações, top de abates e tempo, etiquetas (1.5.2)

<a id="donation-market"></a>
### Mercado de doações: `/dmarket`

Os jogadores vendem itens entre si pela moeda de doação (rubis). O leilão `/ah` fica para o dinheiro do jogo, os preços não se misturam.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Só preço fixo, sem lances. Cada mapa tem o seu mercado: itens não trocam de mapa. Comprados e não vendidos esperam em `/ibmail`. Lotes em rubis do leilão vêm para cá sozinhos. Para voltar a vender por rubis no leilão: `donation-market.enabled: false` e `rubies` em `auction.currencies`.

**Itens iguais não se amontoam.** Cada item aparece uma vez com o número de lotes e os preços por unidade. Um clique abre uma janela com todas as ofertas desse item de vários jogadores; Voltar retorna à mesma página. `group-items: false` em `auction` ou `donation-market` mostra todos os lotes misturados, e um clique em um item repetido abre a mesma janela. O jogador pode trocar a própria visão com um botão no menu.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="O mercado de doação: menu, holograma e botão" width="800"></a><br><sub>O mercado de doação: menu, holograma e botão</sub></p>

<a id="player-tops"></a>
### Top de abates e top de tempo online

Cada mapa conta o seu: hoje, nesta semana, desde o último wipe e de sempre. A contagem começa quando a 1.5.2 é instalada.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

Não contam: a mesma vítima por 30 minutos, jogadores no mesmo IP, mais de 5 minutos AFK, o hub. Tudo se ajusta em `player-tops`.

**Todo o servidor.** Escreva `all` no lugar do mapa e o holograma junta todos os mapas: abates e tempo de sempre não são zerados pelos wipes; o dinheiro é a soma atual de todos os mapas, e um mapa zerado sai dela. O hall da fama de todo o servidor conta quantas vezes um jogador foi 1º, 2º e 3º em todas as temporadas de todos os mapas. Os prêmios continuam por mapa. Placeholders: `server` no lugar do mapa (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Hologramas de todo o servidor (all)](#holo-all)**

<a id="activity-rewards"></a>
### Prêmios desses tops

Pelo dia (à meia-noite), pela semana (noite de domingo para segunda) e no fim do wipe de um mapa: agendado ou com `/ibe reset`. Ganham os três primeiros; o quadro em holograma mostra o primeiro prêmio e segue a configuração.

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

**Atualizou de uma versão antiga?** Esses prêmios começam desligados, para o plugin não distribuir rubis sem você. Confira os valores, coloque `top-rewards.activity.enabled: true` e use `/ibe reload` (ou `/ibe editor` → Funções).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Quadro de prêmios, top de tempo, salão da fama, tops de clãs" width="800"></a><br><sub>Quadro de prêmios, top de tempo, salão da fama, tops de clãs</sub></p>

<a id="labels"></a>
### Etiquetas sobre NPCs, caixas e estátuas

Qualquer etiqueta pode ser mudada ou escondida, até sobre um NPC colocado há tempos. Tudo funciona sem ela. Nomes: `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # nada sobre o NPC
/ibtrader holo miner title                    # só o nome, com brilho e fundo (1.5.6)
/ibtrader holo miner name                     # a etiqueta normal do jogo (uma cor)
/ibtrader holo miner height 0.5               # mais alto (com menos, mais baixo)
/ibtrader holo miner scale 1.3                # maior
/ibtrader holo miner background #A0103010     # fundo próprio; none — sem fundo
/ibtrader holo miner text &6&lORE\n&7SELL ME  # texto próprio, \n — nova linha
/ibtrader holo miner default                  # aparência normal de novo
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

Todos de uma vez: `all` no lugar do nome. Caixas e estátuas têm as mesmas opções (menos `name`): `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. No editor de caixas há um botão com placa. Para vendedores vale também tudo de `/ibholo set`: `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### Barra de progresso

`▰▰▰▰▰▰▱▱▱▱ 60%` — Uma só para tudo: missões, conquistas, contratos, coleções, passe, metas e hologramas. Símbolos, cores e tamanho ficam em `progress-bar`.

<a id="clan-system"></a>
## 53. Clãs (1.5.2 → 1.5.3)

Os jogadores se unem em clãs. Um clã é único para todo o servidor: membros, cargos, nível e rubis são comuns. O banco, o depósito e as casas são de cada mapa, então dinheiro e itens nunca mudam de mapa.

Os clãs são ligados ou desligados por inteiro: `clan-system.enabled` em `config.yml`, ou `/ibe editor` → Funções → Clãs. Todo o resto (preços, cargos, níveis, tags, wipe) está em `clans/clans.yml`; depois use `/ibe reload`.

> [!NOTE]
> **Outro plugin de clãs no servidor?** Com SimpleClans, UltimateClans, Towny, Factions, Lands e outros, os clãs próprios ficam desligados sozinhos e `/clanbank` funciona com aquele plugin como antes. Para usar os próprios mesmo assim: `clan-system.provider: own`.

### Como começar

```
/clan create Wolves WOLF                # criar um clã: nome e depois a tag curta
/clan list                              # achar um clã e entrar
/clan invite Steve                      # convidar um jogador
/clan accept                            # quem quer entrar
/clan                                   # o menu: tudo está aqui
/cc Hello!                              # uma mensagem ao clã; só `/cc` — todas as mensagens vão para lá
/clan home · /clan sethome              # ir à casa do clã / defini-la
/clan transfer · leave · disband        # passar o clã / sair / dissolver
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="Menu do clã, depósito e banco" width="800"></a><br><sub>Menu do clã, depósito e banco</sub></p>

<a id="clan-first-steps"></a>
### Seu primeiro clã, passo a passo

1. Vá a um mapa de jogo (não ao hub) e digite `/clan create Wolves WOLF`. Primeiro o nome, depois a tag curta. Custa 10 000 $ desse mapa.
2. Convide um amigo: `/clan invite Steve`. Ele digita `/clan join Wolves`. Os outros encontram vocês em `/clan list` e enviam um pedido, visível em `/clan` → Pedidos.
3. Deposite dinheiro no banco: `/clan bank deposit 1000`. Ele fica neste mapa.
4. Fique onde será a casa do clã e digite `/clan sethome`. Agora todos podem usar `/clan home`.
5. Abra o depósito com `/clan chest` e coloque itens como num baú normal.
6. Coloque rubis com `/clan bank rubies 100` e escolha uma cor em `/clan tag`. Pronto, a tag já serve para o TAB e o chat.

<a id="clan-menu"></a>
### Todos os botões do menu `/clan`

| | |
|---|---|
| **Clã (ícone de cima)** | Líder, seu cargo, nível, XP e lugar no top |
| **Membros** | Quem está no clã e online. O líder clica num jogador: mudar o cargo, tornar líder, expulsar |
| **Banco do clã** | Depositar, sacar, taxa semanal, porcentagem dos ganhos, registro |
| **Depósito do clã** | O baú comum deste mapa |
| **Casa do clã** | Clique esquerdo: teleporte. Direito: definir aqui. Com Shift: a segunda casa |
| **Níveis do clã** | O que cada nível dá e o que rende XP |
| **Tag e enfeites** | Estilo da tag, ícone, novo nome, segunda casa, tudo por rubis |
| **Tops de clãs** | Por nível, dinheiro e abates |
| **Chat do clã** | Muda seu chat para o clã e de volta, como `/cc` |
| **Pedidos** | Clique esquerdo: quem quer entrar. Direito: convidar um jogador |
| **Configurações do clã** | Como se entra, descrição, dano entre membros, cargos e permissões, registro |
| **Base** | terra protegida do clã em um mapa. [→](#clan-base) |
| **Tarefas** | 3 tarefas por semana para todo o clã. [→](#clan-tasks) |
| **Reforços** | mais dinheiro para todos por uma hora. [→](#clan-boost) |
| **Alianças** | até 3 clãs amigos e um chat comum. [→](#clan-allies) |
| **Guerras** | uma guerra com dinheiro em jogo. [→](#clan-war) |

### Cargos

| | Vice-líder | Oficial | Membro | Novato |
|---|:---:|:---:|:---:|:---:|
| Mover itens do depósito | ✔ | ✔ | ✔ | — |
| Convidar e aceitar | ✔ | ✔ | — | — |
| Expulsar cargos menores | ✔ | ✔ | — | — |
| Sacar dinheiro do banco | ✔ | ✔ | — | — |
| Definir a casa do clã | ✔ | — | — | — |
| Configurações do clã | ✔ | — | — | — |
| Mudar cargos menores | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

O líder pode renomear cargos e mudar permissões e limites diários do seu clã: `/clan settings` → Cargos. Um novato vira membro em 3 dias.

```
/clan role Steve officer
/clan kick Steve
```

### Níveis

| Nível | XP necessária | Membros | Depósito | Teto do banco por mapa |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

A XP vem de missões, abates, vendas, minérios, mobs e tempo de jogo, no máximo 100 por dia por jogador. Vários jogadores com um IP contam como um. Um wipe nunca zera o nível.

<a id="clan-bank"></a>
### Banco

O dinheiro é depositado e sacado no mapa em que você está. Cada cargo tem um limite diário e tudo fica no registro. Os saques contam no limite de `/pay`.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

O líder pode definir uma taxa semanal em um mapa e uma porcentagem dos ganhos (0–10%). A porcentagem aparece antes de entrar.

### Rubis do clã

Qualquer membro pode depositar rubis, mas **ninguém pode sacá-los**, nem o líder. Eles pagam estilos de tag, o ícone, um novo nome e uma segunda casa. Se o clã for dissolvido, o resto volta a quem deu.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Depósito

Um baú comum por mapa. Enquanto uma pessoa move itens, as outras só olham, então nada se duplica. O registro mostra quem pôs e tirou o quê. Notas e chaves de caixas não são aceitas.

```
/clan chest
```

<a id="clan-privat"></a>
### Abrir seu privado ao clã

Fique no seu privado, abra o menu dele e clique no botão do clã. Abre-se uma tabela: em cima os cargos do clã com os nomes dos jogadores, à esquerda as ações — portas, baús, construir. Verde é permitido, vermelho é proibido; um clique alterna. Um clique num cargo muda a coluna inteira, um clique numa ação a linha inteira. Se os baús estão proibidos, esse cargo também não pode quebrá-los. Quem sai do clã perde o acesso na hora. O privado continua seu. Funciona onde está o seu bloco, não na casa do clã.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Verde: permitido, vermelho: proibido, para cada cargo separadamente" width="480"></a><br><sub>Verde: permitido, vermelho: proibido, para cada cargo separadamente</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — só portas / também baús / tudo / fechar

<a id="clan-tags"></a>
### Tags do clã

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Estilos da tag, ícone do clã e o top no chat" width="800"></a><br><sub>Estilos da tag, ícone do clã e o top no chat</sub></p>

O líder escolhe o estilo em `/clan tag`. Um estilo comprado fica para sempre.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Simples | `&8[&f%tag%&8]` | 0 |
| `green` | Verde | `&8[&a%tag%&8]` | 0 |
| `blue` | Azul | `&8[&b%tag%&8]` | 0 |
| `red` | Vermelho | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Amarelo | `&8[&e%tag%&8]` | 0 |
| `orange` | Laranja | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Rosa | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Roxo | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Lima | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Azul-escuro | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Ouro | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Fogo | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Oceano | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Esmeralda | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Ametista | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Rubi | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Pôr do sol | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Doce | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Gelo | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Tóxico | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Prata | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Arco-íris (em movimento) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Brilho (em movimento) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Vermelho (em movimento) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lava (em movimento) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Onda do mar (em movimento) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Veneno (em movimento) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Neon (em movimento) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galáxia (em movimento) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Seu próprio estilo.** Abra `clans/clans.yml`, seção `tag-styles`, copie uma linha, mude id, `name`, `format` e `price`, depois `/ibe reload`. `%tag%` é a própria tag.

`&a` e `&#FF8800` — uma cor, `{gradient:#FFE29A,#FFB300}` — de uma cor a outra, `{wave:#FF5A5A,#38BDF8}` — a cor se move (no TAB e hologramas). No chat, uma linha enviada não se move, mas cada nova mensagem sai com outras cores.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**Placeholders para TAB, chat e hologramas**

| | |
|---|---|
| `%ibeco_clan_tag%` | a tag no estilo escolhido, vazia sem clã |
| `%ibeco_clan_tag_%` | a tag com um espaço depois — coloque logo antes do nick |
| `%ibeco_clan_tag_plain%` | a tag sem cores |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | nome do clã e cargo do jogador |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | nível, XP, posição entre os clãs |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | membros, online, jogadores mortos |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | banco do mapa em que o jogador está; rubis do clã |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | posição 1 de um top: `level`, `money`, `kills`; no fim um mapa ou `all` |

<a id="clan-tab-chat"></a>
### Tag no TAB e no chat, passo a passo

1. Instale o PlaceholderAPI. Não é preciso baixar mais nada: o IB Economy adiciona seus placeholders sozinho.
2. **TAB:** abra `plugins/TAB/groups.yml`, escreva as linhas abaixo e execute `/tab reload`. Se seus cargos têm prefixos do LuckPerms, mantenha os dois: primeiro o cargo, depois o clã.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI:** abra `plugins/CMI/Settings/Chat.yml`. Coloque `%ibeco_clan_tag_%` logo antes de `{displayName}` em `GeneralFormat` e em cada linha de `GroupFormat`, depois `/cmi reload`. Adicione só a tag, o resto da sua linha fica igual:

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   Se a tag estiver só em `GeneralFormat`, os jogadores dos grupos de `GroupFormat` não a terão. É o erro mais comum.
4. **Sem plugin de chat:** coloque `tag.in-chat: true` em `clans/clans.yml` e execute `/ibe reload`. Com CMI ou outro plugin de chat deixe `false`, senão a tag pode aparecer duas vezes.
5. **Conferir:** `/papi parse me %ibeco_clan_tag_%` deve mostrar sua tag. Sem clã fica vazio, sem espaço a mais.

### Tops de clãs

Por nível, banco e abates. `all` no lugar do mapa — todo o servidor.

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

### O que um wipe faz

O wipe de um mapa (`/ibe reset` ou agendado) zera o banco, o depósito e as casas do clã naquele mapa. Uma cópia do depósito fica em `backups/clans`. O clã, o nível, os rubis e as compras ficam, outros mapas não mudam. Tudo se ajusta em `wipe`.

<a id="clan-153"></a>
### Base, tarefas, guerras e alianças (1.5.3)

Tudo abre em `/clan`, segunda fileira de botões. Cada parte tem seu interruptor: `/ibe editor` → Funções → “Clãs: …” ou `clan-system.<parte>.enabled` em `clans/clan-system.yml`. Preços e tempos ficam em `clans/clans.yml`.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Menu do clã, cargos, tarefas da semana e reforços" width="800"></a><br><sub>Menu do clã, cargos, tarefas da semana e reforços</sub></p>

| | | |
|---|---|---|
| **Base** | `/clan base` | terra protegida do clã em um mapa |
| **Tarefas** | `/clan tasks` | 3 tarefas por semana para todo o clã |
| **Reforços** | `/clan boost` | mais dinheiro para todos por uma hora |
| **Salários e bônus** | `/clan salary` · `/clan bonus 500` | pagamentos do banco do clã |
| **Alianças** | `/clan ally FOX` · `/ac Hi!` | até 3 clãs amigos e um chat comum |
| **Guerras** | `/clan war FOX 20000` | uma guerra com dinheiro em jogo |
| **Pontos de captura** | `/clanadmin point create` | segure um lugar e ganhe para o clã |
| **Salão da fama dos clãs** | `/clan fame` | os melhores clãs das temporadas passadas |

<a id="clan-windows"></a>
### Janelas de entrada no Minecraft 1.21.6+

No 1.21.6+ (servidor e cliente) valores e nomes são digitados em uma janela do Minecraft, não no chat. O valor atual já está no campo, **Voltar** retorna ao menu do clã.

| | |
|---|---|
| **Uma janela se abre para** | criar e renomear o clã (nome e tag juntos), descrição, nome e limite diário de um cargo, depositar, sacar, taxa, porcentagem, rubis, salário, bônus, aposta de guerra |
| **Sempre um baú, com qualquer ajuste** | menu do clã, armazém, tags, permissões dos cargos, base, tarefas, boosters, tops, escolha de jogador ou clã |

Em versões antigas, no Bedrock e com cliente antigo tudo segue como antes: baú e chat. Para digitar sempre no chat, coloque no `interface/menu.yml` e use `/ibe reload`:

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### A base: o Coração do clã

O Coração é um bloco de magnetita com terra protegida em volta, do fundo ao céu. Um clã pode ter uma base em cada mapa. É preciso WorldGuard 7.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="O Coração com o texto, compra da base e o escudo" width="800"></a><br><sub>O Coração com o texto, compra da base e o escudo</sub></p>

1. Juntem 250 000 $ no banco deste mapa: `/clan bank deposit 250000`. Dinheiro de outro mapa não conta.
2. Fique em chão plano onde será o Coração. Não pode haver regiões alheias em 15 blocos.
3. Digite `/clan base`, clique em “Colocar o Coração aqui” e confirme. Só o líder e os vices podem.
4. Pronto: estranhos não constroem nem abrem baús. Se o clã não tinha casa, ela também fica aqui.

| Nível | Terra | Preço | Manutenção por dia | Resistência |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Manutenção**: sai do banco uma vez por dia. Se ele estiver vazio, a proteção dura mais 7 dias e o clã é avisado. Depois a terra fica aberta até haver dinheiro.
- **Ataques**: só nos mapas de `raid-maps` (Anarquia por padrão). TNT, creepers, cristais e withers a menos de 4 blocos tiram 1 ponto do Coração. Se ninguém do clã estiver online, meio ponto. Nos outros mapas a base é indestrutível. Lá os botões de escudo e reparo não aparecem. Mapas `anarchy1`, `anarchy2` são reconhecidos pela palavra. [→](#several-anarchies)
- **Reparo** custa 10 000 $ e devolve toda a resistência. Não dá durante um ataque.
- **Escudo**: 5 000 $ por hora. Explosões não fazem nada e uma parede impede estranhos de entrar; de perto veem-se partículas. Por padrão o clã tem 12 horas de escudo por dia e pode usá-las em partes. [Dois modos e exemplos](#clan-shield)
- **Coração destruído**: a terra deixa de ser protegida e uma nova base neste mapa só depois de 24 horas. As construções ficam.
- **Quem pode o quê**: o botão abre uma tabela de cargos × portas, baús, construir. Verde permitido, vermelho proibido. Há também botões de PvP, entrada só do clã e direitos dos aliados. A entrada só do clã funciona em mapas pacíficos; nos mapas de ataque qualquer um entra. Lá o PvP está sempre ativo, para o clã se defender.
- **Texto animado** sobre a base: 150 rubis do clã, uma única vez em `/clan tag`.

<a id="clan-shield"></a>
**O texto sobre a base** (1.5.6). Abra o menu com um clique no Coração ou `/clan base`; a fileira de baixo configura o texto. Só quem pode gerir a base a vê.

1. Clique na placa: ela passa pelas linhas, «Linha 2 de 4». Clique direito — voltar.
2. O corante ao lado mostra ou esconde essa linha.
3. O corante magenta muda o estilo: normal, branco ou 13 com brilho.
4. A esmeralda adiciona uma linha sua: escreva o texto no chat. O livro muda o texto, Shift+clique direito apaga a linha.
5. A bússola vira o texto: para o jogador, norte, sul, leste ou oeste. O mapa à direita mostra o texto dos dois lados: por trás também se lê corretamente.

A primeira linha, a tag e o nome, sempre aparece. Só dá para desligar as cores correndo, se o clã as comprou. O admin define os limites em `clans/clans.yml` → `base.label`: `own-lines` (quantas linhas próprias), `line-length` (comprimento), `can-hide` (o que pode ser escondido), `styles` (estilos), `can-turn`.

### Escudo: em partes ou estrito

O escudo é comprado em `/clan base` com dinheiro do banco: clique esquerdo 1 hora, direito 6, Shift+clique tudo o que resta. Não dá durante um ataque. O admin escolhe o modo em `clans/clans.yml`:

| | `mode: parts` — Em partes | `mode: strict` — Estrito |
|---|---|---|
| Quanto | 12 horas por dia em qualquer parte: agora 1 hora, depois 6 | uma compra, até 12 horas |
| Prolongar um escudo ativo | sim, enquanto houver horas | não |
| Quando comprar de novo | 24 horas após a primeira compra há 12 horas outra vez | após uma pausa de 24 horas desde o fim do escudo |
| Escudo mais longo sem pausa | 12 horas, depois pelo menos 3 horas de pausa | 12 horas, depois pelo menos 3 horas de pausa |

A pausa de 3 horas evita um escudo de 24 horas na virada do dia: 12 horas antes da meia-noite e mais 12 logo depois.

**Ajustes prontos.** Padrão, 12 horas por dia em partes:

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 horas de escudo, 8 de pausa e de novo 12:

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Depois `/ibe reload`. `refill-hours` vale só em `parts`, `cooldown-hours` só em `strict`, `min-pause-hours` nos dois.

<a id="clan-tasks"></a>
### Tarefas

Toda segunda-feira há 3 tarefas novas em cada mapa: vender, minerar, matar mobs, concluir missões, jogar juntos e mais. O progresso é comum: conta tudo o que os membros fazem neste mapa. O prêmio vai para o banco deste mapa e o clã ganha XP. Lista e prêmios: `tasks.list`.

<a id="clan-own-tasks"></a>
**Tarefas próprias.** Abra `clans/clans.yml`, seção `tasks`. Oito tarefas já vêm prontas: mude, apague ou acrescente a sua linha e depois `/ibe reload`. Toda segunda o plugin escolhe `per-week` tarefas da lista para cada mapa.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` é o quanto o clã inteiro faz junto, `money` vai ao banco daquele mapa, `xp` ao clã. `maps` é opcional: sem ele a tarefa pode sair em qualquer mapa.

| `type` | O que o clã precisa fazer (`amount: 100`) |
|---|---|
| `sell-money` | Vender por 100 |
| `sell-items` | Vender itens: 100 |
| `mine` | Minerar minérios: 100 |
| `kill` | Matar mobs: 100 |
| `player-kill` | Matar jogadores: 100 |
| `quest` | Concluir missões: 100 |
| `online` | Minutos de jogo no total: 100 |
| `case-open` | Abrir caixas: 100 |
| `auction-sell` | Vender no leilão: 100 |
| `auction-buy` | Comprar no leilão: 100 |
| `casino-play` | Jogar no cassino: 100 |
| `daily` | Pegar prêmios diários: 100 |

<a id="clan-boost"></a>
### Reforços

Todos os membros ganham mais neste mapa: mobs, minérios, `/sell` e trabalhos. Soma com o `/booster` normal. Com dinheiro do banco compram o líder e os vices; com rubis, só o líder.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 rubis |

<a id="clan-salary"></a>
### Salários e bônus

O líder define um salário por cargo: `/clan bank` → Salários. É pago a cada 7 dias pelo banco deste mapa. Quem não joga há 7 dias não recebe. Se faltar dinheiro, o plugin tenta no dia seguinte.

```
/clan salary                            # menu de salários
/clan salary officer 5000               # os oficiais recebem 5 000 $ cada; 0 remove
/clan bonus 500                         # 500 $ para cada membro agora mesmo
```

<a id="clan-allies"></a>
### Alianças

Aliados não se ferem e falam em `/ac`. O líder pode deixá-los entrar na base: portas, baús ou tudo. Até 3 aliados; os dois clãs precisam aceitar.

```
/clan ally FOX                          # propor aliança; o outro clã digita o mesmo com a sua tag
/clan unally FOX                        # romper a aliança
/ac Hi!                                 # mensagem ao seu clã e a todos os aliados
```

<a id="clan-war"></a>
### Guerras

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Guerras, alianças, top e salão da fama dos clãs" width="800"></a><br><sub>Guerras, alianças, top e salão da fama dos clãs</sub></p>

1. Vá à Anarquia e desafie um clã: `/clan war FOX 20000`. 20 000 $ é a aposta e precisa estar no banco deste mapa.
2. O outro clã tem 24 horas para aceitar ou recusar em `/clan war`. Depois as duas apostas ficam congeladas e ninguém as retira.
3. 24 horas de preparação e 3 dias de combate. Um inimigo morto vale 1 ponto, mas a mesma vítima conta uma vez a cada 10 minutos. Só conta quem estava nos clãs ao aceitar.
4. Quem chegar primeiro a 50 pontos, ou tiver mais no fim, leva as duas apostas menos 5% de imposto. No empate o dinheiro volta.

```
/clan war                               # guerras e desafios atuais
/clan war FOX 20000                     # desafiar o clã FOX, aposta 20 000 $
/clan war surrender                     # render-se, o inimigo leva as duas apostas
```

Clã com menos de 3 dias não pode ser desafiado. A próxima guerra com o mesmo clã é possível após 3 dias. Se o mapa for zerado, as apostas voltam.

<a id="clan-points"></a>
### Pontos de captura

Um admin coloca um ponto na Anarquia. Um clã fica 5 minutos no círculo e o toma. Enquanto for dele e alguém do clã estiver online, o banco recebe 1 000 $ por hora. Com dois clãs no círculo, a captura para.

```
/clanadmin point create Center 6        # fique no centro; 6 é o raio em blocos
/clanadmin point list
/clanadmin point delete Center
```

Permissão: `ibeconomy.clan.admin`. Um clã segura 1 ponto (`points.per-clan`).

<a id="clan-fame"></a>
### Salão da fama dos clãs

Quando a temporada de um mapa acaba (wipe), os três clãs mais ricos entram aqui para sempre e recebem dinheiro no novo banco: 50 000, 25 000 e 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Hologramas clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Hologramas <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Placas e estátuas dos líderes

**Placa:** escreva `[Clan]` na primeira linha. Ela mostra a tag, o nome, o nível e o líder do seu clã.

**Estátuas:** `/ibstatue podium clans clans` coloca três: os líderes dos 3 melhores clãs. No lugar do último `clans`: `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### O que você pode mudar em `clans/clans.yml`

| | | |
|---|---|---|
| `create.price` | `10000` | preço de um clã novo (0 é grátis) |
| `rejoin-hours` | `24` | horas até quem saiu poder entrar em outro clã |
| `novice-days` | `3` | dias até um novato virar membro |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | quanto um cargo pode sacar do banco por dia |
| `levels` | `6` | XP, vagas, espaços do depósito e teto do banco de cada nível |
| `xp.daily-limit-per-player` | `100` | quanto XP um jogador traz por dia no máximo |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | a maior taxa e a maior porcentagem que o líder pode definir |
| `friendly-fire.protect` | `true` | `true`: membros não se ferem entre si |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | preços em rubis: novo nome, ícone, segunda casa |

`/ibe reload`

<a id="clan-help"></a>
### Se algo não funciona

| | |
|---|---|
| O depósito está em "Somente ver" | Você está no criativo, seu cargo só pode olhar ou outro membro está com ele aberto agora |
| A tag está no TAB mas não no chat | Adicione-a a cada linha de `GroupFormat`, veja acima |
| O chat mostra o texto `%ibeco_clan_tag_%` | O PlaceholderAPI não está instalado |
| A tag animada não se move no chat | O Minecraft é assim: uma linha enviada não muda. Ela se move no TAB, menus e hologramas |
| "Fique no seu privado" | Fique onde está o seu bloco. A casa do clã é só um ponto de teleporte |

### Para admins

`/clanadmin` funciona com qualquer clã: ver banco, depósito e registro, renomear, trocar o líder, congelar (nada pode sair), apagar.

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

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — dados dos clãs; edite só `clans.yml`.

---

<a id="all-holograms"></a>
## 54. Todos os hologramas e seus comandos

Copie o comando, fique onde o holograma deve ficar e envie. É preciso `ibeconomy.holo`. No jogo: `/ibholo templates`.

**Como escolher o mapa.** Um exemplo para todos, o top de abates:

```
/ibholo create kills-top                # você está no próprio mapa: mostra esse mapa
/ibholo create kills-top anarchy        # você está no hub: adicione o nome do mapa no fim
/ibholo create kills-top all            # todo o servidor de uma vez, todos esses hologramas estão abaixo
```

**[→ Hologramas de todo o servidor (all)](#holo-all)**

Troque as palavras em `<...>` pelas suas.

| Comando | O que mostra |
|---|---|
| `/ibholo create top` | os mais ricos (clique — menu do top) |
| `/ibholo create week` | quem mais ganhou na semana |
| `/ibholo create day` | quem mais ganhou hoje |
| `/ibholo create tops` | alterna entre o top geral, da semana e do dia |
| `/ibholo create mine <nome da mina>` | uma mina: minério restante, timer de renovação |
| `/ibholo create goal <id da meta>` | uma meta do servidor: barra, arrecadado e restante |
| `/ibholo create lottery` | prêmio da loteria e timer do sorteio (clique — comprar bilhete) |
| `/ibholo create casino` | maiores vencedores do cassino (clique — menu do cassino) |
| `/ibholo create coinflip` | apostas abertas de cara ou coroa e a maior (clique — quadro) |
| `/ibholo create jackpot` | pote do jackpot, jogadores e timer de um mapa (clique — entrar) |
| `/ibholo create crash` | multiplicador atual do crash e últimos resultados (clique — jogar) |
| `/ibholo create roulette` | timer da roleta e últimas cores (clique — apostar) |
| `/ibholo create toprewards` | prêmios do top da semana e do mês, tempo até o pagamento |
| `/ibholo create halloffame` | top 3 da última temporada de um mapa |
| `/ibholo create clans-top` | clãs por nível, todo o servidor (clique — top de clãs) |
| `/ibholo create clans-money` | os clãs mais ricos de um mapa ou do servidor (all) |
| `/ibholo create clans-kills` | clãs por abates em um mapa ou no servidor (all) |
| `/ibholo create clans-wins` | clãs por guerras vencidas, mapa ou servidor (all) |
| `/ibholo create clans-fame` | os três melhores clãs da última temporada |
| `/ibholo create clan-wars` | guerras em curso com placar e tempo |
| `/ibholo create arena-top` (1.6.0) | melhores lutadores: páginas do dia, da semana, de todo o tempo |
| `/ibholo create arena-top-day` (1.6.0) | melhores lutadores do dia; igual `arena-top-week`, `arena-top-all` |
| `/ibholo create duels-top` (1.6.0) | melhores duelistas: páginas; também `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | entrada da arena: quantos lutadores, clique — `/arena` |
| `/ibholo create map-events` (1.6.0) | todos os eventos do mapa e quando vem o próximo |
| `/ibholo create airdrop` (1.6.0) | airdrop: onde e quando |
| `/ibholo create secret-trader` (1.6.0) | mercador secreto: aqui ou em quanto tempo |
| `/ibholo create contest` (1.6.0) | competição: tempo e os três primeiros |
| `/ibholo create boss` (1.6.0) | chefe: vida e dano |
| `/ibholo create courier` (1.6.0) | entregador: clique — pegar uma encomenda |
| `/ibholo create halloffame-server` | hall da fama de todo o servidor: mais vezes 1º, 2º, 3º |
| `/ibholo create bounties` | as maiores recompensas |
| `/ibholo create treasury` | dinheiro no tesouro do servidor |
| `/ibholo create economy` | economia do mapa: todo o dinheiro, o mais rico, ganho hoje |
| `/ibholo create exchange` | taxas de câmbio |
| `/ibholo create realty` | casas à venda (clique — escolher casa) |
| `/ibholo create event <data e hora> <título>` | contagem regressiva para um evento |
| `/ibholo create info <título>` | um quadro de avisos com suas próprias linhas |
| `/ibholo create balance` | seu dinheiro em cada mapa e no banco — *pessoal: cada um vê seus números* |
| `/ibholo create daily` | sua sequência da recompensa diária (clique — resgatar) — *pessoal: cada um vê seus números* |
| `/ibholo create welcome` | uma saudação com o nome e o dinheiro do jogador — *pessoal: cada um vê seus números* |
| `/ibholo create shop` | a loja de doações (com mapa — a loja desse mapa) |
| `/ibholo create shop-vip` | a loja VIP do shops/shop.yml (clique — shop:vip) |
| `/ibholo create shop-legend` | a loja Legend do shops/shop.yml (clique — shop:legend) |
| `/ibholo create shop-mixed` | a loja para todos do shops/shop.yml, alguns itens para cargos (clique — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | itens de combate: preços e receitas (clique — shop:battle) |
| `/ibholo create auction` | o leilão (com mapa — o desse mapa, mesmo no hub; clique — /ah) — *pessoal: cada um vê seus números* |
| `/ibholo create quests` | missões do mapa do jogador ou do mapa dado (clique — /quests) — *pessoal: cada um vê seus números* |
| `/ibholo create pass` | passe de temporada do mapa do jogador ou do mapa dado (clique — /pass) — *pessoal: cada um vê seus números* |
| `/ibholo create quests-top` | os melhores do mapa em missões este mês (com mapa — esse mapa; clique — suas missões) |
| `/ibholo create auction-top` | os melhores vendedores do leilão do mapa este mês (com mapa — esse mapa; clique — seu leilão) |
| `/ibholo create eco-event` | o evento econômico atual ou o próximo (clique — lista de eventos) |
| `/ibholo create kills-top` | top de abates do mapa: sempre, semana, dia (no hub informe o mapa) |
| `/ibholo create kills-top-day` (1.5.7) | top de abates do mapa só de hoje, sem alternar |
| `/ibholo create kills-top-week` (1.5.7) | top de abates do mapa só desta semana, sem alternar |
| `/ibholo create kills-top-all` (1.5.7) | top de abates do mapa só de sempre, sem alternar |
| `/ibholo create online-top` | top de tempo do mapa: sempre, semana, dia (no hub informe o mapa) |
| `/ibholo create sawmill` (1.5.6) | uma serraria: cada um vê seu nível, árvores cortadas e ganhos |
| `/ibholo create mine-level dig` (1.5.6) | uma mina com o nível do jogador (`dig` — nome da mina) |
| `/ibholo create rtp` (1.5.6) | uma placa para zona RTP: buraco, portal |
| `/ibholo create online-top-day` (1.5.6) | top de tempo do mapa só de hoje, sem alternar |
| `/ibholo create online-top-week` (1.5.6) | top de tempo do mapa só desta semana, sem alternar |
| `/ibholo create online-top-all` (1.5.6) | top de tempo do mapa só de sempre, sem alternar |
| `/ibholo create awards` | quadro de prêmios: dia, semana, fim do wipe (sem clique) |
| `/ibholo create dmarket` | mercado de doações: quantos lotes (clique — /dmarket) |
| `/ibholo create market` | preços da bolsa com setas; no hub indique um mapa (clique — /market) — *pessoal: cada um vê seus números* |
| `/ibholo create orders` | os pedidos mais valiosos do mapa; no hub indique um mapa (clique — /orders) — *pessoal: cada um vê seus números* |
| `/ibholo create contracts` | contratos do servidor em um mapa: o que entregar e quanto já foi (clique — /contracts) — *pessoal: cada um vê seus números* |
| `/ibholo create achievements` | quem tem mais conquistas em um mapa (clique — /achievements) — *pessoal: cada um vê seus números* |
| `/ibholo create liveauction` | o leilão ao vivo: lote, lance e tempo restante (clique — dar lance) — *pessoal: cada um vê seus números* |
| `/ibholo create custom` | holograma próprio: /ibholo text <nome> title\|add, quaisquer cores e animações |
| `/ibholo create world-survival` | placa sobre o portal da Sobrevivência (verde) |
| `/ibholo create world-anarchy` | placa sobre o portal da Anarquia (vermelha) |
| `/ibholo create world-hub` | placa do hub: saudação, online por mapa (pessoal) |

Os modelos `shop-<nome>` surgem sozinhos para cada loja com nome em `shops/shop.yml`.

<a id="holo-all"></a>
### Hologramas de todo o servidor (all)

Escreva `all` no lugar do nome do mapa e o holograma junta todos os mapas. Estes são todos os que conseguem fazer isso:

**Dinheiro**

```
/ibholo create top all                  # os mais ricos: soma do dinheiro em todos os mapas
/ibholo create week all                 # quem mais ganhou nesta semana
/ibholo create day all                  # quem mais ganhou hoje
/ibholo create tops all                 # passa as páginas: sempre, semana, dia
/ibholo create top rubies               # os rubis já são comuns a todo o servidor, all não é necessário
```

**Abates e tempo de jogo**

```
/ibholo create kills-top all            # abates: sempre, semana, dia
/ibholo create online-top all           # tempo de jogo: sempre, semana, dia
/ibholo create online-top-week anarchy  # tempo de um só período: hoje, semana, sempre (online-top-day, online-top-week, online-top-all)
```

**Hall da fama**

```
/ibholo create halloffame all           # quem foi mais vezes 1º, 2º e 3º em todas as temporadas
```

**Clãs**

```
/ibholo create clans-top                # clãs por nível, sempre todo o servidor, all não é necessário
/ibholo create clans-money all          # os clãs mais ricos
/ibholo create clans-kills all          # clãs por abates
/ibholo create clans-wins all           # clãs por guerras vencidas
/ibholo create clans-fame all           # os melhores clãs da última temporada encerrada, em qualquer mapa
/ibholo create clan-wars all            # guerras em andamento em todos os mapas
```

Os demais hologramas (tesouro, loteria, mina, missões, leilão, mercado) pertencem a um mapa: informe o nome do mapa, não `all`.

### Botões

Um botão abre um menu. No fim pode ir um mapa, por exemplo `/ibholo create button auction:anarchy`.

| Comando | Abre |
|---|---|
| `/ibholo create button bank` | Banco |
| `/ibholo create button top` | Top de jogadores |
| `/ibholo create button history` | Histórico |
| `/ibholo create button shop` | Loja de doações |
| `/ibholo create button pay` | Enviar dinheiro |
| `/ibholo create button daily` | Recompensa diária |
| `/ibholo create button lottery` | Loteria |
| `/ibholo create button goals` | Metas do servidor |
| `/ibholo create button realty` | Imóveis |
| `/ibholo create button privat-shop` | Blocos de proteção |
| `/ibholo create button exchange` | Câmbio |
| `/ibholo create button toprewards` | Prêmios do top |
| `/ibholo create button bounty` | Recompensas |
| `/ibholo create button sell` | Vender tudo |
| `/ibholo create button halloffame` | Hall da fama |
| `/ibholo create button mapmoney` | Dinheiro entre mapas |
| `/ibholo create button account` | Contas compartilhadas |
| `/ibholo create button insurance` | Seguro |
| `/ibholo create button referral` | Convidar um amigo |
| `/ibholo create button auction` | Leilão |
| `/ibholo create button mail` | Correio |
| `/ibholo create button quests` | Missões |
| `/ibholo create button pass` | Passe de temporada |
| `/ibholo create button events` | Eventos econômicos |
| `/ibholo create button menu` | Menu principal |
| `/ibholo create button deposits` | Depósitos a prazo |
| `/ibholo create button boosters` | Boosters |
| `/ibholo create button jobs` | Profissões |
| `/ibholo create button orders` | Pedidos |
| `/ibholo create button market` | Bolsa |
| `/ibholo create button dmarket` | Mercado de doações |
| `/ibholo create button findshop` | Buscar lojas |
| `/ibholo create button myshops` | Minhas lojas |
| `/ibholo create button vote` | Votos |
| `/ibholo create button sellchest` | Baú vendedor |
| `/ibholo create button achievements` | Conquistas |
| `/ibholo create button collections` | Coleções |
| `/ibholo create button contracts` | Contratos |
| `/ibholo create button liveauction` | Leilão ao vivo |
| `/ibholo create button mystats` | Minhas estatísticas |
| `/ibholo create button topkills` | Top de abates |
| `/ibholo create button toponline` | Top de tempo online |
| `/ibholo create button clan` | Clã |
| `/ibholo create button clantop` | Top de clãs |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | caixa, jogo de cassino, loja NPC, menu próprio, qualquer comando |

### Mover, mudar, remover

```
/ibholo list                            # os nomes de todos os hologramas
/ibholo menu                            # a mesma lista em janela: teleporte, mover, apagar
/ibholo move kills-top-1                # mover para onde você está
/ibholo delete kills-top-1              # remover
/ibholo text kills-top-1 title &6TOP    # título próprio
/ibholo set kills-top-1 map anarchy     # mudar o mapa
/ibholo text kills-top-1 clear          # voltar ao visual do modelo
```

---

<a id="command-examples"></a>
## 55. Todos os comandos com exemplos

Copie um comando e troque o nome e os números. Os comandos de admin precisam de OP ou da permissão da próxima seção.

<a id="player-commands"></a>
### Comandos para jogadores

**Não é preciso dar nada a ninguém:** todos esses comandos funcionam na hora para qualquer jogador. Se uma função está desligada no `config.yml`, o comando dela também não existe.

**Dinheiro**

```
/balance                      # quanto dinheiro você tem
/balance Steve                # quanto outro jogador tem
/pay Steve 100                # enviar 100
/pay Steve 10 rubies          # enviar outra moeda
/pay                          # escolher um jogador em um menu
/payrequest Steve 500         # pedir dinheiro a um jogador
/paytoggle                    # bloquear ou permitir transferências para você
/history                      # de onde veio e para onde foi o dinheiro
/mystats week                 # ganhos e gastos de uma semana
/baltop anarchy               # os mais ricos de um mapa
/withdraw 1000                # transformar dinheiro em cédula
/coins withdraw 100           # transformar dinheiro em moedas
/exchange rubies dollars 10   # trocar de moeda
/mapmoney anarchy 500         # mover dinheiro para outro mapa
/moveitems                    # transferir itens entre anarquias
/arena                        # janela das arenas; /arena pvp-1 — direto nesta
/arena leave                  # sair da arena
/arena top week               # top dos lutadores da arena
/duel Steve 5000              # duelos: a janela ou o desafio direto
/duel accept                  # aceitar o desafio, recusar
/pvp                          # o mesmo que /arena: janela das arenas; /pvp pvp-1 — direto nesta, /pvp leave — sair
/pvpmode                      # se você está em luta, proteção de novato
/mapevents                    # eventos do mapa: o que há agora e quando vem o próximo
/mapevents start boss all     # começar ou parar um evento
/contest                      # competição atual e seus pontos
/courier                      # pegar uma encomenda
```

**Banco e empréstimos**

```
/bank                         # abrir o banco
/bank deposit 5000            # depositar dinheiro, rende juros
/bank withdraw all            # sacar tudo
/bank upgrade                 # próximo nível do banco
/loan take 1000               # pegar um empréstimo
/loan repay all               # pagar o empréstimo
/termdeposit open week 5000   # depósito de 7 dias com juros maiores
/insurance buy 7              # segurar seu dinheiro por 7 dias
/lend Steve 1000 10 7         # emprestar 1000 a 10 % por 7 dias
/account create home          # uma conta compartilhada chamada home
/account deposit home 500     # colocar 500 nela
```

**Comércio e lojas**

```
/trade Steve                   # troca segura de itens e dinheiro
/sell hand                     # vender o que está na mão
/sell all                      # vender tudo o que for possível
/worth diamond                 # quanto custa um item
/ah                            # abrir o leilão
/ah sell 500                   # vender o item da mão por 500
/ah bid 100                    # lances a partir de 100
/ah search diamond             # procurar lotes
/ibmail                          # pegar itens e compras
/ibmail send Steve Hi!           # enviar o item da mão
/orders create diamond 64 60   # comprar 64 diamantes por 60 cada
/market buy diamond 10         # comprar no mercado
/dmarket sell 50               # vender o item da mão por 50 rubis
/findshop diamond              # onde os jogadores vendem diamantes
/myshops                       # suas lojas e o estoque
/donateshop                    # a loja de doações
/sellchest buy                 # um baú que vende o que está dentro
/sellwand buy                  # uma varinha que vende o conteúdo de um baú
```

**Recompensas e tarefas**

```
/daily                    # a recompensa diária
/quests                   # missões diárias e semanais
/pass                     # o passe de temporada
/achievements             # conquistas e títulos
/collections              # entregar conjuntos de itens
/contracts                # tarefas para todo o servidor
/jobs join miner          # virar minerador
/booster                  # boosters de ganhos
/ibkit starter            # pegar um kit
/ibcase keys              # suas chaves de caixas
/vote                     # votar no servidor
/referral Steve           # dizer quem convidou você
/promo CODE               # digitar um código promocional
/goal give fountain 100   # contribuir para uma meta do servidor
/events                   # quais eventos estão acontecendo
/toprewards               # prêmios para quem mais ganha
```

**Jogos**

```
/casino                  # todos os jogos em um menu
/coinflip 100 heads      # apostar 100 em cara
/coinflip Steve 100      # desafiar um jogador
/jackpot 500             # entrar no pote comum
/rps Steve 100           # pedra, papel e tesoura
/crash 100 2             # apostar 100 e retirar em x2
/roulette red 100        # 100 no vermelho
/mines 100 5             # um campo com 5 minas
/tower 100 easy          # subir a torre
/blackjack 100           # cartas contra o dealer
/lottery buy 5           # 5 bilhetes de loteria
/bid 1000                # um lance no leilão ao vivo
/bounty set Steve 1000   # recompensa pela cabeça de um jogador
```

**Terreno próprio**

```
/privat               # seu terreno em um menu
/privat add Steve     # deixar um amigo entrar
/privat shield 2      # escudo contra explosões por 2 horas
/privat clan chests   # abrir os baús para seu clã
/phome 1              # teleporte para o terreno número 1
/realty               # casas à venda e para alugar
```

**Tops e menus**

```
/ibmenu                  # todas as funções em um menu
/topkills week           # quem mais matou na semana
/toponline day anarchy   # quem mais jogou hoje na Anarchy
/halloffame all          # os melhores de todas as temporadas
/cmdprices               # quais comandos são pagos
/subscriptions           # seus pagamentos regulares
```

**Clã**

```
/clan create Wolves WOLF    # criar um clã: nome e tag
/clan invite Steve          # convidar um jogador
/clan join Wolves           # entrar em um clã
/clan role Steve officer    # mudar um cargo
/clan bank deposit 1000     # colocar dinheiro no banco do clã
/clan chest                 # o armazém comum
/clan sethome               # marcar aqui a casa do clã
/clan home                  # ir para a casa do clã
/clan tag                   # a aparência da tag
/clan base                  # a base do clã
/clan tasks                 # tarefas da semana
/clan boost                 # mais dinheiro para todos por uma hora
/clan salary officer 5000   # salário semanal dos oficiais
/clan bonus 500             # 500 para cada membro agora
/clan ally FOX              # propor uma aliança
/clan war FOX 20000         # uma guerra com aposta
/clan top wins all          # clãs por guerras vencidas
/clan fame                  # o hall da fama dos clãs
/cc Hi!                     # uma mensagem para o clã
/ac Hi!                     # uma mensagem para o clã e os aliados
/clan leave                 # sair do clã
/clan info WOLF             # sobre qualquer clã
/clan shop                  # a loja do clã
/clan help                  # todos os comandos do clã
/clanbank info              # dinheiro no banco do clã
/helpers miner              # direto ao ajudante minerador
/buyer farm                 # direto à seção fazenda do comprador
/sellchest info             # o que faz o baú de venda e o preço
/sellwand info              # o que faz a varinha de venda e o preço
```

<a id="admin-commands"></a>
### Comandos para admins

**Primeira configuração**

```
/ibe setup               # configuração com o mouse, sete perguntas
/ibe editor              # preços, lojas e interruptores em um menu
/ibe language en         # idioma do plugin; auto: cada jogador o seu
/ibe reload              # aplicar as mudanças dos arquivos
/ibe doctor              # encontrar erros nas configurações
/ibe info                # versão, banco de dados, estado
/ibe backup              # fazer uma cópia dos saldos
/ibe backups             # a lista de cópias
/ibe update              # procurar uma versão nova
/ibe network             # quais servidores da rede estão rodando
/ibe import essentials   # trazer saldos de outro plugin
/ibe confirm             # confirmar um wipe, importação ou restauração
```

**Dinheiro dos jogadores**

```
/ibe players                             # jogadores e saldos com o mouse
/eco give Steve 1000                    # dar dinheiro
/eco give Steve 50 rubies               # dar outra moeda
/eco give Steve 1000 dollars anarchy    # dar dinheiro em um mapa específico
/eco take Steve 500                     # tirar dinheiro
/eco set Steve 0                        # definir um saldo exato
/eco reset Steve                        # voltar ao saldo inicial
/eco history Steve                      # todas as operações de um jogador
/eco undo 125                           # desfazer a operação número 125
/eco stats 7                            # a economia de 7 dias
/ibe freeze Steve                       # congelar o dinheiro de um suspeito
/ibe unfreeze Steve                     # descongelar
/ibe hide Steve                         # esconder um jogador dos tops
/ibe startbalance dollars anarchy 500   # dinheiro inicial dos novatos em um mapa
/ibe reset dollars anarchy 0            # zerar o dinheiro de um mapa
/treasury                               # o tesouro do servidor
/treasury give Steve 1000               # pagar com o tesouro
/dupecheck Steve                        # contar os itens valiosos de um jogador
ibtopup Steve 100 order-1               # recarga pelo site ou console
```

**Colocar no mundo**

```
/ibholo create top                 # um holograma com os mais ricos
/ibholo templates                  # todos os tipos de hologramas
/ibholo delete top-1               # remover um holograma
/ibtrader presets                  # comerciantes prontos
/ibtrader create ore ore-buyer     # um comerciante que compra minério
/ibtrader holo all height 0.5      # subir os rótulos de todos os comerciantes
/ibcase create box1 common         # uma caixa no bloco para o qual você olha
/ibcase givekey Steve common 3     # dar 3 chaves
/ibstatue podium                   # estátuas dos três mais ricos
/slots create slot1                # um caça-níquel no bloco para o qual você olha
/ibmine wand                       # O machado dourado do plugin
/ibmine create iron                # uma mina na área marcada
/ibmine interval iron 30           # reabastecer a cada 30 minutos
/realty add house1 sale 50000      # colocar uma região à venda
/clanadmin point create Center 6   # um ponto de captura, raio 6
```

**Eventos e presentes**

```
/ibe open Steve bank           # abrir um menu para um jogador
/ibkits give Steve starter     # dar um kit
/booster give Steve x2 60      # um booster x2 por 60 minutos
/goal create fountain 100000   # começar uma arrecadação
/contracts start random        # iniciar um contrato aleatório
/bid start random              # iniciar o leilão ao vivo
/lottery draw                  # sortear a loteria agora
/toprewards payout week        # pagar agora os prêmios da semana
/pass addxp Steve 100          # experiência do passe de temporada
/achievements reset Steve      # recomeçar as conquistas de um jogador
/sellchest give Steve          # dar um baú vendedor
/sellwand give Steve 0         # uma varinha sem limite
/vote test Steve               # testar a recompensa de voto
/autobalance                   # o relatório do autoequilíbrio
```

**Ordem no servidor**

```
/privat list Steve            # os terrenos de um jogador
/privat delete                # apagar o terreno em que você está
/privat cleanup 180           # terrenos de ausentes há 180 dias
/realty free house1           # despejar o dono
/ah admin list Steve          # os lotes de um jogador
/ah admin remove 15           # remover o lote número 15
/loan forgive Steve           # perdoar um empréstimo
/clanadmin info WOLF          # tudo sobre um clã
/clanadmin freeze WOLF        # congelar o banco do clã
/clanadmin base WOLF remove   # remover a base de um clã
/clanadmin spy                # ler os chats dos clãs
/ibmenus list                 # seus próprios menus
/rubies help                  # os comandos desta moeda
/rubies history Steve         # as operações do jogador nesta moeda
/rubies reset Steve           # de novo o saldo inicial
```

<a id="every-command"></a>
### Todos os comandos: outros nomes e o que pode vir depois

Todos os comandos do plugin. Os outros nomes fazem o mesmo. `rubies` é o comando de qualquer moeda sua. Os nomes mudam nas configurações, veja [nomes próprios de comandos](CONFIG.pt.md#command-names). `give`, `reset`, `start` e parecidos são para admins; os jogadores não os veem nas sugestões.

| Comando | Outros nomes | Subcomandos | Permissão |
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
## 56. Todas as permissões: quem tem o quê

Os jogadores comuns já têm tudo o que precisam. Permissões servem para dar mais ou para tirar um comando. Com LuckPerms:

```
/lp group vip permission set ibeconomy.daily.vip true             # dar uma permissão a um rank
/lp group default permission set ibeconomy.casino false           # tirar um comando de todos
/lp user Steve permission set ibeconomy.holo true                 # dar uma permissão a um só jogador
```

**Todos já têm, não é preciso dar nada**

| Permissão | Comando |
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
| `ibeconomy.trader.use` | Negociar com comerciantes NPC |
| `ibeconomy.case.use` | Abrir caixas |
| `ibeconomy.sign.use` | Usar placas de loja |
| `ibeconomy.sign.create.trade` | Criar a própria placa `[Trade]` |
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
| `ibeconomy.moveitems.unlimited` | sem limite diário, ninguém tem |
| `ibeconomy.arena` | arenas: entrar, sair, top |
| `ibeconomy.arena.bypass` | entrar em uma arena fechada sem a entrada |
| `ibeconomy.duel` | duelos com aposta |
| `ibeconomy.pvp` | `/pvpmode`: luta e proteção de novato |
| `ibeconomy.pvp.toggle` | `/pvpmode on` e `/pvpmode off`, precisa também de `toggle.enabled` |
| `ibeconomy.combat.bypass` | os comandos funcionam na luta |
| `ibeconomy.mapevents` | janela de eventos |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` e `tp`, o botão de teleporte no chat |
| `ibeconomy.contest` | janela da competição |
| `ibeconomy.courier` | pegar encomendas |
| `ibeconomy.battleitems` | fabricar, ver e usar itens de combate |
| `ibeconomy.battleitems.admin` | dar itens de combate |
| `ibeconomy.trap` | fabricar, ver e usar a armadilha |
| `ibeconomy.trap.admin` | dar a armadilha |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**OP tem. Para um moderador, use os comandos acima**

| Permissão | Comando |
|---|---|
| `ibeconomy.bypass.playtime` | Pode enviar dinheiro antes de `pay.min-playtime-minutes` |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Receber avisos de proteção |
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
| `ibeconomy.update.notify` | Aviso ao entrar sobre nova versão do IB Economy |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | Criar placas `[SellAll]` (vender tudo com um clique) |
| `ibeconomy.sign.admin` | Abrir e quebrar baús e placas de loja de outros |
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
| `ibeconomy.orders.admin` | Fechar pedidos de outros |
| `ibeconomy.findshop.teleport` | Teleporte para uma loja pelo `/findshop` |
| `ibeconomy.sellchest.admin` | Dar, abrir e quebrar qualquer baú vendedor |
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
| `ibeconomy.quickedit` | Shift+clique direito num holograma, aldeão, estátua ou caixa abre a ficha (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**Ninguém tem. Dê você mesmo aos ranks**

| Permissão | O que dá |
|---|---|
| `ibeconomy.protection.bypass` | Nunca congelado automaticamente |
| `ibeconomy.bypass.tax` | Sem taxa de transferência |
| `ibeconomy.bypass.cooldown` | Sem espera entre transferências |
| `ibeconomy.top.exempt` | Nunca aparece no top |
| `ibeconomy.tax.exempt` | Sem imposto sobre fortuna |
| `ibeconomy.deathloss.exempt` | Sem perda de dinheiro ao morrer |
| `ibeconomy.bounty.exempt` | Ninguém pode pôr recompensa pela cabeça |
| `ibeconomy.bypass.paylimit` | Sem limite diário de transferências |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Multiplicadores da recompensa diária (`daily.multipliers`, qualquer permissão pode ser adicionada) |
| `ibeconomy.trader.remote` | 1.4.8: abrir comerciantes por botões de menu sem ir ao NPC (`…remote.<loja>` — uma loja) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | Sem limite diário no cassino |
| `ibeconomy.jobs.vip` | Mais empregos ao mesmo tempo |
| `ibeconomy.dupewatch.bypass` | Não verificado pela proteção contra duplicação |
| `ibeconomy.topup` | `ibtopup` por um jogador (só com `donations.console-only: false`); o console nunca precisa |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | mais proteções: `privat.limit.5` — 5 por mapa |
| Qualquer permissão de `playtime-rewards.rewards.<nome>.permission` (exemplo `ibeconomy.reward.vip`) | Essa recompensa por tempo de jogo (com `mode: best` vale a maior) |
| `ibeconomy.earn.vip` | Bônus no dinheiro de mobs e minérios (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | Não checado pela proteção contra contas alt |
| `ibeconomy.realty.unlimited` | Sem limite de regiões |
| `ibeconomy.referral.late` | `/referral` depois de `claim-within-minutes` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | Todos os comandos grátis · um comando grátis |

---

<a id="where-placeholders"></a>
## 57. Placeholders e tags: onde escrever

Um placeholder é uma palavra como `%ibeco_balance_short%`. O jogo mostra um número ou texto no lugar dela. É preciso ter o PlaceholderAPI; o plugin adiciona seus placeholders sozinho.

| Onde aparece | Onde escrever | Depois |
|---|---|---|
| nome no TAB e sobre a cabeça | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| placar à direita | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| texto acima e abaixo da lista de jogadores | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| chat com CMI | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| seu próprio holograma | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| seu próprio menu | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Teste no jogo:** o comando mostra o que o jogador vê. Se aparecer o próprio placeholder, há um erro nele, falta o PlaceholderAPI ou a função está desligada no `config.yml`.

```
/papi parse me %ibeco_balance_short%
```

Todos os placeholders completos e com exemplos estão [na lista](#all-placeholders).

<a id="name-tags"></a>
### Para o nome

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | a tag do clã nas suas cores, com um espaço depois |
| `%ibeco_clan_tag%` | [WOLF] | o mesmo sem o espaço |
| `%ibeco_clan_tag_plain%` | WOLF | a tag sem cores |
| `%ibeco_title%` |  | o título de conquista escolhido pelo jogador |

Todos os 29 estilos de tag de clã com códigos estão [aqui](#clan-tags), passo a passo para TAB e chat [aqui](#clan-tab-chat).

**Exemplo.** Rank, clã, nome e título no TAB:

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Tags para hologramas

Só funcionam dentro dos hologramas: em `/ibholo text` e em `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | uma linha divisória |
| `{map}` | o mapa do holograma |
| `{player}` | nome do jogador, para hologramas pessoais |
| `{online}` | quantos jogadores estão online |
| `{balances}` | dinheiro do jogador em cada mapa, para hologramas pessoais |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | os mais ricos; quem mais ganhou na semana, no dia |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | os dez melhores clãs |
| `{clans:fame:3}` · `{clanwars:5}` | hall da fama dos clãs; guerras em andamento |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | top de abates e tempo de jogo |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | maiores recompensas, melhores pedidos, preços do mercado |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | o tesouro, todo o dinheiro, o mais rico, ganho hoje |
| `{prizes:week}` · `{rates}` | prêmios da semana; taxas de câmbio |
| `{countdown}` | tempo até o evento |
| `{bar:40}` · `{bar:3/10}` | uma barra de progresso |
| `{if:%ibeco_daily_ready%?Yes\|No}` | um texto ou outro |
| `{t:ht-top-title}` | um texto do arquivo de idioma |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | um brilho percorre o texto |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | duas cores fluindo |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | uma onda |
| `{anim:rainbow:TEXT}` | um arco-íris |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | pulsação |
| `{anim:blink,&a:TEXT}` | piscar |
| `{anim:type:TEXT}` | máquina de escrever |
| `{anim:scroll:TEXT}` | texto rolando |
| `&a` · `&l` · `&#FF8800` | cor, negrito, qualquer cor pelo código |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Comandos em prêmios e produtos: quais palavras usar

Prêmios, produtos, missões, kits, votos e códigos promocionais podem executar **comandos do console**. Escreva sem `/` (com ela também funciona). As palavras em `%…%` viram valores reais:

| Palavra | O que vira | Onde funciona |
|---|---|---|
| `%player%` | o nome do jogador | em todo lugar |
| `%uuid%` | o UUID dele | em todo lugar |
| `%ibeco_balance%` e qualquer outro | qualquer [placeholder do plugin](#all-placeholders) ou do PlaceholderAPI (1.6.0) | em todo lugar, enquanto o jogador está online |
| `%map%` | o mapa do prêmio | chefe, concursos, arenas, conquistas, coleções, contratos, leilão ao vivo, hall da fama |
| `%place%` | o lugar | prêmios dos tops |
| `%level%` · `%job%` | o nível e o trabalho | comandos por nível de trabalho |
| `%streak%` | dias seguidos | `/daily` |
| `%inviter%` | quem convidou o jogador | convites |
| `%amount%` | quanto foi pago | pagamentos regulares |
| `%time%` | por quanto tempo | um rank de uma caixa |
| `%goal%` | o nome da meta | metas do servidor |

**Comandos prontos**

```
lp user %player% parent addtemp vip 3d  # VIP por 3 dias (LuckPerms)
lp user %player% parent add vip         # VIP para sempre (LuckPerms)
ibcase givekey %player% donate 1        # uma chave de caixa
ibkits give %player% starter            # um kit
rubies give %player% 50                 # 50 rubis
eco give %player% 1000                  # 1000 dólares
ibtool give %player% drill              # uma ferramenta 3×3
stickers give %player% heroes           # um pacote de stickers
say %player% venceu o chefe! Saldo: %ibeco_balance_formatted%  # escrever para todos, com placeholder
```

> [!WARNING]
> Não coloque em comandos do console placeholders com texto que o próprio jogador escreve (o prefixo dele, um apelido de outro plugin): ele poderia acrescentar algo ao comando.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. Novidades da 1.5.4: lojas, ranks, serraria, comprador, depósito

Cada função tem aqui o seu arquivo, então `config.yml` continua curto. Em cada arquivo `enabled: false` desliga a função. Depois de editar digite `/ibe reload`. Os arquivos surgem no primeiro início da 1.5.4; o que você já mudou não é tocado.

| O que é | Como abrir | Arquivo em `plugins/IBEconomy/` |
|---|---|---|
| [Loja por categorias](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [Ferramentas 3×3](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Menus de um mapa](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Ranks](#ranks) | `/ranks` | `game/ranks.yml` |
| [Janela de kits](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Stickers](#stickers) | `/stickers` | `game/stickers.yml` |
| [Mina e serraria](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Comprador](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Depósito pessoal](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Ferreiro](#smith) | `/smith` | `shops/smith.yml` |
| [Bebidas](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Anúncios pagos](#announce) | `/announce` | `shops/announce.yml` |
| [Janela de rankings](#tops-window) | `/tops` | `game/tops.yml` |
| [Tela de vitória](#win-screen) | — | `game/win-screen.yml` |
| [Aldeões com tarefas](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Clã: kit, regras e silêncio](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Inventário inteiro e histórico de vendas](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [O editor: comerciantes, kits, caixas](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [O site nas dicas](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### Antes de tudo: coloque seus mapas

Muitos arquivos têm uma linha `maps:`. A função só vale nos mapas escritos ali; nos outros o jogador vê "só funciona nos mapas …". O plugin não sabe o nome dos seus mundos, então escreva você mesmo. Um grupo de `world-groups` em `config.yml` são todos os seus mundos, Nether e End também. Um nome de mundo é só aquele mundo.

```yaml
maps: [anarchy]                                # o grupo: mundo normal, Nether e End
maps: [anarchy, anarchy2]                      # dois grupos
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # mundos soltos sem grupo
maps: []                                       # todos os mapas
```

Os nomes dos mundos são os nomes das pastas no servidor. Um admin que abrir o menu no mapa errado também verá qual arquivo editar.

<a id="server-shop"></a>
### Loja por categorias

`/shop` abre a loja do mapa onde o jogador está. O plugin separa sozinho todos os itens do Minecraft em categorias, sem listar milhares. Itens de versões novas só aparecem onde existem.

Mais fácil com o mouse (1.6.0): `/ibe editor` → página 2 → «Lojas dos mapas». Escolha a loja de um mapa: as categorias ficam onde os jogadores as veem. Um clique abre os itens: clique em um para mudar preço, moeda, quantidade ou encantamentos. Botão direito na categoria: nome, ícone e multiplicador. Para adicionar um item, clique em algo do seu inventário. Toda mudança pode ser desfeita.

As categorias de figurinhas, kits, boosters e venda são botões: o clique esquerdo abre o que há dentro (pacotes, kits, preços), o direito abre o próprio botão: nome, ícone, liga/desliga.

1. Abra `shops/server-shops.yml`, ache a loja e escreva seus mapas em `maps:`.
2. O preço de compra é calculado: preço de `shops/prices.yml` × `markup`. Com `markup: 5` comprar custa cinco vezes mais que vender.
3. Outro preço para um item? Escreva em `prices` da categoria, em moedas ou rubis. `0` tira o item da venda.
4. Digite `/ibe reload` e `/shop`.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # SEUS mapas
    markup: 5               # comprar custa 5 vezes mais que vender
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # o plugin junta minérios e lingotes
        prices:
          DIAMOND: 400                             # preço próprio
          ELYTRA: {buy: 500, currency: rubies}     # por rubis
          TNT: 0                                   # não se vende
```

Na janela o botão esquerdo compra, o direito vende um, Shift + direito vende tudo. Armas e armaduras encantadas, livros, poções, geradores e ferramentas 3×3 ficam em `items`: há um exemplo de cada. O gerador comprado lembra o mob e pode ser retirado com Toque Suave.

**Preço `0` e `remove`.** Com preço `0` o item não pode ser comprado, mas ainda pode ser vendido ali; uma linha vermelha diz "Não está à venda aqui, só compramos de você". Para tirá-lo totalmente da categoria, escreva nela `remove: [ELYTRA]`. Assim, no Sobrevivência os élitros ficam só no equipamento: o comum por moedas, os encantados por rubis.

`guard: 1.4` evita "comprou e vendeu mais caro": o preço de compra nunca fica abaixo do que o servidor paga agora, com boosters e eventos.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Loja por categorias: Sobrevivência, Anarquia, blocos, preços, spawners" width="800"></a><br><sub>Loja por categorias: Sobrevivência, Anarquia, blocos, preços, spawners</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Equipamento: armaduras, armas, ferramentas, batalha, poções, livros" width="800"></a><br><sub>Equipamento: armaduras, armas, ferramentas, batalha, poções, livros</sub></p>

<a id="big-tools"></a>
### Ferramentas 3×3

Uma picareta ou pá que quebra um cubo 3×3×3 de uma vez, 27 blocos: 3 de altura, 3 de largura e 3 de profundidade. À venda na loja da Anarquia, ou entregue você mesmo:

```
/ibtool give Steve drill
```

As proteções continuam valendo: cada um dos 27 blocos é quebrado normalmente em nome do jogador, então WorldGuard, blocos de proteção e outros plugins decidem bloco a bloco. Baús, geradores, placas e corações de clã nunca quebram. Na mina e na serraria quebra um bloco; com Shift também. Os trabalhos pagam um bloco, não os 27. Onde funciona: `maps` e `disabled-maps` em `game/big-tools.yml`.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="Ferramentas 3×3" width="800"></a><br><sub>Ferramentas 3×3</sub></p>

<a id="multi-tools"></a>
#### Multiferramentas (1.6.2)

Picareta, pá, machado e enxada num só item: **Shift + botão direito** transforma-o no próximo, encantamentos e durabilidade ficam. Eficiência X, Durabilidade V, Fortuna III. Há duas: a normal e a 3×3. Na loja a imagem muda a cada segundo.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="A multiferramenta 3×3: quatro ferramentas em uma" width="640"></a><br><sub>A multiferramenta 3×3: quatro ferramentas em uma</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

À venda na loja da Anarquia: no equipamento, entre as ferramentas, e nas ferramentas 3×3. Os preços estão em `shops/server-shops.yml`, os encantamentos e a lista (`modes`) em `game/big-tools.yml`. Ao atualizar, são adicionadas sozinhas; as linhas da loja que você mudou ficam como estão.

<a id="special-goods"></a>
### Runas, totens e itens especiais (1.6.2)

Na loja da Anarquia, o equipamento tem duas abas novas depois das armas, e a armadura quatro escudos inquebráveis.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Equipamento na loja da Anarquia: escudos, runas e totens, itens especiais" width="800"></a><br><sub>Equipamento na loja da Anarquia: escudos, runas e totens, itens especiais</sub></p>

**Runas, totens e escudos** funcionam enquanto estão na segunda mão; o que cada um dá está escrito nele no idioma do jogo do jogador. O totem continua a salvar da morte uma vez e então é gasto.

| Nome | O que dá | Rubis |
|---|---|---|
| Runa da força | +30% dano, −30% velocidade | 139 |
| Runa da resistência | +1 resistência a recuo, +10% velocidade, +10% dano, −4 vida | 179 |
| Runa da velocidade | +6 vida, +20% velocidade, +20% velocidade de ataque, −15% dano | 79 |
| Runa da absorção | −50% vida, +20% velocidade, +50% dano | 479 |
| Runa celestial | +4 vida, +120% velocidade de ataque | 479 |
| Runa complementar | +20 vida, +20% dano | 479 |
| Runa da sorte | +1 sorte, +2 vida | 199 |
| Totem - saúde forte I | +4 vida | 49 |
| Totem - saúde forte II | +20 vida | 119 |
| Totem - força | +4 dano, −4 vida | 79 |
| Totem - reforço | +10% velocidade, +4 armadura, +4 resistência da armadura | 99 |
| Totem - velocidade | +6 vida, +20% velocidade, +20% velocidade de ataque, −15% dano | 99 |
| Totem - brutamontes | +30% dano, −30% velocidade | 119 |
| Totem - equilíbrio | +4 vida, +8% velocidade, +8% dano | 119 |
| Escudo inquebrável | — | 79 |
| Escudo inquebrável - saúde forte | +10 vida | 179 |
| Escudo inquebrável - força | +20% dano | 239 |
| Escudo inquebrável - caçador | +10% velocidade, +10% velocidade de ataque, −2 armadura | 199 |

**Especial**: armadura de netherita e élitros inquebráveis, a armadura do andarilho, ferramentas divinas que quebram 3×3×3, a espada de farm, o fragmento do perfurador (escava duas vezes mais rápido na segunda mão), arco, besta, tridente, lança (nas versões que a têm) e TNT autoinflamável. A TNT potente quebra obsidiana com 10% de chance. As áreas protegidas ficam seguras: onde a TNT é proibida, não se coloca nem explode.

```
/ibtool give Steve god-pickaxe
```

**O seu item com propriedades** em `shops/server-shops.yml`: onde atua (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), o quê e quanto.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Blocos melhorados (1.6.2)

À venda na loja da Anarquia, categoria "Blocos melhorados". Coloque o bloco e use-o como um comum; quebrado com picareta, ele cai com as mesmas propriedades. Uma explosão arranca-o inteiro, com tudo o que há dentro.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Blocos melhorados: a categoria na loja, o carregador de chunks e a superfornalha" width="800"></a><br><sub>Blocos melhorados: a categoria na loja, o carregador de chunks e a superfornalha</sub></p>

| Bloco | O que faz | Rubis |
|---|---|---|
| Fornalha eficiente | Funciona 3 vezes mais rápido que uma fornalha comum! | 12 |
| Fornalha da sorte | Funde 2 vezes mais do que você coloca (32 minérios = 64 lingotes) | 29 |
| Fornalha econômica | O combustível dura 3 vezes mais que numa fornalha comum | 9 |
| Fornalha combo | Reúne o que 2 fornalhas fazem: Eficiente + Sorte | 39 |
| Super fornalha | Reúne o que as 3 fornalhas fazem: Eficiente + Sorte + Econômica | 44 |
| Suporte de poções eficiente | Funciona 3 vezes mais rápido que um suporte comum! | 13 |
| Suporte de poções econômico | Gasta 3 vezes menos combustível que um comum | 11 |
| Suporte de poções combo | Reúne o que os 2 suportes fazem: Eficiente + Econômico | 19 |
| Bigorna indestrutível | Esta bigorna nunca quebra ao ser usada | 9 |
| Carregador de chunks | Mantém os chunks carregados mesmo quando você não está perto! | 1299 |

**O carregador de chunks** mantém 4 chunks carregados à sua volta (81 no total), também após reiniciar: funis, fornalhas e redstone continuam quando não há ninguém por perto. Clique nele com o botão direito uma vez a cada 24 horas; uma hora antes do fim o dono recebe uma mensagem. Um jogador pode ter 2 carregadores e no servidor inteiro funcionam 20: muitos carregadores deixam o servidor mais lento. As plantas crescem e os mobs aparecem só perto de jogadores, é assim que o Minecraft funciona.

Para dar você mesmo:

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Velocidade, sorte, combustível, raio e limites: `/ibe editor` → página 2 → "Blocos melhorados", ou `game/power-blocks.yml`. A sorte não multiplica a esponja molhada (`no-luck`), senão daria para copiá-la sem fim.

<a id="map-menus"></a>
### Menus de um mapa

Dois menus prontos: Anarquia e Sobrevivência. Cada um só abre nos seus mapas; nos outros não abre de jeito nenhum: nem por comando, nem pelo item na mão, nem por botão ou holograma.

Seus mapas têm outros nomes (por exemplo `anarchy2` e o End dele)? Escreva em `maps:` do arquivo do menu. Em um mapa sem menu próprio o item na mão abre o menu principal, como antes.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**Como o jogador chega ao mapa.** Menu do hub → ANARCHY → escolha do servidor → "Anarquia 1" → hub da Anarquia, onde o menu dela já funciona. SURVIVAL igual, mas direto no mapa. "Voltar" na escolha retorna ao menu do hub. As janelas são `menus/anarchy-servers.yml` e `menus/survival-servers.yml`: o botão leva ao primeiro mundo existente: `anarchy_hub`, `anarchy`, `anarchy1`; na Sobrevivência, `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**Um segundo servidor.** No mesmo arquivo há um botão `anarchy2` escondido com `#`. Tire o `#`, escreva seu mundo e os espaços: dois botões, 12 e 14; três, 11, 13, 15. Adicione o novo mapa também ao `maps:` de `menus/anarchy.yml`.

**O botão RTP** do menu da Anarquia funciona também no hub: `[action] rtp:anarchy_hub>anarchy` envia do mundo `anarchy_hub` para um lugar aleatório de `anarchy`; no próprio mapa é um `/rtp` comum. Outros nomes, igual: `hub>mapa`, vários pares com vírgula. É preciso um plugin com `/rtp`: com BetterRTP e CMI vai direto; com outro, primeiro ao mapa e depois `/rtp`. Se o BetterRTP tiver `Overrides` para esse mundo, valem eles.

**Voltar.** "Voltar" em qualquer janela retorna à anterior: menu da Anarquia → loja → stickers → loja → menu. O item na mão e `/ibm` abrem o menu do seu mapa. Não quer — `hand-item: false`. Os botões de admin só aparecem com a permissão `ibeconomy.menu.admin`.

Alguns botões rodam o comando de outro plugin: `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. Não tem esse comando? Ponha o seu na linha `[player] …` ou apague o bloco do botão.

**Hub e Spawn são botões diferentes.** "Hub" leva sempre ao hub do servidor. "Spawn" executa `/spawn` (CMI, EssentialsX): leva aonde o comando leva a partir desse mapa, por exemplo do mapa de Anarquia ao hub dela. Sem `/spawn`, vai ao ponto de surgimento do mundo. Outro lugar? Escreva no lugar de `[action] spawn`:

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Leilão e mercado de doação.** Os dois botões estão no menu da Anarquia. Na Sobrevivência, o mercado de doação (jogadores vendem entre si por rubis) fica desligado: lá cada um conquista tudo. A atualização faz isso também se a lista era a padrão `[hub]`; sua própria lista não muda, recomendamos incluir `survival`. Onde está desligado, o botão some também do leilão. Ligar ou desligar: o nome do mapa no `config.yml`:

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Renomeie os botões do hub para o seu servidor.** VIRUS, OLD, PARTY GAMES, ANARCHY e SURVIVAL em `menus/hub.yml` são nosso exemplo. Mude `name` e o mundo em `world:`, apague os blocos que não usa e `/ibmenus reload`. Por exemplo, VIRUS vira o seu mapa Creative:

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**Após atualizar**, todos os menus prontos do plugin são renovados uma vez, mesmo os editados. Os arquivos antigos ficam em `menus/before-1.5.4/`; menus com nomes seus permanecem.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Menus do hub, da Anarquia e do Survival decorados no editor. É um exemplo: cores, molduras e botões você escolhe" width="800"></a><br><sub>Menus do hub, da Anarquia e do Survival decorados no editor. É um exemplo: cores, molduras e botões você escolhe</sub></p>

<a id="ranks"></a>
### Ranks

> [!TIP]
> **Mais fácil com o mouse (1.5.7):** `/ibe editor` → "Missões, trabalhos, prêmios" → Privilégios. [Passo a passo](#editor-rewards).

`/ranks` mostra dez ranks prontos: VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. O jogador vê o que cada um dá e quanto custa, e compra no menu. Os que já tem ficam verdes.

Um rank é um grupo do LuckPerms. Quem está no grupo tem o rank. Crie primeiro os grupos ([todos os comandos prontos para colar](#tab-cmi-lp)). Depois a compra no menu coloca o jogador no grupo por 30 dias. À mão é assim:

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

Mais proteções e lotes, imposto menor no leilão, salário por jogar, vários trabalhos e o desconto do ferreiro vêm de `game/ranks.yml`: não precisa de permissão. Cada rank inclui o anterior. Nossos extras são ligados na linha `flags`:

| `flags` | O que dá |
|---|---|
| `own-prefix` | prefixo próprio antes do nick: `/ranks prefix &6Rei`. Palavrões em russo e inglês não passam, nem disfarçados |
| `trail` | rastro de partículas, escolhido em `/ranks my` |
| `lightning` | raio inofensivo ao entrar |
| `join-text` | mensagem própria ao entrar |
| `instant-home` | `/phome` na hora; após luta, só depois de 15 segundos |
| `free-stickers` | todos os stickers grátis |
| `kits-no-wait` | kits a cada hora, não a cada dois dias |
| `auto-sell` | [venda automática](#buyer) do loot |

**Qual rank tem qual vantagem.** legend: `auto-sell`; warden: `instant-home`; dragon: `trail`; thunder: `lightning`, `join-text`, `free-stickers`; absolute: `own-prefix`, `kits-no-wait`. Um rank maior inclui as vantagens dos menores. Sem rank, os botões de `/ranks my` ficam cinza e mostram o rank necessário. Após 30 dias elas param, mas o texto, o prefixo e o rastro ficam salvos. O raio já vem ligado; desliga-se em `/ranks my`.

**Onde o jogador as usa:**

- `/buyer auto` — `auto-sell`. Desligada após a compra: o jogador abre e escolhe categorias
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

Esses comandos também aparecem na descrição de cada rank em `/ranks`.

**Mover uma vantagem para outro rank.** Escreva-a na linha `flags` do rank desejado e tire do antigo. Por exemplo, o rastro já no Premium:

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

Um extra pode ser dado sozinho: `/lp user Steve permission set ibeconomy.rank.trail true`. Para vender ranks só no site, use `price: 0`.

> [!WARNING]
> Nunca dê aos jogadores `/give`, `/eco give`, criativo, `/more`, `/enchant`, `/fix`, WorldEdit ou a permissão `*`, nem no rank mais caro: isso imprime dinheiro e quebra a economia.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Ranks: o que cada um dá e quanto custa" width="800"></a><br><sub>Ranks: o que cada um dá e quanto custa</sub></p>

<a id="kits-window"></a>
### Janela de kits

`/ibkit` abre uma janela com todos os kits: verde — pegue, relógio — espere, vermelho — precisa de rank. "Buscador" é para todos, a cada dois dias; os outros vêm do rank (`rank:` em `game/kits.yml`). `instant-price` vende o kit sem espera. `maps:` do kit diz onde pegar: coloque seus mapas.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Kits em uma janela" width="800"></a><br><sub>Kits em uma janela</sub></p>

<a id="stickers"></a>
### Stickers

Um sticker é uma palavra depois do nick: "Steve Dragão". Compra-se o pacote uma vez e usa-se qualquer sticker dele. A cor é a raridade. Para aparecer no chat e no TAB, [insira o placeholder](#tab-cmi-lp). Dar um pacote:

```
/stickers give Steve heroes
/stickers give Steve all
```

**Suas figurinhas com o mouse (1.6.0).** `/ibe editor` → página 2 → "Figurinhas".

1. "Novo pacote" → escreva um nome. É a sua categoria, com cor, ícone, preço e moeda próprios.
2. Abra o pacote → "Figurinhas deste pacote" → "Adicionar figurinha" → escreva uma palavra → escolha uma das 16 cores ou a sua.
3. Um clique na sua figurinha muda o texto e a cor, Shift+clique direito apaga. Dá para colocar as suas também nos pacotes prontos.

Os pacotes e figurinhas do plugin não podem ser apagados, mas um pacote pode ser desligado. Os jogadores não veem um pacote vazio. Todos veem suas figurinhas como você as escreveu, sem tradução.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="Minhas vantagens, adesivos e como ficam no chat" width="800"></a><br><sub>Minhas vantagens, adesivos e como ficam no chat</sub></p>

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#stickers).

<a id="sawmill"></a>
### Mina e serraria

**Mina de uma mistura pronta**

1. `/ibmine wand` dá [o machado dourado do plugin](#golden-axe) (um comum não serve). Botão esquerdo: primeiro canto; direito: segundo.
2. `/ibmine create mine1 rich` enche o local. Ela se renova a cada 15 minutos e sobe quem estiver dentro.
3. A cada 250 blocos há um bônus que cresce com o nível. Sua mistura: `mine-presets` em `game/zones.yml`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Mistura | Conteúdo |
|---|---|
| `starter` | para iniciantes: pedra, carvão, cobre, ferro, um pouco de lápis |
| `rich` | ardósia profunda, minérios e raros blocos de ouro, esmeralda e diamante |
| `nether` | netherrack, quartzo, ouro, raros detritos ancestrais |
| `gems` | ametista, lápis, redstone, diamantes, esmeraldas: boa para um rank |

**Uma serraria**

1. Coloque árvores: comuns, grandes ou suas. As folhas são só enfeite.
2. Selecione o local com o mesmo machado dourado, com folga acima das folhas mais altas.
3. `/ibmine create forest1 forest`: o plugin acha as árvores e diz quantas são. Mudou as árvores: `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

Uma árvore cai com cinco golpes e cresce na hora. Só o jogador vê, o mundo não muda, então nada se perde nem com queda do servidor. Não caem troncos, vem dinheiro; cada 12ª árvore paga bônus. Não há espera; se quiser: `forest.tree-rest-seconds` em `game/zones.yml` (por exemplo, 20). Nada mais lá dentro quebra; o admin edita no criativo.

**O painel lateral**

`board.mode: own` (padrão): nosso plugin desenha. O TAB esconde o dele enquanto o jogador está dentro e depois devolve. Nada a configurar.

`board.mode: placeholders`: o TAB desenha. Ponha este painel ACIMA do normal, o TAB mostra o primeiro que serve; para a mina, o mesmo com `=mine`:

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

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="A mina e a serraria: painel, golpes na árvore, pagamento" width="800"></a><br><sub>A mina e a serraria: painel, golpes na árvore, pagamento</sub></p>

<a id="buyer"></a>
### Comprador

`/buyer` abre o comprador. "Colocar os itens" é uma janela como um baú: passe os itens para qualquer espaço, o botão verde mostra a soma e quantos não aceita. Aperte e o dinheiro cai. O que não vendeu volta: ao fechar, morrer, sair ou parar o servidor.

Preços e limite diário são os de `/sell`: `shops/prices.yml` e `sell.daily-limit` em `shops/sell.yml`. Botão esquerdo na categoria: lista de preços; direito: aumentar preços, +3 % por nível, até 10, separado por mapa.

`upgrades.owner: clan` torna a melhoria comum ao clã todo. Não aumente muito a porcentagem: a loja vende cinco vezes mais caro e os boosters somam.

A venda automática pega a cada 15 segundos o loot das categorias escolhidas. A barra rápida e itens com nome ou encantados não são tocados. Precisa do extra `auto-sell` e só funciona nos mapas de `auto-sell.maps` (por padrão Sobrevivência).

**Como o jogador liga a venda automática.** `/buyer` → "Venda automática" (ou direto `/buyer auto`) → clicar nas categorias. Cada uma é ligada separadamente: com minérios ligados, eles são vendidos sozinhos, e a madeira e os peixes ficam no inventário. As ligadas brilham; outro clique desliga. Cada jogador tem sua escolha, que fica salva.

Blocos de construção e "outros" não são vendidos sozinhos, para ninguém perder material por engano. Atingido o limite diário, a venda espera o dia seguinte. **Ajustes em `shops/buyer.yml`:**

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

**Um aldeão perto da mina ou da serraria.** Fique no lugar e digite o primeiro comando. Um clique abre logo a janela de venda: arraste itens e o preço é recalculado. O botão verde vende o que está na janela; o de esmeralda, "Vender tudo do inventário", tudo o que tem preço, mesmo sem colocar nada. Itens encantados ou com nome próprio não são tocados.

Quer o menu completo com categorias e níveis, como `/buyer`? O segundo comando. Voltar à janela: o terceiro.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="O comprador: categorias, melhorias, janela de venda" width="800"></a><br><sub>O comprador: categorias, melhorias, janela de venda</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Aldeões prontos: comprador, barman, mestre de obras e almoxarife" width="800"></a><br><sub>Aldeões prontos: comprador, barman, mestre de obras e almoxarife</sub></p>

<a id="personal-storage"></a>
### Depósito pessoal

`/storage` é um baú pessoal que está sempre com o jogador: 45 espaços por página, próprio em cada mapa. Mais páginas são compradas na janela. Os itens ficam no banco do plugin e sobrevivem à morte. Preços em `pages`:

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # a primeira página é grátis
  - {price: 5000}                     # a segunda por moedas
  - {price: 120, currency: rubies}    # a terceira por rubis
```

Nunca apague a linha de uma página comprada: os jogadores não verão os itens até ela voltar (os itens continuam). `gift-pages` dá páginas aos ranks. `clear-on-wipe: true` esvazia os depósitos do mapa no wipe.

**Onde não funciona.** `disabled-maps: [hub, lobby, spawn, anarchy]`: por padrão não há depósito no hub nem na Anarquia — lá o loot é arriscado nas raides, não escondido em segurança. Quer na Anarquia? Tire `anarchy` e use `/ibe reload`.

> [!TIP]
> **Recomendamos proibir shulkers.** Por padrão dá para guardar tudo, inclusive shulkers com o conteúdo. Uma página tem 45 espaços, mas com shulkers cabem 45 × 27 = 1215 pilhas, e quase ninguém precisa comprar mais páginas. Abra `plugins/IBEconomy/shops/storage.yml`, ache perto do fim a linha `blocked: []` e **substitua-a** (não adicione outra):
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Depois `/ibe reload`. Os shulkers que já estão dentro não somem: dá para tirar, mas não recolocar. `*` significa quaisquer letras, então vale para todas as cores; outros itens entram na mesma lista com vírgulas, por exemplo `"SPAWNER"`. Se o servidor tem wipes, coloque também `clear-on-wipe: true` no mesmo arquivo, senão os itens passam para a nova temporada.

<a id="smith"></a>
### Ferreiro

`/smith` conserta o item na mão ou tudo e encanta: clique, um nível; Shift + clique, o máximo. O conserto depende do material e do desgaste, o encantamento do nível. Preços em `shops/smith.yml`; `0`: não se vende. Desconto do rank: `smith-discount` em `game/ranks.yml`.

Desde a 1.5.5 o botão do ferreiro está nos menus da Anarquia e da Sobrevivência. Também dá para colocar um aldeão: `/ibtrader create smith1 enchanter-smith`. Não confunda com o modelo `blacksmith`: esse é um comerciante comum de ferramentas e armaduras.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="O ferreiro: consertar um item, consertar tudo, encantamentos" width="480"><br><sub>O ferreiro: consertar um item, consertar tudo, encantamentos</sub></p>

<a id="drinks"></a>
### Bebidas

`/drinks`: o jogador paga e recebe o efeito na hora. Nenhum item vai ao inventário, então não há o que copiar ou revender. Repetir soma tempo, no máximo três porções. Bebida própria: copie um bloco em `shops/drinks.yml`, linha `"efeito;nível;segundos"`. Os vapes estão no arquivo, mas desligados (`vapes: enabled: false`); com crianças no servidor, deixe assim.

Vapes (1.6.0): ligue «Vapes à venda» em `/ibe editor` → página 2 → «Bebidas» → Vapes, e o `/shop` do Survival ganha a categoria «Vapes» com cinco tipos: menta (velocidade), manga (salto, visão noturna), frutas vermelhas (pressa), gelo (resistência ao fogo, respiração aquática), cereja (regeneração, resistência). Clique direito é uma tragada, 20 em cada um (`puffs`). Efeitos, nomes e tragadas mudam ali; os preços, em `/ibe editor` → página 2 → «Lojas dos mapas». `in-drinks: true` mostra também em `/drinks`.

> [!IMPORTANT]
> **Os vapes vêm desligados por padrão.** São só para servidores com público adulto (18+). Se crianças jogam no seu servidor, não os ligue.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Vapes: a categoria na loja do Sobrevivência, o interruptor e o menu /drinks. No início desligados" width="700"></a><br><sub>Vapes: a categoria na loja do Sobrevivência, o interruptor e o menu /drinks. No início desligados</sub></p>

<a id="announce"></a>
### Anúncios pagos

O jogador escreve o texto, vê como ficará e aperta "Enviar"; só então paga. Palavrões, links e endereços de servidores não passam. Um jogador a cada 10 minutos; entre dois anúncios, um minuto. Tudo em `shops/announce.yml`.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Janela de rankings

Dinheiro, ganhos, abates, tempo de jogo e clãs em uma janela. O relógio troca o período (hoje, semana, desde o wipe, total), o mapa troca o mapa; embaixo, o seu lugar e quanto falta para o próximo. Direto: `/tops kills week`. `skip-maps` esconde os hubs.

<a id="win-screen"></a>
### Tela de vitória

Um texto grande no meio da tela no idioma do jogador: prêmio de caixa, cassino, loteria, grande venda, recompensa diária, conquista, lugar no top. Cada caso é ajustado à parte: a partir de que valor, texto, cor, som, segundos e se também vai ao chat.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # só a partir de 1000
    title: "&a&lYOU WON"      # texto e cor próprios
    subtitle: "&e+%prize%"
    chat: false               # sem mensagem no chat
```

<a id="quest-npcs"></a>
### Aldeões com tarefas

O mineiro, o guarda-florestal, a fazendeira, o pescador e o caçador pedem itens todo dia, pagam e passam a confiar. São cinco níveis: o pagamento sobe, abrem pedidos melhores e cada nível traz um presente. Fique no lugar e coloque-os:

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

Funciona também sem aldeões: `/helpers`, `/helpers miner`, ação `helper:miner`. Pagamento = preço de `/sell` × `pay-factor` (1.6); não passe de 3, senão compensa comprar na loja. Itens com nome ou encantados não são aceitos. O seu: copie um bloco em `npcs`, `/ibtrader create petr villager` e `/ibtrader set petr action helper:seu_bloco`.

Os aldeões trabalham na Sobrevivência e na Anarquia, a confiança é separada em cada mapa. No hub ficam desligados (`disabled-maps: [hub, lobby, spawn]`), para o pagamento não ir ao saldo do hub. Bons lugares: o spawn do mapa ou ao lado da mina, junto com o comprador.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="Um aldeão de missões, bebidas com efeitos e o ferreiro" width="800"></a><br><sub>Um aldeão de missões, bebidas com efeitos e o ferreiro</sub></p>

<a id="clan-extras"></a>
### Clã: kit, regras e silêncio

- `/clan kit` — um kit por membro por dia em cada mapa; o nível do clã decide o conteúdo (`kit` em `clans/clans.yml`). Novato espera 24 horas. O que cada nível dá aparece em `/clan` → "Níveis do clã"; até o nível 2 o botão do kit fica cinza.
- `/clan rules <text>` — regras do clã, linhas separadas por `;`. O novato as vê na hora, `/clan rules` mostra de novo, `/clan rules -` remove.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — o jogador não pode escrever no chat do clã. Para quem pode expulsar; há também um botão na janela do membro.

<a id="sale-history"></a>
### Inventário inteiro e histórico de vendas

- `/ah sellinv <price>` — cada pilha vira um lote por esse preço. A barra rápida fica; com `all` no fim também é vendida. Vale também no mercado de rubis: `/dmarket sellinv 5`.
- `/ah sales` — os últimos 45 negócios: o quê, por quanto, para quem, em que mapa e quando. Também um botão em "Meus lotes".

<a id="editor-154"></a>
### O editor: comerciantes, kits, caixas

`/ibe editor` → **Todos os comerciantes**: todos os que você colocou, com o lugar. Abra o seu e clique em "Apagar o comerciante" com Shift: ele some com os itens. Mais rápido ainda: olhe para ele, Shift+clique direito. As lojas embutidas ficam em "Produtos dos comerciantes" e não podem ser apagadas.

**Os kits** têm os mesmos nomes de `/ibkit`; a linha cinza é o nome em `game/kits.yml`. Um kit embutido pode ser desligado, não apagado. "Preço: grátis" é uma vez por recarga; "Preço sem esperar" é quanto custa pegar antes.

**Quem pode pegar um kit.** O botão "Rank" é um grupo do LuckPerms: pegam os jogadores dele ou de um superior, sem outra permissão. "Permissão: -" é normal: é um extra para os seus kits. Todos os kits: `ibeconomy.kit.all`.

**Um kit como prêmio de caixa.** O kit inteiro, sem rank nem recarga. As caixas padrão já têm kits e novos ranks; a atualização os coloca em todos os servidores, o arquivo antigo: `backups/old-files/cases-templates.yml.before-1.5.4`; suas próprias caixas não mudam. Para adicionar:

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### O site nas dicas

Escreva o endereço uma vez e ele vira a primeira linha cinza de todas as descrições, uma linha do painel da mina e da serraria e o link "Recarregar" quando faltam rubis. Vazio: não aparece. Para esconder em um menu seu: `site: false` no arquivo.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI e LuckPerms: o que escrever e onde

É preciso ter o PlaceholderAPI. Faça uma cópia do arquivo antes de editar.

**TAB: rank antes do nick, sticker depois.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

O que é cada um: `%ibeco_prefix%` — o prefixo próprio do jogador (em `/ranks my`), `%ibeco_clan_tag_%` — a tag do clã, `%luckperms-prefix%` — o prefixo do rank no LuckPerms, `%rel_ibeco_sticker%` — o sticker no idioma de quem olha. O que o jogador não tem não aparece, sem espaço sobrando. Não ponha espaços entre eles: já estão dentro. Depois `/tab reload`. Resultado: `[Max] [WOLF] [Dragon] Steve`.

**A ordem na lista do TAB** é definida à parte, em `plugins/TAB/config.yml`. Um grupo que não está lá vai para o fim. Escreva seus grupos do mais alto ao mais baixo e depois `/tab reload`:

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**O chat do CMI.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` é para jogadores com a permissão `cmi.chatgroup.1`, `.2`, `.3`. Se esquecer, eles ficam sem prefixo e sticker no chat. Depois `/cmi reload`. `%rel_…%` não funciona no chat, só no TAB. Se outro plugin desenha o chat (o LPC, por exemplo), ponha os placeholders no formato dele, não no CMI.

**Verificação:** `/papi parse me %ibeco_prefix%` mostra seu prefixo próprio, `/papi parse me %luckperms_prefix%` — o do LuckPerms.

**Outra forma: o nome do rank no idioma de cada jogador.** `%rel_ibeco_rank_prefix%` no TAB e `%ibeco_rank_prefix%` no chat mostram o prefixo próprio e, sem ele, o nome traduzido do rank (sem colchetes). Nesse caso não dê prefixo do LuckPerms aos dez grupos, senão o rank aparece duas vezes: `Dragão[Dragon]`.

**LuckPerms: os dez ranks, prontos para colar no console.**

No console, sem a barra. Os comandos (`/hat`, `/fly`, homes) são do CMI; no EssentialsX as permissões têm outros nomes (`essentials.hat`, `essentials.fly`), os grupos são iguais.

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

**O peso (`setweight`)** diz qual grupo está acima. Se o jogador tem vários grupos, aparece o prefixo do que tem maior peso. Sem peso, os grupos novos ficam no fim do `/lp editor`, abaixo de `default`. O número depois de `setprefix` é a prioridade do prefixo: use o mesmo do peso. A equipe fica acima dos ranks, por exemplo: builder 78, admin 80, owner 99.

| Grupo | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Peso | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

Os grupos já existem? Use só as linhas `setweight` e `setprefix`, e apague antes o prefixo antigo do grupo: dois prefixos se atrapalham. Se o chat mostrar as letras `&#ff2d55` em vez de cor, ele não conhece essas cores: escreva `&4`.

Dúvida sobre uma permissão da sua versão do CMI? No jogo: `/cmi checkperm hat`. Proteções, lotes, salário, trabalhos e descontos não precisam de comandos: o plugin lê de `game/ranks.yml` pelo grupo.

> [!WARNING]
> Permita `/fly` só na Sobrevivência, senão a Anarquia perde o sentido. No LuckPerms dá para liberar em um mundo: `/lp group premium permission set cmi.command.fly true world=survival`. `survival` é o nome da pasta do seu mundo, coloque o seu.

---

<a id="v154-lists"></a>
## 60. 1.5.4: todos os comandos, permissões, placeholders, ações e aldeões

**Comandos**

| | | |
|---|---|---|
| `/shop [category]` | loja deste mapa | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | ranks; seus extras; prefixo próprio | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | remover prefixo ou mensagem de entrada | `ibeconomy.ranks.admin` |
| `/ibkit` | janela de kits | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | stickers; tirar | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | dar um pacote | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | comprador, janela de venda, venda automática | `ibeconomy.buyer` |
| `/storage [page]` | depósito pessoal | `ibeconomy.storage` |
| `/smith` | conserto e encantamentos | `ibeconomy.smith` |
| `/drinks` | bebidas com efeitos | `ibeconomy.drinks` |
| `/announce <text>` | anúncio pago | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | rankings | `ibeconomy.tops` |
| `/helpers [name]` | aldeões com tarefas | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | inventário inteiro; histórico | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | kit, regras, silêncio | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | dar uma ferramenta 3×3 | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | mina ou serraria pronta; procurar árvores de novo | `ibeconomy.mine.admin` |

**Outras permissões**

| | |
|---|---|
| `ibeconomy.kit.all` | todos os kits de rank sem o rank |
| `ibeconomy.announce.color` | cores nos anúncios |
| `ibeconomy.announce.bypass` | anúncios sem espera |
| `ibeconomy.rank.<flag>` | um extra sem rank, por exemplo `ibeconomy.rank.trail` |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | rank: idioma do servidor (chat), do jogador, de quem olha (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | id; estrelas |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | prefixo próprio ou vazio; prefixo, senão o rank |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | o sticker; vazio se não houver |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` ou vazio; nome do local |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | nível, barra, porcentagem, XP e quanto falta |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | renda desta visita, de hoje, até o bônus (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | mina: quando renova, quantos % restam |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | níveis do jogador, em qualquer lugar |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | progresso do nível, árvores cortadas e dinheiro ganho; para mina `zone_mine_…`, blocos minerados. Em qualquer lugar |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | vendido hoje, limite, se a venda automática está ligada |
| `%ibeco_buyer_level_<category>%` | nível de uma categoria: ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | páginas do jogador neste mapa; máximo |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | nível de confiança, pontos, pedidos de hoje: miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Caminho do novato |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | quantas transferências restam hoje, `∞` — sem limite; o preço comum |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | id da arena do jogador ou vazio; o nome dela |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | lutadores na arena dele; na arena com esse id, visto de qualquer lugar |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | nesta visita: abates, mortes, sequência, ganhos |
| `%ibeco_arena_combat%` (1.6.0) | linha “em luta” ou “pode sair” |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | lugar no top da semana, abates no total, líder e os abates dele |
| `%ibeco_arenakills_week%` (1.6.0) | abates próprios nas arenas: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | lugar no top da arena |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | mortes em duelos: `day`, `week`, `wipe`, `all`; lugar no top de duelos |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | se o jogador está em luta (`true`/`false`), quantos segundos, com quem |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | se o jogador está em duelo, rival, a vida dele, aposta, tempo |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | tipo de duelo e kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | duelos ganhos e perdidos |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | o que há agora e quando vem o próximo; igual com `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | competição: pontos, lugar, os três primeiros |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | chefe: nome, vida, vida total, seu dano |
| `%ibeco_boss_tier%` (1.6.2) | nível do chefe |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | os melhores em dano |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | entregador: metros até o destinatário, tempo, encomendas que restam hoje |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | trabalhos do jogador, permitidos, soma dos níveis, trabalhadores no servidor |
| `%ibeco_site%` | endereço de `server-site` |

**Ações para botões, hologramas e aldeões**

Em um arquivo de menu: `[action] buyer`. Holograma-botão e clique em qualquer holograma:

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Aldeões prontos**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Caminho do novato: `/path` (1.5.7)

Um jogador novo entra e não sabe o que fazer. O plugin o guia: no chat aparecem um passo, uma dica e o botão **[Abrir]**. Fez: prêmio e o próximo passo. No fim, um grande prêmio.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path: o caminho do novato" width="480"></a><br><sub>/path: o caminho do novato</sub></p>

**Quem vê.** Só quem entrou no servidor pela primeira vez, e uma única vez. Os antigos não veem nada, nem depois de um wipe. Não é preciso ligar para cada um: entrou alguém novo, o caminho começa sozinho.

| Servidor | No começo |
|---|---|
| Instalou a 1.5.7 como primeira versão | Ligado |
| Atualizou de uma versão anterior | Desligado: veja os passos e ligue você mesmo |

**Ligar e testar**

1. `/ibe editor` → "Missões, trabalhos, prêmios" → "Caminho do novato" → "O caminho".
2. "Testar você mesmo" ou o comando `/path start`: você vira novato e vê tudo com os olhos dele. Terminou: `/path stop`.
3. Dar a um jogador antigo: `/path start <nome>`.

**Onde funciona.** Anarquia e Sobrevivência têm passos diferentes e cada mapa guarda o seu progresso. No hub não há passos: lá o novato lê para quais mapas ir e recebe botões.

**Anarquia**

| | Passo | Dica | Prêmio |
|---|---|---|---|
| 1 | Abra o menu | Está tudo lá: dinheiro, loja, trabalhos, proteções. Clique direito com o relógio do slot 9 ou o botão abaixo. | 100 |
| 2 | Pegue um kit | Armadura, ferramentas e comida de graça. Os kits grátis estão marcados na janela. | 100 |
| 3 | Minere minério: 15 | Cada minério dá dinheiro na hora. Procure a mina ou cave para baixo. | 200 |
| 4 | Ganhe vendendo: 300 | Segure um item e digite /sell, ou coloque tudo na janela de venda. | 200 |
| 5 | Coloque sua primeira proteção | Compre um bloco de proteção, vá onde ficará sua casa e coloque-o. Ninguém quebra nada dentro enquanto o bloco estiver de pé. | 200 + uma chave de caixa |
| 6 | Abra uma caixa | Pela proteção você ganhou uma chave. Use-a: pode sair qualquer coisa! | 150 |
| 7 | Mate mobs: 15 | Cada mob hostil paga. O mais fácil é à noite, com a armadura do kit. | 250 |
| 8 | Entre em um clã ou crie o seu | Juntos é mais fácil: base, cofre e guerras. A lista de clãs está na janela. | 300 |
| 9 | Coloque algo no leilão | Segure um item e digite /ah sell e um preço. Jogadores pagam mais que a loja! | 250 |
| | **O grande prêmio** | | **2500 + uma chave de caixa** |

**Sobrevivência**

| | Passo | Dica | Prêmio |
|---|---|---|---|
| 1 | Abra o menu | Está tudo lá: dinheiro, loja, trabalhos, proteções. Clique direito com o relógio do slot 9 ou o botão abaixo. | 100 |
| 2 | Arranje um trabalho | O minerador ganha por minério, o fazendeiro pela colheita, o caçador por mobs. Quanto maior o nível, maior o salário. | 200 |
| 3 | Corte árvores na serraria: 5 | Bata no tronco com um machado algumas vezes: a árvore cai e você recebe. As árvores crescem de novo. | 200 |
| 4 | Ganhe vendendo: 500 | Segure um item e digite /sell, ou coloque tudo na janela de venda. | 200 |
| 5 | Compre algo na loja | Blocos, comida, ferramentas, por categoria. Clique em um item e escolha quantos. | 150 |
| 6 | Coloque sua primeira proteção | Compre um bloco de proteção e coloque-o onde ficará sua casa. É para sempre: ninguém quebra nem pega nada dentro. | 200 + uma chave de caixa |
| 7 | Pegue o prêmio diário | Entre todo dia: quanto maior a sequência, maior o prêmio. | 100 |
| 8 | Ajude um aldeão | Traga o que o aldeão pede: ele paga e passa a confiar em você. Mais confiança, melhor pagamento. | 250 |
| 9 | Coloque dinheiro no banco | O dinheiro no banco cresce sozinho e não se perde ao morrer. | 200 |
| 10 | Coloque algo no leilão | Segure um item e digite /ah sell e um preço. Jogadores pagam mais que a loja! | 250 |
| | **O grande prêmio** | | **2500 + uma chave de caixa** |

**Mudar os passos.** "Caminho do novato" → o mapa. Os passos vão de cima para baixo: Shift+clique sobe um passo, Shift+clique direito exclui, "Adicionar" adiciona. Na ficha do passo: "Nome", "Dica", "O que fazer", "Quantos", "O que abre" e o prêmio. "Ajustes gerais": o grande prêmio, os mapas e para onde leva o botão "Ir para este mapa". "Um caminho para outro mapa" cria um caminho para qualquer outro mapa.

**O que pode ser um passo** (e uma missão em `/quests`)

| Tipo | O que fazer |
|---|---|
| `sell-money` | Ganhar vendendo |
| `sell-items` | Vender itens |
| `mine` | Minerar minério |
| `kill` | Matar mobs |
| `chop` | Cortar na serraria |
| `auction-lot` | Colocar um lote no leilão |
| `auction-sell` | Vender no leilão |
| `auction-buy` | Comprar no leilão |
| `case-open` | Abrir uma caixa |
| `casino-play` | Jogar no cassino |
| `daily` | Pegar o prêmio diário |
| `helper` | Pedido de um aldeão |
| `job-join` | Arranjar um trabalho |
| `clan-join` | Entrar ou criar um clã |
| `privat-place` | Colocar uma proteção |
| `shop-buy` | Comprar na loja ou do mercador |
| `kit` | Pegar um kit |
| `menu` | Abrir o menu |
| `bank` | Depositar no banco |
| `pay` | Enviar dinheiro a um jogador |
| `order` | Fazer uma encomenda |
| `realty` | Comprar ou alugar uma casa |
| `map-visit` | Visitar um mapa |

- Se a função do passo está desligada (sem leilão, sem serraria, sem WorldGuard), ele é pulado sozinho.
- O que o novato fez antes da hora conta na hora em que chega a vez.
- Um passo pode ser pulado: `/path` → Shift+clique direito. Aí não há prêmio por ele nem o grande prêmio no fim. Para proibir: `allow-skip: false`.
- "Lembrar a cada": o passo atual é repetido no chat; 0, nunca.
- Placeholders para TAB e scoreboard: `%ibeco_path%` é o passo atual, `%ibeco_path_step%` é `3/9`. Vazios para quem não faz o caminho.
- **O botão "Ir para este mapa"** (1.5.8) leva o novato ao mapa deste caminho. Não precisa ajustar nada: o lugar vem dos mapas escolhidos para o caminho, seja qual for o nome deles.
  - Se o grupo desse mapa tem um hub ou lobby (`hub`, `lobby` ou `spawn` no nome do mundo), o jogador chega lá. Se não, ao mundo normal do mapa: `anarchy: [Anarchy, Anarchy_Hub]` leva a `Anarchy_Hub`, `survival: [survival1, survival1_nether]` a `survival1`.
  - Do hub geral é na hora. De outro mapa é preciso ficar parado 5 segundos, para ninguém fugir de uma luta assim.
  - Outro lugar? O caminho → "Ajustes gerais" → **Botão "Ir para este mapa"** → escolha um mundo da lista. "Sozinho" volta ao que era. Se os mapas estão em outro servidor da rede, abre o menu do hub, com o botão desse mapa.
- O mesmo no arquivo `game/newbie-path.yml`. Comando `/path`, permissão `ibeconomy.path` (todos têm).

<a id="item-transfer"></a>
## 62. Transferir itens entre Anarquias: `/moveitems` (1.5.8)

O servidor tem várias Anarquias e um jogador quer ir para outra com as suas coisas. Ele vai ao aldeão "Transferência de itens", escolhe uma Anarquia, põe os itens numa janela e paga rubis. Os itens saem do inventário e esperam na outra Anarquia em `/ibmail`. Um só preço pela transferência inteira: uma espada ou 45 pilhas custam o mesmo.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Transferência de itens: o aldeão, a janela com itens e preço, a escolha da Anarquia" width="700"></a><br><sub>Transferência de itens: o aldeão, a janela com itens e preço, a escolha da Anarquia</sub></p>

Funciona num servidor com vários mapas e numa rede de servidores. Os inventários do Multiverse-Inventories e de plugins parecidos não são tocados.

**O que o jogador faz**

1. Vai à Anarquia onde estão os itens. Clica no aldeão ou digita `/moveitems`.
2. Vê todas as outras Anarquias: o preço e quantos jogadores estão lá agora. Clica na que quer.
3. Põe os itens nos espaços de cima ou aperta "Colocar tudo": entra tudo o que é permitido, a armadura vestida fica.
4. Se quiser, aperta "Levar dinheiro": 25%, 50%, 75% ou todo o dinheiro deste mapa. Não custa mais rubis.
5. Aperta o botão verde "Transferir" e mais uma vez: "Tem certeza?". Só agora os rubis são cobrados.
6. Vai a essa Anarquia. No chat aparece o botão **[Abrir o correio]**: um clique e depois pegar tudo. O botão "Seus itens estão aqui" na janela `/moveitems` e o comando `/ibmail` abrem o mesmo.

Desistiu antes de pagar — fechou a janela, saiu do servidor, morreu, se teleportou — os itens voltam (depois da morte caem com os outros).

**Como configurar: um servidor, várias Anarquias**

1. Uma Anarquia é uma linha em `world-groups` no `config.yml`, junto com o seu hub: `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. Os nomes podem ser quaisquer. [Como fazer várias Anarquias](#several-anarchies).
2. Vá à primeira Anarquia ou ao hub dela e fique onde o aldeão deve estar. `/ibe editor` → "Transferência de itens" → "Colocar o aldeão" com Shift+clique esquerdo. Este mapa entra sozinho na lista.
3. "Adicionar mapa" → escolha os outros mapas, um a um ou "Adicionar todas as Anarquias". Eles vêm de `world-groups`, não é preciso digitar nada. Nem confirmar: já dá para transferir entre todos os mapas da lista, ida e volta.
4. Coloque um aldeão também nos outros mapas, ou deixe os jogadores digitarem `/moveitems` lá. Depois aperte "Abrir como jogador" e veja a janela.

**Quem decide é a lista, não os nomes.** Um mapa fora da lista não recebe nada. Por isso, o Survival simplesmente não se adiciona. O hub e a sua Anarquia são um grupo, ou seja, uma linha da lista: o jogador envia os itens do hub de uma Anarquia e os pega com `/ibmail` no próprio hub da outra.

<a id="item-transfer-example"></a>
### Exemplo: 4 Anarquias do começo ao fim

Digamos que você tem 4 Anarquias iguais. Cada uma tem o seu hub, e do hub o jogador é teleportado para o mapa. Use os nomes dos seus mundos, estes são só um exemplo.

**Passo 1. Grupos de mapas.** Arquivo `plugins/IBEconomy/config.yml`, seção `world-groups`. Uma Anarquia é uma linha: à esquerda o nome do grupo; entre colchetes o hub, o próprio mapa, o Nether e o End.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Passo 2. Nomes bonitos.** Seção `group-names` do mesmo arquivo. É assim que os jogadores verão as Anarquias nas janelas. Não precisa — pule.

```yaml
group-names:
  anarchy: "Anarquia"
  anarchy2: "Anarquia 2"
  anarchy3: "Anarquia 3"
  anarchy4: "Anarquia 4"
```

Salve o arquivo e digite `/ibe reload`.

**Passo 3. Um inventário para o hub e a sua Anarquia.** Se o Multiverse-Inventories separa os inventários, o hub e o mapa de uma Anarquia devem estar lá num só grupo (comando `/mvinv group`). Senão, o que for pego do correio no hub fica no hub. Não separa inventários — pule.

**Passo 4. O aldeão.** Vá ao hub da primeira Anarquia e fique onde ele deve estar. `/ibe editor` → "Transferência de itens" → Shift+clique esquerdo em "Colocar o aldeão". "Anarquia" aparece na lista na hora.

**Passo 5. As outras Anarquias.** Na mesma janela: "Adicionar mapa" → "Anarquia 2". Faça o mesmo com "Anarquia 3" e "Anarquia 4". Não adicione os hubs à parte: já estão dentro dos seus grupos.

**Passo 6. Aldeões nos outros hubs.** Vá aos hubs 2, 3 e 4 e coloque um em cada, como no passo 4.

**O que deve aparecer.** Quatro ícones na janela "Transferência de itens": Anarquia, Anarquia 2, Anarquia 3, Anarquia 4, e o botão de ligar diz "Funciona, mapas de destino: 4". No arquivo `game/item-transfer.yml` fica assim:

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

**Confira.** No hub da primeira Anarquia clique no aldeão → "Anarquia 2" → ponha um item → o botão verde duas vezes. Vá ao hub 2 e digite `/ibmail`: o item está lá. Mande de volta do mesmo jeito.

**Cinco Anarquias, dez, mais** — tudo igual: mais uma linha em `world-groups`, `/ibe reload`, "Adicionar mapa", um aldeão no hub novo.

**Anarquias em servidores diferentes.** Os mundos podem ter os mesmos nomes, mas o nome do grupo à esquerda deve ser diferente em cada servidor: `anarchy: [Anarchy_Hub, Anarchy]` no primeiro, `anarchy2: [Anarchy_Hub, Anarchy]` no segundo. Depois veja "Rede de servidores" abaixo.

**Abriu uma Anarquia nova**

`/ibe editor` → "Transferência de itens" → "Adicionar mapa" → a nova. É só isso: todos a veem na janela, com o preço comum de 50 rubis. Se quiser, dê a ela preço, nome e ícone próprios e coloque lá um aldeão. Pode haver quantas Anarquias quiser, dez ou mais.

**Os botões de um mapa**

Clique num mapa da lista para abrir a ficha dele.

| Botão | O que faz |
|---|---|
| Preço de uma transferência para cá | Clique +5, clique direito −5, Shift+clique — digitar um número. 0 — grátis. Sem mexer — vale o preço comum |
| Aberto para transferências | Desligado — nada pode ser trazido para cá, mas dá para levar itens daqui. Assim se faz a transferência num só sentido: da Anarquia 1 para a 2, sem volta |
| Nome | Como o mapa se chama na janela: `&c&lAnarquia 2`. Vazio — o nome do `config.yml` |
| Ícone | Clique em qualquer item do seu inventário, embaixo |
| Dia da abertura | Só é preciso para "Mapa novo fechado, dias" |
| Excluir | Shift+clique. O relógio (desfazer) traz de volta |

Na lista: Shift+clique — um lugar antes, Shift+clique direito — excluir.

**Ajustes gerais**

`/ibe editor` → "Transferência de itens" → "Ajustes gerais". O mesmo está no arquivo `game/item-transfer.yml`.

| Ajuste | No início | O que significa |
|---|---|---|
| `price` | `50` | preço de uma transferência para mapas sem preço próprio |
| `currency` | vazio | vazio — a moeda de doação (rubis); ou o nome de outra, por exemplo `dollars` |
| `per-day` | `3` | quantas transferências por dia um jogador tem, 0 — sem limite |
| `new-map-days` | `0` | uma Anarquia nova fica fechada para transferências tantos dias após a abertura, para os ricos não a dominarem. 0 — aberta na hora |
| `combat-seconds` | `15` | depois de um combate com um jogador, sem transferências por tantos segundos |
| `slots` | `45` | quantas pilhas cabem numa transferência, 1–45 |
| `money.enabled` | `true` | o botão "Levar dinheiro" |
| `money.fee-percent` | `0` | taxa sobre o dinheiro, % |
| `money.max` | `0` | não mais do que isto por transferência, 0 — sem limite |
| `blocked` | shulkers, baús, barris, trouxas | o que não pode ser transferido; `*` — quaisquer letras: `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — os blocos de proteção podem ser transferidos. No início não: no mapa novo eles são feitos ou comprados de novo. Blocos comuns de ferro, ouro e diamante não contam como proteção e são transferidos |

Nunca são transferidos, seja qual for o ajuste: cédulas e moedas, o item do menu e tudo o que tenha itens dentro. As proteções já colocadas ficam sempre no seu mapa.

**Exemplo do arquivo**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # preço comum
  anarchy2:
    price: 80                 # preço próprio
    name: "&c&lAnarquia 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # para new-map-days
```

Editou à mão — `/ibe reload`.

**Rede de servidores (BungeeCord, Velocity)**

1. A rede já deve funcionar: um banco MySQL e `network.enabled: true` em cada servidor. [Como ligar os servidores](NETWORK.pt.md).
2. No primeiro servidor preencha a lista no editor. A Anarquia de outro servidor não está entre os mapas prontos: aperte "Escrever o nome" e digite o grupo dela em `world-groups` daquele servidor, por exemplo `anarchy2`.
3. Copie `game/item-transfer.yml` para todos os servidores e digite lá `/ibe reload`: a lista e os preços devem ser iguais em todos.
4. Coloque um aldeão em cada servidor.

O jogador transfere os itens, vai para o outro servidor como sempre e os pega lá com `/ibmail`. O limite diário é comum a toda a rede. Um item é entregue por um só servidor, por isso não dá para duplicar.

**Comandos, permissões, placeholders**

| O quê | Para quê |
|---|---|
| `/moveitems` · `/itemmove` | abrir a lista de Anarquias |
| `/moveitems anarchy2` | abrir direto a janela dessa Anarquia |
| `/ibtrader create mover item-mover` | colocar o aldeão por comando |
| `/ibholo create move1 button moveitems` | um botão de holograma |
| `[action] moveitems` | um botão no seu menu |
| `ibeconomy.moveitems` | pode transferir itens, todos têm |
| `ibeconomy.moveitems.unlimited` | sem limite diário, ninguém tem |
| `%ibeco_moveitems_left%` | quantas transferências restam hoje, `∞` — sem limite |
| `%ibeco_moveitems_price%` | o preço comum |

**Se algo estiver errado**

| O que aparece | Por quê |
|---|---|
| "Daqui ainda não há para onde transferir itens" | Não há outro mapa na lista. Adicione um |
| "Itens só podem ser transferidos destes mapas" | O mapa não está na lista e não tem aldeão, por exemplo o hub comum ou o Survival |
| Mensagem de que este item não pode ser transferido | Um shulker, um baú ou outra coisa de `blocked` |
| "Acabaram as transferências de hoje" | O limite diário. Recomeça à meia-noite |
| Depois da transferência os itens não estão no inventário | Estão em `/ibmail`, e só na Anarquia de destino. Esperam o tempo que for preciso |
| Você digita `/mail` e abre o correio de outro plugin | CMI e EssentialsX têm o mesmo comando. Clique em **[Abrir o correio]** no chat ou digite `/ibmail`: é sempre o correio do IB Economy |
| Como desligar | `/ibe editor` → "Transferência de itens" → o primeiro botão, ou `enabled: false` |

---

<a id="v160"></a>
## 63. Novo na 1.6.0: por onde começar

Esta versão traz arenas PvP e arenas de duelo, modo combate (no lugar do DeluxeCombat), airdrop, mercador secreto, competições, chefe, entregador, cópia de segurança completa e uma segunda página do editor. Tudo se faz com o mouse, não é preciso escrever nada em arquivos.

Depois da atualização, nada novo liga sozinho: primeiro marque os mapas. Os menus dos seus jogadores também ficam como estavam, os botões novos você mesmo adiciona.

**Atualizando da 1.5.8?** Pare o servidor, troque o jar e inicie. O plugin faz o resto:

- dinheiro, hologramas, aldeões, caixas, menus e suas configurações ficam. O `config.yml` antigo é guardado em `backups/config`;
- nada novo começa sozinho: marque os mapas primeiro;
- alguns preços do `/shop` mudam: maçã dourada encantada 90 → 20 rubis, 16 maçãs douradas 60 → 20 rubis, e na Anarquia maçãs, TNT e cargas de vento ficam um pouco mais baratas. Se você definiu o seu preço, ele fica;
- os itens de combate da Anarquia têm dois preços: clique esquerdo — dólares, direito — rubis (ou o contrário). Os dois mudam em "Lojas dos mapas"; para tirar o segundo, coloque 0;
- o botão "Arena PvP" dos menus da Anarquia e do Survival abre a arena do plugin. Enquanto não há arena, ele executa `/warp pvp`, como antes. Se também não existir esse comando, o jogador lê que o PvP ainda não está configurado.

| O que há de novo | | |
|---|---|---|
| **[Arenas PvP](#pvp-arena)** | `/arena` | arena redonda ou retangular, cerca invisível, regras próprias, prêmio por abate, placar e top |
| **[Duelos com aposta](#duels)** | `/duel` | um jogador desafia outro, o vencedor leva o prêmio |
| **[Modo combate](#combat-mode)** | `/pvpmode` | depois de um golpe não dá para fugir com comando; quem sai do jogo morre |
| **[Airdrop](#airdrop)** | `/mapevents` | uma caixa com itens cai do céu, as coordenadas ficam no chat |
| **[Mercador secreto](#secret-trader)** | `/mapevents` | vem por pouco tempo com itens raros |
| **[Competições](#contests)** | `/contest` | quem pesca, minera ou corta mais |
| **[Chefe](#boss)** | `/mapevents` | todos batem juntos, o prêmio é dividido pelo dano |
| **[Entregador](#courier)** | `/courier` | levar uma encomenda por dinheiro |
| **[Bússola](#event-compass)** | `/ibe editor` | uma seta para o airdrop, o comerciante secreto e o destinatário da encomenda; ligada separadamente. Os admins recebem um botão de teleporte |
| **[Itens de combate](#battle-items)** | `/battleitems` | a lista de itens de combate e suas receitas |
| **[Baú da morte](#death-chest)** | `/mapevents` | pelo horário numa arena PvP, quem chega primeiro leva |
| **[Lojas dos mapas com o mouse](#server-shop)** | `/ibe editor` | categorias, produtos, preços e moedas do `/shop` de cada mapa |
| **[Suas próprias figurinhas](#stickers)** | `/ibe editor` | pacotes próprios, palavras próprias e 16 cores |
| **[Armadilha: um cubo de obsidiana](#trap)** | `/trap` | a receita e como usar a armadilha |
| **[Cópia de segurança completa](#full-backup)** | `/ibe backup` | todo o banco de dados e todos os arquivos em um só pacote |
| **[Editor, página 2](#editor-page-2)** | `/ibe editor` | passe, eventos, conquistas, clãs, cassino e tudo que é novo |
| **[Prêmios para os três primeiros](#boss-prizes)** | `/ibe editor` | dinheiro, itens e comandos para os lugares 1–3: chefe e competições |
| **[Palavras em comandos](#command-words)** | `/ibe editor` | `%player%`, qualquer placeholder e exemplos prontos |
| **[Cada botão da página 2](EDITOR.pt.md)** | `/ibe editor` | o que faz, o valor inicial, a chave no arquivo |
| **[Cada comando](#every-command)** | — | outros nomes, subcomandos, permissões |

<a id="work-maps"></a>
### Primeiro marque os mapas

Cada função nova só funciona nos mapas que você escolheu. Nenhum mapa marcado: não funciona em lugar nenhum, mesmo com a função ligada.

1. Escreva `/ibe editor` e aperte embaixo “Próxima página”.
2. Clique na função, por exemplo “Airdrop”.
3. Aperte “Onde funciona”. Abre a lista de todos os mapas do seu servidor.
4. Clique nos mapas onde deve funcionar: os marcados ganham um sinal. Pronto, não precisa recarregar nada.

> [!IMPORTANT]
> Um mapa é um grupo de `world-groups` em `config.yml`. O mundo normal, o Nether e o End de uma Anarchy com o hub dela são um só mapa. Se faltar um mapa na lista, adicione-o lá primeiro.
>
> Ainda não há grupos de mapas (`world-groups: {}`, como logo após instalar)? Então a lista mostra os próprios mundos. Marque o seu mundo normal, por exemplo `world`: o Nether e o End dele vão junto.

O mesmo em um arquivo:

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**"Onde funciona" e "Em qual mundo (opcional)": a diferença**

| Botão | O que mostra | O que faz |
|---|---|---|
| "Onde funciona" | mapas | **liga** a função. Nenhum marcado — não funciona em lugar nenhum |
| "Em qual mundo (opcional)" | os mundos reais dos mapas marcados: hub, mundo normal, Nether, End | só diz em qual deles. Não liga nada |

O segundo botão existe no airdrop, no comerciante secreto, nos concursos e no entregador, e não é preciso mexer nele. Nada marcado — a caixa e o comerciante aparecem no mundo normal do mapa, não no hub. O plugin reconhece um hub pela palavra `hub`, `lobby` ou `spawn` no nome da pasta. O seu hub tem outro nome? Marque o mundo certo em "Em qual mundo (opcional)" e não haverá erro. Vários marcados — um aleatório a cada vez.

**Exemplo.** O mapa "Anarquia" tem os mundos `anarchy_lobby`, `anarchy` e `anarchy_nether`. Em "Onde funciona" você marca "Anarquia". O airdrop cai no mundo `anarchy`. Se quiser que caia também no Nether, marque `anarchy` e `anarchy_nether` em "Em qual mundo (opcional)".

<a id="editor-page-2"></a>
### Editor, página 2

O botão “Próxima página” fica embaixo em `/ibe editor`. Toda janela é igual: um clique no ícone muda o valor, o clique direito diminui um número, Shift + clique — escrever o seu. Errou? O relógio em cima devolve tudo.

Cada botão desta página, o que vem no início e onde fica no arquivo: **[a lista completa](EDITOR.pt.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="A página 2 do editor, as lojas dos mapas e as configurações do entregador" width="800"></a><br><sub>A página 2 do editor, as lojas dos mapas e as configurações do entregador</sub></p>

| Botão | O que se muda |
|---|---|
| Passe de temporada | níveis do passe de temporada: experiência, prêmios grátis e pagos |
| Eventos econômicos | dias e horas dos eventos, multiplicadores de dinheiro, descontos, mapas |
| Conquistas | metas e prêmios, dá para adicionar os seus |
| Stickers | adesivos no chat e na lista de jogadores: pacotes, preços, sinais próprios |
| Boosters | preço do impulso, quanto multiplica e por quantos minutos |
| Códigos promocionais | seus códigos: dinheiro, itens, quantas vezes pode usar |
| Anúncios pagos | preço e pausa dos anúncios pagos |
| Ferreiro | preços de conserto e encantamentos, o que não se vende |
| Bebidas | bebidas e vapes: efeitos, preço, tempo |
| Depósito pessoal | páginas do depósito e o preço delas |
| Cassino | apostas e imagens dos caça-níqueis |
| Clãs | preço de criação, dinheiro, cargos, níveis, experiência, tarefas, impulsos, guerras, bases |
| Lojas dos mapas | `/shop` de cada mapa: categorias, itens, preços, equipamento, livros, poções |
| Airdrop · Mercador secreto · Competições · Chefe · Entregador | eventos do mapa: horário, lugares, itens e prêmios. “Iniciar agora” começa na hora, “Parar” para |
| Arenas PvP e de duelos · Duelos com aposta · Modo de combate | machado dourado, nova arena, cerca, aldeões, apostas, regras do combate |
| Itens de combate | receitas, tempo, raio e efeitos, os mapas de todos os itens e da armadilha |
| Baú da morte | em quais arenas, horário, itens e chances |

Para ligar ou desligar uma novidade inteira: `/ibe editor` → “Funções: lig. / desl.”. Lá estão todas as funções do plugin, as novas também.

<a id="window-looks"></a>
### Visual próprio das janelas novas

Nas janelas da arena, dos duelos, dos eventos, do airdrop, do mercador secreto, da competição, do chefe e do entregador mudam-se o título e a cor dele, o vidro da borda (moldura), o vidro de dentro (preenchimento) e os textos no vidro.

Com o mouse: `/ibe editor` → “Menus” → a janela. Ou o botão “Aparência da janela” na ficha da função.

No arquivo é `game/windows.yml`. Um `title` vazio é o título pronto que cada jogador vê no idioma dele. Um título próprio é igual para todos.

---

<a id="pvp-arena"></a>
## 64. Arenas PvP: `/arena` (1.6.0)

Um lugar onde todos lutam contra todos. Em qualquer morte, por jogador, chefe, mobs ou queda, os itens caem e ficam com quem os pegar; os níveis ficam e a morte é paga. Ninguém entra nem sai por acaso.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="Uma arena PvP: a cerca invisível com cúpula, os aldeões de entrada e saída, o placar e o top" width="800"></a><br><sub>Uma arena PvP: a cerca invisível com cúpula, os aldeões de entrada e saída, o placar e o top</sub></p>

**O que o jogador vê**

1. Clica em um aldeão ou holograma, ou escreve `/arena`. A janela mostra todas as arenas do mapa: quantos lutadores há, o que acontece com os itens, o prêmio e os melhores.
2. Clica em uma arena e aparece em um lugar aleatório dentro. Nos primeiros 5 segundos ele está protegido: ninguém bate nele, e ele também não pode bater.
3. À direita aparece sozinho um placar: lutadores, abates, mortes, sequência, ganhos, lugar no top.
4. Morreu — aparece fora na hora. Se foi um jogador, os itens ficam na arena e qualquer um lá pode pegar. Pode entrar de novo.
5. Para sair, clica no aldeão da saída ou escreve `/arena leave` e sai na hora. A arena não expulsa ninguém. Durante a luta não dá para sair. Quem sai do jogo na luta morre.

Há dois tipos de arena. **Arena PvP** — todos contra todos, entrada livre. **Arena de duelo** — dentro só há dois, os outros não entram; serve para [`/duel`](#duels). As duas podem ser cercadas.

O botão "Arena PvP" no menu de um mapa abre a mesma janela que `/arena`. Se ainda não há arena, ele executa `/warp pvp`, se você tiver esse warp. Se não, o jogador vê que o PvP ainda não está configurado.

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#arenas).

<a id="arena-make"></a>
### Fazer uma arena em um minuto

1. Construa um lugar para lutar ou escolha um pronto. Fique lá.
2. `/ibe editor` → “Próxima página” → “Arenas PvP e de duelos” → “Pegar o machado dourado”. É o machado dourado do plugin, um machado dourado comum não serve.
3. Arena redonda: clique esquerdo no bloco do centro, clique direito em um bloco da borda. Retangular: dois cantos opostos.
4. Volte à mesma janela, aperte “Nova arena PvP” ou “Nova arena de duelos” e escolha a forma. O próprio plugin cria a região do WorldGuard e marca o mapa.
5. Abra a arena na lista e aperte “Cercar a arena”. O plugin põe blocos invisíveis na borda e em cima, só onde há ar; suas paredes não são tocadas. O mesmo botão tira a cerca.
6. “Colocar um aldeão” → “Aldeão: entrada”: fique do lado de fora, onde será a entrada, e clique. Depois “Aldeão: saída” — ele fica dentro, perto da borda.
7. Entre você mesmo e confira. O prêmio por abate se muda na ficha da arena.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="As arenas no editor: a lista, os botões de uma arena PvP e de uma arena de duelos" width="800"></a><br><sub>As arenas no editor: a lista, os botões de uma arena PvP e de uma arena de duelos</sub></p>

> [!TIP]
> Já existe uma região do WorldGuard com uma arena antiga? Marque o mesmo lugar com o machado e crie uma arena do plugin. A região dela tem prioridade 15 e vence a antiga. Se a antiga for maior, aumente “Prioridade da região WorldGuard” na ficha.

Altura: a arena pega tudo entre os dois blocos marcados e uma sobra em cima. Se os jogadores pulam mais alto, clique o segundo ponto mais acima.

O WorldGuard não é obrigatório: sem ele o próprio plugin protege os blocos da arena.

<a id="arena-settings"></a>
### Todos os botões da arena

Um clique na arena da lista abre a ficha dela. Dá para mudar a qualquer momento, mesmo com gente lutando.

| Botão | O que faz |
|---|---|
| Ir até lá · Mostrar a borda | leva você ao meio; mostra a borda com partículas por 15 segundos, só você vê |
| Cercar a arena | blocos invisíveis em volta e em cima, um segundo clique tira só esses |
| Teto da cerca · Altura da cúpula | o teto plano fica na altura das paredes. A cúpula começa no alto das paredes e sobe suavemente até o meio: paredes até 85, altura da cúpula 16 — 101 no meio. 0 — a altura é calculada sozinha. Uma cerca pronta se refaz sozinha em alguns segundos |
| Marcar de novo | pontos novos do machado dourado para uma arena pronta; tire antes a cerca antiga |
| Para onde sair | para onde o jogador vai ao sair ou morrer: onde você está ou de onde ele veio |
| Onde aparece | em um lugar aleatório ou nos pontos que você marcou |
| Proteção ao entrar, segundos | por quantos segundos quem chegou não pode apanhar; 0 — sem proteção |
| Itens ficam após a morte · Níveis ficam após a morte | `keep-items`: desligado, os itens ficam com quem matou; ligado, sempre ficam com o dono; `keep-levels`: o mesmo para os níveis |
| Preço de entrada | 0 — grátis; o dinheiro vai para o tesouro |
| O que é permitido | pérolas, maçãs, poções, bebidas, totens, escudos, arcos, cristais, tridentes, maças, varas de pesca. Fruta do coro, élitros e voo são proibidos no começo |
| Outros itens proibidos | qualquer item, por exemplo `NETHERITE_*` ou `FIREWORK_ROCKET` |
| Comandos proibidos na arena | não funcionam na arena nem sem luta: casa (`sethome`), chamar amigos (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, conserto. A lista pode mudar; `sethome` fecha também `/cmi sethome`. Nas configurações comuns das arenas |
| Só pela entrada | ninguém entra a pé, só pela entrada |
| `reward` | prêmio por abate: dinheiro, outra moeda, itens, comandos |
| Mesma vítima conta, vezes ao dia · Contar jogadores do mesmo IP | proteção contra trapaça: a mesma vítima conta 10 vezes por dia, jogadores do mesmo endereço não contam |

<a id="arena-help"></a>
**Se algo estiver errado**

| O que se vê | O que fazer |
|---|---|
| Não dá para ver se há cerca | Abra a arena → **Mostrar a borda**. Ou use `/gamemode creative`, pegue uma barreira (`/minecraft:give @s barrier`) na mão principal e chegue perto: os blocos invisíveis vão aparecer |
| Os jogadores saem por cima | Clique em **Cercar a arena**. Ali também está o botão **Teto da cerca**: plano ou cúpula. A arena é baixa demais? Marque de novo com o segundo ponto mais alto |
| Os jogadores não conseguem se bater | Nos primeiros 5 segundos após entrar há proteção. Enquanto o chefe está vivo, todos lutam só com ele: `no-pvp: true` nas configurações comuns do chefe |
| O chefe ou o baú da morte não vem | Eles só aparecem em arenas PvP, não em arenas de duelo. Veja quais arenas estão marcadas e a dificuldade do mundo: no pacífico não há mobs |

<a id="arena-board"></a>
### O placar da arena e o TAB

O placar aparece quando o jogador entra e some quando sai: o anterior volta sozinho. Se você tem o TAB, ele cede o lugar ao nosso nesse tempo. Não precisa configurar nada.

As linhas, o título e um visual separado para o duelo mudam em “Arenas PvP e de duelos” → “Ajustes gerais” ou no arquivo. Embaixo fica o endereço de `server-site`.

**Painel do duelo (1.6.2):** o rival e seus corações, o seu ping e o dele, a aposta e quanto falta para o fim. Linhas: `board.duel-lines`; valores novos: `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

Quer que o próprio TAB desenhe o placar? Ponha `mode: off` e adicione dois placares no TAB. Eles devem ficar ACIMA do comum: o TAB mostra o primeiro que serve.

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

Estes placeholders funcionam em qualquer plugin com PlaceholderAPI: no chat, na lista de jogadores, nos hologramas. Fora da arena ficam vazios.

<a id="arena-tops"></a>
### Top, hologramas e estátuas

Os abates na arena contam no top geral (`/tops kills`) e no top próprio da arena (`/tops arena`). Há top do dia, da semana, do wipe e de todo o tempo.

```
/arena top                         # os melhores lutadores: um clique troca o período
/ibholo create a1 arena-top        # holograma do top, vira as páginas
/ibholo create a2 arena-top-week   # só da semana; há também arena-top-day e arena-top-all
/ibholo create a3 arena-enter      # holograma de entrada: um clique abre as arenas
/ibstatue podium arena top:arena   # pódio dos três melhores lutadores
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

Tudo isso também dá para fazer com o mouse: `/ibe editor` → “Colocar holograma ou botão”, “Colocar um comerciante”, “Colocar estátuas do top”. Qualquer texto muda depois como sempre: Shift + clique direito nele. Atualizou de uma versão antiga e quer a aba da arena em `/tops`? Escreva `arena` em `kinds` no arquivo `game/tops.yml`.

**Se algo não estiver certo**

| O que se vê | O que fazer |
|---|---|
| `/arena` escreve “Isto ainda não está aberto em nenhum mapa.” | Marque o mapa: “Arenas PvP e de duelos” → “Ajustes gerais” → “Onde funciona” |
| Os jogadores não conseguem se bater | Em `server.properties` deve estar `pvp=true`. Veja se há outra região do WorldGuard com prioridade maior e `pvp deny`. Membros de um clã não se batem se o clã estiver configurado assim |
| Um abate não contou | A mesma vítima mais de 10 vezes por dia ou jogadores do mesmo endereço: o chat avisa |
| Alguém atravessou a cerca | A arena mudou depois da cerca. Tire a cerca e ponha de novo |
| O placar pisca | Dois plugins desenham ao mesmo tempo. Deixe um: `mode: own` ou as linhas no TAB |

---

<a id="duels"></a>
## 65. Duelos com aposta: `/duel` (1.6.0)

Um jogador desafia outro e escolhe um de **três duelos**: com kits do servidor, por dinheiro ou vale tudo. Os dois aceitam, as apostas são tiradas de ambos e o vencedor leva o banco. A aposta também pode ser 0.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Duelos: uma arena sob uma cúpula, o aldeão, o início da luta, o placar e a janela" width="800"></a><br><sub>Duelos: uma arena sob uma cúpula, o aldeão, o início da luta, o placar e a janela</sub></p>

Mudou de ideia? Enquanto ninguém bater, o aldeão "Saída" dentro da arena ou `/arena leave` cancela o duelo: em 5 segundos (`leave-seconds`) as apostas voltam aos dois, e pode se mover. Depois do primeiro golpe não há saída. Para ver a arena e o painel sozinho: `/duel test` ou a luneta na ficha da arena.

A duração do duelo é `max-minutes`: 5 no início, `0` — até a vitória, e o painel mostra isso. Se ninguém bater por `idle-minutes` minutos (2), é empate: as apostas voltam e a arena fica livre. Um aviso chega 30 segundos antes. Tudo está em `/ibe editor` → página 2 → «Duelos com aposta».

**Como acontece**

1. `/duel` abre uma janela com as cabeças dos jogadores. Clique numa e escolha um dos três duelos; a aposta fica ali mesmo, `0` é sem aposta. Mais rápido: `/duel Steve dinheiro 5000`.
2. O rival vê no chat os botões “aceitar” e “recusar”. Tem 60 segundos. Também dá por comando: `/duel accept` ou `/duel deny`.
3. Os dois vão para a arena de duelo, 5 segundos de contagem, e a luta começa.
4. O vencedor recebe o prêmio e os dois voltam para onde estavam.

| Como acabou | O que acontece com as apostas |
|---|---|
| O próprio duelista matou o rival | Recebe tudo menos 5% para o tesouro |
| Há outros jogadores na arena | Eles não podem ferir os duelistas, nem os duelistas a eles: nem com espada, flecha, poção ou cristal. Os outros lutam entre si como sempre |
| O tempo acabou (5 minutos) | Empate, as duas apostas voltam |
| Um jogador saiu do jogo | Ele perdeu, o prêmio é do rival |
| Expulsão ou reinício do servidor | As duas apostas voltam |

**Como ligar**

1. Faça uma arena: “Arenas PvP e de duelos” → “Nova arena de duelos” — [passo a passo](#arena-make). Faça duas se houver muitos duelos: em uma arena luta um par.
2. “Duelos com aposta” → “Onde funciona” → marque o mapa.
3. Ponha um aldeão: “Aldeão: duelos”. Não é obrigatório, `/duel` funciona sem ele.

Sem arena de duelos, a dupla luta numa arena PvP comum entre os outros. Não quer? Desligue `on-common-arena`.

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # vazio — dinheiro do mapa, rubies também serve
min-stake: 0
max-stake: 100000
tax-percent: 5          # quanto vai para o tesouro
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # sem arena de duelo — em uma comum
allow-same-ip: false
protect: true           # os outros não ferem os duelistas; false — podem, e se matarem, as apostas voltam
```

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#duels).

<a id="duel-modes"></a>
### Três tipos de duelos (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="Os três tipos de duelos e o painel da luta" width="800"></a><br><sub>Os três tipos de duelos e o painel da luta</sub></p>

| Duelo | Com o que se luta | O que o perdedor perde |
|---|---|---|
| **Com kits do servidor** | os dois recebem o mesmo kit; as próprias coisas são guardadas e voltam depois da luta | só a aposta |
| **Por dinheiro** | as próprias coisas; os dois mantêm o inventário | a aposta e o que usou na luta: maçãs, poções, flechas |
| **Vale tudo** | as próprias coisas | a aposta e todo o inventário: ele cai e o vencedor recolhe |

Escolha o rival na janela `/duel`, no aldeão de duelos ou com um holograma (`/ibholo set <holograma> click duel`), e abre a janela com os três duelos. Com comandos é mais rápido, `Tab` sugere cada palavra no idioma do jogador:

```
/duel Steve                       # escolher um dos três duelos
/duel Steve kits espadachim       # kit do servidor, sem aposta
/duel Steve kits espadachim 1000  # o mesmo kit e 1000 de cada
/duel Steve dinheiro 1000         # as próprias coisas, os dois ficam com elas
/duel Steve tudo 1000             # dinheiro e todo o inventário
/duel Steve tudo 0                # só o inventário, sem dinheiro
```

- As palavras `kit`, `money` e `all` funcionam em qualquer idioma.
- **Sair do jogo durante a luta é perder.** A vitória e as apostas vão para o rival. Com kits e por dinheiro, quem saiu mantém o inventário; no vale tudo, ele cai.
- No vale tudo, o vencedor tem 10 segundos (`return-seconds`) para recolher os itens e depois volta.
- Não precisa de um dos duelos? `/ibe editor` → página 2 → duelos: desligue. Se sobrar um, a janela de escolha não aparece.
- O botão da arena que mantém os itens é para lutas comuns: o duelo segue a própria regra.

<a id="duel-kits"></a>
### Kits de duelo: prontos e próprios (1.6.2)

Há cinco kits prontos: **Espadachim**, **Machadeiro** (escudo e besta), **Arqueiro**, **Poções** (força, velocidade, cura) e **Netherita** (totens e maçãs encantadas). O kit só existe durante a luta: não dá para jogar fora, pôr num baú ou vender, e no fim ele some. As próprias coisas, a experiência e os efeitos voltam, mesmo que o servidor caia no meio da luta. Em cada kit pronto há poções arremessáveis de Força II, Velocidade II e Resistência ao fogo, 99 de cada num só espaço, e 3 pilhas de pérolas do ender (48).

**Como fazer seu próprio kit**

1. Organize as coisas no seu inventário como devem estar na luta: armadura vestida, escudo ou totem na segunda mão, espada, poções e comida no lugar.
2. `/ibe editor` → página 2 → duelos → "Kits de duelo". Clique num kit pronto ou adicione um.
3. "Salvar meu inventário como kit" com **Shift+clique**. Suas coisas ficam com você.
4. Defina o nome, o ícone e, se quiser, efeitos para toda a luta. A permissão faz um kit só para alguns, por exemplo `group.vip`.
5. Desafie um amigo: `/duel Steve kits`.

Para mudar um kit pronto: "Pegar o kit", reorganize e salve de novo.

**Quantidades e itens com o rato.** Abra a ficha do kit e clique no livro com o conteúdo. A janela mostra o kit por espaços: em cima a armadura e a segunda mão, em baixo a barra rápida.

- Clique num item: mais um. Botão direito: menos um. Com Shift: de 16 em 16. Com 0 sai do kit.
- Num espaço cabem até 99, poções também. Armaduras e armas sempre uma a uma.
- Clique em algo do seu próprio inventário, em baixo: uma cópia entra no kit, o seu fica consigo.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="O que há no kit: clique — mais um, clique direito — menos um" width="420"></a><br><sub>O que há no kit: clique — mais um, clique direito — menos um</sub></p>

**A recompensa do servidor** por vencer com kits começa desligada. "Recompensa por vencer com kits" define o valor e "Recompensas por dia, no máximo" é 10, para que dois amigos não fabriquem dinheiro.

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

Bateram em um jogador: começa uma luta de 15 segundos para os dois. Enquanto dura, não dá para fugir com comando, e quem sai do jogo morre e perde os itens. Cada golpe novo recomeça a contagem.

**O que acontece na luta**

- Os comandos não funcionam, menos mensagens: `/msg`, `/r`, `/tell`, `/w`, `/pm`. Adicione os seus em “Comandos permitidos”.
- Os teletransportes do plugin (spawn, hub, casa, bases de clã, lojas) também esperam o fim da luta.
- O voo desliga. O tempo corre acima da barra, e a vida do rival aparece em cima.
- Depois de um abate a luta acaba na hora, se você não lutava com mais ninguém.
- Expulsão e reinício do servidor não contam como fuga: o jogador não morre.

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#combat).

<a id="replace-deluxecombat"></a>
### Trocar o DeluxeCombat

Enquanto houver no servidor DeluxeCombat, CombatLogX, PvPManager ou um plugin parecido, nosso modo combate fica calado e não mexe em nada. Os dois não se atrapalham.

1. Desligue o servidor e tire o arquivo do DeluxeCombat de `plugins`. A pasta de configurações pode ficar.
2. Ligue o servidor. `/ibe editor` → “Próxima página” → “Modo de combate” → “Onde funciona” → marque os mapas onde o PvP é permitido.
3. Chame um segundo jogador e bata nele: o tempo deve correr acima da barra. Tente `/spawn` — não deixa. Teste com um jogador comum, para o admin os comandos funcionam na luta.
4. Saia do jogo durante a luta e volte: você morreu, os itens estão no chão.

Nas arenas PvP do plugin o modo combate funciona sempre, mesmo sem nenhum mapa marcado.

### Configurações

| Configuração | O que é |
|---|---|
| `seconds` | quantos segundos dura uma luta |
| `block-commands` · `allowed-commands` | proibir comandos; quais são permitidos |
| `no-flight` · `no-elytra` | desligar o voo; proibir élitros |
| `action-bar` · `health-bar` | tempo acima da barra; após o seu golpe, `hit-seconds` segundos: nome, corações e dano, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | a vida do rival também numa barra no topo; desligado no início, o topo é do chefe |
| `quit-is-death` | saiu na luta — morreu |
| `kill-messages` · `messages` | mensagens próprias de abate: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | um novato não apanha nos primeiros 30 minutos de jogo; ele tira a proteção com `/pvpmode on`; 0 — desligado |
| `cooldowns` | pausa entre maçãs encantadas 20 segundos, entre douradas nenhuma; contra um chefe não há pausa (`at-boss`) |
| `toggle.enabled` | o jogador desliga o próprio PvP com `/pvpmode off`. Desligado; precisa também da permissão `ibeconomy.pvp.toggle` |
| `enchanted-apple-recipe` | receita da maçã dourada encantada: uma maçã e 8 blocos de ouro. O jogo não tem essa receita, por isso começa desligada |

`/pvpmode` sem palavras mostra ao jogador se ele está em luta e quanto resta da proteção de novato.

<a id="trap"></a>
### Armadilha: um cubo de obsidiana: `/trap` (1.6.0)

Um item de combate. Clique direito e em volta do jogador cresce um cubo fechado de obsidiana: paredes, teto e chão. Dura 10 segundos, ninguém consegue quebrar, explodir ou empurrar. Depois some e cada bloco volta ao lugar, mesmo que o servidor tenha caído. Cada uso gasta uma armadilha, a próxima funciona em 30 segundos.

**Como fabricar:** no centro um fragmento de netherita, em cima e embaixo blocos de diamante, à esquerda e à direita pérolas do Fim, obsidiana nos quatro cantos. Os jogadores veem a receita com `/trap`.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Ligar: `/ibe editor` → página 2 → «Itens de combate» → «Ajustes gerais» → «Onde funciona» → marque o mapa. Em outros mapas não dá para fabricar, comprar nem usar.
2. Também está na loja de doações dos mapas marcados por 50 rubis. O preço muda em `/ibe editor` → Menus → Loja de doações. Para dar: `/trap give Steve 4`.
3. Sua própria receita: «Itens de combate» → «Armadilha» → «Receita». Clique em uma casa e depois em um item do inventário. Ali também ficam a duração, a espera, o tamanho e o bloco do cubo.

Funciona nos privados dos jogadores e tudo volta como era. Em arenas PvP e duelos também funciona, um pouco longe da parede. Não funciona onde uma região do WorldGuard proíbe lutar (spawn). Não mexe em baús, camas e portas.

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#trap).

<a id="battle-items"></a>
### Itens de combate: `/battleitems` (1.6.0)

Só se consegue de três formas: fabricando, na loja de doações por rubis ou comprando de jogadores no leilão. Não estão no `/shop`, no mercado nem nos airdrops. Entre si, os jogadores os vendem só no leilão; o comprador (`/sell`, `/buyer`) nunca os aceita. A opção é «Vender só no leilão». Os jogadores acham as receitas também sem este comando: `/ibmenu` → «Itens de combate: receitas».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Itens de batalha: o holograma, a janela, a armadilha e sua receita, a loja de doações" width="800"></a><br><sub>Itens de batalha: o holograma, a janela, a armadilha e sua receita, a loja de doações</sub></p>

| Item | O que faz | Cantos | Em cima e embaixo | Esquerda e direita | Centro | Rubis |
|---|---|---|---|---|---|---|
| Desorientação | inimigos a 10 blocos recebem cegueira, náusea e fraqueza | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Pó revelador | inimigos a 15 blocos perdem a invisibilidade e são vistos através das paredes por 15 s | glowstone dust | gold block | diamond | sugar | 30 |
| Aura divina | tira os efeitos ruins de você e do clã a 5 blocos, e dá regeneração, resistência e velocidade | gold block | ghast tear | diamond | phantom membrane | 60 |
| Tornado de fogo | inimigos a 8 blocos queimam 8 s, os blocos não | blaze rod | magma cream | diamond | fire charge | 40 |
| Bola de neve congelante | jogue: inimigos a 3 blocos de onde cai ficam parados 3 s | blue ice | diamond | packed ice | snowball | 45 |
| Talismã da Força | +2 de dano, −4 de vida | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Talismã do Titã | +3 de armadura, +2 de resistência da armadura, −10% de velocidade | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Talismã do Vento | −2 de armadura, +15% de velocidade | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Esfera da Vida | −1 de dano, +4 de vida | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Esfera da Fúria | +3 de dano, −3 de armadura, +10% de velocidade de ataque | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Esfera do Abismo | +2 de dano, +2 de vida, +2 de armadura, −15% de velocidade de ataque | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Talismãs e esferas ficam na mão esquerda (tecla F) e funcionam enquanto estiverem lá; um por vez.

1. Ligar: `/ibe editor` → página 2 → «Itens de combate» → «Ajustes gerais» → «Onde funciona» → marque o mapa. A armadilha também funciona ali.
2. Cada item abre separado: a receita casa por casa, o tempo, o raio, os efeitos, o que um talismã dá. A mudança vale também para os já entregues. «Adicionar» cria um talismã novo. Preços: `/ibe editor` → Menus → Loja de doações → battle.

Não atingem o clã, novatos protegidos nem quem está no duelo de outros. Em arenas PvP e duelos os itens e a armadilha funcionam na hora, mesmo se a arena estiver em outro mapa; para proibir, desligue «Itens de combate» na ficha da arena. No spawn com `pvp: deny` não funcionam.

**Como usar**

| Na mão | O que apertar |
|---|---|
| Desorientação, Pó revelador, Aura divina, Tornado de fogo | clique direito — age na hora ao seu redor |
| Bola de neve congelante | clique direito — jogar |
| Talismãs e esferas | nada: passe para a mão esquerda (tecla F), funcionam enquanto estiverem lá |
| Armadilha | clique direito — o cubo cresce ao redor de você e de quem estiver perto |

**Se um item falta ou não funciona**

| O que se vê | O que fazer |
|---|---|
| Não há o botão "Itens de combate" na loja de doações | O mapa não está marcado: "Itens de combate" → "Ajustes gerais" → "Onde funciona". Confira no próprio mapa: o hub comum não tem loja de doações |
| O botão existe, mas falta um item | Está desligado: abra-o em "Itens de combate" e ligue |
| Um item não pode ser fabricado | Você está em outro mapa ou a receita está desligada na ficha |
| "Aqui não se pode lutar" | Uma região do WorldGuard com `pvp: deny`, em geral o spawn. Para permitir: "Ajustes gerais" → onde a luta é proibida |

A armadilha se ajusta no mesmo lugar, a primeira da lista. Os mapas são marcados uma vez para todos os itens e a armadilha. O botão "Pegar um para você" da ficha dá um item para testar.

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#battle).

---

<a id="airdrop"></a>
## 67. Eventos: airdrop (1.6.0)

A cada duas horas cai do céu uma caixa com itens. São oito tipos: o normal “Airdrop”, “Airdrop de guerra”, “Airdrop do tesouro”, “Airdrop mágico” e o raro “Airdrop lendário”. E o baú místico de três níveis: normal, rico e de elite. Cada um tem sua caixa e seus itens, e o mesmo nunca cai duas vezes seguidas. O chat diz as coordenadas, sobre a caixa há um raio e um relógio. Depois de 5 minutos ela abre e os itens são de quem chegar. Depois a caixa some e o lugar fica como era.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="Um airdrop aberto e o que há dentro, o comerciante secreto e seus produtos" width="700"></a><br><sub>Um airdrop aberto e o que há dentro, o comerciante secreto e seus produtos</sub></p>

A caixa não cai na água, em terreno protegido de alguém nem em uma região.

**Ligar em um minuto**

1. `/ibe editor` → “Próxima página” → “Airdrop” → “Onde funciona” → marque o mapa.
2. Clique em um tipo e coloque os itens: um clique em um item do seu inventário o adiciona à lista com encantamentos e nome. Cada item tem sua chance, e a caixa sempre tem pelo menos cinco itens diferentes. Ali também se mudam o nome, o bloco da caixa e a frequência; dá para adicionar, copiar e apagar tipos. Começar um: `/mapevents start airdrop anarchy war`.
3. Aperte “Iniciar agora” para ver na hora. “Parar” tira.
4. Depois ele vem sozinho. A janela `/mapevents` mostra aos jogadores o que está acontecendo e quando vem o próximo.

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#airdrop).

<a id="event-schedule"></a>
### Horário: igual para airdrop, mercador, competições e chefe

Cada evento tem suas configurações, mas todas são feitas do mesmo jeito:

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Eventos: o holograma do mapa, as configurações do airdrop, dos concursos e do comerciante secreto, a barra do concurso" width="800"></a><br><sub>Eventos: o holograma do mapa, as configurações do airdrop, dos concursos e do comerciante secreto, a barra do concurso</sub></p>

| Configuração | O que é |
|---|---|
| `schedule` | vir sozinho; `false` — só com o botão e o comando do admin |
| `every-minutes` · `spread-minutes` | a cada quantos minutos e quanto somar ao acaso, para ninguém adivinhar a hora |
| `min-players` | quantos jogadores deve haver no mapa; menos — o evento espera |
| `days` · `from` · `to` | dias da semana e horas do servidor; vazio — todo dia |
| `worlds` | em quais mundos do mapa (nomes das pastas); vazio — o mundo normal para o airdrop e o comerciante, todos os mundos para os concursos |

```
/mapevents                              # janela de eventos do mapa
/mapevents start airdrop anarchy        # começar agora neste mapa
/mapevents stop airdrop anarchy         # parar
/ibholo create e1 map-events            # holograma com todos os eventos
/ibholo create e2 airdrop               # holograma só do airdrop
/ibtrader create e3 event-keeper        # aldeão que abre a janela de eventos
```

**Qual aldeão colocar.** O airdrop, o comerciante secreto, os concursos, o chefe e o baú da morte têm **um só aldeão** — "Aldeão: eventos". O botão está nas configurações de cada evento, mas coloca sempre o mesmo, então basta um por mapa. Ele mostra os eventos ligados neste mapa: o que acontece agora e quando é o próximo. O airdrop, o comerciante e o baú aparecem sem aldeão. Só a arena (entrada e saída), os duelos e o entregador têm os seus.

| O que se vê | O que fazer |
|---|---|
| Faltam eventos na janela | Não estão marcados neste mapa: abra o evento → "Onde funciona". O chefe e o baú da morte são ligados pelas arenas, não pelos mapas |
| Um evento não vem sozinho | Poucos jogadores (`min-players`), horário errado ou `schedule: false`. Para testar já: "Iniciar agora" |
| A caixa caiu longe demais | Diminua `max-distance` ou aumente `open-after-seconds` para dar tempo de chegar |
| O airdrop caiu no hub | Marque o mundo normal do mapa em "Em qual mundo (opcional)" |

<a id="event-compass"></a>
### A bússola e o teleporte para admins

**A bússola** é uma barra no topo da tela: uma seta para o lugar, os metros e o tempo. A seta se move quando o jogador vira. Ela é ligada e desligada separadamente em cada função:

| Função | No início | O que muda |
|---|---|---|
| Airdrop | desligada | ligue — o mapa inteiro vê o caminho até a caixa, mesmo com `tell-place: false` |
| Comerciante secreto | desligada | ligue — não é mais preciso procurá-lo pela dica, a seta leva direto a ele |
| Entregador | ligada | desligue — em vez da barra, o jogador recebe no chat as coordenadas do destinatário |

**Desde a 1.6.2 as barras de eventos no topo da tela vêm desligadas**, também em servidores atualizados: vários eventos ao mesmo tempo cobriam a tela. Os jogadores veem os eventos no chat, no holograma de eventos, com o aldeão de eventos e em `/mapevents`. Quer uma barra? Airdrop e comerciante secreto: `compass`; competições: "Barra no topo" (`boss-bar` em `events/contests.yml`). Uma vez ligada, continua ligada.

**Onde mudar:** `/ibe editor` → próxima página → airdrop (configurações comuns), comerciante secreto (configurações) ou entregador → **"Bússola no topo da tela"**. Um clique liga, outro desliga. Funciona na hora, mesmo se a caixa já caiu. Ao lado fica a cor da barra.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**Teleporte para admins.** Quando cai um airdrop, chega o comerciante secreto ou aparece o destinatário de uma encomenda, os admins recebem no chat uma linha com o botão **`[Teletransportar]`**. Os jogadores não o veem.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="O botão de teleporte que só os admins veem" width="560"></a><br><sub>O botão de teleporte que só os admins veem</sub></p>

- Ele coloca você em chão seguro a cerca de 10 blocos, de frente para o lugar. Assim a encomenda não é entregue sozinha, e você pode olhar, conferir ou tirar uma foto.
- Se você mesmo leva uma encomenda, este botão não a faz perder. Um teleporte comum, sim.
- O mesmo por comando: `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- Linhas demais no chat? Desligue **"Botão de teleporte para admins"** nas mesmas configurações, separadamente em cada função.
- A permissão é `ibeconomy.mapevents.admin`; os operadores a têm.
- Para o chefe e o baú da morte não há esse botão: eles estão sempre na arena.

### Configurações do airdrop

| Configuração | O que é |
|---|---|
| `min-distance` · `max-distance` | a que distância do spawn do mundo ele cai, em blocos |
| `open-after-seconds` · `stay-minutes` | em quanto tempo abre e quanto tempo fica aberto |
| `tell-place` · `beam` | escrever as coordenadas no chat; raio sobre a caixa. Sem o primeiro, os jogadores procuram o raio |
| `compass` · `bar-color` | a bússola no topo da tela e a cor dela. [Em detalhes](#event-compass) |
| `admin-teleport` | o botão de teleporte no chat para admins |
| `items` · `max-items` | em cada tipo: o que tem dentro, com que chance, quantos itens diferentes (`min-items`, `max-items`) |
| `call` | o jogador chama o airdrop por rubis com um botão em `/mapevents`. Desligado no começo |

| Tipo | `weight` | Frequência | Itens diferentes |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| Airdrop de guerra | 25 | 19% | 5–9 |
| Airdrop do tesouro | 20 | 15% | 5–9 |
| Airdrop mágico | 20 | 15% | 5–9 |
| Airdrop lendário | 6 | 5% | 5–9 |
| Baú místico | 12 | 9% | 5–8 |
| Baú místico rico | 6 | 5% | 6–9 |
| Baú místico de elite | 2 | 2% | 7–10 |

A parte vem da soma dos números `weight`: aumente um tipo e os outros vêm menos. Um tipo desnecessário se desliga na ficha dele.

---

<a id="secret-trader"></a>
## 68. Eventos: mercador secreto (1.6.0)

A cada três horas um aldeão com itens raros vem ao mapa. Fica 15 minutos, traz pouca coisa e é preciso achá-lo: o chat diz só o lugar aproximado.

**Como ligar**

1. “Mercador secreto” → “Configurações” → “Onde funciona” → marque o mapa.
2. “Produtos”: já há 8 produtos prontos. Mude o preço, a moeda e a quantidade ou adicione um item do seu inventário.
3. Aperte “Iniciar agora” e encontre-o.

| Configuração | O que é |
|---|---|
| `place` | `random` — lugar aleatório, `spots` — um dos seus |
| `spots` | seus lugares: fique lá e aperte o botão, quantas vezes quiser |
| `hint` | o que o chat diz: `exact` — exato, `area` — aproximado, `none` — nada |
| `compass` · `bar-color` | a bússola no topo da tela e a cor dela. [Em detalhes](#event-compass) |
| `admin-teleport` | o botão de teleporte no chat para admins |
| `stay-minutes` | quantos minutos ele fica |
| `goods-count` | quantos produtos diferentes ele traz da lista toda |
| `goods` | `stock` — quantos ele tem no total, `per-player` — quantos um jogador pode comprar, `weight` — quanto maior, mais vezes aparece |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#trader).

---

<a id="contests"></a>
## 69. Eventos: competições: `/contest` (1.6.0)

A cada hora e meia todos no mapa competem por 10 minutos. `/contest` mostra o tempo, seus pontos e o líder. Os três primeiros ganham prêmios; para participar basta jogar.

| Tipo | Pontos por |
|---|---|
| `fish` | peixes pescados |
| `ore` | minério minerado |
| `wood` | madeira cortada |
| `mobs` | criaturas mortas |
| `harvest` | colheita madura |

Blocos postos à mão e criaturas de geradores não contam.

**Como ligar**

1. “Competições” → “Competições e horário” → “Ajustes gerais” → “Onde funciona” → marque o mapa.
2. Na mesma lista há cinco competições prontas. Desligue as que não precisa, mude o tempo e o nome.
3. “Prêmios dos três lugares”: dinheiro, itens e comandos para cada lugar.

O comando `/contest` mostra ao jogador os pontos e os três primeiros. Para começar uma certa: `/mapevents start contest anarchy fishing`. Um prêmio também pode ser um comando:

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#contest).

---

<a id="boss"></a>
## 70. Eventos: chefe (1.6.0)

A cada quatro horas aparece um chefe e todos lutam juntos contra ele. Em cima da tela estão a vida dele e o seu dano. O prêmio é dividido: mais dano, mais dinheiro. Os três primeiros ganham ainda itens. Chefes só aparecem em arenas PvP, em qualquer mapa. O chefe anda pela arena até ser morto ou o tempo acabar, mesmo sem ninguém no servidor, e dá para vê-lo de fora.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Dois chefes na arena com seus ajudantes, o holograma do chefe e o baú da morte" width="700"></a><br><sub>Dois chefes na arena com seus ajudantes, o holograma do chefe e o baú da morte</sub></p>

Há cinco chefes prontos, do fraco ao muito forte. A cada vez aparece **um aleatório**: não o que esteve nessa arena da última vez, e arenas diferentes recebem chefes diferentes ao mesmo tempo. O nível aparece no nome e na cor da barra. Cada um tem truques e prêmios próprios, e você pode adicionar os seus. O chefe não quebra blocos.

Atualizou da 1.6.0 ou 1.6.1? Os novos chefes entram sozinhos, e os dois antigos recebem a nova força e o novo prêmio. Os chefes que você fez não mudam.

**Como ligar**

1. O chefe aparece em uma arena PvP. [Crie uma](#arena-make) e ele virá para lá no horário.
2. Várias arenas? “Chefe” → “Chefes e horário” → “Ajustes gerais” → “Em quais arenas”: marque uma, várias ou “Todas as arenas PvP”.
3. Aperte “Iniciar agora” e confira. Na dificuldade pacífica não há criaturas, então também não haverá chefe.

| Configuração | O que é |
|---|---|
| `arenas` | em quais arenas: `[all]` — em todas, `[pvp-1, pvp-2]` — nessas, vazio — em nenhuma |
| `tier` · `chance` | nível e chance: `common`, `rare`, `epic`, `legendary`, `mythic`; o dobro aparece o dobro de vezes, `0` — só com o botão de início |
| `mob` · `health` · `damage` · `speed` · `size` | qual criatura, quanta vida, a força, a velocidade e o tamanho. [Como deixar um chefe mais forte ou mais fraco](#boss-strength) |
| `money` | dinheiro para todos, dividido pelo dano |
| `min-damage-percent` | quem causou menos que esta porcentagem não ganha prêmio |
| `start-on` | `all` — em todas as marcadas ao mesmo tempo, `random` — em uma delas a cada vez |
| `no-pvp` | enquanto o chefe vive, os jogadores da arena não se batem, para lutar juntos; `false` — podem, como sempre |
| `abilities` | truques: raios, empurrar, puxar, queimar, envenenar, chamar ajudantes, fúria no fim; os ajudantes saem junto com o chefe |
| `ability-seconds` | a cada quantos segundos um truque |

O holograma `/ibholo create b1 boss` mostra a vida do chefe e os melhores em dano, e quando ele não está, quanto falta. Comandos: `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Chefe | Nível | Vida | Dano | Minutos | Dinheiro para todos |
|---|---|---|---|---|---|
| Bruto podre | Comum | 200 | 10 | 8 | 1000 |
| Rainha aranha | Raro | 400 | 15 | 8 | 4000 |
| Chefe do machado | Épico | 1000 | 20 | 10 | 10000 |
| Gigante de areia | Lendário | 1500 | 30 | 12 | 20000 |
| Rei Wither | Mítico | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Cinco chefes: o nível, a vida e o dano de cada um" width="800"></a><br><sub>Cinco chefes: o nível, a vida e o dano de cada um</sub></p>

Dano 40 mata um jogador sem armadura com um golpe; com netherita e Proteção IV, um golpe tira uns 4 corações. Um truque fere menos que um golpe, então não mata de longe de uma vez quem está bem protegido.

Novo na 1.6.2: `leap` salta e bate no chão, `dash` investe, `freeze` congela 3 segundos, `blind` cega 4, `heal` cura 5%, `shield` escudo de 4 segundos (5 vezes menos dano), `fireballs` bolas de fogo, `blink` aparece pelas costas. Cada um liga e desliga com um clique na ficha do chefe.

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="A ficha de um chefe: tudo se muda com o mouse" width="420"></a><br><sub>A ficha de um chefe: tudo se muda com o mouse</sub></p>

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#boss).

<a id="boss-cmi-bar"></a>
### Barra de vida do CMI no topo: como tirar

Tem CMI no servidor? Ele mostra no topo a própria barra de vida de todos que você acerta: jogadores, mobs e chefes. Por isso no chefe há duas barras com o mesmo nome: a nossa e a do CMI, com um número entre parênteses, como na imagem. Em duelos e PvP o nosso plugin não mostra nada no topo: a vida do rival fica acima da barra rápida e no painel.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="A barra do CMI no topo da tela" width="640"><br><sub>A barra do CMI no topo da tela</sub></p>

**Como tirar**

1. Abra o arquivo `plugins/CMI/config.yml`.
2. Aperte Ctrl+F e procure `HpBarEnabled`. Fica na seção `BossBar`.
3. Troque `true` por `false` e salve.
4. Digite `/cmi reload` no servidor.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

A barra do CMI some em todo lugar, a nossa fica. Quer mantê-la nos mobs comuns? Deixe `true` e adicione os mobs dos chefes a `HpBarBlackList`: `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. Nos duelos a barra do CMI vai continuar: essa lista é só para mobs.

<a id="boss-prizes"></a>
### Prêmios do chefe: o fundo comum e três lugares

Por um chefe há dois prêmios diferentes, e eles se somam:

| Prêmio | Quem recebe | Onde mudar |
|---|---|---|
| **O fundo comum** | todos que causaram pelo menos 1% do dano (`min-damage-percent`). Dividido pelo dano | ficha do chefe → «Dinheiro para todos, pelo dano» |
| **Prêmios por lugar** | os três primeiros em dano, além da parte deles | ficha do chefe → **Prêmios dos três lugares** |

**Exemplo.** O fundo é de 30 000. Você causou metade do dano e ficou em primeiro: recebe 15 000 do fundo e mais o prêmio do primeiro lugar.

**Como configurar os prêmios por lugar**

1. `/ibe editor` → **Próxima página** → **Chefe** → ficha do chefe → **Prêmios dos três lugares**.
2. Clique no primeiro, segundo ou terceiro lugar.
3. Preencha o que precisar, o resto pode ficar vazio:

| Botão | O que dá |
|---|---|
| **Prêmio: dinheiro** | dinheiro para este lugar. Shift + clique — escrever o valor |
| **Moeda** | em qual moeda: rubis também servem. Vazio — a principal |
| **Prêmio: itens** | clique em itens do seu inventário, com encantamentos e nomes |
| **Comandos** | todo o resto: um privilégio, uma chave de caixa, um kit. Quem executa é o console, `%player%` é o vencedor |
| **Nome do prêmio** | se o prêmio é um comando, escreva em palavras, por exemplo «VIP por 3 dias»: é isso que o chat mostra. Vazio — o chat diz «bônus» |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "VIP por 3 dias"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Cada chefe tem os próprios prêmios, os prontos e os seus. Um lugar vazio não dá nada; o dinheiro do prêmio comum chega mesmo assim.
- Atualizou de uma versão antiga? Os prêmios comuns foram para a ficha de cada chefe que não tinha próprios, nada se perdeu.
- O vencedor saiu do servidor ou foi para outro mapa? O dinheiro chega na hora, itens e comandos esperam ele voltar ao mapa da arena. Sem espaço no inventário — os itens vão para o `/ibmail`.
- Os prêmios dos [concursos](#contests) são configurados do mesmo jeito: **Concursos** → **Prêmios dos três lugares**.
- Quais palavras os comandos entendem e exemplos prontos: [aqui](#command-words).

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#contest-prizes).

<a id="boss-strength"></a>
### Como deixar um chefe mais forte ou mais fraco

Cada chefe tem suas próprias configurações, e tudo muda com o mouse. São 15 pessoas batendo e ele cai rápido demais? Dê mais vida. Ninguém consegue vencê-lo? Diminua o dano.

1. `/ibe editor` → **Próxima página** → **Chefe** → **Chefes e horário**.
2. Clique no chefe que quiser, por exemplo o Gigante de Areia.
3. Clique em um botão: clique esquerdo — mais, clique direito — menos. **Shift + clique — escrever seu número no chat**, para números grandes é mais rápido.
4. Os números novos valem a partir da próxima aparição. Ele está na arena agora? Clique em **Parar** e depois em **Iniciar agora**.
5. Exagerou? **Desfazer**, embaixo, desfaz a última mudança.

| Botão | O que muda |
|---|---|
| **Vida** | quanto é preciso bater nele; até 1.000.000 |
| **Dano por golpe** | a força do golpe. As habilidades tiram mais ou menos a metade disso. Com menos de 30% de vida, ele bate 1,25 vez mais forte |
| **Velocidade, um zumbi: 0.23** | a velocidade dele; acima de 0.35 é difícil fugir |
| **Tamanho, 1 — normal** | o tamanho dele; o nome sobre a cabeça sobe sozinho |
| **Habilidades** | o que ele sabe fazer: raios, empurrar, puxar, incendiar, envenenar, chamar ajudantes, fúria no fim. Clique — escolher as que quiser |
| **Habilidade a cada, segundos** | quanto menor o número, mais vezes ele usa |
| **Ajudantes: qual mob** · **Ajudantes: quantos** | quem o ajuda e quantos são, até 20; 0 — ninguém |
| **Minutos** | quanto tempo ele fica. Deu muita vida? Aumente também os minutos, senão ele vai embora vivo |
| **Dinheiro para todos, pelo dano** | o prêmio de todos, dividido pelo dano |

**Por onde começar.** São números aproximados. Teste e ajuste para os seus jogadores:

| Quem está na arena | Vida | Dano |
|---|---|---|
| 1–3 jogadores, armadura comum | 600–1000 | 9–12 |
| 4–8 jogadores | 2000–4000 | 12–18 |
| 10–15 jogadores, netherita encantada | 5000–10000 | 25–40 |

O jogo conta cerca de dois golpes por segundo em um mesmo mob, não importa quantos jogadores batam. Com boas espadas, 900 de vida são cerca de meio minuto de golpes seguidos, e 6000 são 4–5 minutos. Na prática demora mais: as pessoas se afastam, se curam e lutam com os ajudantes.

**Seu próprio chefe:** na lista de chefes clique em **Adicionar**, escolha o mob, o nome, a vida e o dano. Para que só ele apareça, desligue **Funciona** nos outros. Ao adicionar, escreva o nome em qualquer idioma: será o nome do chefe, e o nome interno do arquivo o plugin cria sozinho. A cor do nome é um botão separado.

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
### Baú da morte (1.6.0)

Pelo horário, um baú com contagem aparece numa arena PvP. O tempo acabou — ele abre, e os itens vão para quem chegar primeiro. Só quem está na arena pode pegar, e é permitido lutar junto ao baú: essa é a graça.

**Como ligar**

1. Faça uma [arena PvP](#arena-make). Sem ela o baú não tem onde aparecer.
2. `/ibe editor` → página 2 → "Baú da morte" → "Ajustes gerais" → as arenas: todas ou só as que quiser.
3. Clique num tipo de baú e coloque itens do seu inventário, cada um com a sua chance.
4. "Iniciar agora" — e veja você mesmo.

| Configuração | O que é | No início |
|---|---|---|
| `arenas` | em quais arenas; vazio — em nenhuma | `[all]` |
| `start-on` | `random` — em uma delas, `all` — em todas ao mesmo tempo | `random` |
| `every-minutes` · `spread-minutes` | a cada quantos minutos e quanto somar ao acaso | `180` · `30` |
| `min-players` | quantos jogadores precisam estar online nos mapas dessas arenas | `2` |
| `open-after-seconds` | em quantos segundos abre | `120` |
| `stay-minutes` | quantos minutos fica aberto | `5` |

Comandos: `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**A diferença para o airdrop:** o airdrop cai num lugar aleatório do mapa e é preciso achá-lo. O baú da morte fica na arena e é preciso lutar por ele.

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#deathchest).

---

<a id="courier"></a>
## 71. Entregador: `/courier` (1.6.0)

Um trabalho simples para novatos. O jogador pega uma encomenda e leva ao destinatário. Quanto mais longe, mais se paga.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="O entregador: o aldeão, o destinatário, a janela, a bússola e o pagamento" width="800"></a><br><sub>O entregador: o aldeão, o destinatário, a janela, a bússola e o pagamento</sub></p>

1. Clica no aldeão entregador ou escreve `/courier`. Um segundo clique confirma.
2. Em cima da tela há uma seta, quantos metros e quanto tempo resta.
3. Chega ao destinatário, clica nele e recebe o dinheiro.

O destinatário aparece sozinho em um lugar aleatório do mapa e depois some. Teletransporte ou morte: encomenda perdida. Por padrão são 5 encomendas por dia.

**Como ligar**

1. “Entregador” → “Onde funciona” → marque o mapa.
2. Lá mesmo está “Aldeão entregador”. Basta um aldeão por mapa. O mesmo por comando: `/ibtrader create kurier courier`.

**O entregador no hub de um mapa.** O aldeão pode ficar no hub da Anarquia e também na própria Anarquia; os dois mundos precisam estar no mesmo grupo de `world-groups` em config.yml. O jogador pega a encomenda no hub, e o topo da tela mostra para qual mundo ir. Quando ele chega lá (portal, buraco, `/rtp`), o destinatário aparece perto dele e a seta liga. No primeiro minuto um teleporte nesse mundo não perde a encomenda: o destinatário aparece perto do novo lugar.

| Configuração | O que é |
|---|---|
| `pay` | `base` é pago sempre, `per-100-blocks` — a cada 100 blocos, `max` — nunca mais que isso |
| `min-distance` · `max-distance` | a que distância pode estar o destinatário |
| `time` | quanto tempo há: `base-seconds` mais `seconds-per-100-blocks` |
| `worlds` | em quais mundos o destinatário aparece; vazio — o plugin escolhe sozinho |
| `per-day` | quantas encomendas por dia; 0 — sem limite |
| `lose-on-teleport` · `lose-on-death` | perder a encomenda ao teletransportar e ao morrer |
| `compass` · `bar-color` | a bússola no topo da tela e a cor dela. [Em detalhes](#event-compass) |
| `admin-teleport` | o botão de teleporte no chat para admins |

Cada botão e cada configuração: [EDITOR](EDITOR.pt.md#courier).

---

<a id="full-backup"></a>
## 72. Cópia de segurança completa: `/ibe backup` (1.6.0)

Antes só os saldos eram copiados. Agora, ao lado deles, uma vez por dia é salva uma cópia completa: todo o banco de dados e todos os arquivos do plugin. São o correio, o leilão, clãs, terrenos, caixas, missões, hologramas, aldeões, estátuas, arenas, tops e configurações.

Funciona igual com MySQL e sem ele. Fica em `plugins/IBEconomy/backups/full-….zip`.

**Como trazer tudo de volta**

1. Escreva `/ibe backups` e ache a cópia pela data.
2. `/ibe restore full-….zip` e confirme.
3. Reinicie o servidor. Tudo volta ao iniciar, e o que havia antes fica em `before-restore-….zip`.
4. Mudou de ideia antes do reinício — `/ibe restore cancel`.

```
/ibe backup                                     # fazer uma cópia agora
/ibe backups                                    # lista de cópias
/ibe restore full-2026-12-29_03-00-00.zip       # trazer tudo de volta, depois reiniciar
/ibe restore cancel                             # cancelar
```

> [!WARNING]
> Na cópia completa estão suas configurações com a senha do MySQL e os links do Discord. Não a envie a ninguém. O plugin não copia os mundos nem os inventários dos jogadores: para isso é preciso uma cópia comum da pasta do servidor.

Em uma rede com MySQL compartilhado, traga a cópia de volta com os outros servidores desligados.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # cópia completa junto com os saldos
  full-keep: 5          # quantas guardar
  history-days: 30      # quantos dias de histórico levar, 0 — tudo
  files-in-mysql: true  # cópia dos arquivos no próprio banco MySQL
```

<a id="mysql-files"></a>
### Cópia dos arquivos dentro do MySQL (1.6.0)

Com `storage.type: mysql` o plugin mantém no banco uma cópia recente dos seus arquivos: clãs, leilão, lojas, comerciantes, hologramas, arenas e configurações. Ela fica na tabela `ibeco_files` e é atualizada a cada 10 minutos, ao desligar o servidor e depois de `/ibe backup`. Assim, uma cópia só do banco (da hospedagem ou do phpMyAdmin) basta para recuperar tudo.

**A pasta do plugin se perdeu ou você mudou de servidor**

1. Instale o plugin de novo, coloque no `config.yml` o mesmo banco MySQL (em uma rede também a seção `network`) e inicie o servidor. O dinheiro já está lá.
2. `/ibe restore mysql` mostra as cópias: data, número de arquivos e o comando pronto.
3. Digite o comando da lista, por exemplo `/ibe restore mysql server-1a2b3c`, confirme com `/ibe confirm` e reinicie o servidor.
4. Coloque de novo o token do site e o link do Discord: na cópia não há senhas, tokens nem webhooks.

- O dinheiro e tudo o que já está no banco não mudam. Os arquivos atuais são salvos antes em `backups/before-restore-files-….zip`.
- Cada pasta do plugin tem a sua própria cópia, então uma instalação nova nunca apaga a antiga. Em uma rede o nome começa com o nome do servidor.
- Com SQLite não é preciso fazer nada: `data.db` fica na mesma pasta do plugin. Copie a pasta inteira com o servidor desligado ou use `/ibe backup`.

---

<a id="v160-lists"></a>
## 73. 1.6.0: comandos, permissões, placeholders, hologramas e aldeões

**Comandos**

| | | |
|---|---|---|
| `/arena [id]` | janela das arenas; `/arena pvp-1` — direto nesta | `ibeconomy.arena` |
| `/arena leave` | sair da arena | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | top dos lutadores da arena | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | o mesmo que `/arena`: janela das arenas; `/pvp pvp-1` — direto nesta, `/pvp leave` — sair | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | duelos: a janela ou o desafio direto | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | duelo com kit do servidor: as próprias coisas são guardadas e voltam | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | duelo por dinheiro com as próprias coisas, os dois mantêm o inventário | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | duelo vale tudo: a aposta e todo o inventário do perdedor | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | aceitar o desafio, recusar | `ibeconomy.duel` |
| `/duel test [arena]` | o admin testa sozinho a arena de duelos: pontos e painel, sem apostas; sair: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | se você está em luta, proteção de novato | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | desligar e ligar o próprio PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` | eventos do mapa: o que há agora e quando vem o próximo | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | começar ou parar um evento | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | teleporte até o lugar, a cerca de 10 blocos dele | `ibeconomy.mapevents.admin` |
| `/contest` | competição atual e seus pontos | `ibeconomy.contest` |
| `/courier` | pegar uma encomenda | `ibeconomy.courier` |
| `/battleitems` | a lista de itens de combate e suas receitas | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | dar um item a um jogador | `ibeconomy.battleitems.admin` |
| `/trap` | a receita e como usar a armadilha | `ibeconomy.trap` |
| `/trap give <player> [amount]` | dar a armadilha a um jogador | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | trazer de volta uma cópia completa; cancelar | `ibeconomy.admin` |
| `/ibe restore mysql [nome]` | recuperar os arquivos da cópia no MySQL; sem nome — a lista | `ibeconomy.admin` |

**Permissões**

| | | |
|---|---|---|
| `ibeconomy.arena` | todos | arenas: entrar, sair, top |
| `ibeconomy.arena.bypass` | ninguém | entrar em uma arena fechada sem a entrada |
| `ibeconomy.duel` | todos | duelos com aposta |
| `ibeconomy.pvp` | todos | `/pvpmode`: luta e proteção de novato |
| `ibeconomy.pvp.toggle` | ninguém | `/pvpmode on` e `/pvpmode off`, precisa também de `toggle.enabled` |
| `ibeconomy.combat.bypass` | admins | os comandos funcionam na luta |
| `ibeconomy.mapevents` | todos | janela de eventos |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` e `tp`, o botão de teleporte no chat |
| `ibeconomy.contest` | todos | janela da competição |
| `ibeconomy.courier` | todos | pegar encomendas |
| `ibeconomy.battleitems` | todos | fabricar, ver e usar itens de combate |
| `ibeconomy.battleitems.admin` | admins | dar itens de combate |
| `ibeconomy.trap` | todos | fabricar, ver e usar a armadilha |
| `ibeconomy.trap.admin` | admins | dar a armadilha |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | id da arena do jogador ou vazio; o nome dela |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | lutadores na arena dele; na arena com esse id, visto de qualquer lugar |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | nesta visita: abates, mortes, sequência, ganhos |
| `%ibeco_arena_combat%` | linha “em luta” ou “pode sair” |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | lugar no top da semana, abates no total, líder e os abates dele |
| `%ibeco_arenakills_week%` | abates próprios nas arenas: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | lugar no top da arena |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | mortes em duelos: `day`, `week`, `wipe`, `all`; lugar no top de duelos |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | se o jogador está em luta (`true`/`false`), quantos segundos, com quem |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | se o jogador está em duelo, rival, a vida dele, aposta, tempo |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | tipo de duelo e kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | duelos ganhos e perdidos |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | o que há agora e quando vem o próximo; igual com `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | competição: pontos, lugar, os três primeiros |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | chefe: nome, vida, vida total, seu dano |
| `%ibeco_boss_tier%` (1.6.2) | nível do chefe |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | os melhores em dano |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | entregador: metros até o destinatário, tempo, encomendas que restam hoje |

Para outro mapa, ponha-o no fim: `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Hologramas**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Linhas próprias em qualquer holograma:

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Aldeões e estátuas**

```
/ibtrader create n1 arena-keeper       # entrada: janela de todas as arenas
/ibtrader create n2 arena-exit         # saída da arena
/ibtrader create n3 duelist            # duelos
/ibtrader create n4 event-keeper       # eventos do mapa
/ibtrader create n5 courier            # entregador
/ibstatue podium s1 top:kills          # mais abates
/ibstatue podium s2 top:arena          # os melhores na arena
/ibstatue podium s3 top:online         # mais tempo no jogo
```

**Ações para botões de menu, hologramas e aldeões**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

Novas condições para missões, conquistas e o caminho do novato (campo `type`):

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ Voltar ao sumário</a> · <a href="CONFIG.pt.md">Guia de configuração</a> · <a href="README.pt.md">README</a></p>
