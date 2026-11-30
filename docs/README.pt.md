<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · **Português** · [Türkçe](README.tr.md) · [中文](README.zh.md)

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
- **Importação** de EasyEco, EssentialsX, PlayerPoints e qualquer economia do Vault.
- **10 idiomas**: inglês, russo, ucraniano, alemão, espanhol, francês, polonês, português, turco, chinês. Cada jogador pode ver as mensagens no idioma do seu jogo.
- **Folia** desde o primeiro dia.
- **Redes de servidores** (BungeeCord, Velocity, Waterfall): uma configuração liga o dinheiro compartilhado em todos os servidores. Desligado por padrão — um servidor único não precisa de MySQL.

## Capturas de tela

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Saldo em cada mapa"><br><sub>Saldo em cada mapa</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Recompensa por tempo de jogo"><br><sub>Recompensa por tempo de jogo</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Jogadores mais ricos"><br><sub>Jogadores mais ricos</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banco"><br><sub>Banco</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Cheque"><br><sub>Cheque</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Descontar um cheque"><br><sub>Descontar um cheque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Histórico de transações"><br><sub>Histórico de transações</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Taxas de câmbio"><br><sub>Taxas de câmbio</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menu de administrador"><br><sub>Menu de administrador</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Contas compartilhadas"><br><sub>Contas compartilhadas</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Informações do plugin"><br><sub>Informações do plugin</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholders no scoreboard"><br><sub>Placeholders no scoreboard</sub></td></tr>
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

## Comandos

### Jogadores

| Comando | Apelidos | O que faz | Permissão |
|---|---|---|---|
| `/balance [jogador] [moeda]` | `bal`, `money` | Saldo no mapa atual; com moeda, em todos os mapas | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <jogador> <valor> [moeda]` | | Transferência. Valores grandes pedem confirmação | `ibeconomy.pay` |
| `/pay * <valor>` | | Pagar todos os jogadores online | `ibeconomy.pay.all` |
| `/baltop [moeda] [mapa]` | `balancetop`, `moneytop` | Jogadores mais ricos (menu ou chat) | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Aceitar ou recusar transferências | `ibeconomy.paytoggle` |
| `/withdraw <valor> [moeda]` | `banknote` | Emitir um cheque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <valor\|all>\|upgrade\|info]` | | Banco; sem argumentos abre o menu | `ibeconomy.bank` |
| `/exchange <de> <para> <valor>` | `convert` | Trocar moedas | `ibeconomy.exchange` |
| `/payrequest <jogador> <valor> [moeda]` | `requestmoney` | Pedir um pagamento (botões Pagar / Recusar) | `ibeconomy.payrequest` |
| `/history [moeda] [página]` | `transactions` | Seu histórico num menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Contas compartilhadas: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Comando de uma moeda extra (definido no arquivo dela) | `ibeconomy.balance` |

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
| `/ibeconomy import easyeco\|essentials\|playerpoints\|vault ...` | Importar saldos |
| `/ibeconomy hide\|unhide <jogador>` | Ocultar um jogador do top |
| `/ibeconomy menu` | Menu de admin: jogadores → saldos, clique para dar ou tirar |
| `/ibeconomy backup` · `backups` · `restore <arquivo>` | Backups |
| `/ibeconomy freeze\|unfreeze <jogador>` · `frozen` | Proteção: congelar o dinheiro de um jogador |
| `/ibeconomy confirm` · `cancel` | Confirmar ou cancelar um wipe, importação ou restauração |

`/ibeconomy` também pode ser escrito `/ibe` ou `/ibeco`. Toda ação de admin é gravada em `admin-actions.log`.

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

Uma loja de doações entrega a moeda com um comando de console, por exemplo `rubies give {name} 100` ou `eco give {name} 100 rubies order:{id}`.

## Painel web

Defina `web-panel.enabled: true` e reinicie. O token é criado em `plugins/IBEconomy/web-token.txt`. Abra `http://<servidor>:8765/` e digite o token. O painel só mostra dados e não pode alterar saldos. Para acesso pela internet, coloque HTTPS na frente (nginx, Cloudflare Tunnel) ou mantenha `bind: 127.0.0.1` e use um túnel SSH.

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
