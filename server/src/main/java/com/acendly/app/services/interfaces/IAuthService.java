package com.acendly.app.services.interfaces;

import com.acendly.app.models.request.LoginUserRequestDTO;
import com.acendly.app.models.request.RegisterUserRequestDTO;
import com.acendly.app.models.serviceResponse.RegisterUserServiceResponse;

public interface IAuthService {
    void healthCheck();
    RegisterUserServiceResponse registerUser(RegisterUserRequestDTO userData);
    RegisterUserServiceResponse loginUser(LoginUserRequestDTO userData);
    void forgotPassword(String email);
}
