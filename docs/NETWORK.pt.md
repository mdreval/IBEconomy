[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · [Español](NETWORK.es.md) · [Français](NETWORK.fr.md) · [Polski](NETWORK.pl.md) · **Português** · [Türkçe](NETWORK.tr.md) · [中文](NETWORK.zh.md)

# Rede de servidores: guia detalhado

Para a versão 1.5.2 e mais novas. Você precisa dele quando seus mapas estão em servidores **diferentes** (o hub em um, Anarquia em outro, Survival em um terceiro) e os jogadores passam entre eles por BungeeCord, Velocity ou Waterfall.

> **Todos os mapas em um só servidor? Você não precisa de nada disto.** Deixe `storage.type: sqlite` e `network.enabled: false`. MySQL não é necessário, tudo funciona por arquivos como antes.

**Conteúdo:** [1. Como funciona](#how) · [2. Do que você precisa](#need) · [3. O banco MySQL](#mysql) · [4. Mover os dados antigos](#move) · [5. config.yml em cada servidor](#config) · [6. Arquivos iguais](#files) · [7. Início e verificação](#check) · [8. O hub em servidor próprio](#hub) · [9. O que é comum](#shared) · [Arenas e eventos (1.6.0)](#v160) · [10. Segurança](#safety) · [Cópia e recuperação (1.6.0)](#backup) · [11. Redis](#redis) · [12. Erros](#errors) · [13. Perguntas](#faq)

> [!TIP]
> **1.5.7.** Vários hubs iguais: tudo o que está em um aparece no outro com um clique, também em outro servidor — [passo a passo](GUIDE.pt.md#editor-copy)

<a id="how"></a>
## 1. Como funciona

Todos os servidores se conectam a **um único banco MySQL** e guardam lá o dinheiro, os lotes, o correio, os pedidos e os contratos. Alguém põe um lote na Anarquia e meio segundo depois ele aparece no hub e no Survival.

- **No proxy (Velocity, BungeeCord) não se instala nada.** O plugin fica só nos servidores de jogo.
- Cada mapa mantém o seu dinheiro: dólares da Anarquia não viram dólares do Survival.
- Itens não trocam de mapa: o que foi comprado no leilão da Anarquia só é entregue na Anarquia.

<a id="need"></a>
## 2. Do que você precisa

1. **IB Economy 1.5.2 ou mais novo em todos os servidores, a mesma versão.**
2. **Um banco MySQL ou MariaDB** para toda a rede, não um por servidor.
3. Um proxy que os jogadores já usam. Ele precisa repassar os UUIDs reais (Velocity: `player-information-forwarding-mode`, BungeeCord: `ip_forward: true`); senão um jogador será pessoas diferentes para cada servidor.
4. Uma cópia da pasta `plugins/IBEconomy` de cada servidor, por garantia.

<a id="mysql"></a>
## 3. O banco MySQL: onde conseguir e como criar

**Opção A. Os servidores estão em uma hospedagem.** Abra o painel, a seção "Bancos de dados" (Databases, MySQL) e clique em "Criar". O painel mostra cinco valores: endereço (host), porta (geralmente 3306), nome do banco, usuário e senha. Anote para o passo 5.

**Opção B. Seu computador ou VPS.**

1. Baixe o MariaDB Server no site oficial mariadb.org e instale. O instalador pede uma senha para `root`: guarde-a.
2. Abra "MySQL Client (MariaDB)" no menu Iniciar (no Linux: `sudo mariadb`) e digite a senha de `root`.
3. Cole estas linhas, trocando `YOUR_PASSWORD` por uma senha longa sua:

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

Assim surgem o banco `ibeconomy` e o usuário `ibeconomy`, que só acessa esse banco. Não use `root` no plugin.

**Não é preciso criar tabelas**: o plugin faz isso no primeiro início.

**Servidores em máquinas diferentes?** Então, no lugar de `localhost`, vai o endereço da máquina que se conecta. Exemplo para um servidor com endereço interno `10.0.0.5`:

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

No `config.yml` desse servidor escreva o endereço da máquina do banco em vez de `localhost`. Abra a porta 3306 no firewall só para os endereços dos seus servidores, nunca para toda a internet.

<a id="move"></a>
## 4. Mover os dados antigos

Rede nova, ainda sem dinheiro? Pule este passo.

Você já tem um servidor com jogadores e dinheiro (arquivo `data.db`):

1. Desligue o servidor e copie a pasta `plugins/IBEconomy` para um lugar seguro.
2. No `config.yml` desse servidor coloque `storage.type: mysql` e os dados do banco (seção `storage` do passo 5).
3. Ligue o servidor e digite:

```text
/ibe import sqlite
/ibe confirm
```

4. Reinicie o servidor.

Tudo é movido: saldos, histórico, depósitos, empréstimos, proteções, progresso das missões. Ou vai tudo, ou nada. O arquivo antigo fica ao lado como `data.db.moved-to-mysql`. Se o jogador já tem dinheiro no MySQL, fica o saldo maior.

Lotes, correio, pedidos e contratos mudam sozinhos no primeiro início com `network.enabled: true`. Os arquivos antigos ficam em `data/` com o final `.moved-to-mysql`.

**Vai dividir um servidor em vários?** Primeiro mova os dados como acima, depois distribua os mundos. Não mude os nomes dos mapas em `world-groups`: o dinheiro é guardado pelo nome do mapa.

<a id="config"></a>
## 5. config.yml em cada servidor

**A seção `storage` é igual em todos os servidores:**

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

**As seções `network` e `world-groups` são diferentes.** Um exemplo pronto para três servidores.

Servidor do **hub**:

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

Servidor da **Anarquia**:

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

Servidor do **Survival**:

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

As duas regras principais:

- **Cada servidor tem seu próprio `server-name`.** Dois nomes iguais são um erro, e o plugin avisa no console.
- **Em `world-groups` ficam todos os mapas da rede em todos os servidores, mas os mundos só onde existem.** `[]` quer dizer "este mapa existe, mas em outro servidor". Por isso não importa que os mundos se chamem `world` em todos.

Deixe `run-global-tasks: true` em todos. Impostos, loteria e wipe são feitos por um só servidor mesmo assim: eles combinam sozinhos, e se ele desligar, outro assume. `false` só serve para um servidor que nunca deva fazer isso.

<a id="files"></a>
## 6. Arquivos iguais em todos os servidores

Configure um servidor e copie para os outros:

| Pasta ou arquivo | Copiar? |
|---|---|
| `currencies/` | **Sempre.** As moedas precisam coincidir |
| `lang/`, `group-names` no `config.yml` | Sim, para os mapas terem o mesmo nome |
| `shops/prices.yml`, `shops/exchange-market.yml` | Sim, se o hub mostra o mercado desse mapa |
| `shops/shop.yml` | Sim, se a loja de doações também abre no hub |
| `game/contracts.yml`, `shops/live-auction.yml` | Necessários no servidor do seu mapa; o hub mostra sem os arquivos |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Sim: clã, privilégios e stickers do jogador são os mesmos em toda a rede |
| `pvp/arenas.yml` | Não: ele guarda as coordenadas das arenas no mundo do seu servidor |
| o resto de `pvp/`, a pasta `events/` | Pode, mas depois confira «Onde funciona» em cada servidor |
| `holograms/`, `cases/`, `game/mines/` | Não: hologramas, caixas e minas ficam no mundo do seu servidor |
| `data/`, `data.db` | **Nunca copie** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` e os outros arquivos de seção ([lista](CONFIG.pt.md#config-files)) | Sim, as mesmas regras em todos os servidores. `admin/web-panel.yml`: dois servidores na mesma máquina precisam de portas diferentes |
| `config.yml` | Pode, depois corrija `server-name` e `world-groups` |

<a id="check"></a>
## 7. Início e verificação

1. **Reinicie todos os servidores** (`/ibe reload` não basta para a rede).
2. Digite `/ibe network` em qualquer um. Todos devem aparecer:

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. Digite `/ibe doctor`: ele confere nomes, versões, moedas e mapas de todos os servidores e diz o que corrigir.
4. Teste à mão, leva dois minutos:
   - na Anarquia: `/eco give SeuNome 100`, vá ao hub e `/balance dollars` mostra esse dinheiro;
   - na Anarquia ponha um lote com `/ah sell 10` e no hub abra `/ah anarchy`: o lote está lá;
   - compre-o no hub com outro jogador e entre com ele na Anarquia: o item espera em `/ibmail`.

<a id="hub"></a>
## 8. O hub em servidor próprio

O hub não precisa dos mundos da Anarquia. Do hub o jogador pode:

- ver o leilão, os pedidos, o mercado e os contratos de qualquer mapa: `/ah anarchy`, `/contracts anarchy`;
- comprar e dar lances: o dinheiro sai do saldo daquele mapa e o item vai para o correio daquele mapa;
- dar lances no leilão ao vivo (`/bid`), mesmo que ele ocorra em outro servidor.

Itens de contratos e pedidos só são entregues no próprio mapa. O prêmio espera o jogador entrar lá e é dado sozinho.

Hologramas no hub para mapas de outros servidores são criados como sempre:

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. O que é comum e o que não é

| Comum a toda a rede | Próprio de cada servidor |
|---|---|
| Saldos, tesouro, histórico, rankings | Configurações e arquivos |
| Leilão, correio `/ibmail`, encomendas, histórico de preços | Blocos de proteção, regiões de casas |
| Pedidos `/orders` | Lojas de placas e baús |
| Contratos e leilão ao vivo | Baús de venda |
| Preços do mercado, preços variáveis do `/sell` e menus | Comerciantes (NPC) e seus estoques |
| Presentes, prêmios, boosters globais | Hologramas, estátuas, caixas, caça-níqueis |
| Depósitos, empréstimos, loteria, metas, missões, conquistas | Minas |
| Jogadores congelados, mensagens a jogador em outro servidor | Inventários (o plugin não mexe neles) |
| Clãs, seu banco, depósito e tags | |
| Bases, tarefas, reforços, guerras, alianças e pontos dos clãs (pagos e contados uma vez) | |
| Vitórias em arenas e duelos, stickers (1.6.0) | Arenas, eventos do mapa, entregador, armadilhas (1.6.0) |

<a id="v160"></a>
### Arenas, duelos e eventos de mapa em uma rede (1.6.0)

Tudo isso acontece em um mundo, por isso é configurado no servidor do seu mapa. Marque o mapa em «Onde funciona» no `/ibe editor` justamente nele. No hub não é preciso marcar nada.

| Função | Em qual servidor configurar | O que toda a rede compartilha |
|---|---|---|
| Arenas PvP e duelos | onde fica a arena. Só dá para desafiar um jogador do mesmo servidor | vitórias, tops de lutadores, dinheiro |
| Airdrop, comerciante secreto, concursos, chefe, baú da morte | onde ficam os mundos do mapa | as recompensas vão para o saldo desse mapa |
| Entregador | onde ficam os mundos do mapa | quantas encomendas o jogador pegou hoje |
| Modo de combate, itens de combate, armadilha | em cada servidor que precisar | proteção de novatos e a escolha de `/pvp on` · `/pvp off` |
| Stickers | o mesmo `game/stickers.yml` em todos | pacotes comprados e o sticker em uso |

**Um mapa em dois servidores (anarchy-1 e anarchy-2)?** Só um deles inicia o evento agendado, o outro espera. Cada um tem as suas arenas.

Coloque os hologramas de eventos no servidor do mapa: o hub não vê o que acontece em outro servidor.

<a id="safety"></a>
## 10. Segurança

- **Um lote não pode ser comprado duas vezes.** Lote, carta, prêmio ou lance saem do banco em um só passo, e só um servidor consegue. O segundo comprador recebe o dinheiro de volta na hora.
- **O mesmo dinheiro não pode ser gasto duas vezes**, nem em dois servidores no mesmo segundo.
- **O banco não responde**: os negócios não acontecem ("O banco de dados da rede não responde"), dinheiro e itens ficam com o jogador. Um item a caminho do correio espera em `data/network-outbox.txt` e chega quando o banco volta. Não apague esse arquivo.
- **Um servidor caiu**: seus lotes e contratos estão salvos, outro servidor termina o leilão ao vivo.
- Não mostre a senha do banco a ninguém. Retire-a ao compartilhar `config.yml` ou uma captura de tela.
- Faça cópia do banco, por exemplo uma vez por dia:

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Atualize o plugin em todos os servidores juntos**: desligue todos, troque o arquivo, ligue.
- Plugins que levam inventários entre servidores devem ser ajustados para que itens da Anarquia não cheguem ao Survival. O IB Economy não vigia inventários de outros plugins.

<a id="backup"></a>
### Cópia e recuperação em uma rede (1.6.0)

- **Uma cópia só do banco basta.** Nela também há uma cópia recente dos arquivos de cada servidor: a tabela `ibeco_files`, sem senhas. Cada servidor tem a sua cópia, e o nome começa com `server-name`. [Em detalhes](GUIDE.pt.md#mysql-files)
- **`/ibe backup`** salva todo o banco comum e os arquivos do servidor onde você digitou.

**Recuperar toda a rede de uma cópia completa**

1. No servidor que tem a cópia, digite `/ibe restore full-….zip` e `/ibe confirm`.
2. Desligue **todos** os servidores.
3. Inicie primeiro este servidor e espere no console a linha `Restore: the database was brought back`.
4. Inicie os demais. O banco voltou para toda a rede, os arquivos só no primeiro servidor.

**A pasta do plugin de um servidor se perdeu**

1. Instale o plugin, preencha `storage`, `network` e `world-groups` no `config.yml` e inicie o servidor.
2. `/ibe restore mysql` mostra as cópias. Escolha a que começa com o nome deste servidor: `/ibe restore mysql anarchy-1a2b3c`, depois `/ibe confirm`.
3. Reinicie só este servidor, os outros podem continuar ligados.

<a id="redis"></a>
## 11. Preciso de Redis?

Não. Por padrão (`sync: database`) os servidores sabem das novidades pelo mesmo banco em meio segundo. O Redis faz isso na hora e é útil em uma rede grande que já o tenha:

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

O ajuste precisa ser igual em todos os servidores. O MySQL continua necessário. Se o Redis não responder no início, o plugin passa sozinho para o banco e avisa.

<a id="errors"></a>
## 12. Erros comuns

| O que você vê | Causa e solução |
|---|---|
| `/ibe network` mostra só este servidor | Bancos diferentes. Compare `host`, `database` e `table-prefix`, reinicie os dois |
| `Access denied for user` | Usuário ou senha errados, ou usuário criado para outro endereço (passo 3) |
| `Communications link failure`, `Connection refused` | Banco desligado, endereço errado ou porta fechada pelo firewall |
| "DOIS SERVIDORES TÊM O MESMO server-name" | Dê nomes diferentes e reinicie |
| "network.enabled é true, mas storage.type não é mysql" | Coloque `storage.type: mysql` nesse servidor |
| `/ibe doctor`: falta um mapa em world-groups | Adicione a linha `nome_do_mapa: []` |
| O jogador tem dinheiro diferente em cada servidor | O proxy não repassa UUIDs ou `currencies/` são diferentes |
| Porta 8156 ou 8765 ocupada | Dois servidores no mesmo computador. Use outra `port` em `public-top` e `web-panel` ou desligue-os nos demais |
| A arena, a caixa ou o chefe não aparece | O mapa está marcado no servidor errado. Marque-o em «Onde funciona» onde ficam os mundos desse mapa |
| Os votos não chegam | O Votifier deve enviar o voto a um servidor qualquer da rede: o prêmio vai para onde o jogador está |

<a id="faq"></a>
## 13. Perguntas

**O mesmo mapa em dois servidores (anarchy-1 e anarchy-2)?** Pode: `server-name` diferentes e o mesmo nome de mapa. Dinheiro, leilão e contratos serão comuns.

**O banco pode ficar no mesmo computador dos servidores?** Sim, é o mais simples: `host: localhost`.

**Uma máquina fraca basta?** Sim. O plugin só grava no banco quando há negócios.

**Como volto a um só servidor?** Deixe `storage.type: mysql` e `network.enabled: true` nesse servidor e tudo continua funcionando. Se apenas desligar `network`, lotes e correio ficam no banco e não aparecem no jogo.

**Alguns servidores podem ficar separados?** Sim, não ligue `network` neles nem informe este banco.
