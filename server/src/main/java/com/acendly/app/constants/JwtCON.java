package com.acendly.app.constants;

public class JwtCON {
    public static final String JWT_SECRET_VALUE = System.getenv("ACENDLY_JWT_SECRET_KEY");
    public static final long ACCESS_EXPIRATION_MS_VALUE = 900000L;
    public static final long REFRESH_EXPIRATION_MS_VALUE = 2592000000L;

    private JwtCON() {
    }
}

