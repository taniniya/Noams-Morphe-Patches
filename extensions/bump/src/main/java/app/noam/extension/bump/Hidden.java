package app.noam.extension.bump;

/**
 * Features Bump has in the app but keeps off. Bump asks one place whether each is on, by its key; a switch here answers
 * yes for its own key and leaves every other answer, the server's included, as it was.
 */
public final class Hidden {
    /** Bump's key, and the name and line of the switch. */
    static final String[][] FEATURES = {
            {"is_fireworks_enabled", "花火", "Send \uD83C\uDF86\uD83C\uDF86\uD83C\uDF86 in a chat."},
            {"pollock_stickers_panel_v2_enabled", "新しいステッカーパネル", "チャットで使えます。検索ボックスが1つあります。"},
    };

    private Hidden() {
    }

    /** The setting of a feature. */
    static String key(String feature) {
        return "hidden_" + feature;
    }

    /** Whether you turned this feature of Bump's on. */
    public static boolean on(Object feature) {
        for (String[] known : FEATURES) if (known[0].equals(feature)) return Utils.getBoolean(key(known[0]), false);
        return false;
    }
}
