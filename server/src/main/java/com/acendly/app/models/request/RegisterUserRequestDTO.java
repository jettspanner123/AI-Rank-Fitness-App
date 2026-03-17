package com.acendly.app.models.request;

import com.acendly.app.constants.validation.ValidationCON;
import jakarta.validation.constraints.Email;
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
public class RegisterUserRequestDTO {

    @NotBlank(message = ValidationCON.FIRST_NAME_VALIDATION_MESSAGE)
    @Pattern(regexp = ValidationCON.FIRST_NAME_VALIDATION_REGEX, message = ValidationCON.FIRST_NAME_VALIDATION_MESSAGE)
    private String firstName;

    private String lastName;

    @NotBlank(message = ValidationCON.USERNAME_VALIDATION_MESSAGE)
    @Pattern(regexp = ValidationCON.USERNAME_VALIDATION_REGEX, message = ValidationCON.USERNAME_VALIDATION_MESSAGE)
    private String username;

    @NotBlank(message = ValidationCON.EMAIL_VALIDATION_MESSAGE)
    @Email(message = ValidationCON.EMAIL_VALIDATION_MESSAGE)
    private String email;

    @NotBlank(message = ValidationCON.PASSWORD_VALIDATION_MESSAGE)
    @Pattern(
            regexp = ValidationCON.PASSWORD_VALIDATION_REGEX,
            message = ValidationCON.PASSWORD_VALIDATION_MESSAGE
    )
    private String password;
}
