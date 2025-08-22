package com.generix.legalreferential.config;

public class Flux13ContextHolder {
    private static final ThreadLocal<Boolean> flux13ThreadLocal = new ThreadLocal<>();

    public static void setFlux13(boolean isFlux13) {
        flux13ThreadLocal.set(isFlux13);
    }

    public static boolean isFlux13() {
        return Boolean.TRUE.equals(flux13ThreadLocal.get());
    }

    public static void clear() {
        flux13ThreadLocal.remove();
    }
}
