package com.igrobar.ibeconomy.account;

/** Тип операции в истории. / Operation type in the history. */
public enum TxType {
    DEPOSIT, WITHDRAW, SET, PAY_IN, PAY_OUT, PAY_TAX, ADMIN_GIVE, ADMIN_TAKE, ADMIN_SET, RESET, IMPORT, REWARD, EXCHANGE_IN, EXCHANGE_OUT,
    BANK_IN, BANK_OUT, INTEREST, NOTE_OUT, NOTE_IN, DONATE, BANK_UPGRADE, RESTORE, PAY_ALL,
    // 1.1.0
    LOAN_TAKE, LOAN_REPAY, TERM_OPEN, TERM_CLOSE, TAX, TREASURY_IN, TREASURY_OUT, UNDO, DEATH_LOSS, DEATH_GAIN,
    BOUNTY_SET, BOUNTY_WIN, DAILY, LOTTERY_BUY, LOTTERY_WIN, COINFLIP_BET, COINFLIP_WIN, SELL, SHOP_BUY, SUBSCRIPTION,
    CLAN_IN, CLAN_OUT, RENT,
    // 1.1.2
    SIGN_BUY, SIGN_SELL,
    // 1.2.0
    EARN, MAP_OUT, MAP_IN, REGION_BUY, REGION_RENT, GOAL, REFERRAL, INSURANCE, P2P_LEND, P2P_GET, P2P_REPAY, P2P_RECEIVE, PROMO,
    // 1.2.1
    TOP_PRIZE, PRIVAT,
    // 1.3.0
    TRADER_BUY, TRADER_SELL,
    // 1.3.1
    CASE_OPEN, CASE_WIN, CASE_REFUND,
    // 1.3.3: казино — ставки между игроками и против сервера / casino — bets between players and against the server
    CASINO_BET, CASINO_WIN, CASINO_REFUND, HOUSE_BET, HOUSE_WIN,
    // 1.4.0: аукцион, задания, пропуск / auction, quests, season pass
    AUCTION_BUY, AUCTION_SELL, AUCTION_BID, AUCTION_REFUND, AUCTION_FEE, QUEST, PASS,
    // 1.4.5: свои меню, бустеры, профессии / custom menus, boosters, jobs
    MENU, BOOSTER, JOB,
    // 1.4.7: платные наборы / paid kits
    KIT,
    // 1.5.0: заявки, биржа, сундук-скупщик, платные команды, голоса / buy orders, market, seller chest, paid commands, votes
    ORDER_LOCK, ORDER_REFUND, ORDER_SELL, MARKET_BUY, MARKET_SELL, CHEST_SELL, COMMAND, VOTE,
    // 1.5.1: достижения, коллекции, контракты, награды за сезон / achievements, collections, contracts, season prizes
    ACHIEVEMENT, COLLECTION, CONTRACT, WIPE_PRIZE,
    // 1.5.4: зарплата привилегии, стикер, кузнец, склад, объявление, напиток, прокачка скупщика / privilege salary, sticker, smith, storage, announcement, drink, buyer upgrade
    SALARY, STICKER, SMITH, STORAGE, ANNOUNCE, DRINK, BUYER_UPGRADE,
    // 1.5.8: перенос вещей между Анархиями / moving items between Anarchies
    ITEM_MOVE,
    // 1.6.0: события на картах, курьер, арена, дуэли / map events, the courier, the arena, duels
    EVENT_PAY, EVENT_PRIZE, COURIER, ARENA_KILL, DUEL_BET, DUEL_WIN, DUEL_REFUND;

    /**
     * +1 — деньги пришли, -1 — ушли, 0 — нельзя однозначно сказать (установка, импорт, банк).
     * +1 — money came in, -1 — went out, 0 — not a plain direction (set, import, bank).
     */
    public int direction() {
        return switch (this) {
            case DEPOSIT, PAY_IN, ADMIN_GIVE, REWARD, EXCHANGE_IN, INTEREST, NOTE_IN, DONATE, LOAN_TAKE, TERM_CLOSE, TREASURY_IN, DEATH_GAIN,
                 BOUNTY_WIN, DAILY, LOTTERY_WIN, COINFLIP_WIN, SELL, CLAN_OUT, SIGN_SELL,
                 EARN, MAP_IN, REFERRAL, P2P_GET, P2P_RECEIVE, PROMO, TOP_PRIZE, TRADER_SELL, CASE_WIN, CASE_REFUND,
                 CASINO_WIN, CASINO_REFUND, HOUSE_WIN, AUCTION_SELL, AUCTION_REFUND, QUEST, PASS, JOB,
                 ORDER_REFUND, ORDER_SELL, MARKET_SELL, CHEST_SELL, VOTE,
                 ACHIEVEMENT, COLLECTION, CONTRACT, WIPE_PRIZE, SALARY, EVENT_PRIZE, COURIER, ARENA_KILL, DUEL_WIN, DUEL_REFUND -> 1;
            case WITHDRAW, PAY_OUT, PAY_TAX, ADMIN_TAKE, EXCHANGE_OUT, NOTE_OUT, BANK_UPGRADE, PAY_ALL, LOAN_REPAY, TERM_OPEN, TAX, TREASURY_OUT,
                 DEATH_LOSS, BOUNTY_SET, LOTTERY_BUY, COINFLIP_BET, SHOP_BUY, SUBSCRIPTION, CLAN_IN, RENT, SIGN_BUY,
                 MAP_OUT, REGION_BUY, REGION_RENT, GOAL, INSURANCE, P2P_LEND, P2P_REPAY, PRIVAT, TRADER_BUY, CASE_OPEN, BOOSTER, KIT,
                 CASINO_BET, HOUSE_BET, AUCTION_BUY, AUCTION_BID, AUCTION_FEE, ORDER_LOCK, MARKET_BUY, COMMAND,
                 STICKER, SMITH, STORAGE, ANNOUNCE, DRINK, BUYER_UPGRADE, ITEM_MOVE, EVENT_PAY, DUEL_BET -> -1;
            default -> 0;
        };
    }

    /** Знак в истории: как direction(), а вклад и снятие — от баланса игрока. / The sign in the history: like direction(), bank moves are seen from the player's balance. */
    public int sign() {
        return this == BANK_OUT ? 1 : this == BANK_IN ? -1 : this.direction();
    }

    /** Для фильтра истории. / For the history filter. */
    public String kind() {
        return switch (this) {
            case PAY_IN, PAY_OUT, PAY_TAX, PAY_ALL, P2P_LEND, P2P_GET, P2P_REPAY, P2P_RECEIVE, MAP_OUT, MAP_IN, CLAN_IN, CLAN_OUT -> "pay";
            case BANK_IN, BANK_OUT, INTEREST, BANK_UPGRADE, NOTE_IN, NOTE_OUT, EXCHANGE_IN, EXCHANGE_OUT, LOAN_TAKE, LOAN_REPAY, TERM_OPEN, TERM_CLOSE -> "bank";
            // Vault: покупки и продажи в чужих магазинах / Vault: other plugins' shops
            case DEPOSIT, WITHDRAW, SELL, SHOP_BUY, SIGN_BUY, SIGN_SELL, TRADER_BUY, TRADER_SELL, REGION_BUY, REGION_RENT, RENT, PRIVAT, MENU, KIT, BOOSTER, DONATE,
                 AUCTION_BUY, AUCTION_SELL, AUCTION_BID, AUCTION_REFUND, AUCTION_FEE, ORDER_LOCK, ORDER_REFUND, ORDER_SELL, MARKET_BUY, MARKET_SELL, CHEST_SELL,
                 STICKER, SMITH, STORAGE, ANNOUNCE, DRINK, BUYER_UPGRADE, ITEM_MOVE -> "shop";
            case REWARD, DAILY, EARN, JOB, QUEST, PASS, VOTE, REFERRAL, PROMO, TOP_PRIZE, ACHIEVEMENT, COLLECTION, CONTRACT, WIPE_PRIZE, SALARY, COURIER -> "earn";
            case COINFLIP_BET, COINFLIP_WIN, LOTTERY_BUY, LOTTERY_WIN, CASE_OPEN, CASE_WIN, CASE_REFUND, CASINO_BET, CASINO_WIN, CASINO_REFUND, HOUSE_BET, HOUSE_WIN,
                 BOUNTY_SET, BOUNTY_WIN, DEATH_LOSS, DEATH_GAIN, EVENT_PAY, EVENT_PRIZE, ARENA_KILL, DUEL_BET, DUEL_WIN, DUEL_REFUND -> "game";
            case ADMIN_GIVE, ADMIN_TAKE, ADMIN_SET, SET, RESET, IMPORT, RESTORE, UNDO -> "admin";
            default -> "other";
        };
    }

    public static final java.util.List<String> KINDS = java.util.List.of("all", "pay", "bank", "shop", "earn", "game", "admin", "other");

    /** Знак операции из базы; незнакомая — 0. / The sign of an operation from the database; unknown — 0. */
    public static int sign(String type) {
        try {
            return valueOf(type).sign();
        } catch (IllegalArgumentException exception) {
            return 0;
        }
    }

    /** Сумма со знаком и цветом. / The amount with a sign and a colour. */
    public static String colored(String type, String amount) {
        int sign = sign(type);
        return sign > 0 ? "§a+" + amount : sign < 0 ? "§c−" + amount : amount;
    }

    /**
     * Деньги появились из ниоткуда (источник) или исчезли (сток) — для статистики экономики.
     * Money created (source) or destroyed (sink) — for the economy statistics.
     */
    public boolean isSource() {
        return switch (this) {
            case ADMIN_GIVE, REWARD, INTEREST, DONATE, LOAN_TAKE, DAILY, SELL, SIGN_SELL, EARN, REFERRAL, PROMO, TOP_PRIZE, TRADER_SELL, CASE_WIN, HOUSE_WIN, QUEST, PASS, JOB,
                 MARKET_SELL, CHEST_SELL, VOTE, ACHIEVEMENT, COLLECTION, CONTRACT, WIPE_PRIZE, SALARY, EVENT_PRIZE, COURIER, ARENA_KILL -> true;
            default -> false;
        };
    }

    public boolean isSink() {
        return switch (this) {
            case PAY_TAX, ADMIN_TAKE, BANK_UPGRADE, TAX, SHOP_BUY, RENT, SIGN_BUY, REGION_BUY, REGION_RENT, INSURANCE, GOAL, PRIVAT, TRADER_BUY, CASE_OPEN, HOUSE_BET, AUCTION_FEE, BOOSTER, KIT, MARKET_BUY, COMMAND,
                 STICKER, SMITH, STORAGE, ANNOUNCE, DRINK, BUYER_UPGRADE, ITEM_MOVE, EVENT_PAY -> true;
            default -> false;
        };
    }
}
