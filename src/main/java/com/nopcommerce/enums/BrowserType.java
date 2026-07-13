package com.nopcommerce.enums;

/**
 * Supported browser types for WebDriver initialization.
 */
public enum BrowserType {
    CHROME,
    EDGE,
    FIREFOX;

    /**
     * Resolves a browser name from configuration to a {@link BrowserType}.
     *
     * @param browserName browser name from config (case-insensitive)
     * @return matching browser type
     */
    public static BrowserType fromString(String browserName) {
        if (browserName == null || browserName.isBlank()) {
            throw new IllegalArgumentException("Browser name must not be blank");
        }
        return BrowserType.valueOf(browserName.trim().toUpperCase());
    }
}
