<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · **Português** · [Türkçe](README.tr.md) · [中文](README.zh.md)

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
| `/treasury` · `give <jogador> <valor> [moeda] [mapa]` · `take <valor> [moeda] [mapa]` | Tesouro do servidor |
| `/lottery draw` | Sortear a loteria agora |
| `/loan info <jogador>` · `forgive <jogador>` | Ver ou perdoar o empréstimo de um jogador |
| `/ibeconomy open <jogador> <top\|history\|bank\|shop\|comando...>` | Abrir um menu para um jogador (NPC, holograma, botão) |
| `/ibholo create [nome] top\|week\|day [moeda] [mapa]` · `move` · `delete` · `list` · `refresh` | Hologramas de top de qualquer mapa (também `/ibe holo`); `/ibholo set <nome> map\|currency\|type\|size <valor>` altera um existente |
| `ibtopup <jogador> <quantia> [id-pagamento]` | Recarga de doação pelo console ou site; o mesmo id de pagamento nunca é entregue duas vezes |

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
| `ibeconomy.sign.admin` | op | Abrir e quebrar baús e placas de loja de outros |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.update.notify` | op | Aviso ao entrar sobre nova versão do IB Economy |
| `ibeconomy.topup` | ninguém | `ibtopup` por um jogador (só com `donations.console-only: false`); o console nunca precisa |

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
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Empréstimo: dívida, tempo restante, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Depósitos a prazo: quantidade e total |
| `%ibeco_bounty%` | Recompensa pela cabeça do jogador |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Recompensa diária |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loteria |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banco do clã |
| `%ibeco_pay_left[_<moeda>]%` | Quanto ainda pode ser enviado hoje |
| `%ibeco_balances%` · `%ibeco_balances_<moeda>%` | Dinheiro de cada mapa em uma linha (sem `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Poupança no banco |

Placeholders de dinheiro também aceitam `_formatted` e `_short` no fim.

## Configuração

O `config.yml` é comentado em russo e inglês. Seções principais:

- `language`, `use-player-language` — idioma das mensagens;
- `economy-provider`, `external-mode` — quem guarda o dinheiro;
- `world-groups`, `group-names` — mapas;
- `storage` — SQLite (padrão) ou MySQL/MariaDB;
- `pay` — confirmação acima de um valor, pedidos de pagamento;
- `playtime-rewards` — recompensa por tempo online;
- `banknotes`, `bank`, `exchange` — recursos da etapa 2, cada um pode ser desligado;
- `shared-accounts`, `protection`, `web-panel`, `discord`, `backups`;
- `commands` — nomes e apelidos de todos os comandos, ou `enabled: false`.
- recursos 1.1 — uma seção cada (veja «Novidades da 1.1» acima); `prices.yml` — preços do `/sell`, `shop.yml` — itens da loja de doação. Os dois arquivos aparecem quando o recurso é ativado.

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
