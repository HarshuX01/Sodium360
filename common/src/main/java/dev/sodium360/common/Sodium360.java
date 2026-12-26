package dev.sodium360.common;

/** Loader-independent identity and diagnostics. Must not import Minecraft or loader APIs. */
public final class Sodium360 {
    public static final String MOD_ID = "sodium360";
    public static final String MOD_NAME = "Sodium 360";

    private Sodium360() {}

    public static String startupMessage(String loader) {
        if (loader == null || loader.isBlank()) {
            throw new IllegalArgumentException("loader must not be blank");
        }
        return MOD_NAME + " loaded on " + loader + " (Java " + Runtime.version().feature()
                + "). Foundation build: no rendering optimizations are active.";
    }
}
