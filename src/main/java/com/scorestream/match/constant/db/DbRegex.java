package com.scorestream.match.constant.db;

public final class DbRegex {

    private DbRegex() {
        throw new IllegalStateException(
                "Utility class"
        );
    }

    /*
     * =========================================
     * BRANDING
     * =========================================
     */

    public static final String HEX_COLOR =
            "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$";

    /*
     * =========================================
     * SPORTS DOMAIN
     * =========================================
     */

    public static final String SEASON =
            "^[0-9]{4}(-[0-9]{2})?$";
}