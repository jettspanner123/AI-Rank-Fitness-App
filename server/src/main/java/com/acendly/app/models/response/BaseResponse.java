package com.acendly.app.models.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class BaseResponse {
    private boolean success;
    private String message;

    public static BaseResponse success(String message) {
        return BaseResponse.builder().success(true).message(message).build();
    }

    public static BaseResponse failure(String message) {
        return BaseResponse.builder().success(false).message(message).build();
    }
}
