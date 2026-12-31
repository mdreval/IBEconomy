# IB Economy: API для разработчиков

[English](API.md) · **Русский** · [Гайд](GUIDE.ru.md) · [README](README.ru.md)

Пишите свои плагины, которые работают с IB Economy, бесплатные и платные. Разрешение для этого не нужно. Не вкладывайте только код и jar самого IB Economy внутрь своего плагина: [LICENSE](../LICENSE).

**Нужна только основная валюта?** Хватит Vault или VaultUnlocked: IB Economy есть в обоих. API ниже — для нескольких валют, баланса на нужной карте и событий.

## Подключение

Скачайте jar со страницы [Releases](https://github.com/mdreval/IBEconomy/releases), положите в `libs/` своего проекта и используйте только при компиляции.

```yaml
# plugin.yml
depend: [IBEconomy]
```

```kotlin
// build.gradle.kts
dependencies {
    compileOnly(files("libs/IBEconomy-1.6.1.jar"))
}
```

Если ваш плагин умеет работать и без IB Economy, пишите `softdepend` вместо `depend`.

## Выдать и забрать деньги

```java
package com.example.quests;

import com.igrobar.ibeconomy.api.IBEconomyAPI;
import java.math.BigDecimal;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class QuestsPlugin extends JavaPlugin {
    private IBEconomyAPI economy;

    @Override
    public void onEnable() {
        this.economy = Bukkit.getServicesManager().load(IBEconomyAPI.class);
        if (this.economy == null) {
            this.getLogger().severe("IB Economy is not installed");
            Bukkit.getPluginManager().disablePlugin(this);
        }
    }

    public void reward(Player player) {
        BigDecimal amount = new BigDecimal("500");
        if (this.economy.deposit(player.getUniqueId(), null, null, amount, "quest: first steps")) {
            player.sendMessage("+" + this.economy.format(null, amount));
        }
    }

    public boolean buy(Player player) {
        return this.economy.withdraw(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest skip");
    }
}
```

## Методы

| Метод | Что делает |
|---|---|
| `currencies()` | id всех валют: `dollars`, `rubies`... |
| `primaryCurrency()` | id основной валюты |
| `getBalance(player, currency, group)` | баланс |
| `deposit(player, currency, group, amount, reason)` | выдать деньги |
| `withdraw(player, currency, group, amount, reason)` | забрать деньги; `false`, если не хватает, тогда ничего не снимается |
| `setBalance(player, currency, group, amount, reason)` | установить баланс |
| `format(currency, amount)` | сумма, как её видят игроки: `1 500.00$` |
| `groupOfWorld(world)` | карта (группа) мира |

- `currency` — id валюты, имя её файла в `currencies/`. `null` — основная валюта. Незнакомый id даёт `IllegalArgumentException`.
- `group` — карта, имя из `world-groups`. `null` — карта, где игрок сейчас; если он не в сети — последняя. Для валюты, общей на все карты, не важно.
- `amount` — в `deposit` и `withdraw` больше нуля. Округляется до знаков валюты.
- `reason` — короткий текст. Игрок видит его в `/history`, поэтому пишите, за что деньги.
- `true` — деньги переведены. `false` — не хватает денег, неверная сумма или операцию отменил другой плагин. Всегда проверяйте это до выдачи товара.
- Игроки не в сети тоже работают. Их данные могут читаться из базы, поэтому вызывайте из асинхронной задачи.

## События

| Событие | Когда | |
|---|---|---|
| `IBTransactionEvent` | до изменения баланса | можно отменить |
| `IBBalanceChangeEvent` | после изменения | старый и новый баланс |

```java
package com.example.quests;

import com.igrobar.ibeconomy.api.IBBalanceChangeEvent;
import com.igrobar.ibeconomy.api.IBTransactionEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class MoneyListener implements Listener {
    @EventHandler(ignoreCancelled = true)
    public void before(IBTransactionEvent event) {
        if (event.getType().equals("PAY_OUT") && event.getCurrency().equals("rubies")) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void after(IBBalanceChangeEvent event) {
        System.out.println(event.getPlayer() + ": " + event.getOldBalance() + " -> " + event.getNewBalance()
                + " (" + event.getType() + ", " + event.getReason() + ")");
    }
}
```

- У обоих есть `getPlayer()` (UUID), `getCurrency()`, `getGroup()`, `getType()`, `getActor()`, `getReason()`. `getActor()` и `getReason()` могут быть `null`.
- `getType()` — вид операции: `PAY_OUT`, `PAY_IN`, `SELL`, `SHOP_BUY`, `JOB`... Весь список: [TxType](../src/main/java/com/igrobar/ibeconomy/account/TxType.java). У денег через этот API виды `DEPOSIT`, `WITHDRAW` и `SET`, а actor — `api`.
- **События могут прийти из другого потока.** Проверьте `event.isAsynchronous()` и вернитесь в главный поток, прежде чем трогать мир или инвентарь.
- Не меняйте этот же баланс внутри событий: они вызовутся снова.

## Без кода

- Плейсхолдеры для PlaceholderAPI: [список](GUIDE.ru.md#placeholders).
- Команды консоли: `eco give <игрок> <сумма> [валюта] [карта]`, `eco take ...`.

Не хватает метода или события? [Создайте issue](https://github.com/mdreval/IBEconomy/issues) и опишите, что делает ваш плагин.
