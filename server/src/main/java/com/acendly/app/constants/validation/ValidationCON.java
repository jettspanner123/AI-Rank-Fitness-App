package com.acendly.app.constants.validation;

public class ValidationCON {
    public static final String USERNAME_VALIDATION_MESSAGE = "Username must be between 3 and 20 characters long and can only contain letters, numbers, and underscores.";
    public static final String USERNAME_VALIDATION_REGEX = "^[A-Za-z0-9_]{3,20}$";
    public static final String EMAIL_VALIDATION_MESSAGE = "Email must be a valid email address.";
    public static final String PASSWORD_VALIDATION_MESSAGE = "Password must be at least 8 characters long and contain at least one uppercase letter, one lowercase letter, one number, and one special character";
    public static final String PASSWORD_VALIDATION_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
    public static final String FIRST_NAME_VALIDATION_MESSAGE = "First name must be between 2 and 50 characters long and can only contain letters.";
    public static final String FIRST_NAME_VALIDATION_REGEX = "^[A-Za-z]{2,50}$";
    public static final String LOGIN_IDENTIFIER_REQUIRED_MESSAGE = "Email or username is required";
    public static final String EMAIL_REQUIRED_MESSAGE = "Email is required";
}
