package com.acendly.app.models.request;

import com.acendly.app.constants.validation.ValidationCON;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginUserRequestDTO {

    @NotBlank(message = ValidationCON.LOGIN_IDENTIFIER_REQUIRED_MESSAGE)
    private String identifier;

    @NotBlank(message = ValidationCON.PASSWORD_VALIDATION_MESSAGE)
    @Pattern(regexp = ValidationCON.PASSWORD_VALIDATION_REGEX, message = ValidationCON.PASSWORD_VALIDATION_MESSAGE)
    private String password;
}
