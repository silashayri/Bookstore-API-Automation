package com.example.bookstore.config;

public final class Config {
    private static final String DEFAULT_BASE_URL = "https://fakerestapi.azurewebsites.net";
    private static final String DEFAULT_TIMEOUT_MS = "10000";

    private Config() { }

    public static String getBaseUrl() {
        return System.getProperty(
                "baseUrl",
                System.getenv().getOrDefault("BASE_URL", DEFAULT_BASE_URL)
        );
    }

    public static int getTimeoutMs() {
        String value = System.getenv().getOrDefault("REQ_TIMEOUT_MS", DEFAULT_TIMEOUT_MS);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return Integer.parseInt(DEFAULT_TIMEOUT_MS);
        }
    }
}


