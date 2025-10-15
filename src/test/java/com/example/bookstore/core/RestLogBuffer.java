package com.example.bookstore.core;

final class RestLogBuffer {
    private static final ThreadLocal<StringBuilder> LOGS = ThreadLocal.withInitial(StringBuilder::new);

    private RestLogBuffer() { }

    static void reset() {
        LOGS.get().setLength(0);
    }

    static void append(String text) {
        LOGS.get().append(text);
    }

    static String getAndReset() {
        String out = LOGS.get().toString();
        reset();
        return out;
    }
}


