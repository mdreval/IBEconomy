# IB Economy — guia de configuração

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · **Português** · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Cada configuração do plugin, seção por seção, em palavras simples. Voltar ao [README](README.pt.md).

## Conteúdo

- [Antes de começar](#before-you-start)
- [Arquivos do plugin](#files-of-the-plugin)
- [O básico: idioma, quem guarda o dinheiro, mapas, armazenamento](#basics)
- [Transferências, top, recompensas](#transfers-top-rewards)
- [Notas, banco, câmbio](#banknotes-bank-exchange)
- [Discord, backups, menu de admin, contas compartilhadas, proteção, painel web](#service)
- [Tesouro e impostos](#treasury-and-taxes)
- [Empréstimos, depósitos a prazo, desfazer, estatísticas](#loans-deposits-undo-stats)
- [Perda ao morrer, recompensa por cabeça, diária, loteria, cara ou coroa](#pvp-and-games)
- [Venda, loja de doações, assinaturas, moedas, clãs](#selling-and-shops)
- [Bot do Discord, notificações, limites, doações, menu de pagamento, troca](#bot-notifications-trade)
- [Placas, hologramas, top público, boas-vindas, atualizações](#signs-holograms-greeting)
- [Nomes dos comandos](#command-names)
- [Temporadas, dinheiro entre mapas, loja de regiões](#seasons-maps-realty)
- [Ganhos e minas](#earnings-and-mines)
- [Imposto de renda, metas, indicações, seguro, empréstimos entre jogadores, proteção contra contas alternativas, códigos promo, Bedrock](#more-features)
- [Prêmios do top](#top-rewards)
- [Proteções por bloco](#block-privates)
- [Comerciantes (NPC)](#traders)
- [Caixas](#cases)
- [Cassino](#casino)
- [Leilão e correio](#auction)
- [Missões](#quests)
- [Passe de temporada](#season-pass)
- [Eventos econômicos](#economy-events)
- [Menu principal](#main-menu)
- [Novo na 1.5.0: pedidos, bolsa, lojas, baú vendedor, comandos pagos, votos](#v150)
- [Novidades da 1.5.4: ajustes em arquivos separados](#v154)
- [Promoções da loja e preços do /sell](#promotions)
- [Arquivos de moedas](#currency-files)
- [shops/prices.yml e shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Antes de começar

- Os ajustes gerais e os interruptores de todas as funções ficam em `plugins/IBEconomy/config.yml`. Os ajustes das funções grandes têm arquivos próprios: [lista](#config-files). Abra com qualquer editor de texto (Notepad++, VS Code) e salve em UTF-8.
- Depois de editar, digite `/ibe reload` (ou reinicie o servidor). Configurações de rede e nomes de comandos precisam de reinício.
- **Regras do YAML.** Recue só com espaços, nunca com tab; mantenha o recuo das linhas vizinhas. Texto com caracteres especiais vai entre aspas: `name: "&6Moeda"`. Uma lista é `[a, b, c]` ou um `- item` por linha. `{}` e `[]` significam "vazio".
- **Mapas.** Muitas configurações aceitam um mapa. Pode escrever o grupo (`survival_group`), o nome curto (`survival`) ou qualquer mundo desse mapa.
- **Moeda.** `currency: ""` é a moeda principal (normalmente dólares). Senão escreva o id da moeda: o nome do arquivo em `currencies/` (`rubies`).
- **Cores.** `&a`, `&6`, `&l` etc. funcionam em nomes e textos.
- **Qualquer função pode ser desligada** com `enabled: false` na sua seção.
- **As atualizações consertam o arquivo sozinhas.** Se apagar uma seção inteira por engano, ela volta com os valores padrão no fim do arquivo no próximo início. Mapas de proteções, tipos de bloco, efeitos e moedas próprias apagados não voltam: é decisão sua.
- `config-version` no topo é a versão do arquivo. Não altere: o plugin usa para fazer atualizações únicas (por exemplo, adicionar novas configurações uma vez).
- Quer voltar uma seção ao padrão? Apague o arquivo dela (por exemplo `economy/bank.yml`) e reinicie: um novo é criado com valores padrão e comentários. Se o próprio `config.yml` sumir, o plugin o recupera da última cópia boa em `backups/config/`.

<a id="files-of-the-plugin"></a>
## Arquivos do plugin

| Arquivo | O que é |
|---|---|
| `config.yml` | Ajustes gerais, funções pequenas, interruptores de todas as funções. |
| `currencies/*.yml` | Um arquivo por moeda: `dollars.yml`, `rubies.yml`. Veja [Arquivos de moedas](#currency-files). |
| `lang/*.yml` | Todas as mensagens em 10 idiomas. Qualquer texto pode ser editado; linhas que faltam são adicionadas ao iniciar. |
| `shops/prices.yml` | Preços para `/sell` e placas `[SellAll]`. |
| `shops/shop.yml` | Itens da loja de doações `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Minas, hologramas e metas do servidor criados no jogo. Pode editar à mão e fazer `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Modelos de hologramas (textos, cores, animações) · comerciantes, seus itens e modelos. `traders-state.yml` guarda o estoque. Modelos: `shops/traders-templates.yml`, comerciantes colocados: `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Modelos de caixas (prêmios, preços, ranks, totens mágicos) · caixas colocadas. |
| `data.db` | O banco SQLite (saldos, histórico, proteções...). Não editar. |
| `backups/` | Backups de saldos `balances-<data>.csv`. |
| `backups/full-….zip` | Cópia de segurança completa (1.6.0). [→](GUIDE.pt.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Novo na 1.6.0: por onde começar. [→](GUIDE.pt.md#v160) |
| `web-token.txt` | Token de acesso ao painel web. |
| `admin-actions.log` | Registro de ações de admin, congelamentos e alertas de contas alternativas. |

<a id="config-files"></a>
### Onde fica cada seção

Nesta referência um ajuste é escrito com a sua seção: `bank.afk-minutes` é a linha `afk-minutes` da seção `bank`. A primeira palavra mostra qual arquivo abrir. O interruptor de uma seção, por exemplo `bank.enabled`, fica no `config.yml`. As seções que não estão na tabela também ficam no `config.yml`.

| Seção | Arquivo | O que é |
|---|---|---|
| `bank` | `economy/bank.yml` | Banco |
| `loans` | `economy/loans.yml` | Empréstimos |
| `term-deposits` | `economy/term-deposits.yml` | Depósitos a prazo |
| `treasury` | `economy/treasury.yml` | Tesouro do servidor |
| `auto-balance` | `economy/auto-balance.yml` | Autoequilíbrio |
| `economy-events` | `economy/economy-events.yml` | Eventos de economia |
| `map-transfer` | `economy/map-transfer.yml` | Dinheiro entre mapas |
| `earnings` | `economy/earnings.yml` | Dinheiro por mobs e minérios |
| `command-costs` | `economy/command-costs.yml` | Comandos pagos |
| `subscriptions` | `economy/subscriptions.yml` | Pagamentos regulares |
| `auction` | `shops/auction.yml` | Leilão |
| `market` | `shops/market.yml` | Bolsa |
| `donation-market` | `shops/donation-market.yml` | Mercado de doações |
| `orders` | `shops/orders.yml` | Pedidos |
| `sell` | `shops/sell.yml` | Venda ao servidor |
| `sell-chests` | `shops/sell-chests.yml` | Baú vendedor e varinha |
| `signs` | `shops/signs.yml` | Placas de loja |
| `player-shops` | `shops/player-shops.yml` | Vitrine e busca |
| `donations` | `shops/donations.yml` | Recarga pelo site |
| `traders` | `shops/traders-settings.yml` | Comerciantes |
| `jobs` | `game/jobs.yml` | Profissões |
| `quests` | `game/quests.yml` | Missões |
| `pass` | `game/pass.yml` | Passe de temporada |
| `daily` | `game/daily.yml` | Recompensa diária |
| `playtime-rewards` | `game/playtime-rewards.yml` | Prêmio por tempo de jogo |
| `boosters` | `game/boosters.yml` | Boosters |
| `mines` | `game/mines-settings.yml` | Minas |
| `casino` | `game/casino.yml` | Cassino |
| `contracts` | `game/contracts-settings.yml` | Contratos do servidor |
| `votes` | `game/votes.yml` | Prêmios por voto |
| `private-blocks` | `land/private-blocks.yml` | Blocos privados |
| `realty` | `land/realty.yml` | Imóveis |
| `menu` | `interface/menu.yml` | Menu principal |
| `menu-items` | `interface/menu-items.yml` | Itens de menu |
| `custom-menus` | `interface/custom-menus.yml` | Menus próprios |
| `holograms` | `holograms/holograms-settings.yml` | Hologramas |
| `player-tops` | `holograms/player-tops.yml` | Top de abates e tempo |
| `top-statues` | `holograms/top-statues.yml` | Estátuas do top |
| `top-rewards` | `holograms/top-rewards.yml` | Prêmios do top |
| `public-top` | `holograms/public-top.yml` | Top no site |
| `cases` | `cases/cases-settings.yml` | Caixas |
| `clan-system` | `clans/clan-system.yml` | Clãs |
| `web-panel` | `admin/web-panel.yml` | Painel web |
| `dupe-watch` | `admin/dupe-watch.yml` | Vigia de dupes |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Wipe de dinheiro agendado |
| `join-message` | `admin/join-message.yml` | Boas-vindas |
| `commands` | `admin/commands.yml` | Nomes dos comandos |

<a id="basics"></a>
## O básico: idioma, quem guarda o dinheiro, mapas, armazenamento

| Configuração | Padrão | O que faz |
|---|---|---|
| `config-version` | `1` | Versão do arquivo. Não altere. |
| `language` | `en` | Idioma das mensagens: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Cada jogador vê as mensagens no idioma do seu cliente Minecraft; o console usa `language`. |
| `startup-banner` | `true` | O logo do IB Economy com versão, armazenamento, moedas e funções no console ao iniciar. `false` — uma linha curta. |
| `economy-provider` | `ibeconomy` | Quem guarda o dinheiro. `ibeconomy` — este plugin (recomendado), ele se registra no Vault e assume `/balance /pay /baltop`. Um nome de plugin (`CMI`, `Essentials`, `XConomy`...) — esse plugin guarda a moeda principal, o IB Economy adiciona moedas e funções pelo Vault. `auto` — outro plugin de economia, se encontrado. |
| `external-mode.disable-own-balance-commands` | `true` | Quando outro plugin guarda o dinheiro, nossos `/balance /pay /baltop /paytoggle /eco` não são registrados para não conflitar. |
| `world-groups` | `{}` | Mapas. Mundos de um grupo dividem o saldo: `survival_group: [survival, survival_nether, survival_the_end]`. Mundos não listados ficam no grupo `default`. Não renomeie um grupo que já tem dinheiro. |
| `group-names` | `{}` | Nomes dos mapas para os jogadores: `survival_group: "Sobrevivência"` ou um por idioma (`en: "Anarchy"`, `pt: "Anarquia"`). |
| `no-income-maps` | `[hub]` | nesses mapas não se ganha dinheiro por mapa: `/sell` e sell all, placas de venda, comerciantes sem mapa próprio, mobs e minério, câmbio para dólares, empréstimos, troca de cheques, códigos promo em dólares, o banco e os depósitos a prazo. Rubis (moeda global) não são limitados. `[]` — sem limite. [Hub e mapas fechados](GUIDE.pt.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — arquivo `data.db`, nada a configurar. `mysql` — MySQL/MariaDB (necessário para rede de servidores). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | Conexão MySQL. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Opções extras da conexão. |
| `storage.mysql.pool-size` | `4` | Quantas conexões ficam abertas. |
| `storage.table-prefix` | `ibeco_` | Prefixo das tabelas do plugin. |
| `storage.autosave-seconds` | `5` | Com que frequência os saldos alterados são gravados no banco. Ao desligar, tudo é gravado. |
| `storage.offline-cache-minutes` | `5` | Por quanto tempo os saldos de jogadores offline ficam na memória após o uso. |
| `history.enabled` | `true` | Registrar cada operação (quem, quanto, onde, por quê) para `/history` e `/eco history`. |
| `history.keep-days` | `90` | Dias de histórico guardados. |
| `format.thousands-separator` | `" "` | Separador de milhares: `1 500`. |
| `format.decimal-separator` | `"."` | Separador decimal: `1 500.50`. |

**Rede de servidores** (`network`). Um servidor — deixe `enabled: false` e não mexa. Vários servidores atrás de BungeeCord/Velocity com dinheiro compartilhado: em cada um `storage.type: mysql` com o mesmo banco, `network.enabled: true`, um `server-name` único, as mesmas `currencies/` e `world-groups`. Precisa de reinício. Passo a passo, com exemplos prontos para três servidores: [guia da rede](NETWORK.pt.md).

| Configuração | Padrão | O que faz |
|---|---|---|
| `network.enabled` | `false` | Ligar o modo rede. |
| `network.server-name` | `""` | Nome único deste servidor (`survival`, `skyblock`). |
| `network.sync` | `database` | Como os servidores ficam sabendo das mudanças: `database` (tabela `ibeco_sync`, nada a instalar, atraso de uns `poll-millis`) ou `redis` (instantâneo, precisa de Redis). |
| `network.poll-millis` | `500` | Com que frequência o banco é verificado no modo `database`. |
| `network.run-global-tasks` | `true` | Impostos, loteria, depósitos e outras tarefas comuns. Deixe `true` em todos: um servidor é escolhido sozinho, e se desligar, outro assume. `false` — este servidor nunca as faz. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Conexão Redis; `username` só para Redis 6+ com ACL. |

| Configuração | Padrão | O que faz |
|---|---|---|
| `hooks.vault` | `true` | Registrar no Vault (moeda principal). |
| `hooks.vault-unlocked` | `true` | Registrar no VaultUnlocked (todas as moedas). |
| `hooks.route-transfers-to-sender-group` | `true` | Quando uma loja ou mercado move dinheiro entre jogadores pelo Vault, quem recebe ganha no mapa de quem enviou. |

<a id="transfers-top-rewards"></a>
## Transferências, top, recompensas

| Configuração | Padrão | O que faz |
|---|---|---|
| `pay.offline-income-message` | `true` | Ao entrar, dizer quanto dinheiro chegou enquanto o jogador estava fora. |
| `pay.confirm-above` | `10000` | Transferências a partir deste valor pedem confirmação num menu. `0` — nunca. |
| `pay.requests` | `true` | `/payrequest` — pedir dinheiro a um jogador (botões Pagar / Recusar). |
| `pay.min-playtime-minutes` | `60` | Dar dinheiro (`/pay`, notas, contas compartilhadas) só depois de tantos minutos de jogo. Barra contas alternativas novas. `0` — sem limite. `ibeconomy.bypass.playtime` ignora. |
| `top.size` | `100` | Quantos jogadores o top guarda. |
| `top.refresh-seconds` | `60` | Com que frequência o top é recalculado. |
| `top.menu` | `true` | `/baltop` abre um menu com cabeças; `false` — texto no chat. |

**Recompensa por tempo de jogo** (`playtime-rewards`): dinheiro a cada N minutos de jogo ativo; tempo AFK não conta.

| Configuração | Padrão | O que faz |
|---|---|---|
| `enabled` | `true` | Ligado/desligado. |
| `interval-minutes` | `30` | Com que frequência a recompensa é paga. |
| `disabled-maps` | `[hub]` | Mapas onde o tempo não conta. |
| `afk-minutes` | `5` | Quem não faz nada por mais tempo está AFK. |
| `mode` | `best` | `best` — só a maior recompensa que o jogador tem permissão; `all` — todas que se aplicam. |
| `rewards.<nome>.permission` | `""` / `ibeconomy.reward.vip` | Quem recebe. Vazio — todos. Qualquer nome de permissão serve. |
| `rewards.<nome>.currency` | `""` | Moeda da recompensa. |
| `rewards.<nome>.amount` | `50` / `100` | Valor. |
| `rewards.<nome>.commands` | `[]` | Comandos do console ao pagar, `%player%` é o nome. |
| `rewards.<nome>.maps` | `[]` | Só nestes mapas (vazio — em todos). Assim cada mapa paga diferente. |

<a id="banknotes-bank-exchange"></a>
## Notas, banco, câmbio

**Notas** — `/withdraw <valor> [moeda]` transforma dinheiro num item; clique direito resgata. Cada nota funciona uma vez; uma cópia duplicada não.

| Configuração | Padrão | O que faz |
|---|---|---|
| `banknotes.enabled` | `true` | Ligado/desligado. |
| `banknotes.material` | `PAPER` | Item da nota. |
| `banknotes.minimum` | `1` | Menor nota. |
| `banknotes.same-map-only` | `true` | Resgatada só no mapa onde foi escrita, então o dinheiro da anarquia não chega à sobrevivência. |
| `banknotes.personal` | `true` | `/withdraw <valor> [moeda] <jogador>` — só esse jogador pode resgatar (`ibeconomy.banknote.personal`). |

**Banco** — `/bank`: poupança com juros. Lojas e `/pay` não gastam o dinheiro do banco.

Arquivos: `economy/bank.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `bank.enabled` | `true` | Ligado/desligado. |
| `bank.currency` | `""` | Moeda do banco. |
| `bank.interest-interval-minutes` | `60` | Com que frequência os juros entram. |
| `bank.interest-only-online` | `true` | Juros só para jogadores online. |
| `bank.afk-minutes` | `5` | Jogadores AFK não recebem juros. `0` — todos recebem. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Quanto cabe no nível. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Juros por pagamento. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Teto de um pagamento (`0` — sem teto). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Preço do nível (`/bank upgrade`). Adicione mais níveis do mesmo jeito. |

**Câmbio** — `/exchange <de> <para> <valor>`.

| Configuração | Padrão | O que faz |
|---|---|---|
| `exchange.enabled` | `true` | Ligado/desligado. |
| `exchange.fee-percent` | `0` | Taxa em porcentagem (para o tesouro). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` significa 1 a = N b. Só as direções listadas funcionam. Não permita câmbio nos dois sentidos entre uma moeda por mapa e uma do servidor todo, senão o dinheiro passa de um mapa a outro. |
| `exchange.credit-maps` | `[]` | Mapas dos botões ao trocar no hub (`no-income-maps`): ali `/exchange` pergunta no chat em qual mapa creditar os dólares, como `/daily`; também `/exchange rubies dollars 5 virus`. `[]` — todos os mapas menos `no-income-maps`. |

<a id="service"></a>
## Discord, backups, menu de admin, contas compartilhadas, proteção, painel web

Arquivos: `admin/web-panel.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `discord.enabled` | `false` | Notificações num canal do Discord via webhook. |
| `discord.webhook-url` | `""` | Configurações do canal → Integrações → Webhooks → copiar URL. |
| `discord.large-transfer` | `10000` | Avisar transferências a partir deste valor. |
| `discord.admin-actions` | `true` | Avisar give/take/set de admin, resets, importações. |
| `discord.donations` | `true` | Avisar recargas de doação. |
| `backups.every-hours` | `24` | Backup automático dos saldos a cada N horas (`0` — só manual, `/ibe backup`). |
| `backups.keep` | `7` | Quantos backups recentes são guardados. Restaurar: `/ibe restore <arquivo>`. |
| `backups.full` | `true` | cópia completa junto com os saldos (1.6.0). [→](GUIDE.pt.md#full-backup) |
| `backups.full-keep` | `5` | quantas guardar |
| `backups.history-days` | `30` | quantos dias de histórico levar, 0 — tudo |
| `backups.files-in-mysql` | `true` | manter uma cópia dos arquivos do plugin no próprio banco MySQL (1.6.0). [→](GUIDE.pt.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: valor de um clique; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — uma conta para clã, cidade ou equipe; membros depositam e sacam. |
| `shared-accounts.max-per-player` | `3` | Quantas contas um jogador pode ter. |
| `protection.enabled` | `true` | Vigia quem recebe dinheiro demais rápido demais e avisa os admins (`ibeconomy.protection.alerts`) e o Discord. |
| `protection.window-minutes` | `10` | Janela de tempo da verificação. |
| `protection.freeze` | `false` | `true` — congelar esse jogador na hora (sem transferências, notas, câmbio ou saques do banco) até `/ibe unfreeze <jogador>`. |
| `protection.limits.<moeda>` | `dollars: 100000`, `rubies: 1000` | Limite por janela. Moedas sem linha não são verificadas. |
| `web-panel.enabled` | `false` | Página de admin no navegador (só leitura): totais, top, busca de jogador, histórico, estatísticas. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — só esta máquina (use um túnel SSH). |
| `web-panel.port` | `8765` | Porta; abra no seu host. |
| `web-panel.token` | `""` | Token de acesso; vazio — criado em `web-token.txt`. Para internet, coloque HTTPS na frente. |

<a id="treasury-and-taxes"></a>
## Tesouro e impostos

**Tesouro** — impostos, taxas e perdas não somem, vêm para cá; prêmios e empréstimos podem sair daqui. `/treasury` — ver; admins: `give`, `take`, `add`.

Arquivos: `economy/treasury.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `treasury.enabled` | `true` | Ligado/desligado. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Nome do comando e apelidos. |
| `treasury.collect.<origem>` | `true` | O que vai para o tesouro: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — esse dinheiro simplesmente sai da economia. |

**Imposto sobre riqueza** — a cada `interval-hours` é cobrada uma porcentagem do que passa de `threshold`. Exemplo: limite 1 000 000, 0.5%, saldo 3 000 000 → imposto 10 000.

| Configuração | Padrão | O que faz |
|---|---|---|
| `wealth-tax.enabled` | `false` | Ligado/desligado. |
| `wealth-tax.interval-hours` | `24` | Com que frequência. |
| `wealth-tax.threshold` | `1000000` | Dinheiro abaixo disso nunca paga. |
| `wealth-tax.percent` | `0.5` | Porcentagem da parte acima do limite. |
| `wealth-tax.currencies` / `maps` | `[]` | Só estas moedas / mapas (vazio — todos). |
| `wealth-tax.exempt-players` | `[]` | Nomes que nunca pagam (e a permissão `ibeconomy.tax.exempt`). |

**Imposto sobre inativos** — quem está fora há `after-days` dias perde uma porcentagem a cada `interval-hours`; o dinheiro volta para a economia.

| Configuração | Padrão | O que faz |
|---|---|---|
| `inactive-tax.enabled` | `false` | Ligado/desligado. |
| `inactive-tax.after-days` | `60` | Dias sem entrar. |
| `inactive-tax.interval-hours` | `24` | Com que frequência. |
| `inactive-tax.percent` | `5` | Porcentagem do saldo. |
| `inactive-tax.min-balance` | `1000` | Nunca abaixo disso. |
| `inactive-tax.currencies` / `maps` | `[]` | Só estes (vazio — todos). |

<a id="loans-deposits-undo-stats"></a>
## Empréstimos, depósitos a prazo, desfazer, estatísticas

**Empréstimos do servidor** — `/loan take <valor>`, `/loan repay [valor|all]`.

Arquivos: `economy/loans.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `loans.enabled` | `true` | Ligado/desligado. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Comando. |
| `loans.currency` | `""` | Moeda. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Tamanho do empréstimo. |
| `loans.max-by-bank-level.<nível>` | `2: 10000`, `3: 25000` | Empréstimos maiores para níveis de banco mais altos. |
| `loans.interest-percent` | `10` | Dívida = valor + esta porcentagem. |
| `loans.term-days` | `7` | Dias para pagar. |
| `loans.min-playtime-hours` | `5` | Horas de jogo necessárias para pedir. |
| `loans.from-treasury` | `false` | `true` — empréstimos saem do tesouro (tesouro vazio — sem empréstimos). |
| `loans.overdue.fine-percent` | `5` | Multa única por atraso. |
| `loans.overdue.block-transfers` | `true` | Atrasados não podem usar `/pay` nem escrever notas. |
| `loans.overdue.auto-collect` | `true` | A dívida é cobrada do saldo automaticamente. |

**Depósitos a prazo** — `/termdeposit open <plano> <valor>`: o dinheiro fica preso alguns dias e volta com juros; `close <id>` antes — sem juros.

Arquivos: `economy/term-deposits.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `term-deposits.enabled` | `true` | Ligado/desligado. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Comando. |
| `term-deposits.currency` | `""` | Moeda. |
| `term-deposits.max-active` | `3` | Depósitos ao mesmo tempo por jogador. |
| `term-deposits.interest-from-treasury` | `false` | `true` — o tesouro paga os juros (nenhum se faltar). |
| `term-deposits.plans.<plano>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Planos: duração, juros, valor mínimo e máximo. Adicione os seus. |
| `undo.enabled` | `true` | `/eco undo <id>` desfaz uma operação de `/eco history`; uma transferência volta a quem enviou. |
| `stats.enabled` | `true` | `/eco stats [dias]` e a página de estatísticas do painel web: dinheiro criado e retirado. |
| `stats.keep-days` | `200` | Dias de registros diários guardados. |

<a id="pvp-and-games"></a>
## Perda ao morrer, recompensa por cabeça, diária, loteria, cara ou coroa

**Perda ao morrer** — os jogadores perdem parte do saldo ao morrer (só nos mapas listados).

| Configuração | Padrão | O que faz |
|---|---|---|
| `death-loss.enabled` | `false` | Ligado/desligado. |
| `death-loss.maps` | `[anarchy]` | Onde funciona. |
| `death-loss.only-pvp` | `true` | Só se um jogador matou. |
| `death-loss.percent` | `10` | Porcentagem do saldo. |
| `death-loss.max` | `0` | Teto (`0` — nenhum). |
| `death-loss.min-balance` | `0` | Abaixo disso nada se perde. |
| `death-loss.to` | `killer` | Para onde vai o dinheiro: `killer`, `banknote` (cai como nota), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | O mesmo quando nenhum jogador matou (`only-pvp: false`). |

Não afeta: `ibeconomy.deathloss.exempt`; o seguro pode cobrir.

**Recompensa por cabeça** — `/bounty set <jogador> <valor>`; mate o alvo para receber.

| Configuração | Padrão | O que faz |
|---|---|---|
| `bounty.enabled` | `true` | Ligado/desligado. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Comando. |
| `bounty.currency` | `""` | Moeda. |
| `bounty.min` / `max` | `100` / `0` | Limites (`0` — sem máximo). |
| `bounty.fee-percent` | `5` | Taxa ao colocar (para o tesouro). |
| `bounty.expire-days` | `7` | As não cobradas voltam para quem colocou. |
| `bounty.maps` | `[]` | Só nestes mapas. |
| `bounty.disabled-maps` | `[hub]` | Aqui não é possível colocar recompensas (o hub); ela é ganha no mapa onde foi colocada. |
| `bounty.menu` | `true` | `/bounty list` como menu. |
| `bounty.discord` | `true` | Anunciar no Discord. |

**Recompensa diária** — `/daily`.

Arquivos: `game/daily.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `daily.enabled` | `true` | Ligado/desligado. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Comando. |
| `daily.currency` | `""` | Moeda. |
| `daily.amount` | `100` | Recompensa base. |
| `daily.streak-bonus` | `50` | Extra por cada dia seguido. |
| `daily.max-streak` | `7` | A sequência para de crescer aqui. |
| `daily.cooldown-hours` | `20` | Horas entre recompensas. |
| `daily.reset-after-hours` | `48` | Faltou mais que isso — a sequência recomeça. |
| `daily.multipliers.<permissão>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Multiplicador por permissão; vale o maior. Qualquer nome de permissão serve. |
| `daily.disabled-maps` | `[]` | Sem `/daily` ali. |
| `daily.remind-on-join` | `true` | Lembrar ao entrar quando estiver pronta. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | No hub, `/daily` mostra botões de mapas e o jogador escolhe. |
| `daily.reward-maps` | `[]` | Mapas para onde a recompensa pode ir (vazio — todos). `/daily <mapa>` — direto para lá. |
| `daily.choose-map` | `true` | `false` — "indisponível aqui" em vez de botões. |

**Loteria** — `/lottery buy [quantidade]`.

| Configuração | Padrão | O que faz |
|---|---|---|
| `lottery.enabled` | `true` | Ligado/desligado. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Comando. |
| `lottery.currency` | `""` | Moeda. |
| `lottery.ticket-price` | `100` | Preço de um bilhete. |
| `lottery.max-tickets` | `10` | Bilhetes por jogador por sorteio. |
| `lottery.draw-every-hours` | `24` | Com que frequência há sorteio. |
| `lottery.treasury-percent` | `10` | Parte do prêmio acumulado para o tesouro. |
| `lottery.min-players` | `2` | Com menos jogadores o prêmio acumula. |
| `lottery.broadcast` / `discord` | `true` | Anunciar o vencedor. |

**Cara ou coroa** — desde a 1.3.3 no [cassino](#casino) (`casino.coinflip`); a antiga seção `coinflip:` é movida sozinha.

<a id="selling-and-shops"></a>
## Venda, loja de doações, assinaturas, moedas, clãs

**Venda ao servidor** — `/sell hand|all|<item>`, `/worth [item]`. Os preços ficam em `shops/prices.yml`.

Arquivos: `shops/sell.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `sell.enabled` | `true` | Ligado/desligado (os preços funcionam igual para placas `[SellAll]`). |
| `sell.command` / `aliases` | `sell` / `[]` | Comando. |
| `sell.worth-command` | `worth` | Nome do comando de preços (vazio — nenhum). |
| `sell.currency` | `""` | Moeda. |
| `sell.daily-limit` | `50000` | Quanto um jogador pode ganhar vendendo por dia (`0` — sem limite). |
| `sell.plain-items-only` | `true` | Itens com nome ou encantados não são comprados. |
| `sell.damaged-items` | `scaled` | 1.4.8: ferramentas e armaduras gastas: `scaled` — preço × durabilidade restante, `full` — preço cheio, `none` — não compradas. |
| `sell.disabled-maps` | `[]` | Sem venda ali. |
| `sell.floating.enabled` | `false` | Preços flutuantes: vender muito baixa o preço. |
| `sell.floating.step` | `640` | A cada tantos itens vendidos... |
| `sell.floating.drop-percent` | `5` | ...o preço cai esta porcentagem... |
| `sell.floating.min-percent` | `30` | ...mas não abaixo desta porcentagem do base. |
| `sell.floating.recover-percent-per-hour` | `10` | Os preços se recuperam a cada hora. |

**Loja de doações** — `/donateshop`, um menu de `shops/shop.yml` que executa comandos do console.

| Configuração | Padrão | O que faz |
|---|---|---|
| `donation-shop.enabled` | `true` | Ligado/desligado. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Comando. |
| `donation-shop.currency` | `rubies` | Moeda padrão dos itens. |
| `donation-shop.disabled-maps` | `[hub]` | Mapas onde `shops.default` não abre (uma seção própria, `shops.hub`, funciona). |

**Assinaturas** — pagamentos regulares: imposto de proteção, taxa VIP, o que quiser. `/subscriptions` — o que é cobrado e quando.

Arquivos: `economy/subscriptions.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `subscriptions.enabled` | `false` | Ligado/desligado. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Comando. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — este pagamento está desligado (os exemplos estão). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Nome para os jogadores. `{t:chave}` — um texto do lang no idioma do jogador (`{t:sub-name-privat-tax}` — «Imposto de proteção»). |
| `list.<id>.permission` | `group.vip` | Quem paga (jogadores com esta permissão). Vazio — todos. |
| `list.<id>.currency` | `""` | Moeda. |
| `list.<id>.amount` | `1000` | Valor fixo. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Um número de um placeholder: `%ibeco_privat_count%` — as proteções de bloco do jogador (sem PlaceholderAPI), ou um do PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...cada unidade custa isto. |
| `list.<id>.every-days` | `30` | Com que frequência. |
| `list.<id>.to` | `treasury` | `treasury` ou `none`. |
| `list.<id>.retry-hours` | `24` | Sem dinheiro suficiente — tentar de novo depois. |
| `list.<id>.maps` | `[]` | 1.4.3: de qual saldo de mapa cobrar (ex. `[survival]` — onde ficam as proteções), esteja o jogador onde estiver. Vazio — o mapa atual do jogador, mas nunca no hub (`no-income-maps`): lá nada é cobrado e não aparece «não pago», o pagamento espera o jogador entrar num mapa. |
| `list.<id>.on-success` / `on-fail` | `[]` / comandos | Comandos do console após pagar / quando o jogador não consegue pagar (por ex. tirar o cargo). |

**Moedas físicas** — `/coins withdraw <valor>` dá moedas como itens, `/coins deposit [hand|all]` recebe de volta. O servidor conta as moedas emitidas, então cópias são recusadas.

| Configuração | Padrão | O que faz |
|---|---|---|
| `coins.enabled` | `true` | Ligado/desligado. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Comando. |
| `coins.currency` | `""` | Moeda. |
| `coins.name` | `"&6Coin %value%"` | Nome do item. |
| `coins.same-map-only` | `true` | Depositar só no mapa onde foram tiradas. |
| `coins.right-click-deposit` | `true` | Clique direito numa moeda para depositar. |
| `coins.denominations.<valor>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Valor → item. |

**Banco do clã** — `/clanbank`, funciona com qualquer plugin de clãs pelo PlaceholderAPI.

Arquivos: `clans/clan-system.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Clãs próprios: liga/desliga, próprios ou de outro plugin (`auto`, `own`, `other`), lista de outros plugins de clãs, comandos. As demais opções estão em `clans/clans.yml`. [→](GUIDE.pt.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Interruptores das partes: base, tarefas, reforços, salários, alianças, guerras, pontos. [→](GUIDE.pt.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Cada opção é explicada no próprio arquivo. [→](GUIDE.pt.md#clan-system) |
| `clans.enabled` | `true` | Ligado/desligado. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Comando. |
| `clans.currency` | `""` | Moeda. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Dá o nome do clã (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Diz se o jogador é o líder (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Valores que significam "líder". Só líderes sacam. |
| `clans.show-in-top` | `false` | Bancos de clã no top. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Membros pagam regularmente ao banco do clã. |

<a id="bot-notifications-trade"></a>
## Bot do Discord, notificações, limites, doações, menu de pagamento, troca

Arquivos: `shops/donations.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [jogador]` e `!top [moeda]` no Discord (precisa de DiscordSRV; vincule a conta com `/discord link`). |
| `discord-bot.prefix` | `!` | Prefixo dos comandos. |
| `discord-bot.channels` | `[]` | Ids dos canais onde o bot responde (vazio — todos). |
| `discord-bot.top-map` | `default` | Mapas que `!top` mostra: um, uma lista ou `all`. |
| `discord-bot.top-size` | `10` | Posições em `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Nomes dos comandos do bot. |
| `notifications.enabled` | `true` | "+500$" acima da barra rápida e um som quando o dinheiro chega. |
| `notifications.actionbar` | `true` | Mostrar na barra de ação. |
| `notifications.sound` | `entity.experience_orb.pickup` | Som (vazio — nenhum). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Volume e tom. |
| `notifications.income-only` | `true` | Só dinheiro que entra. |
| `notifications.min-amount` | `0` | Valores menores sem aviso. |
| `notifications.types` | `[]` | Só estes tipos de operação (vazio — todos). |
| `pay-limit.enabled` | `true` | Limite diário de `/pay` (contra venda de dinheiro do jogo). |
| `pay-limit.limits.<moeda>` | `dollars: 100000`, `rubies: 500` | Limite por dia. Sem limite: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <jogador> <valor> <id-pagamento>` para lojas de doação (Tebex, EasyDonate). Um id de pagamento nunca é entregue duas vezes. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Comando. |
| `donations.console-only` | `true` | Só o console/RCON pode usar; `false` — também jogadores com `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Moeda de doação. |
| `donations.broadcast` | `false` | Anunciar recargas no chat. |
| `donations.bonus` | `{}` | Bônus de recarga: `1000: 10` — a partir de 1000, +10%. |
| `pay-menu.enabled` | `true` | `/pay` sem argumentos abre um menu de cabeças → valor → confirmação. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Botões de valor; "Outro valor" é digitado no chat. |
| `pay-menu.all-currencies` | `true` | Botão para trocar de moeda. |
| `pay-menu.hide-vanished` | `true` | Esconder admins invisíveis. |
| `trade.enabled` | `true` | `/trade <jogador>` — janela segura para itens e dinheiro; os dois confirmam. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Comando. |
| `trade.max-distance` | `32` | Quão perto os jogadores devem estar (`0` — em qualquer lugar do mesmo mapa). |
| `trade.same-map` | `true` | Troca só no mesmo mapa: itens e dinheiro não passam de um mapa para outro, nem com `max-distance: 0`. |
| `trade.currency` | `""` | Moeda. |
| `trade.money-buttons` | `[100, 1000, 10000]` | Botões "+valor". |

<a id="signs-holograms-greeting"></a>
## Placas, hologramas, top público, boas-vindas, atualizações

**Placas.** A linha 1 é a etiqueta. `[Buy]` — comprar do servidor, `[Sell]` — vender ao servidor (admins criam). `[Trade]` num baú — loja de jogador. `[SellAll]` — vende todo o inventário pelos preços de `shops/prices.yml`. Linha 2 — quantidade, linha 3 — item (`hand` — o da mão), linha 4 — preço (`100`, `100 rubies`, para `[Trade]` `B 100 : S 60`).

Arquivos: `shops/signs.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `signs.enabled` | `true` | Ligado/desligado. |
| `signs.currency` | `""` | Moeda padrão. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Etiquetas da linha 1. |
| `signs.colors.*` | `&1` | Cor da etiqueta. |

**Hologramas** — integrados (TextDisplay, 1.19.4+). `/ibholo create [nome] <modelo> [argumento]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Modelos, textos, cores e animações estão em `holograms/holograms-templates.yml` (o arquivo explica cada opção); os hologramas colocados, em `holograms/holograms.yml`.

Arquivos: `holograms/holograms-settings.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `holograms.enabled` | `true` | Ligar/desligar. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Comando. |
| `holograms.size` | `10` | Posições num top novo (`/ibholo set <nome> size` altera um). |
| `holograms.animations` | `true` | Animações de todos os hologramas (um: `/ibholo set <nome> animation on/off`). |
| `holograms.animation-ticks` | `2` | Velocidade dos quadros: `2` — 10 por segundo, mais — mais lento. |
| `holograms.clicks` | `true` | Cliques em hologramas e botões. |
| `holograms.click-cooldown-ms` | `600` | Pausa entre cliques de um jogador. |
| `holograms.view-distance` | `48` | De que distância um holograma é atualizado e um pessoal é mostrado. |
| `holograms.height` | `1.2` | Quantos blocos acima dos seus pés um holograma novo é colocado. |
| `holograms.separator` | `"&8&m       …"` | A linha `{line}` nos modelos. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Quais operações contam como ganhos para `week` e `day`. Adicione `PAY_IN` para contar também transferências. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — um fundo sob o texto, `lines` — uma faixa por linha, `none` — sem fundo; o espaço entre faixas em partes de linha. `padding-top`/`padding-bottom` aceitam frações (0.5). Por holograma: `/ibholo set <nome> background-mode|line-spacing|padding-top <valor>`. [Hologramas próprios](GUIDE.pt.md#holograms). |

**Top público** — uma página web para jogadores: top geral, semanal e diário. Sem login.

Arquivos: `holograms/public-top.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `public-top.enabled` | `true` | Ligado/desligado. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Endereço e porta. |
| `public-top.title` | `""` | Título da página (vazio — o padrão de `lang/`). |
| `public-top.language` | `""` | Idioma da página (vazio — `language`). |
| `public-top.size` | `25` | Posições mostradas. |
| `public-top.currencies` / `maps` | `[]` | Quais (vazio — todas). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Imagens de cabeças (vazio — nenhuma). |
| `public-top.head-source` | `skin` | `skin` — cabeças pela skin do jogador no servidor (CMI, SkinsRestorer, também offline; a página serve `/head/<uuid>.png`); `url` — só `head-url`, como antes. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Cor principal da página. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Com que frequência os dados atualizam. |

**Boas-vindas ao entrar** — uma cabeça desenhada com blocos e o dinheiro em cada mapa, banco, posição no top, empréstimo, diária e botões. Teste: `/ibe welcome [jogador]`.

Arquivos: `admin/join-message.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `join-message.enabled` | `true` | Ligado/desligado. |
| `join-message.delay-ticks` | `20` | Atraso após entrar (20 ticks = 1 s). |
| `join-message.wait-for-login` | `true` | Com AuthMe — mostrar após `/login`. |
| `join-message.cmi-hint` | `true` | Dica no console se o CMI também der boas-vindas. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | A cabeça 8×8. |
| `join-message.head.wait-seconds` | `5` | Quantos segundos esperar a skin antes da saudação (plugins de skin a aplicam 1–3 s após entrar). 1.4.5. |
| `join-message.maps` | `[]` | Mapas mostrados (vazio — todos). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Nunca mostrados. |
| `join-message.chat-width` | `320` | Largura do chat em pixels: uma linha longa da saudação quebra e fica ao lado da cabeça. |
| `join-message.hide-empty-maps` | `false` | Pular mapas sem nada. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Quais linhas mostrar. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Comandos dos botões (vazio — sem botão). |
| `join-message.extra-lines` | `[]` | Suas próprias linhas (cores e placeholders funcionam). |

**Verificação de atualizações** — procura uma versão nova e avisa os admins (`ibeconomy.update.notify`). Nada é instalado sozinho. `/ibe update` verifica agora.

| Configuração | Padrão | O que faz |
|---|---|---|
| `update-check.enabled` | `true` | Ligado/desligado. |
| `update-check.notify-admins` | `true` | Avisar admins ao entrar. |
| `update-check.interval-seconds` | `3600` | Com que frequência (pelo menos 60). |
| `update-check.source` | `auto` | `auto` — Spigot e depois GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Usar GitHub quando o Spigot não responde. |
| `update-check.spigot-resource-id` | `141083` | Página do plugin no Spigot. |
| `metrics` | `true` | Estatística anônima do [bStats](https://bstats.org): servidores, jogadores online, versões, país. Desde 1.5.4 também: funções usadas na semana, o que está desligado ou ligado, idioma, número de mapas e moedas, armazenamento, plugins vizinhos, total de jogadores, clãs, hologramas, comerciantes e operações. Só números e nomes de funções: sem IP, apelidos, nomes do servidor, mapas ou moedas, nem valores em dinheiro. Desligar: `false` aqui ou `enabled: false` em `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Nomes dos comandos

`commands` renomeia os comandos principais. Cada um tem `enabled`, `name`, `aliases`; `enabled: false` — o comando não é registrado. Precisa de reinício.

Arquivos: `economy/bank.yml`

| Comando | Nome padrão | Apelidos padrão |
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

`commands.override-other-plugins: true` — pegar estes nomes mesmo que o CMI ou o EssentialsX os tenham registrado. As outras funções têm `command` e `aliases` na própria seção.

<a id="seasons-maps-realty"></a>
## Temporadas, dinheiro entre mapas, loja de regiões

Arquivos: `economy/map-transfer.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `seasons.enabled` | `true` | Antes de um reset do mapa (`/ibe reset`), o top do mapa é salvo como temporada; `/halloffame <mapa> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Comando. |
| `seasons.keep-top` | `10` | Posições salvas. |
| `seasons.backup-before-wipe` | `true` | Backup completo dos saldos antes de cada reset. |
| `map-transfer.enabled` | `true` | `/mapmoney <para> <valor>` — mover o seu próprio dinheiro para outro mapa, com taxa. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Comando. |
| `map-transfer.currency` | `""` | Moeda. |
| `map-transfer.no-return` | `true` | Depois de Anarquia → Sobrevivência, nunca Sobrevivência → Anarquia (sem vaivém). |
| `map-transfer.once` | `false` | Cada rota só uma vez. |
| `map-transfer.min` | `100` | Valor mínimo. |
| `map-transfer.daily-limit` | `0` | Por dia (`0` — sem limite). |
| `map-transfer.routes` | `[]` | Rotas permitidas: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — qualquer mapa. Sem rota — não permitido. |

**Loja de regiões** (precisa de WorldGuard 7). Crie uma região (`/rg define house1`) e depois `/realty add house1 sale 50000` ou `rent 5000 7`.

Arquivos: `land/realty.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `realty.enabled` | `true` | Ligado/desligado. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Comando. |
| `realty.currency` | `""` | Moeda padrão. |
| `realty.max-owned` | `3` | Regiões por jogador (`0` — sem limite; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` devolve esta porcentagem. |
| `realty.warn-hours` | `24` | Lembrete antes de acabar o aluguel. |
| `realty.confirm-menu` | `true` | Confirmar compras num menu. |
| `realty.label.enabled` | `true` | Placas "À venda" nos lados das casas. |
| `realty.label.new-houses` | `true` | Se casas novas as recebem. |
| `realty.label.sides` | `[north, south, east, west]` | Em quais lados. |
| `realty.label.height` | `1.2` | Base da placa acima do chão, em blocos. |
| `realty.label.template` | `house` | Modelo de `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` sem dias. |
| `realty.cleanup.min-days` | `180` | Menos é recusado (meio ano). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: % do preço que o dono recebe de volta quando a casa é retomada por inatividade (`0` — nada). |
| `realty.cleanup.auto` | `false` | 1.4.4: uma vez por dia retomar casas de donos ausentes há `auto-days` dias. |
| `realty.cleanup.auto-days` | `365` | Prazo da limpeza automática (um ano). [Como funciona](GUIDE.pt.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Ganhos e minas

**Ganhos** — dinheiro por mobs e minérios, pago uma vez por minuto.

Arquivos: `economy/earnings.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `earnings.enabled` | `true` | Ligado/desligado. |
| `earnings.currency` | `""` | Moeda. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Onde paga / onde nunca paga. |
| `earnings.ores-only-in-mines` | `false` | Minério paga só dentro de minas. |
| `earnings.action-bar` | `true` | Mostrar "+valor". |
| `earnings.vip-bonus-percent` | `0` | Extra para `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Mobs que pagam por chunk por janela: fazendas de mobs param de pagar. `0` — sem limite. |
| `earnings.chunk-window-minutes` | `10` | A janela. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Mobs de spawner, ovo, procriação, golens e slimes divididos não pagam. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Blocos colocados por jogadores não pagam. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Toque suave não paga. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Máximo que um jogador ganha por hora (`0` — sem teto). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Dinheiro por mob. |
| `earnings.ores.<BLOCO>` | `DIAMOND_ORE: 15`... | Dinheiro por minério. |

**Minas** — áreas que se enchem de minério sozinhas. Selecione com `/ibmine wand` (ou WorldEdit, ou `pos1`/`pos2`) e depois `/ibmine create <nome> [blocos|copy]`.

Arquivos: `game/mines-settings.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `mines.enabled` | `true` | Ligado/desligado. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Comando. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Mistura para `/ibmine create <nome>` (bloco: peso). |
| `mines.wand-item` | `GOLDEN_AXE` | Machado de seleção. |
| `mines.auto-pickup` | `true` | O que cai vai direto para o inventário de quem quebrou; o que não cabe fica no chão só para ele. |
| `mines.auto-pickup-exp` | `true` | A experiência do minério também vai direto para ele. |
| `mines.open-in-regions` | `true` | Uma mina nova dentro de outra região do WorldGuard (hub, spawn) deixa quebrar blocos só na própria mina |

Cada mina em `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — sem temporizador), `reset-percent` (encher quando tanto foi minerado).

<a id="more-features"></a>
## Imposto de renda, metas, indicações, seguro, empréstimos entre jogadores, proteção contra contas alternativas, códigos promo, Bedrock

| Configuração | Padrão | O que faz |
|---|---|---|
| `income-tax.enabled` | `false` | Uma porcentagem da renda vai para o tesouro. |
| `income-tax.currency` | `""` | Moeda. |
| `income-tax.percent` | `5` | Porcentagem. |
| `income-tax.min-income` | `0` | Rendas menores não pagam. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Renda tributada: também `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Sem imposto ali. |
| `server-goals.enabled` | `true` | Jogadores contribuem juntos: `/goal give <meta> <valor>`; ao chegar à meta, seus comandos rodam. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Comando. |
| `server-goals.announce-from` | `1000` | Anunciar contribuições a partir deste valor (`0` — nunca). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Ou crie no jogo: `/goal create`. |
| `referrals.enabled` | `true` | Um novato digita `/referral <quem-convidou>`; os dois ganham recompensa após um tempo de jogo. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Comando. |
| `referrals.currency` | `""` | Moeda. |
| `referrals.claim-within-minutes` | `60` | O novato deve indicar quem convidou dentro deste tempo de jogo. |
| `referrals.required-minutes` | `120` | Tempo de jogo antes do pagamento. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Recompensas. |
| `referrals.max-per-player` | `20` | Convites que contam por jogador. |
| `referrals.block-same-ip` | `true` | Não dá para convidar a própria conta alternativa. |
| `referrals.commands` | `[]` | Comandos (`%player%` — novato, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <dias>` — com seguro, você não perde dinheiro ao morrer. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Comando. |
| `insurance.currency` | `""` | Moeda. |
| `insurance.price-per-day` | `100` | Preço. |
| `insurance.max-days` | `30` | Seguro mais longo. |
| `insurance.cover-percent` | `100` | Quanto da perda é coberto. |
| `player-loans.enabled` | `true` | `/lend <jogador> <valor> <porcentagem> <dias>` — empréstimos entre jogadores. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Comando. |
| `player-loans.currency` | `""` | Moeda. |
| `player-loans.max-active-per-borrower` | `3` | Empréstimos ao mesmo tempo por devedor. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Limites de uma oferta. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Limites de valor (`0` — nenhum). |
| `player-loans.overdue-blocks-transfers` | `true` | Devedores atrasados não podem enviar dinheiro até pagar. |
| `alt-protection.enabled` | `true` | Verifica transferências entre jogadores do mesmo IP. |
| `alt-protection.mode` | `notify` | `notify` — permitir e avisar admins; `block` — recusar. |
| `alt-protection.remember-ips` | `5` | Últimos IPs lembrados por jogador. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | O que é verificado. Não verificado: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <código>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Comando. |
| `promo-codes.codes.<CÓDIGO>` | `{}` | `amount`, `currency`, `uses` (`0` — ilimitado), `per-player`, `expires` (`AAAA-MM-DD`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Jogadores Bedrock (Geyser + Floodgate) veem formulários em vez de menus de baú. |
| `bedrock-menus.max-buttons` | `54` | Botões por formulário. |

<a id="top-rewards"></a>
## Prêmios do top

Prêmios para os melhores jogadores de um período, separados em cada mapa.

Arquivos: `holograms/top-rewards.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `top-rewards.enabled` | `true` | Ligado/desligado. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Comando. |
| `top-rewards.currency` | `""` | Moeda. |
| `top-rewards.by` | `earned` | `earned` — quem mais ganhou no período (transferências não contam); `balance` — quem tem mais no fim. |
| `top-rewards.from-treasury` | `true` | Os prêmios saem do tesouro; se faltar, o prêmio diminui (`/treasury add`). `false` — dinheiro novo. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Quais mapas (vazio — todos) / quais pular. |
| `top-rewards.broadcast` / `discord` | `true` | Anunciar os vencedores. |
| `periods.<nome>.enabled` | `true` | Período ligado/desligado (`week`, `month` ou um seu). |
| `periods.<nome>.days` | `7` / `30` | Duração. |
| `periods.<nome>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Prêmio do 1º, 2º, 3º... lugar. |
| `periods.<nome>.commands` | `[]` | Comandos por lugar: uma lista por lugar, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Proteções por bloco

Um jogador coloca um bloco de proteção e surge uma região do WorldGuard em volta (precisa de WorldGuard 7). Cada mapa tem suas configurações em `maps`. Comandos: `/privat`, `/phome`.

Arquivos: `land/private-blocks.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `private-blocks.enabled` | `true` | Ligado/desligado. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Comando. |
| `private-blocks.home-command-enabled` | `true` | `/phome` ligado/desligado. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Comando de teleporte. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` sem dias. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: uma vez por dia remover proteções de jogadores ausentes há `auto-days` dias. |
| `private-blocks.cleanup.auto-days` | `365` | Prazo da limpeza automática (um ano). [Como funciona](GUIDE.pt.md#privat-cleanup). |
| `maps.<mapa>` | `anarchy`, `survival` | Um mapa de proteções, qualquer nome. Copie um bloco para adicionar outro. |

### Como funcionam `size` e `height`

O bloco de proteção é o centro. A região vai o mesmo número de blocos para cada lado:

- **Largura e comprimento** — `size`. O próprio bloco mais `(size − 1) / 2` blocos para cada lado: `size: 5` é 2 + 1 + 2 = 5 blocos. Use tamanhos ímpares (5, 7, 11...) para o bloco ficar bem no meio.
- **Altura** — `height` blocos **para baixo** a partir do bloco, a camada do próprio bloco e `height` blocos **para cima**. Altura total = `height` + 1 + `height`.
- **Um cubo** (anarquia) precisa de `height = (size − 1) / 2`:

| Tipo | `size` | `height` | Baixo + bloco + cima | Região |
|---|---|---|---|---|
| ferro | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| ouro | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| diamante | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| esmeralda | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| netherite | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — toda a altura do mundo, da rocha-mãe ao céu (padrão na sobrevivência). Uma proteção nunca é mais alta que o mundo.
- Qualquer forma é possível: `size: 11, height: 10` é 11×11 e 21 blocos de altura.
- Um `height` ou `size` novo vale só para proteções colocadas depois da mudança; as já colocadas mantêm o tamanho.
- A 1.2.2 transformou uma vez em cubos os tipos de anarquia com `height: 0`. Depois disso os valores são seus.

Configurações dentro de cada mapa (valor da anarquia / valor da sobrevivência):

Arquivos: `land/private-blocks.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `enabled` | `true` / `true` | Mapa ligado/desligado. |
| `worlds` | `[anarchy]` / `[survival]` | Mundos do mapa, nomes como na pasta do servidor (nether e end são mundos separados). Em outros mundos o bloco é normal. |
| `source` | `any` | `any` — qualquer bloco desses vira proteção (fabricado, minerado); `item` — só blocos de `/privat give` ou `/privat shop`. |
| `sneak-places-normal-block` | `true` | Agachado, coloca um bloco normal. |
| `limit` | `3` | Proteções por jogador no mapa. Mais: `ibeconomy.privat.limit.<n>` ou `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Jogadores por proteção (`/privat add`). |
| `priority` | `10` | Prioridade da região. Dê 10+ ao spawn e ao hub e as proteções nunca vão sobrepor. |
| `allow-inside-lower-priority` | `true` | Uma proteção pode ficar dentro de zonas maiores de prioridade menor; ali valem as regras dela. |
| `currency` | `""` | Moeda da loja, reparos e escudo. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Flags do WorldGuard de cada proteção nova. Qualquer flag serve (`use: deny`, `greeting: "texto"`). |
| `types.<tipo>.block` | `IRON_BLOCK`... | Bloco que vira proteção. Adicione seus tipos. |
| `types.<tipo>.name` | `""` | Nome para jogadores (vazio — `privat-type-<tipo>` de `lang/`). |
| `types.<tipo>.size` | `5 / 7 / 11 / 15 / 71` | Largura e comprimento. |
| `types.<tipo>.height` | anarquia `2 / 3 / 5 / 7 / 35`, sobrevivência `0` | `0` — toda a altura do mundo. `N` — N blocos para cima e N para baixo, veja acima. Altura nova — só para proteções novas. |
| `types.<tipo>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Vidas no início / após melhorias. |
| `types.<tipo>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Preço em `/privat shop`. `0` — não é vendido. Servidor novo: ferro, ouro, diamante, esmeralda. Depois de atualizar: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Aparência da janela: título, linhas (`0`: quantas forem necessárias), vidro da moldura e do preenchimento. Lugar de um bloco: `types.<tipo>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Janela de escolha do mapa no hub: título (vazio: o normal), vidro da moldura e do preenchimento. O `shop.frame` dos mapas não a muda. |
| `shop.group` | `""` | Mapas com a mesma palavra ficam sob um só botão na escolha do mapa. Vazio: automático, `anarchy1`, `anarchy2` → anarchy. |
| `types.<tipo>.repair-price` / `upgrade-price` | `500 / 5000` ... | Reparo por ponto / melhoria por nível. |
| `types.<tipo>.hidden` | — | `true` — o tipo é oculto desde o início. |
| `types.<tipo>.source` | `""`, netherite `item` | De onde vem o bloco: `any` — fabricado também, `item` — só comprado ou dado; vazio — como `source` do mapa. |
| `types.<tipo>.currency` | `""`, netherite `rubies` | Moeda do preço em `/privat shop` (`rubies` — rubis); vazio — como `currency` do mapa. |
| `damaged-by` | anarquia `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, sobrevivência `[]` | O que tira resistência. `[]` — proteções permanentes: sem corações, sem reparo nem melhoria no menu. |
| `damage-radius` | `4.0` | Explosões mais perto que isso tiram 1. Em 0 o bloco some e a proteção é removida. |
| `damage-when-cancelled` | `true` | Tirar resistência mesmo quando uma flag do WorldGuard cancelou a explosão. |
| `explosions-break-blocks` | `true` / `false` | TNT quebra blocos dentro da proteção dos outros (raids). |
| `raid.seconds` | `120` | Modo raid após um acerto: não dá para remover, reparar ou ligar o escudo. |
| `raid.notify` | `true` / `false` | Título, som e mensagem ao dono e aos membros. |
| `repair-delay-minutes` | `10` | Reparar só depois deste tempo desde a última explosão. |
| `shield.enabled` | `true` / `false` | Escudo anti-raid pago: explosões não fazem nada. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Moeda, preço, escudo mais longo, pausa entre escudos, opções do menu. |
| `hide.enabled` | `true` / `false` | Proteção oculta: só os membros veem o holograma. |
| `hide.currency` / `price` | `rubies` / `100` | O preço dela. |
| `effects.enabled` | `true` | Efeitos para membros dentro da proteção. |
| `effects.minutes` | `60` | Quanto dura um efeito comprado. |
| `effects.list.<efeito>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — dinheiro, `rubies`), `level`, `types` (vazio — todos os tipos), `icon`. |
| `enter-leave-message` | `chat` | Mensagem ao entrar ou sair da sua proteção: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Holograma acima do bloco. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Linhas: `type, owner, size, durability` (corações), `shield`, `id`. Resistência e escudo só aparecem onde o mapa os tem. Sem `lines` — automático. |
| `hologram.height` | `1.3` | Altura acima do bloco. |
| `hologram.view-range` | `0.5` | Distância de visão (`1.0` ≈ 64 blocos). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — remover ou mostrar o texto acima do seu bloco. |
| `border-seconds` | `5` | Borda de partículas após colocar. |
| `lightning-on-place` | `false` | Raio inofensivo ao colocar. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Sons. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Membros também podem se teleportar. |
| `home.from-worlds` | `[]` | De onde (vazio — de qualquer lugar). |
| `home.warmup-seconds` | `5` | Ficar parado antes do teleporte (admins — na hora). |
| `home.cooldown-seconds` | `60` | Pausa entre teleportes. |
| `shop.enabled` | `true` | `/privat shop` — comprar blocos de proteção. |
| `shop.worlds` | `[]` | Onde mais abre (por ex. o hub). |
| `shop.pay-map` | `""` | Dinheiro de qual mapa (vazio — o mapa onde o jogador está). |

<a id="traders"></a>
## Comerciantes (NPC)

Comerciantes próprios sem outros plugins: `/ibtrader create <id> [modelo|mob]`. Comerciantes e itens são salvos em `shops/traders.yml` — lá cada configuração de item é explicada (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Os modelos ficam em `shops/traders-templates.yml`: lá nomes e subtítulos são chaves como `{t:trader-preset-farmer}` e aparecem no idioma do servidor (`language`), então ao trocar o idioma os comerciantes se traduzem sozinhos. Desde 1.3.1 um `shops/traders.yml` antigo é dividido sozinho ao iniciar: os comerciantes colocados ficam, modelos próprios e alterados vão para `shops/traders-templates.yml` e uma cópia fica como `shops/traders.yml.1.3.0.bak`.

Arquivos: `shops/traders-settings.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `traders.enabled` | `true` | Ligar/desligar. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Comando de admin. |
| `traders.look-at-players` | `true` | Comerciantes novos viram-se para o jogador mais próximo. |
| `traders.remote-permission` | `""` | **Pelo menu — para todos (1.5.4).** Qualquer jogador abre um comerciante por botão de menu (`trader:ore-buyer`) sem ir ao NPC. Só para ranks? Escreva no `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (uma loja: `ibeconomy.trader.remote.ore-buyer`) e dê ao grupo. Clique esquerdo compra, direito vende. |
| `traders.animations` | `true` | Nome animado acima da cabeça. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Animação do nome (`none` — fixo). |
| `traders.label-background` | `"#90101018"` | Fundo do nome (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: o modelo de holograma do rótulo sobre os comerciantes (`holograms/holograms-templates.yml`): linhas, largura, fundo, tamanho, moldura, linhas pessoais. Próprio de um comerciante: `/ibtrader set <id> label <modelo>`. `""` — o rótulo simples (os dois ajustes acima). |
| `traders.buy-to-treasury` | `true` | O dinheiro das compras vai para o tesouro. |
| `traders.sell-from-treasury` | `false` | `true` — o tesouro paga o que o comerciante compra (sem dinheiro — sem negócio); `false` — dinheiro novo, como `/sell`. |

Permissões: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (todos) — negociar. No histórico e nas estatísticas as operações são `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Caixas

Caixas próprias sem outros plugins: `/ibcase create <id> <modelo>` transforma em caixa o bloco para o qual você olha. Caixas colocadas são salvas em `cases/cases.yml`; modelos em `cases/cases-templates.yml`: o conteúdo (`rewards` com `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), o preço (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity` e as seções `rarities`, `ranks` (grupos do LuckPerms com `weight`) e `totems` mágicos. Nomes `{t:key}` seguem o `language` do servidor. Chaves: `/ibcase givekey <jogador> <modelo> [quantidade] [virtual|item]`.

Arquivos: `cases/cases-settings.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `cases.enabled` | `true` | Liga/desliga. |
| `cases.disabled-maps` | `[hub]` | Mapas para os quais as caixas não funcionam. Uma caixa com mapa (`/ibcase create <id> <modelo> <mapa>`) paga para esse mapa mesmo no hub. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Comando. |
| `cases.animation` | `circle` | Num bloco: `circle` (padrão) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — veja o [guia](GUIDE.pt.md#case-animations). |
| `cases.menu-animation` | `roulette` | Sem bloco (holograma, NPC, `/ibe open`): `roulette` (padrão) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Saiu um cargo que o jogador já tem ou menor: `reroll` — outro prêmio; `compensate` — devolver a chave ou o dinheiro. |
| `cases.show-chances` | `true` | Porcentagens no menu. |
| `cases.broadcast` / `discord` | `true` / `true` | Anunciar prêmios de raridades com `broadcast: true` no chat / Discord. |
| `cases.command-open` | `false` | Jogadores podem abrir o menu de qualquer caixa com `/ibcase open <modelo>`. |
| `cases.hologram` / `animations` | `true` / `true` | O texto sobre o bloco / sua animação. |
| `cases.fireworks` | `true` | Fogos em prêmios épicos e lendários. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Animação do nome (`none` — parado). |
| `cases.label-background` | `"#90101018"` | Fundo do holograma (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Alturas acima do bloco e distância em que aparece. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Aparência de uma chave item. |
| `cases.history-size` | `20` | Quantos prêmios `/ibcase history` guarda. |
| `cases.above` | `none` | Sobre a caixa: `none` (só texto) · `key` · `preview` (prêmios em sequência). |
| `cases.effect` / `effect-color` | `ring` / `""` | Partículas ao redor de uma caixa: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; cor `#RRGGBB`. |

`animation`, `menu-animation` são padrões; `animation`, `effect`, `effect-color`, `above` e `hologram` podem ser definidos para cada caixa em `cases/cases-templates.yml` — a linha da caixa vale.

**Prêmios próprios de um mapa (1.5.0):** `maps` dentro de uma caixa em `cases/cases-templates.yml`. `maps: {}` — prêmios comuns em todo lugar. O nome do mapa é um grupo de `world-groups`, seu nome curto ou o nome de um mundo; um nome desconhecido gera aviso no console. Por comando: `/ibcase template map donate here copy|empty|reset` e `/ibcase addprize`. → [Uma caixa, prêmios próprios em cada mapa (1.5.0)](GUIDE.pt.md#case-maps)

Permissões: `ibeconomy.case.admin` (OP) — criar caixas, chaves e totens; `ibeconomy.case.use` (todos) — abrir. Operações de dinheiro no histórico: `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Placeholders: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<modelo>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Arquivos de moedas

Cada arquivo em `currencies/` é uma moeda; o nome do arquivo é o id dela (`dollars`, `rubies`). Copie um arquivo para adicionar uma moeda.

| Configuração | Padrão (dollars / rubies) | O que faz |
|---|---|---|
| `primary` | `true` / `false` | A moeda principal (Vault, lojas, empregos). Exatamente uma. |
| `enabled` | `true` | Ligado/desligado. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Nomes. |
| `symbol` | `$` / `♦` | Símbolo. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Como os valores aparecem. |
| `decimals` | `2` / `0` | Casas decimais. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Item nos menus. |
| `per-world-group` | `true` / `false` | `true` — saldo próprio em cada mapa; `false` — um para o servidor. |
| `starting-balance` | `500` / `0` | Dinheiro de um jogador novo. |
| `starting-balance-per-group` | `{}` | Por mapa: `hub_group: 0` (ou `/ibe startbalance`). |
| `max-balance` | `-1` | Máximo (`-1` — nenhum). |
| `allow-negative` / `min-balance` | `false` / `0` | Se pode ficar negativo e até onde. |
| `pay.enabled` | `true` | Pode ser enviada com `/pay`. |
| `pay.tax-percent` | `0` | Imposto de transferência. |
| `pay.minimum` | `1` | Menor transferência. |
| `pay.cooldown-seconds` | `0` / `5` | Pausa entre transferências. |
| `protected-from-wipes` | `false` / `true` | Um reset precisa de `--force`. |
| `permission` | `""` | Quem pode ver e usar (vazio — todos). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Comando próprio: `/rubies give|take|set`. |
| `show-in-top` | `true` | Aparece em `/baltop`. |

<a id="casino"></a>
## Cassino

Nove jogos e o menu `/casino` — [como funcionam](GUIDE.pt.md#casino). Desligado por padrão. `<jogo>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Arquivos: `game/casino.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `casino.enabled` | `true` | Liga/desliga todo o cassino (jogos de azar). |
| `casino.command` / `aliases` | `casino` / `[]` | O comando do menu. |
| `casino.allow-extra-currencies` | `false` | Pode apostar rubis e outras moedas extras (`false` — só a principal, seja o que for em `currency`). |
| `casino.daily-loss-limit` | `0` | Quanto um jogador pode perder por dia em todos os jogos juntos; `0` — sem limite. |
| `casino.broadcast-win` | `10000` | Anunciar no chat prêmios maiores que isto; `0` — nunca. |
| `casino.block-alts` | `true` | Sem jogos contra a própria conta alternativa (mesmo IP). |
| `casino.disabled-maps` | `[hub]` | Mapas pelos quais ninguém pode jogar, ex. `[hub]`. Um holograma, botão, NPC ou máquina com mapa joga pelo seu mapa mesmo no hub. |
| `casino.<jogo>.enabled` | `true` | Liga/desliga um jogo. |
| `casino.<jogo>.command` / `aliases` | — | O comando do jogo (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<jogo>.currency` | `""` | Moeda; `""` — a principal. |
| `casino.<jogo>.min` / `max` | `10` / `100000` · `50000` · `10000` | Limites de aposta (jogos entre jogadores 100000, contra o servidor 50000, caça-níqueis 10000). |
| `casino.<jogo>.daily-plays` | `10` · `0` | Jogadas por dia por jogador: contra o servidor `10`, entre jogadores `0`; `0` — sem limite. `ibeconomy.casino.unlimited` ignora. |
| `casino.<jogo>.quick-bets` | `[100, 1000, 5000, 10000]` | Botões de aposta nos menus do jogo. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Taxa do pote dos jogadores para o tesouro, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Apostas abertas por jogador no quadro · quanto tempo esperam. |
| `casino.coinflip.expire-seconds` | `60` | Quanto espera um desafio direto. |
| `casino.coinflip.broadcast-bet` | `10000` | Anunciar no chat apostas maiores que isto; `0` — nunca. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Duração da rodada após o segundo jogador · reembolso se ninguém entrar · jogadores por rodada. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Quanto espera um desafio · tempo para escolher. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Vantagem do servidor, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Tempo de apostas · velocidade do multiplicador · ponto mais alto. |
| `casino.roulette.round-seconds` | `30` | Tempo entre giros. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Pagamentos (× a aposta) para vermelho, preto, verde. |
| `casino.mines.default-mines` | `3` | Minas quando só o valor é dado. |
| `casino.tower.default-mode` | `medium` | `easy` (4 placas) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` abre o caça-níqueis em qualquer lugar (sem máquina). |
| `casino.slots.symbols` | 6 símbolos | Símbolos: `item`, `weight` (frequência), `pay3` (três iguais, × aposta), `pay2` (par). O menu mostra o % de retorno. |

Também: `treasury.collect.casino` (`true`) — a taxa do jackpot e PPT vai ao tesouro (para cara ou coroa `treasury.collect.coinflip`). Tipos no histórico: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. As máquinas ficam em `casino-slots.yml`. Permissões: `ibeconomy.casino`, `ibeconomy.casino.<jogo>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Leilão e correio

`/ah` e `/ibmail` — [como funcionam](GUIDE.pt.md#auction). Cada mapa tem seu próprio leilão.

Arquivos: `shops/auction.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `auction.enabled` | `true` | Liga/desliga. |
| `auction.command` / `aliases` | `ah` / `[auction]` | O comando do leilão. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | O comando do correio. |
| `auction.disabled-maps` | `[hub]` | Aqui o leilão não abre; o jogador vê onde funciona. O correio funciona em todo lugar. |
| `auction.currencies` | `[dollars]` | Moedas de venda; a primeira se nenhuma for dada. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Quanto dura um lote de preço fixo · um leilão com lances. |
| `auction.bid-step-percent` | `5` | O próximo lance é pelo menos tantos % maior. |
| `auction.anti-snipe-seconds` | `60` | Um lance nos últimos segundos estende por esse tempo. |
| `auction.listing-fee-percent` | `0` | Taxa de anúncio e de troca de preço, % do preço, ao tesouro. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Taxa de venda % por permissão; vale a menor. Qualquer permissão ou grupo. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Lotes de uma vez por permissão; vale o maior. |
| `auction.price-limits.<moeda>.min` / `max` | `1` / `0` | Limites de preço; `0` — sem limite. |
| `auction.blacklist` | bedrock, barreira, blocos de comando, gerador… | O que não pode ser vendido nem enviado. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | nosso correio com nome próprio: CMI e EssentialsX costumam ocupar `/mail`, `/ibmail` é sempre nosso; as mensagens do plugin o usam. `""` — não precisa (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Anunciar lotes novos a partir deste preço no seu mapa. |

Também: `treasury.collect.auction` (`true`) — taxas vão ao tesouro do mapa. Lotes e correio ficam em `auction-data.yml`. Histórico: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Permissões: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Missões

`/quests` — [como funcionam](GUIDE.pt.md#quests).

Arquivos: `game/quests.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `quests.enabled` | `true` | Liga/desliga. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | O comando. |
| `quests.disabled-maps` | `[hub]` | Aqui as missões não contam. |
| `quests.maps` | `[]` | Mapas com missões e progresso próprios; vazio — todos menos `disabled-maps`. |
| `quests.currency` | `""` | Moeda das recompensas; `""` — a principal. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Missões por dia · por semana. |
| `quests.pool.<id>.period` | `daily` | `daily` ou `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Material, mob, caixa ou jogo (parte do nome serve: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Quanto é preciso. |
| `quests.pool.<id>.name` / `icon` | — | Nome (`{t:chave}` funciona) · ícone. |
| `quests.pool.<id>.maps` | `[]` | Só estes mapas; vazio — qualquer. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (passe), `commands`. |

<a id="season-pass"></a>
## Passe de temporada

`/pass` — [como funciona](GUIDE.pt.md#season-pass).

Arquivos: `game/pass.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `pass.enabled` | `true` | Liga/desliga. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | O comando. |
| `pass.reset` | `monthly` | Nova temporada: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — passe próprio em cada mapa; `server` — um para o servidor, dinheiro no mapa escolhido. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Mapas com passe (per-map); vazio — todos menos `disabled-maps`. |
| `pass.map-levels.<mapa>` | `{}` | Níveis e recompensas próprios para um mapa (senão `levels`). |
| `pass.xp-per-level` | `100` | XP por nível. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Quem tem o ramo premium · como ele se chama no menu. |
| `pass.levels.<n>.free` / `premium` | 10 níveis | Uma recompensa: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Eventos econômicos

[Como funcionam](GUIDE.pt.md#economy-events).

Arquivos: `economy/economy-events.yml`

| Configuração | Padrão | O que faz |
|---|---|---|
| `economy-events.enabled` | `true` | Liga/desliga todos os eventos. |
| `economy-events.announce` | `true` | Anunciar início e fim no chat. |
| `economy-events.click` | `chat` | `/events` e clique no holograma: `chat` — lista no chat, `menu` — menu. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | O comando da lista de eventos. |
| `economy-events.list.<id>.enabled` | `false` (exemplos) | Liga/desliga um evento. |
| `economy-events.list.<id>.name` | — | Nome (`{t:chave}` funciona). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; vazio — todo dia. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Hora (do servidor); pode passar da meia-noite. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Dinheiro por mobs e minério ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | Preços do `/sell` ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | XP do passe por missões ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Desconto na loja de doações, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Baixar a vantagem do cassino em tantos %. |
| `economy-events.list.<id>.maps` | `[]` | Só estes mapas; vazio — todos. |

<a id="main-menu"></a>
## Menu principal

[Como fica](GUIDE.pt.md#main-menu).

Arquivos: `interface/menu.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `menu.enabled` | `true` | Ligar/desligar. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Comando. |
| `menu.style` | `chest` | `auto` — uma janela de diálogo do Minecraft em servidor e cliente 1.21.6+, um baú para os demais; `dialog` — sempre tentar a janela; `chest` — sempre um baú (padrão desde 1.5.5, um baú normal para todos). |
| `menu.columns` | `2` | Botões por linha na janela (1-4). |
| `menu.button-width` | `150` | Largura do botão na janela. |
| `menu.hide-unavailable` | `true` | Esconder botões de funções desligadas. |
| `menu.home-button` | `true` | "Voltar" embaixo: à janela anterior; `false`: sem botão |
| `menu.home-menu` | `hub` | Seu menu "principal" de `menus/` (arquivo sem `.yml`) para mapas sem menu próprio (`hand-item: true`). `hub` — o menu do hub (padrão), `""` — o menu de economia |
| `menu.one-world-preview` | `true` | Servidor novo com um só mundo e mapas não configurados: os menus, lojas, kits, armazém e ferreiro dos mapas Anarquia e Sobrevivência abrem para ver, e o chat diz o que configurar. Desliga sozinho quando o seu mundo está em `maps` de um menu de mapa. `false` — nunca abrir |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Mundo para `[action] hub` quando não há comando `/hub` (sem diferenciar maiúsculas). `hub-use-command: false` — sempre para este mundo. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` e outros sem palavras abrem uma [janela com botões](GUIDE.pt.md#windows). `false` — respondem no chat como antes. Comandos com palavras funcionam sempre |
| `menu.dialog-screens` | `true` | Janelas também para funções (1.21.6+): banco, depósitos, câmbio, loteria, seguro, recompensas, contas compartilhadas, metas, recompensa diária, top. `false` — baús e chat antigos. |
| `menu.clan-dialogs` | `true` | Clãs: valores, nome, tag e descrição são digitados em uma janela (1.21.6+). `false` — no chat. Os menus do clã são sempre baús. |
| `menu.extra-lines` | `[]` | Linhas próprias abaixo do saldo (cores `&`, PlaceholderAPI). |
| `menu.buttons.<id>.action` | o id | Uma ação de clique como o `click` dos hologramas: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<modelo>`... |
| `menu.buttons.<id>.command` | — | Um comando do jogador em vez de uma ação; `{player}`, `{amount}`, `{text}` vêm de `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Campos da janela (`player`, `amount`, `text`). No baú o comando vai para a linha do chat. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Item do baú, cor do nome, nome próprio (vazio — do lang), permissão (sem permissão — sem botão). `symbol` — um símbolo antes do nome (`""` — nenhum). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | A seção de admin (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Os mesmos campos dos botões; cada um com sua permissão. |

<a id="custom-menus"></a>
## Menus próprios (1.4.5)

[Como fica](GUIDE.pt.md#custom-menus).

Arquivos: `interface/custom-menus.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `custom-menus.enabled` | `true` | Ligar/desligar. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | O comando: open, list, reload. |
| `custom-menus.folder` | `menus` | Pasta dos menus dentro de plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Som após comprar / vender. |
| `custom-menus.dynamic-prices.enabled` | `false` | Preços flutuantes dos itens shop:. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | A cada step unidades compradas/vendidas o preço muda change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Limites do preço em % do base. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Velocidade de volta ao preço normal. |
| `custom-menus.dynamic-prices.per-map` | `true` | Cada mapa com seu preço. |

<a id="jobs"></a>
## Profissões (1.4.5)

[Como fica](GUIDE.pt.md#jobs).

Arquivos: `game/jobs.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Ligar e o comando. |
| `jobs.currency` | `""` | Moeda do pagamento (vazio — principal do mapa). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Profissões ao mesmo tempo; mais por permissão. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Pausa após sair; nível mantido. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Nível máximo; +% por nível. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | XP ao nível = xp-base × nível^xp-power; XP por 1 pago. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Pagamento acima da barra; mapas sem pagamento. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Sem pagamento por blocos colocados e mobs de spawner. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {CHAVE: pagamento}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Boosters (1.4.5)

[Como fica](GUIDE.pt.md#boosters).

Arquivos: `game/boosters.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Ligar e o comando. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | O que multiplicam. |
| `boosters.stack` | `true` | Pessoal × global; false — o maior. |
| `boosters.to-treasury` | `true` | Dinheiro vai ao tesouro. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (vazio — principal; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Estátuas do top (1.4.5)

[Como fica](GUIDE.pt.md#top-statues).

Arquivos: `holograms/top-statues.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Ligar e o comando. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand ou head; armadura por posição; sem hitbox. |
| `top-statues.check-seconds` | `5` | Com que frequência são verificadas. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Altura da legenda, tamanho da cabeça, fundo. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Distância entre estátuas do pódio e altura. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Cores e linhas ({color} {place} {name} {amount} {currency} {map}). |

Arquivos: `game/daily.yml` · `shops/traders-settings.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Dia da sequência → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Preços flutuantes dos comerciantes; false — fixos (1.4.5). |
| `traders.shop-floor` | `true` | `true` — o mercador de moedas nunca vende mais barato que o `/shop` do mapa onde está |

<a id="menu-items"></a>
## Itens de menu (1.4.5)

[Como fica](GUIDE.pt.md#menu-items).

Arquivos: `interface/menu-items.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `menu-items.enabled` | `true` | Ligar/desligar. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Quando dar. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Espaço a selecionar (-1 — não); atraso. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | Não vai para baús; clique esq. também abre; clique direito no inventário abre. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Move-se no próprio inventário; Q o oculta e ele volta a cada entrada em um mapa (`join` — só na próxima conexão). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Substituir itens antigos do ItemJoin; modos sem itens. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — os outros), except-worlds, slot, material, name, lore, glow, model-data, open (menu) ou action, permission. |

<a id="join-kits"></a>
## Kits: ao entrar, por comando e por clique (1.4.6–1.4.7)

[Como fica](GUIDE.pt.md#join-kits). Os kits ficam em `plugins/IBEconomy/game/kits.yml`; cada opção é descrita no início do arquivo.

| Opção | Padrão | O que faz |
|---|---|---|
| `join-kits.enabled` | `true` | Ligar/desligar. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Verificar também ao mudar de mundo; atraso após entrar. |
| `join-kits.to-treasury` | `true` | O dinheiro dos kits pagos vai para o tesouro. |

<a id="promotions"></a>
## Promoções da loja e preços do /sell

Arquivos: `shops/sell.yml`

| Ajuste | Padrão | O que faz |
|---|---|---|
| `sell.floating.per-map` | `true` | Cada mapa tem seu próprio preço flutuante do `/sell`: o trigo vendido na Anarquia fica mais barato só na Anarquia. `false` — um preço para todos os mapas. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Um desconto num item até uma data (`"2026-12-31 23:59"`, vazio — sem fim); o preço antigo aparece riscado. |
| `shops/shop.yml`: `stock` | — | Quantas unidades o servidor inteiro pode comprar; a descrição mostra o que resta e depois «Esgotado». |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Um item da loja por dia (o mesmo para todos) é o item do dia com esse desconto. |

Os descontos não se somam: vale o maior entre a promoção, o item do dia, o desconto de rank e o do [evento](#economy-events). [Como fica](GUIDE.pt.md#donation-shop).

**Atualizar da 1.3.x.** `config-version` agora é `12` (1.4.0). No primeiro início, as seções `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` e `treasury.collect.auction` são adicionadas ao `config.yml` com comentários; seus valores não são tocados. Os novos modelos de hologramas (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) e de comerciantes entram em `holograms/holograms-templates.yml` e `shops/traders-templates.yml` no início e no `/ibe reload`. Para a versão nova de um modelo que você já tem, apague-o do arquivo e use `/ibe reload`. **Desde a 1.4.1** (`config-version: 13`) o primeiro início também repara os arquivos uma vez: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` e `cases/cases-templates.yml` recebem a ordem e os comentários de uma instalação nova, cada ajuste que falta é adicionado (suas listas — mapas, missões, níveis, eventos, escadas de ranks, lojas — não são tocadas), valores vazios onde deveria haver `false` voltam a `false` e a velha seção `coinflip:` é removida. Seus valores ficam; uma cópia de cada arquivo alterado é salva como `*.before-1.4.1`.

<a id="v150"></a>
## Novo na 1.5.0: pedidos, bolsa, lojas, baú vendedor, comandos pagos, votos

[Assistente de configuração](GUIDE.pt.md#setup-wizard) · [Editor no jogo](GUIDE.pt.md#editor) · [Pedidos de compra](GUIDE.pt.md#orders) · [Bolsa e histórico de preços](GUIDE.pt.md#market) · [Lojas: vitrine e busca](GUIDE.pt.md#player-shops) · [Baú vendedor e varinha](GUIDE.pt.md#sell-chests) · [Comandos pagos](GUIDE.pt.md#command-costs) · [Recompensas por votos](GUIDE.pt.md#votes) · [Autobalanceamento](GUIDE.pt.md#auto-balance) · [Detecção de dupe](GUIDE.pt.md#dupe-watch)

Arquivos: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Liga/desliga, o comando e seus aliases. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Moedas dos pedidos; mapas sem pedidos. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Horas até o pedido fechar e o dinheiro voltar; máximo de itens por pedido. |
| `orders.tax / limits` | `5 / 5` | Imposto do vendedor, % e quantos pedidos ao mesmo tempo — escadas de permissões. |
| `orders.announce / blacklist` | `false / []` | Anunciar pedidos novos no mapa; itens que não podem ser pedidos. |
| `auction.price-history.enabled / days` | `true / 30` | Histórico de preços em `/ah`; quantos dias guardar. |
| `market.sell-price-multiplier` | `1.65` | Preço base dos produtos `auto` = preço do `/sell` × este número. Abaixo de 1.5 jogadores podem revender com lucro. |
| `market.shop-floor` | `true` | `true` — um item com preço próprio no `/shop` do mapa nunca é vendido mais barato no mercado |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Quanto o preço pode se afastar do base; diferença entre compra e venda. |
| `market.step / move-percent` | `256 / 5` | Quantas unidades movem o preço e em quantos %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Rapidez com que volta ao base; movimento aleatório por hora. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Ganho diário por jogador na bolsa (escada de permissões, 0 — sem limite); máximo de unidades por negócio. |
| `market.per-map / disabled-maps` | `true / [hub]` | Preços próprios em cada mapa; mapas sem bolsa. |
| `shops/exchange-market.yml`: `goods` | `auto` | Produtos: `auto`, um número ou `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Vitrine sobre o baú: liga/desliga, etiqueta de preço, esconder vazias, altura, tamanho, distância. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleporte pelo `/findshop` (também exige a permissão); recarga. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordenadas no `/findshop`; o comando das suas lojas. |
| `player-shops.server-signs` | `true` | Mostrar no `/findshop` as placas `[Buy]` / `[Sell]` do servidor, marcadas «Loja do servidor». |
| `sell-chests.daily-limit` | `10000` | Limite diário rígido, comum a todos os baús e à varinha do jogador. Não existe «sem limite». |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | De quanto em quanto tempo o baú vende, % do preço do `/sell`, baús por jogador, preço de `/sellchest buy` (0 — não vendido). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Item da varinha, usos (0 — infinitos), % do preço do `/sell`, preço de `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Onde a varinha funciona em áreas protegidas: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Se boosters e eventos aumentam essa renda (o limite continua). |
| `command-costs.commands.<command>` | `0` | Preço de um comando: `0` — grátis, `50`, `"5 rubies"`; `"kit vip"` — só com esse argumento. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | A partir de que preço pedir para repetir (0 — nunca); avisar a cobrança; dinheiro para o tesouro. |
| `votes.money / currency / commands` | `250 / "" / []` | Dinheiro e comandos do console por voto. |
| `votes.streak / party` | `3, 7 / 50` | Presentes por dias seguidos; meta comum para todos online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sites em `/vote`; mapa para os dólares do hub; quantos votos esperam um jogador offline. |
| `auto-balance.enabled / report-only` | `false / false` | Desligado por padrão; `report-only: true` — só relatório, nada muda. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Meta de crescimento, % ao dia; tolerância; maior passo por dia; limites da mudança de renda. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | O que muda; em quantos dias medir; hora da verificação. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Quantas unidades «do nada» geram alerta; de quanto em quanto tempo verificar. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Congelar o dinheiro do jogador no alerta; números ocultos em itens valiosos não empilháveis. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Agora o salário das profissões e o baú vendedor também são tributados (entram sozinhos na sua lista). |

<a id="v151"></a>
## Novo na 1.5.1: conquistas, coleções, contratos, leilão ao vivo, presentes, wipe

[Conquistas](GUIDE.pt.md#achievements) · [Coleções](GUIDE.pt.md#collections) · [Contratos do servidor](GUIDE.pt.md#contracts) · [Leilão ao vivo](GUIDE.pt.md#live-auction) · [Minhas estatísticas](GUIDE.pt.md#my-stats) · [Presentes da loja de doações](GUIDE.pt.md#gifts) · [Caixas com o mouse](GUIDE.pt.md#case-editor) · [Verificar as configurações](GUIDE.pt.md#doctor) · [Lojas do ShopGUI+ e EconomyShopGUI](GUIDE.pt.md#shop-import) · [Gerência pelo site e relatório no Discord](GUIDE.pt.md#web-manage) · [Wipe de dinheiro agendado](GUIDE.pt.md#wipe-schedule) · [Arquivos em pastas, hologramas, placeholders](GUIDE.pt.md#v151-files)

Arquivos: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Opção | Padrão | O que faz |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Liga/desliga, o comando e seus aliases. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Moedas dos pedidos; mapas sem pedidos. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Horas até o pedido fechar e o dinheiro voltar; máximo de itens por pedido. |
| `orders.tax / limits` | `5 / 5` | Imposto do vendedor, % e quantos pedidos ao mesmo tempo — escadas de permissões. |
| `orders.announce / blacklist` | `false / []` | Anunciar pedidos novos no mapa; itens que não podem ser pedidos. |
| `auction.price-history.enabled / days` | `true / 30` | Histórico de preços em `/ah`; quantos dias guardar. |
| `market.sell-price-multiplier` | `1.65` | Preço base dos produtos `auto` = preço do `/sell` × este número. Abaixo de 1.5 jogadores podem revender com lucro. |
| `market.shop-floor` | `true` | `true` — um item com preço próprio no `/shop` do mapa nunca é vendido mais barato no mercado |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Quanto o preço pode se afastar do base; diferença entre compra e venda. |
| `market.step / move-percent` | `256 / 5` | Quantas unidades movem o preço e em quantos %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Rapidez com que volta ao base; movimento aleatório por hora. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Ganho diário por jogador na bolsa (escada de permissões, 0 — sem limite); máximo de unidades por negócio. |
| `market.per-map / disabled-maps` | `true / [hub]` | Preços próprios em cada mapa; mapas sem bolsa. |
| `shops/exchange-market.yml`: `goods` | `auto` | Produtos: `auto`, um número ou `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Vitrine sobre o baú: liga/desliga, etiqueta de preço, esconder vazias, altura, tamanho, distância. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleporte pelo `/findshop` (também exige a permissão); recarga. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordenadas no `/findshop`; o comando das suas lojas. |
| `player-shops.server-signs` | `true` | Mostrar no `/findshop` as placas `[Buy]` / `[Sell]` do servidor, marcadas «Loja do servidor». |
| `sell-chests.daily-limit` | `10000` | Limite diário rígido, comum a todos os baús e à varinha do jogador. Não existe «sem limite». |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | De quanto em quanto tempo o baú vende, % do preço do `/sell`, baús por jogador, preço de `/sellchest buy` (0 — não vendido). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Item da varinha, usos (0 — infinitos), % do preço do `/sell`, preço de `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Onde a varinha funciona em áreas protegidas: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Se boosters e eventos aumentam essa renda (o limite continua). |
| `command-costs.commands.<command>` | `0` | Preço de um comando: `0` — grátis, `50`, `"5 rubies"`; `"kit vip"` — só com esse argumento. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | A partir de que preço pedir para repetir (0 — nunca); avisar a cobrança; dinheiro para o tesouro. |
| `votes.money / currency / commands` | `250 / "" / []` | Dinheiro e comandos do console por voto. |
| `votes.streak / party` | `3, 7 / 50` | Presentes por dias seguidos; meta comum para todos online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sites em `/vote`; mapa para os dólares do hub; quantos votos esperam um jogador offline. |
| `auto-balance.enabled / report-only` | `false / false` | Desligado por padrão; `report-only: true` — só relatório, nada muda. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Meta de crescimento, % ao dia; tolerância; maior passo por dia; limites da mudança de renda. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | O que muda; em quantos dias medir; hora da verificação. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Quantas unidades «do nada» geram alerta; de quanto em quanto tempo verificar. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Congelar o dinheiro do jogador no alerta; números ocultos em itens valiosos não empilháveis. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Agora o salário das profissões e o baú vendedor também são tributados (entram sozinhos na sua lista). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Sim/não, comando, aliases, mapas onde nada conta. Lista: `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Avisar os jogadores do mapa; recomeçar após o wipe de dinheiro do mapa. |
| `collections.*` | `[hub]` | O mesmo para coleções. Lista: `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Sim/não, comando, mapas sem contratos, quantos por mapa ao mesmo tempo. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Iniciar modelos aleatórios; pausa entre contratos; jogadores necessários no mapa. |
| `contracts.auto-reward-multiplier` | `1.5` | Recompensa `auto` = preço `/sell` × quantidade × este número. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Pagar a parte entregue se o tempo acabar; a partir de que % há itens e comandos. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Máximo % por jogador; mensagens no chat; lembrete antes do fim. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Sim/não, comando de lances, aliases. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Onde pode haver leilão ao vivo; moeda (vazio — principal). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Com que frequência; jogadores necessários; duração. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Passo do lance; quanto um lance tardio prolonga; avisar outros mapas. |
| `auction.live.bids-from-hub` | `true` | A janela abre com `/bid` ou um clique no holograma: botões de lance (mínimo, +10%, +25%, +50%) e valor próprio. Também do hub (`auction.live.bids-from-hub`): o dinheiro é do mapa do leilão, o prémio é entregue assim que o vencedor entra nesse mapa. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Sim/não, comando, aliases. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Presentes na loja; ids que não podem ser presente. |
| `web-panel.manage.enabled` | `false` | Mudanças pelo painel web. Desligado por padrão. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | O que pode ser mudado pelo site; máximo por operação (0 — sem limite). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Relatório no Discord: desligado, hora, moedas (vazio — todas), quantos mais ricos. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Desligado; data: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; mapas. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Moeda (vazio — principal); quanto cada um mantém; avisos, minutos antes. |
| `wipe-schedule.rewards` | `1, 2, 3` | Prêmios por lugar: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Cada item uma vez com janela de todas as ofertas (`true`) ou todos os lotes misturados (`false`). [→](GUIDE.pt.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Mercado de doações: liga/desliga, comando, moedas, mapas fechados, duração, taxa, imposto e limites por permissão, limites de preço, anúncios. [→](GUIDE.pt.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Top de abates e tempo: liga/desliga, comandos, mapas que não contam, lugares no chat, minutos para a mesma vítima, contar o mesmo IP, minutos AFK. [→](GUIDE.pt.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Prêmios desses tops: liga/desliga, mínimo de abates e minutos, e por período a moeda, do tesouro ou não, prêmios do 1º, 2º e 3º. [→](GUIDE.pt.md#activity-rewards) |
| `traders.hologram` | `true` | Etiquetas de todos os vendedores: `true` — a de cada um, `name` — só nomes, `none` — nada. [→](GUIDE.pt.md#labels) |
| `quick-edit.enabled` | `true` | Shift+clique direito num holograma, aldeão, estátua ou caixa abre a ficha do editor (OP ou `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Barra de progresso: símbolos, cores, tamanho, porcentagem. [→](GUIDE.pt.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Antes de qualquer wipe devolver dinheiro de pedidos, lances, depósitos e recompensas, anular cheques antigos. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Novidades da 1.5.4: ajustes em arquivos separados

Cada arquivo começa com explicação e exemplos em inglês e russo. Em cada um: `enabled`: ligar ou desligar, `command` e `aliases`: nomes dos comandos, `maps`: [onde funciona](GUIDE.pt.md#v154-maps).

| | Ajuste | Padrão | O que faz |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | endereço do site; onde mostrar |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | construtor: um lugar paga uma vez; cada bloco próprio quebrado anula o próximo |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` abre a janela |
| `shops/server-shops.yml` | `guard` | `1.4` | preço de compra nunca abaixo da venda × este número |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | quantas vezes comprar custa mais |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 nas minas; Shift quebra um; quanto mais duro pode ser o vizinho |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | salário: ligado, a cada quantos minutos de jogo |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | tamanho e aparência do prefixo |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | palavrões, exceções, palavras reservadas |
| `game/zones.yml` | `daily-limit` | `30000` | quanto a mina e a serraria pagam por dia |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | golpes por árvore, pausa mínima, descanso da árvore em segundos |
| `game/zones.yml` | `forest.pay` | `3 … 5` | pagamento por tipo de árvore |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | bônus: a cada quantas árvores (blocos), quanto |
| `game/zones.yml` | `board.mode` | `own` | quem desenha o painel: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | melhorias: de quem, níveis, % por nível, primeiro preço, aumento |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | venda automática: mapas, frequência, barra rápida também |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | preço de cada página; páginas de presente; esvaziar no wipe |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | mapas onde não funciona |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | mapas onde não funciona |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | preço do conserto completo por material; acréscimo por nível, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | preço do nível 1; limite próprio; o que não se vende |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | bebidas e vapes; vapes desligados |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | preço, minutos por jogador, segundos entre dois, links |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | abas; mapas ocultos |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: cada um à parte |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | pedidos por dia, pagamento = preço `/sell` × isto, extra por nível, %, confiança por nível |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | O caminho do novato: ligado, comando, dica no hub, segundos após entrar, de quanto em quanto lembrar, se dá para pular passos. [→](GUIDE.pt.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Caminho de um mapa: mapas, passos (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) e o grande prêmio `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Transferir itens entre Anarquias (1.5.8). [→](GUIDE.pt.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | preço de uma transferência para mapas sem preço próprio; vazio — a moeda de doação (rubis); ou o nome de outra, por exemplo `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | quantas transferências por dia um jogador tem, 0 — sem limite |
| `game/item-transfer.yml` | `new-map-days` | `0` | uma Anarquia nova fica fechada para transferências tantos dias após a abertura, para os ricos não a dominarem. 0 — aberta na hora |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | depois de um combate com um jogador, sem transferências por tantos segundos; quantas pilhas cabem numa transferência, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | o botão "Levar dinheiro"; taxa sobre o dinheiro, %; não mais do que isto por transferência, 0 — sem limite |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | o que não pode ser transferido; `*` — quaisquer letras: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — os blocos de proteção podem ser transferidos. No início não: no mapa novo eles são feitos ou comprados de novo. Blocos comuns de ferro, ouro e diamante não contam como proteção e são transferidos |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | Arenas PvP; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | prêmio por abate: dinheiro, outra moeda, itens, comandos |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Onde aparece: em um lugar aleatório ou nos pontos que você marcou |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Proteção ao entrar, segundos: por quantos segundos quem chegou não pode apanhar; 0 — sem proteção |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Itens ficam após a morte · Níveis ficam após a morte: `keep-items`: desligado, os itens ficam com quem matou; ligado, sempre ficam com o dono; `keep-levels`: o mesmo para os níveis |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Preço de entrada: 0 — grátis; o dinheiro vai para o tesouro |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | O que é permitido: pérolas, maçãs, poções, bebidas, totens, escudos, arcos, cristais, tridentes, maças, varas de pesca. Fruta do coro, élitros e voo são proibidos no começo |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Outros itens proibidos: qualquer item, por exemplo `NETHERITE_*` ou `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Só pela entrada: ninguém entra a pé, só pela entrada |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Comandos proibidos na arena: não funcionam na arena nem sem luta: casa (`sethome`), chamar amigos (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, conserto. A lista pode mudar; `sethome` fecha também `/cmi sethome`. Nas configurações comuns das arenas |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Teto da cerca · Altura da cúpula: o teto plano fica na altura das paredes. A cúpula começa no alto das paredes e sobe suavemente até o meio: paredes até 85, altura da cúpula 16 — 101 no meio. 0 — a altura é calculada sozinha. Uma cerca pronta se refaz sozinha em alguns segundos |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | proteção contra trapaça: a mesma vítima conta 10 vezes por dia, jogadores do mesmo endereço não contam |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | O placar da arena e o TAB. [→](GUIDE.pt.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Duelos com aposta; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Aposta mínima; Aposta máxima; Aposta inicial; Passo dos botões; Ao tesouro, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Tempo para responder, segundos; Contagem antes da luta, segundos; Luta mais longa, minutos; Voltar da arena após, segundos; Sem arena de duelos — usar a comum; Permitir mesmo endereço; Os outros não interferem |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Ninguém bate: empate após, minutos; Segundos para sair antes da luta |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Armadilha: um cubo de obsidiana (1.6.0). [→](GUIDE.pt.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Quantos segundos dura; De novo em, segundos; Lado do cubo, blocos (5 — 3×3 por dentro, 7 — 5×5 por dentro) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Bloco do cubo; O item na mão; Brilha |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | no centro um fragmento de netherita, em cima e embaixo blocos de diamante, à esquerda e à direita pérolas do Fim, obsidiana nos quatro cantos. Os jogadores veem a receita com `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Itens de combate; `maps` — Onde funciona; Onde a luta é proibida (1.6.0). [→](GUIDE.pt.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Vender só no leilão |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | O item na mão; Nome; Brilha; De novo em, segundos; Raio, blocos |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Efeitos; Queimam, segundos; Congelados, segundos |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Talismãs e esferas ficam na mão esquerda (tecla F) e funcionam enquanto estiverem lá; um por vez. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Pode ser fabricada; Quantas saem |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Modo combate; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | quantos segundos dura uma luta |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | proibir comandos; quais são permitidos |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | desligar o voo; proibir élitros |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | tempo acima da barra; após o seu golpe, `hit-seconds` segundos: nome, corações e dano, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Por quanto tempo mostrar, segundos |
| `pvp/combat.yml` | `top-bar` | `false` | a vida do rival também numa barra no topo; desligado no início, o topo é do chefe |
| `pvp/combat.yml` | `quit-is-death` | `true` | saiu na luta — morreu |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | mensagens próprias de abate: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | um novato não apanha nos primeiros 30 minutos de jogo; ele tira a proteção com `/pvpmode on`; 0 — desligado |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | pausa entre maçãs encantadas 20 segundos, entre douradas nenhuma |
| `pvp/combat.yml` | `toggle.enabled` | `false` | o jogador desliga o próprio PvP com `/pvpmode off`. Desligado; precisa também da permissão `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | receita da maçã dourada encantada: uma maçã e 8 blocos de ouro. O jogo não tem essa receita, por isso começa desligada |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Eventos: airdrop; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | vir sozinho; `false` — só com o botão e o comando do admin |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | a cada quantos minutos e quanto somar ao acaso, para ninguém adivinhar a hora |
| `events/airdrop.yml` | `min-players` | `2` | quantos jogadores deve haver no mapa; menos — o evento espera |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | dias da semana e horas do servidor; vazio — todo dia |
| `events/airdrop.yml` | `worlds` | `[]` | em quais mundos do mapa; vazio — no normal |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | a que distância do spawn do mundo ele cai, em blocos |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | em quanto tempo abre e quanto tempo fica aberto |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | escrever as coordenadas no chat; raio sobre a caixa. Sem o primeiro, os jogadores procuram o raio |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | em cada tipo: o que tem dentro, com que chance, quantos itens diferentes (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | o jogador chama o airdrop por rubis com um botão em `/mapevents`. Desligado no começo |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Eventos: mercador secreto; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — lugar aleatório, `spots` — um dos seus |
| `events/secret-trader.yml` | `spots` | `[]` | seus lugares: fique lá e aperte o botão, quantas vezes quiser |
| `events/secret-trader.yml` | `hint` | `area` | o que o chat diz: `exact` — exato, `area` — aproximado, `none` — nada |
| `events/secret-trader.yml` | `stay-minutes` | `15` | quantos minutos ele fica |
| `events/secret-trader.yml` | `goods-count` | `5` | quantos produtos diferentes ele traz da lista toda |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — quantos ele tem no total, `per-player` — quantos um jogador pode comprar, `weight` — quanto maior, mais vezes aparece |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Eventos: competições; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | peixes pescados |
| `events/contests.yml` | `list.<id>.type: ore` | | minério minerado |
| `events/contests.yml` | `list.<id>.type: wood` | | madeira cortada |
| `events/contests.yml` | `list.<id>.type: mobs` | | criaturas mortas |
| `events/contests.yml` | `list.<id>.type: harvest` | | colheita madura |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Barra no topo; Prêmios dos três lugares |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Eventos: chefe; Jogadores online, no mínimo. [→](GUIDE.pt.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | em quais arenas: `[all]` — em todas, `[pvp-1, pvp-2]` — nessas, vazio — em nenhuma |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | qual criatura, quanta vida, a força, a velocidade e o tamanho |
| `events/boss.yml` | `list.<id>.money` | `20000` | dinheiro para todos, dividido pelo dano |
| `events/boss.yml` | `min-damage-percent` | `1` | quem causou menos que esta porcentagem não ganha prêmio |
| `events/boss.yml` | `start-on` | `all` | `all` — em todas as marcadas ao mesmo tempo, `random` — em uma delas a cada vez |
| `events/boss.yml` | `no-pvp` | `false` | enquanto o chefe vive, os jogadores da arena não se batem, para lutar juntos; `false` — podem, como sempre |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | truques: raios, empurrar, puxar, queimar, envenenar, chamar ajudantes, fúria no fim |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | a cada quantos segundos um truque |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Baú da morte; Em quais arenas (1.6.0). [→](GUIDE.pt.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | A cada quantos minutos; Abre após, segundos; Fica, minutos |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Entregador; `maps` — Onde funciona (1.6.0). [→](GUIDE.pt.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` é pago sempre, `per-100-blocks` — a cada 100 blocos, `max` — nunca mais que isso |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | a que distância pode estar o destinatário |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | quanto tempo há: `base-seconds` mais `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | quantas encomendas por dia; 0 — sem limite |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | perder a encomenda ao teletransportar e ao morrer |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Visual próprio das janelas novas (1.6.0). [→](GUIDE.pt.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | desligar e ligar o próprio PvP (1.6.0). [→](GUIDE.pt.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | kit do clã: frequência, horas no clã antes, itens por nível |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml e shops/shop.yml

**shops/prices.yml** — `default:` preços em todos os mapas (`WHEAT: 2`); `maps: <mapa>:` preços próprios de um mapa, `0` — não comprado ali. Itens fora da lista não são comprados. Nomes: materiais do Minecraft.

**shops/shop.yml** — `rows` do menu e depois `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (console, `%player%`), `permission` (quem pode comprar), `once` (`true` — uma compra por jogador). Textos no idioma do jogador: `{t:chave}` — uma linha de `lang/*.yml`, `{key:<modelo>}` — o nome da chave dessa caixa. As chaves de caixas na loja são físicas (`... 1 item`). Desde 1.3.4 o mesmo é agrupado por mapa em `shops.<mapa>` (`hub`, `default`, os seus), com `title`, `rows` e `delivery` (`map` / `now`) por loja; um item pode mudar `delivery`. Desde 1.3.5: lojas com qualquer nome (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) e os campos de item `permission-name`, `owned-permission`, `discounts` — veja o guia.
