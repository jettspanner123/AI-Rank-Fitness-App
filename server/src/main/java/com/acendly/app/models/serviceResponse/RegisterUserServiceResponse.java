package com.acendly.app.models.serviceResponse;

import com.acendly.app.models.jwt.TwinTokens;
import com.acendly.app.models.users.OP_SafeUser;

public class RegisterUserServiceResponse {
    public TwinTokens tokens;
    public OP_SafeUser user;
}
