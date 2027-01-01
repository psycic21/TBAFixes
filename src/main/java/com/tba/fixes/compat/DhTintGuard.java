package com.tba.fixes.compat;

public final class DhTintGuard {
    private static final Class<?> DH_TINT_CLASS = resolve();

    private DhTintGuard() {}

    private static Class<?> resolve() {
        try {
            return Class.forName(
                "com.seibel.distanthorizons.common.wrappers.block.TintWithoutLevelOverrider",
                false,
                DhTintGuard.class.getClassLoader()
            );
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static boolean isDhTintOverrider(Object getter) {
        return DH_TINT_CLASS != null && getter.getClass() == DH_TINT_CLASS;
    }
}