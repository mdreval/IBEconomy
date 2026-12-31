# IB Economy: API for developers

**English** · [Русский](API.ru.md) · [Guide](GUIDE.md) · [README](../README.md)

You are welcome to write plugins that work with IB Economy, free or paid. No permission is needed. Just don't put IB Economy's own code or jar inside your plugin: see [LICENSE](../LICENSE).

**Need only the main currency?** Use Vault or VaultUnlocked: IB Economy registers in both. The API below is for several currencies, balances of a given map, and events.

## Connect

Download the jar from [Releases](https://github.com/mdreval/IBEconomy/releases), put it into `libs/` of your project and use it only for compiling.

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

`softdepend` instead of `depend` if your plugin can work without IB Economy.

## Give and take money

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

## Methods

| Method | What it does |
|---|---|
| `currencies()` | ids of all currencies: `dollars`, `rubies`... |
| `primaryCurrency()` | id of the main currency |
| `getBalance(player, currency, group)` | the balance |
| `deposit(player, currency, group, amount, reason)` | give money |
| `withdraw(player, currency, group, amount, reason)` | take money; `false` if there isn't enough, nothing is taken |
| `setBalance(player, currency, group, amount, reason)` | set the balance |
| `format(currency, amount)` | the amount as players see it: `1 500.00$` |
| `groupOfWorld(world)` | the map (group) of a world |

- `currency`: the currency id, the name of its file in `currencies/`. `null` is the main currency. An unknown id throws `IllegalArgumentException`.
- `group`: the map, a name from `world-groups`. `null` is the map the player is on; for an offline player, the last one. For a currency shared by all maps it doesn't matter.
- `amount`: more than zero for `deposit` and `withdraw`. It is rounded to the decimals of the currency.
- `reason`: a short text. Players see it in `/history`, so write what the money was for.
- `true` means that the money has moved. `false`: not enough money, a wrong amount, or another plugin cancelled the operation. Always check it before giving the goods.
- Offline players work too. Their data may be read from the database, so call it from an async task.

## Events

| Event | When | |
|---|---|---|
| `IBTransactionEvent` | before the balance changes | can be cancelled |
| `IBBalanceChangeEvent` | after it has changed | old and new balance |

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

- Both have `getPlayer()` (UUID), `getCurrency()`, `getGroup()`, `getType()`, `getActor()`, `getReason()`. `getActor()` and `getReason()` may be `null`.
- `getType()` is the kind of the operation: `PAY_OUT`, `PAY_IN`, `SELL`, `SHOP_BUY`, `JOB`... The whole list: [TxType](../src/main/java/com/igrobar/ibeconomy/account/TxType.java). Money moved through this API has the types `DEPOSIT`, `WITHDRAW` and `SET`, and the actor `api`.
- **Events may come from another thread.** Check `event.isAsynchronous()`, and go back to the main thread before touching the world or inventories.
- Don't change the same balance inside these events: it will call them again.

## Without code

- Placeholders for PlaceholderAPI: [the list](GUIDE.md#placeholders).
- Console commands: `eco give <player> <amount> [currency] [map]`, `eco take ...`.

Missing a method or an event? [Open an issue](https://github.com/mdreval/IBEconomy/issues) and describe what your plugin does.
