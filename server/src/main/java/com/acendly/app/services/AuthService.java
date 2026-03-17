package com.acendly.app.services;

import com.acendly.app.entities.users.OP_UserEntityTBL;
import com.acendly.app.exceptions.UserAlreadyExistsException;
import com.acendly.app.exceptions.InvalidCredentialsException;
import com.acendly.app.models.request.RegisterUserRequestDTO;
import com.acendly.app.models.request.LoginUserRequestDTO;
import com.acendly.app.models.serviceResponse.RegisterUserServiceResponse;
import com.acendly.app.models.users.OP_SafeUser;
import com.acendly.app.repositories.OP_UserRepository;
import com.acendly.app.services.interfaces.IAuthService;
import com.acendly.app.utils.JwtTokenService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements IAuthService {

    private final OP_UserRepository userRepository;
    private final JwtTokenService jwtTokenService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(OP_UserRepository userRepository, JwtTokenService jwtTokenService) {
        this.userRepository = userRepository;
        this.jwtTokenService = jwtTokenService;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public void healthCheck() {
        this.userRepository.count();
    }

    @Override
    public RegisterUserServiceResponse registerUser(RegisterUserRequestDTO userData) {
        String email = userData.getEmail().trim().toLowerCase();
        String username = userData.getUsername().trim();

        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("Email is already registered");
        }

        if (userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException("Username is already taken");
        }

        OP_UserEntityTBL userToSave = OP_UserEntityTBL.builder()
                .firstName(userData.getFirstName().trim())
                .lastName(userData.getLastName().trim())
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(userData.getPassword()))
                .build();

        OP_UserEntityTBL savedUser = this.userRepository.save(userToSave);

        RegisterUserServiceResponse serviceResponse = new RegisterUserServiceResponse();
        serviceResponse.user = OP_SafeUser.fromEntity(savedUser);
        serviceResponse.tokens = this.jwtTokenService.generateTokens(savedUser.getEmail());
        return serviceResponse;
    }

    @Override
    public RegisterUserServiceResponse loginUser(LoginUserRequestDTO userData) {
        String identifier = userData.getIdentifier().trim();

        OP_UserEntityTBL user = this.userRepository
                .findByEmailIgnoreCaseOrUsername(identifier, identifier)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email/username or password"));

        if (!this.passwordEncoder.matches(userData.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email/username or password");
        }

        RegisterUserServiceResponse serviceResponse = new RegisterUserServiceResponse();
        serviceResponse.user = OP_SafeUser.fromEntity(user);
        serviceResponse.tokens = this.jwtTokenService.generateTokens(user.getEmail());
        return serviceResponse;
    }

    @Override
    public void forgotPassword(String email) {
        String normalizedEmail = email.trim().toLowerCase();

        // Intentionally do not leak whether an account exists for this email.
        this.userRepository.findByEmail(normalizedEmail).ifPresent(user -> {
            // Placeholder for reset-token creation and email delivery integration.
        });
    }
}
