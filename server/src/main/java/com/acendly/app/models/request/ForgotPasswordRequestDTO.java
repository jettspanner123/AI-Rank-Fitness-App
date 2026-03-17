package com.acendly.app.models.request;

import com.acendly.app.constants.validation.ValidationCON;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class ForgotPasswordRequestDTO {

    @NotBlank(message = ValidationCON.EMAIL_REQUIRED_MESSAGE)
    @Email(message = ValidationCON.EMAIL_VALIDATION_MESSAGE)
    private String email;
}

