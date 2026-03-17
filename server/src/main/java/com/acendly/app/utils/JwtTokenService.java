package com.acendly.app.utils;

import com.acendly.app.constants.JwtCON;
import com.acendly.app.models.jwt.TwinTokens;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtTokenService {

    private final SecretKey secretKey;
    private final long accessExpirationMs;
    private final long refreshExpirationMs;

    public JwtTokenService() {
        this.secretKey = Keys.hmacShaKeyFor(JwtCON.JWT_SECRET_VALUE.getBytes(StandardCharsets.UTF_8));
        this.accessExpirationMs = JwtCON.ACCESS_EXPIRATION_MS_VALUE;
        this.refreshExpirationMs = JwtCON.REFRESH_EXPIRATION_MS_VALUE;
    }

    public TwinTokens generateTokens(String email) {
        String accessToken = buildToken(email, accessExpirationMs, "access");
        String refreshToken = buildToken(email, refreshExpirationMs, "refresh");

        return TwinTokens.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    private String buildToken(String email, long ttlMs, String tokenType) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(email)
                .claim("type", tokenType)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusMillis(ttlMs)))
                .signWith(secretKey)
                .compact();
    }
}
