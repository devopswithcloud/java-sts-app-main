package com.i27academy.rwsplit.config;

public class DataSourceContextHolder {

    private static final ThreadLocal<String> CONTEXT = new ThreadLocal<>();

    public static void setRead() {
        CONTEXT.set("READ");
    }

    public static void setWrite() {
        CONTEXT.set("WRITE");
    }

    public static String get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}

