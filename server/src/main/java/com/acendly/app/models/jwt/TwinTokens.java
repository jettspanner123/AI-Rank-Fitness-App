package com.acendly.app.models.jwt;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
@AllArgsConstructor
public class TwinTokens {
    private String accessToken;
    private String refreshToken;
}
