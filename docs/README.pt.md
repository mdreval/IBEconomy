<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · **Português** · [Türkçe](README.tr.md) · [中文](README.zh.md)

**Guia de configuração, cada configuração explicada:** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Saldo em cada mapa" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="Histórico de transações" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Banco" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Cheque" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Jogadores mais ricos" height="190"></a>
</p>

# IB Economy

Plugin de economia com várias moedas para servidores de Minecraft. Uma moeda principal para lojas e empregos, quantas moedas extras quiser (por exemplo, uma de doações), saldos separados por mapa, banco com juros, cheques, câmbio, contas compartilhadas, proteção contra dupe, backups e painel web. Grátis; o código pode ser lido, mas copiar ou alterar exige permissão do autor.

## Recursos

- **Várias moedas.** Cada moeda é um arquivo em `currencies/`: nome, símbolo, casas decimais, saldo inicial, limites, taxa de transferência, espera, comando próprio (`/rubies`).
- **Saldos por mapa.** Os mundos são agrupados em mapas (Survival, Anarquia, Hub...). Uma moeda pode ter saldo próprio em cada mapa ou um para o servidor inteiro. O dinheiro fica no seu mapa: transferências, banco, contas compartilhadas e cheques funcionam dentro de um mapa, então o ganho na Anarquia não pode ser gasto na Sobrevivência.
- **Vault e VaultUnlocked.** Lojas, empregos, leilões e mercados usam a moeda principal pelo Vault; plugins VaultUnlocked veem todas as moedas.
- **Recompensa por tempo de jogo.** A cada N minutos de jogo ativo o jogador recebe dinheiro (AFK não conta). Valores diferentes por permissão.
- **Banco com juros.** Poupança separada da carteira, níveis com capacidade e juros. Pode ser desligado. Jogadores AFK não recebem juros.
- **Cheques.** `/withdraw 1000` transforma dinheiro em item. Cada cheque funciona uma vez, então uma cópia duplicada não vale nada.
- **Câmbio.** `/exchange rubies dollars 5` com as taxas que você definir e só nas direções permitidas.
- **Contas compartilhadas.** Contas de clã ou cidade com dono e membros.
- **Proteção contra anomalias.** Avisa os admins quando um jogador recebe demais em pouco tempo; congelamento automático opcional.
- **Proteção contra contas alternativas.** Um jogador novo só pode dar dinheiro (`/pay`, cheques, contas compartilhadas) depois de `pay.min-playtime-minutes` minutos de jogo (60 por padrão), então contas alternativas não alimentam a principal.
- **Backups.** Backups CSV automáticos de todos os saldos, restauração com um comando: `/ibeconomy restore`.
- **Painel web.** Visão somente leitura no navegador: totais, top, saldos e histórico de um jogador. Login por token.
- **Discord.** Transferências grandes e ações de admin num canal via webhook.
- **Funciona junto com CMI, EssentialsX e outros.** Veja [Modo de compatibilidade](#modo-de-compatibilidade).
- **Importação** de CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints e qualquer economia do Vault.
- **10 idiomas**: inglês, russo, ucraniano, alemão, espanhol, francês, polonês, português, turco, chinês. Cada jogador pode ver as mensagens no idioma do seu jogo.
- **Folia** desde o primeiro dia.
- **Redes de servidores** (BungeeCord, Velocity, Waterfall): uma configuração liga o dinheiro compartilhado em todos os servidores. Desligado por padrão — um servidor único não precisa de MySQL.
- **Tesouro do servidor (1.1).** Impostos, taxas e perdas não somem: vão para o tesouro, de onde os admins pagam prêmios e empréstimos.
- **Finanças (1.1).** Empréstimos com juros e multa por atraso, depósitos a prazo, imposto sobre fortuna, imposto por inatividade, `/eco undo` e estatísticas da economia.
- **Mecânicas de jogo (1.1).** Perda de dinheiro ao morrer nos mapas escolhidos, recompensas por cabeça, recompensa diária com sequência, loteria, cara ou coroa.
- **Comércio (1.1).** `/sell` e `/worth` com preços por mapa e limite diário, loja de moeda de doação, pagamentos recorrentes (aluguel de terreno, taxa VIP), cheques nominais, moedas físicas com proteção contra duplicação.
- **Integrações (1.1).** Banco de clã e de cidade (SimpleClans, Towny...), comandos de bot do Discord via DiscordSRV, `/ibe open` para NPCs e hologramas, nomes de mapas por idioma, ActionBar e som ao receber dinheiro, limite diário de transferências.
- **Comércio (1.1.2).** Janela segura `/trade` para itens e dinheiro, placas de loja `[Buy]` `[Sell]` `[Trade]` no estilo EssentialsX, menu `/pay` com cabeças dos jogadores, preços flutuantes no `/sell`.
- **Doações (1.1.2).** Recarga pelo site: sua loja vende só a moeda de doação e executa um comando do console; jogadores não podem usá-lo e o mesmo pagamento nunca é entregue duas vezes.
- **Tops (1.1.2).** Hologramas de top embutidos (geral, semana, dia), uma página pública do top na própria porta, gráficos no painel web.
- **Temporadas (1.2.0).** Antes do reset de um mapa, o plugin faz backup de todos os saldos e salva o top do mapa como temporada: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Dinheiro entre mapas (1.2.0).** `/mapmoney` move seu próprio dinheiro para outro mapa pelas rotas permitidas, com taxa (por exemplo 30%), só em um sentido.
- **Loja de regiões (1.2.0).** Venda e aluguel de regiões do WorldGuard (casas) com o dinheiro do mapa delas: `/realty`.
- **Ganhos e minas (1.2.0).** Dinheiro por mobs e minérios com proteção contra abuso, minas que se recarregam sozinhas, imposto de renda.
- **Comunidade (1.2.0).** Metas do servidor (vaquinha), indicações com checagem de IP, seguro contra perda de dinheiro na morte, empréstimos entre jogadores, proteção contra contas alt, códigos promocionais (prontos, desligados).
- **Bedrock (1.2.0).** Jogadores do Geyser/Floodgate veem formulários com botões em vez de menus de baú.
- **Prêmios do top (1.2.1).** Toda semana e todo mês os 3 jogadores que mais ganham em cada mapa recebem prêmios do tesouro automaticamente (5000 / 3000 / 1000 por padrão); os admins abastecem o tesouro com `/treasury add`.
- **Proteções por bloco (1.2.1).** Coloque um bloco de ouro ou diamante — uma região do WorldGuard aparece em volta. Hologramas, resistência, raids, escudo anti-raid pago, proteções ocultas e efeitos por rubis, `/phome`; configurações separadas para anarquia e sobrevivência.
- **Placa [SellAll] (1.2.2).** Um clique vende todo o inventário pelos preços do `prices.yml`, como `/sell all` — coloque perto de uma mina.
- **Coleta automática nas minas (1.2.2).** Nas minas tudo o que cai de um bloco vai direto para o inventário de quem o quebrou — ninguém ao lado consegue pegar.

## Capturas de tela

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Saldo em cada mapa"><br><sub>Saldo em cada mapa</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Recompensa por tempo de jogo"><br><sub>Recompensa por tempo de jogo</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Jogadores mais ricos"><br><sub>Jogadores mais ricos</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banco"><br><sub>Banco</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Cheque"><br><sub>Cheque</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Descontar um cheque"><br><sub>Descontar um cheque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Histórico de transações"><br><sub>Histórico de transações</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Taxas de câmbio"><br><sub>Taxas de câmbio</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menu de administrador"><br><sub>Menu de administrador</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Contas compartilhadas"><br><sub>Contas compartilhadas</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Informações do plugin"><br><sub>Informações do plugin</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholders no scoreboard"><br><sub>Placeholders no scoreboard</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Bot do Discord: !balance e !top"><br><sub>Bot do Discord: !balance e !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: grandes transferências e ações de admins"><br><sub>Discord: grandes transferências e ações de admins</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Confirmação de uma grande transferência"><br><sub>Confirmação de uma grande transferência</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Estatísticas da economia: /eco stats"><br><sub>Estatísticas da economia: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: !top de vários mapas"><br><sub>Discord: !top de vários mapas</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Histórico: clique numa linha para desfazer"><br><sub>Histórico: clique numa linha para desfazer</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Depósitos a prazo com botão [Encerrar antes]"><br><sub>Depósitos a prazo com botão [Encerrar antes]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Loja de doação"><br><sub>Loja de doação</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Cheque nominal"><br><sub>Cheque nominal</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Empréstimos"><br><sub>Empréstimos</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Loteria"><br><sub>Loteria</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Recompensa diária e /sell"><br><sub>Recompensa diária e /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Troca segura: as duas metades da janela"><br><sub>Troca segura: as duas metades da janela</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Pedido de troca com botões"><br><sub>Pedido de troca com botões</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Digitar a própria quantia"><br><sub>Digitar a própria quantia</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Holograma: jogadores mais ricos"><br><sub>Holograma: jogadores mais ricos</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Holograma: quem mais ganhou na semana"><br><sub>Holograma: quem mais ganhou na semana</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Holograma: quem mais ganhou hoje"><br><sub>Holograma: quem mais ganhou hoje</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="Placa [Buy]"><br><sub>Placa [Buy]</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Placa [Trade] num baú"><br><sub>Placa [Trade] num baú</sub></td></tr>
</table>

## Requisitos

| | |
|---|---|
| Servidor | Spigot, Bukkit, Paper, Purpur, Folia, Youer (e outros híbridos compatíveis com Bukkit) |
| Minecraft | 1.21.x e 26.x — cada build é iniciado automaticamente no Paper 1.21.11 e no Paper 26.x mais recente |
| Java | 21 ou mais nova (servidores Minecraft 26.x rodam em Java 25) |
| Opcional | Vault ou VaultUnlocked, PlaceholderAPI |

## Instalação

1. Coloque `IBEconomy-<versão>.jar` em `plugins/`.
2. Instale Vault ou VaultUnlocked se suas lojas e empregos usam Vault (quase todos usam).
3. Inicie o servidor. O plugin cria `plugins/IBEconomy/` com `config.yml`, `currencies/` e `lang/`.
4. Defina seus mapas em `world-groups` e o idioma em `language`, depois `/ibeconomy reload`.

Se houver outro plugin de economia (CMI, EssentialsX, EasyEco...), leia primeiro o [Modo de compatibilidade](#modo-de-compatibilidade).

## Migrando de outro plugin

1. Instale o IB Economy ao lado do plugin antigo.
2. Inicie o servidor e rode um destes:
   - `/ibe import easyeco` — saldos e mapas do EasyEco (os mapas são copiados se `world-groups` estiver vazio);
   - `/ibe import essentials` — do `userdata` do EssentialsX;
   - `/ibe import playerpoints rubies` — PlayerPoints para a moeda rubies;
   - `/ibe import vault CMI` — de qualquer plugin de economia registrado no Vault.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — direto do banco SQLite deles (a tabela é encontrada sozinha).
3. Confira a prévia e confirme com `/ibe confirm` em até 30 segundos.
4. Remova o plugin antigo (ou desligue a economia dele) e reinicie.

## Modo de compatibilidade

A chave `economy-provider` no `config.yml` decide quem guarda o dinheiro **principal**:

| Valor | O que acontece |
|---|---|
| `ibeconomy` | O IB Economy guarda o dinheiro, registra-se no Vault e assume `/balance`, `/pay`, `/baltop`. Recomendado. |
| `CMI`, `Essentials`, `XConomy`, ... | O plugin indicado guarda a moeda principal. O IB Economy a lê e altera pelo Vault, não registra seus próprios `/balance` e `/pay`, e continua oferecendo moedas extras, banco, cheques, recompensas e placeholders. |
| `auto` | Se encontrar outro plugin de economia, ele guarda a moeda principal; senão, o IB Economy. |

Só um plugin pode guardar o mesmo dinheiro, por isso é um único valor e não uma lista de chaves.

## Rede de servidores (BungeeCord, Velocity)

Um servidor único não precisa de nada aqui: o modo rede vem desligado e o MySQL não é necessário.

Para vários servidores atrás de BungeeCord, Velocity ou Waterfall com dinheiro compartilhado:

1. Crie um banco MySQL ou MariaDB.
2. Em cada servidor defina `storage.type: mysql` e os mesmos dados de conexão.
3. Em cada servidor defina `network.enabled: true` e um `network.server-name` único (`survival`, `skyblock`, ...).
4. Use os mesmos arquivos de `currencies/` e os mesmos `world-groups` em todos os servidores.
5. Reinicie os servidores. `/ibeconomy info` mostra "Rede: ligada".

| Chave | Padrão | Significado |
|---|---|---|
| `network.enabled` | `false` | Ligar o modo rede |
| `network.server-name` | `""` | Nome único deste servidor |
| `network.sync` | `database` | Como os servidores sabem das mudanças: `database` — pela tabela `ibeco_sync` no mesmo banco, nada para instalar, cerca de 0,5 s de atraso; `redis` — por Redis Pub/Sub, instantâneo, precisa de um servidor Redis |
| `network.poll-millis` | `500` | Com que frequência procurar mudanças com `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Conexão com o Redis |

Como funciona: cada mudança de saldo vai direto para o banco como um único comando atômico, então o dinheiro não se perde nem é gasto duas vezes, mesmo que o jogador use dois servidores ao mesmo tempo. Os outros servidores recebem uma mensagem curta "saldo mudou" e o leem de novo. Pagar um jogador em outro servidor funciona, e a mensagem "você recebeu dinheiro" chega até ele lá. O top, o histórico, os cheques, as contas compartilhadas e os congelamentos da proteção também são comuns. Nada precisa ser instalado no próprio proxy.

## Novidades da 1.2.2

Troque o jar e reinicie o servidor. O `config.yml` se atualiza sozinho uma vez: cada mapa de proteções recebe `hologram.lines` e as proteções da anarquia com `height: 0` viram cubos. Depois disso as configurações são suas. Uma seção do `config.yml` apagada por engano volta com os valores padrão.

### Placa [SellAll]

Uma placa que vende tudo de uma vez, como `/sell all` — coloque-a perto de uma mina ou fazenda. Linha 1 `[SellAll]`, linha 2 vazia (tudo do `prices.yml`) ou um item (`iron_ingot`). Os admins criam (`ibeconomy.sign.create.sellall`); funciona mesmo com o comando `/sell` desligado.

### O que cai na mina vai para quem quebrou o bloco

Nas minas tudo o que cai de um bloco vai direto para o inventário de quem o quebrou — ninguém ao lado consegue pegar. O que não couber fica no chão, mas só esse jogador pode pegar. A experiência do minério também vai direto para ele. `mines.auto-pickup: false` e `auto-pickup-exp: false` desligam.

### Proteções em mapas de sobrevivência

`hologram.lines` escolhe por mapa as linhas do holograma: `type, owner, size, durability, shield, id`. O modelo de sobrevivência mostra só tipo, dono, tamanho e ID — sem corações e sem anti-raid. Onde as proteções não têm resistência (`damaged-by: []`), reparar e melhorar saem do menu; efeitos, escudo e proteções ocultas são desligados por mapa com o próprio `enabled: false`.

A altura de uma proteção é o `height` de cada tipo em `types`: `0` — toda a altura do mundo (padrão na sobrevivência), `N` — N blocos para cima e para baixo a partir do bloco. Na anarquia as proteções são cubos, `height` = (`size` − 1) / 2, porque a região desce `height` blocos, inclui a camada do próprio bloco e sobe `height` blocos (`size: 5, height: 2` → 2 + 1 + 2 = 5): ferro 5x5x5, ouro 7x7x7, diamante 11x11x11, esmeralda 15x15x15, netherite 31x31x31 — o bloco fica escondido no subsolo e os invasores cavam até ele. Uma nova altura vale para as proteções novas. Mais: [como funcionam size e height](CONFIG.pt.md#como-funcionam-size-e-height).

### Correções

Minas cópia (`/ibmine create <nome> copy`) de qualquer forma agora se renovam com `reset-percent`: só contam os blocos reais da forma, não o ar e os vazios em volta.


## Novidades da 1.2.1

Troque o jar e reinicie o servidor. As seções `top-rewards` e `private-blocks` são adicionadas sozinhas ao final do `config.yml`; suas configurações ficam.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="Novidades da 1.2.1" width="900"></p>

### Proteções por bloco (WorldGuard)

Um jogador coloca um bloco de proteção (por padrão um bloco fabricado de ferro, ouro, diamante, esmeralda ou netherite) e em volta aparece uma região do WorldGuard com ele como dono. Só funciona nos mundos que você indicar, e cada mapa tem suas configurações: anarquia — raids e explosões; sobrevivência — proteções justas e permanentes (modelo pronto, desligado por padrão).

| Bloco | Tamanho | Resistência | Preço na loja |
|---|---|---|---|
| Bloco de ferro | 5x5x5 | 1 | 5,000 |
| Bloco de ouro | 7x7x7 | 1 | 10,000 |
| Bloco de diamante | 11x11x11 | 2 | 25,000 |
| Bloco de esmeralda | 15x15x15 | 3 | 50,000 |
| Bloco de netherite | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Um holograma sobre o bloco: tipo, dono, tamanho, resistência em corações, anti-raid, ID.
- Agachado ao colocar — bloco normal. Dentro da sua própria proteção o bloco é sempre normal (dá para construir com ele). `/privat toggle` — desligar para você.
- Prioridade 10: proteções cabem dentro de zonas grandes com prioridade menor e nunca invadem outras proteções ou regiões com prioridade 10+ (spawn, hub).
- Resistência: cada explosão perto do bloco tira 1. No zero o bloco some (não cai) e a proteção acaba. O bloco em si não pode ser explodido, empurrado por pistão nem pego por um wither.
- Raid: o dono e os membros recebem um título, um som e uma mensagem com as coordenadas; por 2 minutos após o último golpe não dá para remover, reparar nem proteger com escudo.
- Escudo anti-raid `/privat shield <horas>` por dinheiro: explosões não ferem a proteção; intervalo entre escudos.
- Proteção oculta `/privat hide` por rubis: só o dono e os membros veem o holograma e as informações.
- Efeitos na sua proteção por 1 hora: invisibilidade e resistência por rubis; pressa, velocidade, regeneração, visão noturna por dinheiro.
- Reparo e melhoria de resistência por dinheiro; todo o dinheiro vai para o tesouro.
- Uma mensagem ao entrar ou sair da sua própria proteção (as dos outros não são entregues).
- `/phome [n]` — teleporte para sua proteção (5 s parado, a partir dos mundos permitidos); `/privat sethome` — o ponto.
- `/privat shop` — comprar blocos de proteção (por exemplo no hub da anarquia com dinheiro da anarquia); admins: `/privat give`.
- Clique no bloco — um menu (jogadores Bedrock recebem um formulário).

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
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # exemplo
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # exemplo
    survival:
      enabled: false                     # ligue para proteções justas
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # permanentes
      flags: {pvp: deny, tnt: deny}
```

### Logo ao iniciar

Ao iniciar, o console mostra o logo do IB Economy num quadro: versão, servidor, armazenamento, moedas, funções ligadas e tempo de início. `startup-banner: false` — uma linha curta.

### Prêmios do top da semana e do mês

A cada 7 dias os três jogadores que mais ganharam em um mapa recebem prêmios: 5000, 3000 e 1000. A cada 30 dias — o top do mês (15000, 9000, 3000). O dinheiro sai do tesouro (impostos, taxas, transferências entre mapas...), então os prêmios não imprimem dinheiro novo.

- "Ganho" é a renda do jogo: vendas, trabalhos, mobs e minérios, bônus diário, loteria, recompensas, juros, convites. Dinheiro enviado por outros jogadores não conta, então uma posição não pode ser comprada com transferências. `by: balance` — classificar pelo saldo no fim do período.
- Cada mapa tem seu próprio top e seus prêmios (Survival, Anarchy, Virus separados). `maps` — quais mapas (vazio = todos), `skip-maps` — quais pular (hub).
- Se o tesouro tiver menos que o prêmio, o prêmio é reduzido ao que houver. `from-treasury: false` — prêmios com dinheiro novo.
- Os vencedores são anunciados no chat e no Discord; cada um recebe uma mensagem pessoal. `commands` — comandos extras por posição (cargo, item).
- Tantas posições quantos números em `rewards`; dá para criar seus períodos (por exemplo `day: {days: 1, ...}`).
- O primeiro período começa quando o servidor inicia com a 1.2.1; o primeiro pagamento semanal, 7 dias depois.
- Admins com `ibeconomy.top.exempt` e jogadores ocultos não entram no top.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # vazio = todos os mapas
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1º, 2º, 3º lugar; mais números = mais lugares
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1º lugar
```

Comandos: `/toprewards` — períodos, prêmios e tempo restante (todos); `/toprewards payout week` — pagar os prêmios da semana agora e começar uma nova semana (admin). Placeholder: `%ibeco_toprewards_week_left%` — tempo até o pagamento semanal.

### Colocar dinheiro no tesouro

`/treasury add <valor> [moeda] [mapa]` — um admin coloca dinheiro no tesouro, por exemplo para os primeiros prêmios ou para testes. Jogadores não podem. Exemplo: `/treasury add 20000 dollars anarchy`. O tesouro das moedas globais agora aparece como "o servidor inteiro" em vez de "-".


## Novidades da 1.2.0

Troque o jar e reinicie o servidor. As 13 novas seções entram sozinhas no fim do `config.yml`; suas configurações ficam. Tudo se desliga com `enabled: false`. **Desligado por padrão:** ganhos, imposto de renda, códigos promocionais. O resto está ligado, mas não faz nada até você configurar (rotas, regiões, metas).

<p align="center"><img src="images/headers/new-1.2.0.png" alt="Novidades da 1.2.0" width="900"></p>

### Temporadas e hall da fama

O reset de um mapa continua sendo um comando: `/ibeconomy reset dollars anarchy 0` (ou `all` para todos). Agora, antes do reset:

- é feito um backup de **todos** os saldos (`backups/`, restaurar com `/ibeconomy restore <arquivo>`);
- o top do mapa (`seasons.keep-top`, 10 por padrão) é salvo como temporada — temporada 1, 2, 3...

Tops antigos: `/halloffame anarchy` (última temporada), `/halloffame anarchy 2` ou `/baltop anarchy season 1`. Placeholders: `%ibeco_season_anarchy%` (número da última temporada), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (top da última temporada).

### Mover dinheiro entre mapas

`/mapmoney` mostra as rotas abertas e as taxas. `/mapmoney survival 5000` move 5000 do seu mapa atual para o Survival, `/mapmoney anarchy virus 5000` — de qualquer mapa. A taxa vai para o tesouro.

```yaml
map-transfer:
  no-return: true     # depois de Anarchy → Survival o jogador nunca mais pode mover Survival → Anarchy
  once: false         # true — cada rota só uma vez
  min: 100
  daily-limit: 0      # 0 — sem limite
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — qualquer mapa
```

Sem rota — sem transferência. Com `no-return: true` o dinheiro não fica indo e voltando: quem moveu Anarchy → Survival não move Survival → Anarchy.

### Loja de regiões (WorldGuard)

Precisa do WorldGuard 7. Crie uma região como sempre (`//wand`, `/rg define house1`) e coloque-a no mercado:

- `/realty add house1 sale 50000` — venda para sempre;
- `/realty add house1 rent 5000 7` — aluguel de 7 dias por 5000 (estender: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — em outra moeda.

O preço é no dinheiro do mapa da região: uma casa no Virus é paga com dinheiro do Virus (leve dinheiro para lá com `/mapmoney`). Jogadores: `/realty` — menu, `/realty list` — lista no chat com **[Comprar]** / **[Alugar]**, `/realty buy|rent|extend <região>`, `/realty my`, `/realty info <região>`, `/realty sell <região>` (revender por `sell-back-percent`, 50% por padrão), `/realty tp <região>`. Dentro da região, o nome pode ser omitido.

O comprador vira dono da região no WorldGuard (os membros são removidos). Quando o aluguel acaba, a região fica livre; `warn-hours` (24) antes o dono recebe um aviso. `max-owned` — regiões por jogador (3). Admin: `/realty free <região>` — despejar, `/realty remove <região>` — tirar do mercado. O dinheiro vai para o tesouro.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Ganhos: mobs e minérios

`earnings.enabled: true` — dinheiro por matar mobs e minerar, preços em `mobs` e `ores`. Pago uma vez por minuto em uma linha do histórico; a action bar mostra `+2 (zombie)`.

- `maps` — onde paga (vazio — em todos), `disabled-maps` — nunca (Survival por padrão);
- `ores-only-in-mines: true` — minério só paga dentro de minas;
- antiabuso: nada por mobs de spawner e de ovo, blocos colocados por jogadores, toque de seda, modo criativo; `hourly-cap` (2000) — máximo por hora;
- farms de mobs: `chunk-kill-limit` (30) mobs por chunk a cada `chunk-window-minutes` (10) minutos — uma farm ou grind AFK num lugar logo para de pagar, caçar normalmente paga; mobs de reprodução, golens e slimes divididos também não pagam;
- `vip-bonus-percent` para `ibeconomy.earn.vip`.

O minério e os drops de mobs se vendem com `/sell` (seção `sell`, preços por mapa em `prices.yml`) ou em placas `[Sell]`.

### Minas que se recarregam

Uma zona que se enche de minério sozinha — por exemplo, uma mina no hub da anarquia.

1. Selecione a área como quiser: `/ibmine wand` dá um machado de ouro (clique esquerdo num bloco — canto 1, direito — canto 2); ou o machado do WorldEdit `//wand` — a seleção dele é usada sozinha; ou `/ibmine pos1` e `/ibmine pos2` (o bloco que você olha), se não usa machados;
2. `/ibmine create hub` — a mina padrão com minério misturado de `mines.default-blocks` no config.yml (pedra, carvão, ferro, ouro, diamantes);
   `/ibmine create iron iron_ore` — só ferro, 100%; `/ibmine create ores iron_ore gold_ore` — metade e metade; `/ibmine create mix stone:70 iron_ore:30` — suas proporções; minérios de mods também: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — mudar o conteúdo depois (peso = proporção);
4. `/ibmine interval hub 15` — recarregar a cada 15 minutos, `/ibmine percent hub 70` — ou com 70% minerado;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Exemplos — um minério por mina (selecione uma área nova antes de cada uma; a primeira palavra depois de `create` é o nome):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Modo cópia — uma mina construída à mão.** Coloque os blocos como quiser (quaisquer, de mods também), selecione a área e use `/ibmine create hub copy`. O plugin lembra cada bloco exatamente onde está, e cada recarga devolve a mesma imagem: minério nos mesmos lugares, pedra nos mesmos lugares. Mudou o desenho? Reconstrua e use `/ibmine copy hub` — o novo visual é salvo. A cópia fica em `mines/<nome>.copy`. Só blocos são salvos, não o conteúdo de baús. `/ibmine set` não vale para minas cópia.

Só admins (`ibeconomy.mine.admin`, op) criam minas — na mão de jogadores o machado não faz nada.

Jogadores dentro são levados para cima. As minas ficam em `mines.yml`. Placeholders: `%ibeco_mine_hub_reset%` (tempo até recarregar), `%ibeco_mine_hub_left%` (% que resta).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Imposto de renda

`income-tax.enabled: true`, `percent: 5` — 5% das rendas escolhidas vão para o tesouro. `types` — quais rendas: `EARN, SELL, SIGN_SELL` por padrão; também `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Isento: `ibeconomy.tax.exempt`.

### Metas do servidor (vaquinha)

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

Ou direto no jogo, sem config.yml: `/goal create fountain 100000 Fonte do spawn`, depois `/goal addcmd fountain broadcast A fonte foi construída!` (salvo em `goals.yml`; `/goal delete fountain` apaga).

`/goal` — barras de progresso, `/goal give fountain 500` — contribuir. Meta alcançada: todos recebem uma mensagem e os comandos rodam. `/goal reset fountain` — recomeçar. Placeholders: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Indicações

Um novato digita `/referral <quem convidou>` nos primeiros `claim-within-minutes` (60) minutos. Depois de jogar `required-minutes` (120), os dois ganham: `reward-referrer` (500) e `reward-invitee` (250), mais `commands`. Contas do mesmo IP não podem se indicar (`block-same-ip`); por jogador contam até `max-per-player` (20). `/referral` — quantos você convidou. Placeholders: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Seguro

`/insurance` — status e preço, `/insurance buy 7` — segurar por 7 dias (`price-per-day` 100, até `max-days` 30). Enquanto durar, morrer não custa dinheiro (seção `death-loss`) ou custa menos — `cover-percent`. Placeholders: `%ibeco_insurance%` (tempo restante), `%ibeco_insured%`.

### Empréstimos entre jogadores

- `/lend Steve 1000 10 7` — oferecer a Steve 1000 a 10% por 7 dias (ele devolve 1100);
- `/lend accept` · `/lend deny` — quem pega responde (2 minutos);
- `/lend` — minhas dívidas e quem me deve, `/lend repay [número] [quantia]` — pagar, em partes também.

Depois do vencimento, a dívida é tirada sozinha do dinheiro do devedor (o que houver), e até pagar tudo ele não pode enviar dinheiro. Limites: `max-active-per-borrower` (3 — não dá para pegar de 30 pessoas), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Placeholders: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Proteção contra contas alt

O plugin guarda os últimos IPs de cada jogador. Quando dinheiro ou itens vão entre contas que entraram do mesmo IP (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (padrão) — passa, e admins com `ibeconomy.protection.alerts` recebem uma mensagem;
- `mode: block` — é recusado.

`checks` — o que checar. Não checado: `ibeconomy.alts.bypass`. Cada caso vai para `admin-actions.log`.

### Códigos promocionais (prontos, desligados)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. Um código também pode ter `currency`, `permission` e `commands`.

### Menus para Bedrock

Com Geyser + Floodgate, jogadores de celular e console veem cada menu do plugin — banco, `/pay`, top, lojas, regiões, menu de admin — como um formulário com botões. Nada para configurar; sem Floodgate nada muda. Desligar: `bedrock-menus.enabled: false`.

## Novidades da 1.1.5

Substitua o jar e reinicie o servidor. A nova seção `join-message` é adicionada ao `config.yml` sozinha e vem **ligada**.

- **Saudação ao entrar.** Quando um jogador entra (com AuthMe — depois de `/login`), ele vê sua cabeça desenhada com blocos e ao lado: o dinheiro em cada mapa, rubis e outras moedas globais, a poupança no banco, a posição no top, um empréstimo em aberto, a recompensa diária e os botões **[Banco] [Recompensa] [Histórico]**. O texto segue `language`, nos 10 idiomas.
- **Mapas sem dinheiro são pulados.** `hide-maps` (padrão `hub, lobby, spawn`) nunca aparecem, `maps` escolhe os mapas à mão, `hide-empty-maps: true` pula mapas onde o jogador não tem nada.
- **Cabeça:** uma imagem 8×8 de `head.url` (mc-heads.net pelo nome). Se não carregar, aparece o rosto do Steve; `head.enabled: false` — só texto.
- **Recompensa diária no mapa certo.** No hub, `/daily` mostra botões de mapas e o jogador escolhe para onde vai a recompensa; `/daily <mapa>` envia direto. Hub: `daily.hub-maps` (padrão `hub, lobby, spawn`); mapas permitidos: `daily.reward-maps` (vazio — todos os mapas de `world-groups`).
- `/ibeconomy welcome [jogador]` — ver a saudação sem entrar de novo.
- **Novos placeholders:** `%ibeco_balances%` / `%ibeco_balances_<moeda>%` — o dinheiro de cada mapa em uma linha (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<mapa>%` — poupança no banco. `%ibeco_balances%` funciona mesmo com `join-message.enabled: false`. Mapas: `join-message.maps` (vazio — todos os mapas de `world-groups`) sem `join-message.hide-maps`; nomes de `group-names`; mapas com 0 também aparecem.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Saudação ao entrar" width="640"><br><sub>Saudação ao entrar</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="No hub, /daily pergunta para qual mapa vai a recompensa" width="640"><br><sub>No hub, /daily pergunta para qual mapa vai a recompensa</sub></p>

**Usa CMI?** O CMI também cumprimenta os jogadores (`Motd: welcomeMessage` em `plugins/CMI/config.yml`); ao iniciar, o IB Economy lembra disso no console. Deixe uma só saudação:

- a do IB Economy — coloque `Motd: none` no `config.yml` do CMI e execute `/cmi reload`; se `joinServer` em `plugins/CMI/Settings/EventCommands.yml` executa `cmi ctext ...`, coloque `Enabled: false` lá também;
- a do CMI — coloque `join-message.enabled: false` e use placeholders do IB Economy no texto `welcomeMessage` em `plugins/CMI/CustomText.yml`, por exemplo:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Novidades da 1.1.4

Substitua o jar e reinicie o servidor. O `config.yml` se atualiza sozinho: em `update-check` o antigo `interval-hours` vira `interval-seconds` e `github-fallback` é adicionado; suas outras configurações ficam.

- **A verificação de atualizações funciona em mais servidores.** O Spigot é consultado do mesmo jeito que outros plugins fazem; na 1.1.2–1.1.3 o pedido podia falhar em silêncio em alguns núcleos (por exemplo Youer), e o aviso não aparecia.
- **GitHub Releases como alternativa.** Se o Spigot não responder, o plugin verifica o GitHub Releases (`github-fallback: true`); o botão [Baixar] então leva ao GitHub.
- **Os erros aparecem.** Se uma verificação falhar, o console mostra o motivo uma vez (código HTTP ou erro) e uma linha quando voltar a funcionar.
- **`/ibeconomy update`** — verificar agora e ver a resposta (funciona mesmo com `enabled: false`).
- **Intervalo em segundos:** `interval-seconds` (mínimo 60): `600` = 10 minutos, `1800` = 30 minutos, `3600` = 1 hora (padrão), `10800` = 3 horas. A verificação vem ligada, mesmo se a seção faltar no `config.yml`.
- **Menu de admin:** os saldos de um jogador têm um botão **← Voltar** para a lista de jogadores, e o histórico aberto dali, um botão Voltar para os saldos.

## Novidades da 1.1.2

Cada função tem sua própria seção no `config.yml` com `enabled: true/false`. Após a atualização, as novas seções são **adicionadas automaticamente ao final do seu config.yml** e os novos textos em `lang/*.yml`. Reinicie o servidor por completo (não `/reload`).

| Recurso | Seção do `config.yml` | Padrão | Comandos |
|---|---|---|---|
| Troca segura: janela compartilhada para itens e dinheiro, os dois confirmam, itens voltam ao fechar ou sair | `trade` | sim | `/trade <jogador>` |
| Placas de loja no estilo EssentialsX: `[Buy]`, `[Sell]` (servidor) e `[Trade]` (loja de jogador num baú) | `signs` | sim | — |
| Menu `/pay`: cabeças dos jogadores → quantia → confirmação | `pay-menu` | sim | `/pay` |
| Preços flutuantes do `/sell`: caem quando um item é muito vendido e se recuperam a cada hora | `sell.floating` | não | `/worth` |
| Recarga da moeda de doação pelo site (só console) | `donations` | sim | `ibtopup` |
| Hologramas de top: mais ricos, quem mais ganhou na semana, hoje | `holograms` | sim | `/ibholo` |
| Página pública do top para jogadores, porta própria 8156 | `public-top` | sim | — |
| Verificação de atualizações: o console e os admins ao entrar são avisados de uma nova versão, com link de download (Spigot; GitHub Releases se o Spigot não responder). Manual: `/ibeconomy update` | `update-check` | sim | — |
| Saudação ao entrar: cabeça, dinheiro em cada mapa (sem o hub), banco, top, empréstimo, recompensa diária e botões. Testar: `/ibeconomy welcome` | `join-message` | sim | — |
| Gráficos no painel web: dia, semana, mês, meio ano | `stats` | sim | painel web |
| Importação de CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Placas de loja.** Linha 1 — `[Buy]`, `[Sell]` ou `[Trade]`; linha 2 — quantidade; linha 3 — id do item (`diamond`) ou `hand` (o item na mão, com encantamentos e nome); linha 4 — preço, para `[Trade]` `B 100 : S 60` (preço de compra e venda). Depois do preço pode vir uma moeda: `100 rubies`. `[Trade]` fica num baú ou barril: clique direito compra dele, clique esquerdo vende para ele, o dono recebe o dinheiro. Outros jogadores não podem abrir, quebrar, explodir ou esvaziar com funil um baú de loja.

**Recarga pelo site.** Na sua loja (Tebex, EasyDonate, site próprio) configure o comando do console `ibtopup {player} {amount} {payment_id}`. A loja vende só a moeda; cargos e kits são comprados no jogo em `/donateshop`. Só o console ou RCON podem executá-lo (`donations.console-only: true`); ninguém tem `ibeconomy.topup`, nem OPs. Bônus opcional por quantia (`donations.bonus`) e anúncio no chat.

**Hologramas.** Fique onde quiser e execute `/ibholo create <nome> top`, `week` ou `day`, opcionalmente com moeda e mapa: `/ibholo create spawn top dollars survival`. Também `move`, `delete`, `list`, `refresh`. Não precisa de plugin de hologramas (TextDisplay); são salvos em `holograms.yml` e atualizados a cada minuto. A semana conta desde segunda-feira e o dia desde a meia-noite; quais operações contam como ganho fica em `holograms.earn-types`. O mapa pode ser qualquer um, não só aquele onde você está: coloque no hub um holograma com o top da Anarchy — `/ibholo create anarchy_top top anarchy` — ou troque o mapa de um existente com `/ibholo set <nome> map <mapa>` (`here` — o mapa onde ele está). Moeda e mapa em qualquer ordem. Desde a 1.1.3 não há limite: coloque quantos hologramas quiser, de qualquer tipo, em qualquer mapa. O nome pode ser omitido — `/ibholo create top` o chama de `top-1`, `top-2` etc.; um nome já usado não move mais o holograma antigo, sugere um nome livre. Todos os hologramas são atualizados a cada minuto (`refresh-minutes`). Transferências entre jogadores (`/pay`, `/trade`, placas `[Trade]`) não contam como ganhos; adicione `PAY_IN` em `earn-types` para contá-las.

**Página pública do top.** Funciona sozinha, sem o painel de admin: `http://<ip-do-servidor>:8156/` — top geral, semanal e diário, abas de moedas e mapas, cabeças dos jogadores. Abra a porta na sua hospedagem para compartilhar o link; `public-top.enabled: false` desliga.

## Novidades da 1.1

Cada recurso abaixo tem sua própria seção no `config.yml` com `enabled: true/false`; um recurso desativado não registra comandos e não faz nada. Ao atualizar da 1.0, as novas seções **são adicionadas automaticamente ao fim do seu config.yml** (suas configurações e comentários continuam iguais). Ajuste os valores e use `/ibeconomy reload`.

| Recurso | Seção do `config.yml` | Padrão | Comandos |
|---|---|---|---|
| Tesouro do servidor: recolhe impostos e taxas, paga prêmios e empréstimos | `treasury` | sim | `/treasury` |
| Imposto sobre fortuna: porcentagem sobre a parte acima de um limite | `wealth-tax` | não | — |
| Imposto por inatividade para quem não entra há N dias | `inactive-tax` | não | — |
| Empréstimos com juros, prazo, multa por atraso e bloqueio de transferências | `loans` | não | `/loan` |
| Depósitos a prazo: dinheiro preso por N dias com juros maiores | `term-deposits` | não | `/termdeposit` |
| Desfazer qualquer operação pelo número no histórico | `undo` | sim | `/eco undo <n.º>` |
| Estatísticas da economia: dinheiro criado e removido por tipo | `stats` | sim | `/eco stats [dias]`, painel web |
| Perda de dinheiro ao morrer nos mapas escolhidos (para o assassino, em cheque ou ao tesouro) | `death-loss` | não | — |
| Recompensas pela cabeça de jogadores | `bounty` | não | `/bounty` |
| Recompensa diária com bônus de sequência e multiplicadores por permissão | `daily` | sim | `/daily` |
| Loteria com prêmio próprio em cada mapa | `lottery` | não | `/lottery` |
| Cara ou coroa entre dois jogadores | `coinflip` | não | `/coinflip` |
| Venda de itens ao servidor, preços por mapa em `prices.yml`, limite diário | `sell` | não | `/sell`, `/worth` |
| Loja de moeda de doação a partir de `shop.yml` | `donation-shop` | não | `/donateshop` |
| Pagamentos recorrentes: aluguel de terreno por blocos, taxa VIP | `subscriptions` | não | `/subscriptions` |
| Moedas físicas com registro de emissão contra duplicação | `coins` | não | `/coins` |
| Banco de clã ou de cidade (qualquer plugin de clãs via PlaceholderAPI) | `clans` | não | `/clanbank` |
| Comandos de bot do Discord via DiscordSRV | `discord-bot` | não | `!balance`, `!top` |
| ActionBar e som ao receber dinheiro | `notifications` | sim | — |
| Limite diário de transferências por moeda | `pay-limit` | não | — |

Também é novo: cheques nominais `/withdraw <valor> [moeda] <jogador>` (`banknotes.personal`), nomes de mapas por idioma em `group-names` (`survival_group: {en: Survival, pt: Sobrevivência}`), `network.run-global-tasks` (numa rede só um servidor calcula impostos, loteria e depósitos), `/ibe open <jogador> <menu>` para NPCs e hologramas (Citizens, FancyNpcs, DecentHolograms: executar como comando de console) e `#n.º` no início de cada linha do histórico para `/eco undo`.

**Não confundir:** um **cheque** (`/withdraw`, desde a 1.0, ativo) é um papel com valor fixo, descontado uma vez com clique direito; o **cara ou coroa** (`/coinflip`, desativado) não é um item, e sim uma aposta 50/50 entre dois jogadores; as **moedas físicas** (`/coins`, desativadas) são dinheiro em forma de itens de ouro empilháveis (1, 10, 100). Cheques nominais vêm ativados (`banknotes.personal: true`).

## Comandos

### Jogadores

| Comando | Apelidos | O que faz | Permissão |
|---|---|---|---|
| `/balance [jogador] [moeda]` | `bal`, `money` | Saldo no mapa atual; com moeda, em todos os mapas | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <jogador> <valor> [moeda]` | | Transferência. Valores grandes pedem confirmação | `ibeconomy.pay` |
| `/pay * <valor>` | | Pagar todos os jogadores online | `ibeconomy.pay.all` |
| `/baltop [moeda] [mapa] [página] [text]` | `balancetop`, `moneytop` | Jogadores mais ricos (menu ou chat). Em qualquer ordem: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — no chat em vez do menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Aceitar ou recusar transferências | `ibeconomy.paytoggle` |
| `/withdraw <valor> [moeda]` | `banknote` | Emitir um cheque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <valor\|all>\|upgrade\|info]` | | Banco; sem argumentos abre o menu | `ibeconomy.bank` |
| `/exchange <de> <para> <valor>` | `convert` | Trocar moedas | `ibeconomy.exchange` |
| `/payrequest <jogador> <valor> [moeda]` | `requestmoney` | Pedir um pagamento (botões Pagar / Recusar) | `ibeconomy.payrequest` |
| `/history [moeda] [página]` | `transactions` | Seu histórico num menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Contas compartilhadas: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Comando de uma moeda extra (definido no arquivo dela) | `ibeconomy.balance` |
| `/withdraw <valor> [moeda] <jogador>` | | Cheque nominal: só esse jogador pode descontá-lo | `ibeconomy.banknote.personal` |
| `/loan [take <valor>\|repay [valor\|all]]` | `credit` | Empréstimo | `ibeconomy.loan` |
| `/termdeposit [open <plano> <valor>\|close <n.º>]` | `term` | Depósitos a prazo | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Recompensa diária | `ibeconomy.daily` |
| `/lottery [buy [quantidade]]` | `lotto` | Loteria | `ibeconomy.lottery` |
| `/bounty [list\|set <jogador> <valor>\|<jogador>]` | `hunt` | Recompensas por cabeça | `ibeconomy.bounty` |
| `/coinflip <jogador> <valor>` · `accept\|deny <jogador>` | `cf` | Cara ou coroa | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<item>]` · `/worth [item]` | | Vender itens ao servidor, ver preços | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Loja de doação | `ibeconomy.shop` |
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

### Admins

| Comando | O que faz |
|---|---|
| `/eco give\|take\|set <jogador> <valor> [moeda] [mapa]` | Alterar um saldo. Adicione `order:<id>` para lojas de doação: o mesmo pedido nunca é entregue duas vezes |
| `/eco reset <jogador> [moeda] [mapa]` | Voltar ao saldo inicial |
| `/eco history <jogador> [página] [moeda]` | Histórico |
| `/rubies give\|take\|set <jogador> <valor>` | O mesmo para uma moeda extra |
| `/ibeconomy reload` | Recarregar configuração, moedas e textos |
| `/ibeconomy info` · `currencies` · `groups` | Estado, lista de moedas, lista de mapas |
| `/ibeconomy reset <moeda> <mapa\|all> <valor> [--force]` | Wipe de uma moeda num mapa. Moedas protegidas exigem `--force` |
| `/ibeconomy startbalance <moeda> <mapa> <valor\|default>` | Saldo inicial de novos jogadores num mapa |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Importar saldos (CMI, XConomy e TNE do banco SQLite deles) |
| `/ibeconomy hide\|unhide <jogador>` | Ocultar um jogador do top |
| `/ibeconomy menu` | Menu de admin: jogadores → saldos, clique para dar ou tirar; «← Voltar» retorna à lista de jogadores |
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
| `/privat` · `info` · `add\|remove <jogador>` · `list` · `view` · `menu` · `toggle` | Proteções por bloco |
| `/privat repair` · `upgrade` · `shield <horas>` · `hide` · `effects` · `shop` · `sethome` | Proteção: reparar, escudo, oculta, efeitos, loja |
| `/phome [n]` · `/privat home [n]` | Teleporte para sua proteção |
| `/privat give <jogador> <tipo> [quantidade]` · `delete` · `list <jogador>` | Admin: proteções |
| `/lottery draw` | Sortear a loteria agora |
| `/loan info <jogador>` · `forgive <jogador>` | Ver ou perdoar o empréstimo de um jogador |
| `/ibeconomy open <jogador> <top\|history\|bank\|shop\|comando...>` | Abrir um menu para um jogador (NPC, holograma, botão) |
| `/ibholo create [nome] top\|week\|day [moeda] [mapa]` · `move` · `delete` · `list` · `refresh` | Hologramas de top de qualquer mapa (também `/ibe holo`); `/ibholo set <nome> map\|currency\|type\|size <valor>` altera um existente |
| `ibtopup <jogador> <quantia> [id-pagamento]` | Recarga de doação pelo console ou site; o mesmo id de pagamento nunca é entregue duas vezes |
| `/ibeconomy reset ...` (1.2.0) | Antes do reset: backup de todos os saldos e top do mapa salvo como temporada |
| `/realty add <região> sale <preço> [moeda] [mundo]` · `add <região> rent <preço> <dias> ...` · `remove\|free <região>` | Colocar regiões do WorldGuard no mercado, retirar, despejar |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Minas que se recarregam |
| `/goal create <id> <quantia> [nome]` · `addcmd <id> <comando>` · `clearcmd` · `delete` · `reset <meta>` | Iniciar uma meta pelo jogo (goals.yml), adicionar comandos, apagar, recomeçar |

`/ibeconomy` também pode ser escrito `/ibe` ou `/ibeco`. Toda ação de admin é gravada em `admin-actions.log`.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — o top de um mapa no chat" width="640"><br><sub>/baltop anarchy text — o top de um mapa no chat</sub></p>

## Permissões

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
| `ibeconomy.update.notify` | op | Aviso ao entrar sobre nova versão do IB Economy |
| `ibeconomy.topup` | ninguém | `ibtopup` por um jogador (só com `donations.console-only: false`); o console nunca precisa |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | todos | Comandos de jogador da 1.2.0 e ganhos |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | todos | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | todos | proteções, `/phome` |
| `ibeconomy.privat.admin` | op | dar, apagar, abrir e quebrar qualquer proteção |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | ninguém | mais proteções: `privat.limit.5` — 5 por mapa |
| Qualquer permissão de `playtime-rewards.rewards.<nome>.permission` (exemplo `ibeconomy.reward.vip`) | ninguém | Essa recompensa por tempo de jogo (com `mode: best` vale a maior) |
| `ibeconomy.earn.vip` | ninguém | Bônus no dinheiro de mobs e minérios (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | ninguém | Não checado pela proteção contra contas alt |
| `ibeconomy.realty.unlimited` | ninguém | Sem limite de regiões |
| `ibeconomy.referral.late` | ninguém | `/referral` depois de `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) também recebe alertas de contas alt; `ibeconomy.tax.exempt` também isenta do imposto de renda.

Todas as permissões de admin da 1.1 estão incluídas em `ibeconomy.admin`. Exemplos para LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (desativar um comando para jogadores), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Jogadores comuns não podem alterar saldos de outros: todo comando que faz isso exige `ibeconomy.eco` ou `ibeconomy.admin`.

**Esconder admins do top.** Dê `ibeconomy.top.exempt` a um jogador ou grupo e ele some de todos os tops: `/baltop`, o menu do top, os placeholders do top e o painel web. O dinheiro dele não é alterado e os próprios comandos de saldo funcionam normalmente. Exemplo para LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Remova a permissão (ou defina como `false`) e o jogador volta ao top assim que entrar ou abrir `/baltop`. Atenção: `*` também inclui esta permissão, então um owner com `*` fica escondido; para continuar no top, defina explicitamente: `/lp group owner permission set ibeconomy.top.exempt false`.

## Placeholders (PlaceholderAPI)

| Placeholder | Valor |
|---|---|
| `%ibeco_balance%` | Moeda principal no mapa atual |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<moeda>%` | Outra moeda, ex. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<moeda>_<mapa>%` | Saldo num mapa específico |
| `%ibeco_top_<moeda>_<n>_name%` · `_value` · `_value_formatted` | Posição `n` do top |
| `%ibeco_top_<moeda>_position%` | Posição do jogador |
| `%ibeco_currency_<moeda>_symbol%` · `_name` · `_plural` | Nomes da moeda |
| `%ibeco_group%` | Mapa atual |
| `%ibeco_server_total_<moeda>%` | Todo o dinheiro de uma moeda no servidor |
| `%ibeco_paytoggle%` | Se aceita transferências |
| `%ibeco_treasury%` · `%ibeco_treasury_<moeda>[_<mapa>]%` | Dinheiro no tesouro |
| `%ibeco_toprewards_<período>_left%` | Tempo até o pagamento dos prêmios do top (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Proteções: quantidade, limite, raid agora |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | A proteção onde o jogador está |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Empréstimo: dívida, tempo restante, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Depósitos a prazo: quantidade e total |
| `%ibeco_bounty%` | Recompensa pela cabeça do jogador |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Recompensa diária |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loteria |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banco do clã |
| `%ibeco_pay_left[_<moeda>]%` | Quanto ainda pode ser enviado hoje |
| `%ibeco_balances%` · `%ibeco_balances_<moeda>%` | Dinheiro de cada mapa em uma linha (sem `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Poupança no banco |
| `%ibeco_season_<mapa>%` · `%ibeco_hof_<mapa>_<posição>_name%` · `_value` | Temporadas: último número; top da última temporada |
| `%ibeco_mine_<mina>_reset%` · `%ibeco_mine_<mina>_left%` | Mina: tempo até recarregar, % que resta |
| `%ibeco_earned_hour%` | Ganho com mobs e minérios nesta hora |
| `%ibeco_goal_<meta>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Meta do servidor |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Convidados, contados |
| `%ibeco_insurance%` · `%ibeco_insured%` | Seguro: tempo restante, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Devido a jogadores, devido a você |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Regiões próprias, ofertas livres |

Placeholders de dinheiro também aceitam `_formatted` e `_short` no fim.

## Configuração

**Cada configuração é explicada no [guia de configuração](CONFIG.pt.md)** — seção por seção, com os valores padrão: `config.yml`, arquivos de moedas, `prices.yml` e `shop.yml`.

Uma loja de doações entrega a moeda com um comando de console, por exemplo `rubies give {name} 100` ou `eco give {name} 100 rubies order:{id}`.

## Painel web

Defina `web-panel.enabled: true` e reinicie. O token é criado em `plugins/IBEconomy/web-token.txt`. Abra `http://<servidor>:8765/` e digite o token. O painel só mostra dados e não pode alterar saldos. Para acesso pela internet, coloque HTTPS na frente (nginx, Cloudflare Tunnel) ou mantenha `bind: 127.0.0.1` e use um túnel SSH.

**Gráficos (1.1.2).** A página de estatísticas mostra gráficos de um dia, uma semana, um mês e meio ano. A página pública do top para jogadores está em «Novidades da 1.1.2».

## Para desenvolvedores

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "recompensa de missão");
```

Eventos: `IBTransactionEvent` (cancelável, antes de uma transferência) e `IBBalanceChangeEvent` (depois de qualquer mudança).

## Compilação

```
gradle build
```

O jar aparece em `build/libs/`. A versão fica em um só lugar: `version=` no `gradle.properties`. O GitHub Actions compila cada push; uma tag `v1.0.0` publica uma release (a tag deve bater com o `gradle.properties`).

## Licença

Copyright © 2026 Igrobar. Todos os direitos reservados. O IB Economy é grátis, mas **não é de código aberto**. Texto completo: [LICENSE](../LICENSE).

- **Permitido:** baixar o plugin no GitHub ou SpigotMC e usá-lo em quantos servidores quiser, inclusive pagos; alterar a configuração, os idiomas e os arquivos de moedas; criar seus próprios plugins que o usem pela API, Vault ou PlaceholderAPI.
- **Proibido sem permissão por escrito do autor:** alterar o código, criar forks ou versões modificadas, republicar ou distribuir o plugin ou seu código em qualquer lugar, vendê-lo ou incluí-lo em pacotes pagos, remover o nome do autor.
- **Permissão:** abra uma [issue](https://github.com/mdreval/IBEconomy/issues) ou escreva ao autor no SpigotMC.

O plugin é fornecido sem nenhuma garantia.
