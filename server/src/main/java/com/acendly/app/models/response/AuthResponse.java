package com.acendly.app.models.response;

import com.acendly.app.models.jwt.TwinTokens;
import com.acendly.app.models.users.OP_SafeUser;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse extends BaseResponse {
    private OP_SafeUser user;
    private TwinTokens tokens;
}
