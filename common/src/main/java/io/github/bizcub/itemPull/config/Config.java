package io.github.bizcub.itemPull.config;

public interface Config {
    static Config get() {
        return Holder.INSTANCE;
    }

    static void set(final Config config) {
        if (config != null) Holder.INSTANCE = config;
    }

    static boolean isLoaded() {
        return Holder.INSTANCE != Holder.DEFAULT;
    }

    class Holder {
        private static final Config DEFAULT = new Config() { };
        private static Config INSTANCE = DEFAULT;
    }

    default double radius() {
        return 4.0;
    }

    default boolean matchNbt() {
        return true;
    }
}
