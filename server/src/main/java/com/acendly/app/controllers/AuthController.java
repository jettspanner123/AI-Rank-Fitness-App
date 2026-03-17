package com.acendly.app.controllers;


import com.acendly.app.constants.RequestMappingFactory;
import com.acendly.app.exceptions.InvalidCredentialsException;
import com.acendly.app.exceptions.UserAlreadyExistsException;
import com.acendly.app.models.request.ForgotPasswordRequestDTO;
import com.acendly.app.models.request.LoginUserRequestDTO;
import com.acendly.app.models.request.RegisterUserRequestDTO;
import com.acendly.app.models.response.AuthResponse;
import com.acendly.app.models.response.BaseResponse;
import com.acendly.app.models.serviceResponse.RegisterUserServiceResponse;
import com.acendly.app.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(RequestMappingFactory.AUTH)
@Tag(name = "Auth", description = "Authentication endpoints")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Checks whether the auth service can access dependencies.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Service is healthy",
                    content = @Content(schema = @Schema(implementation = BaseResponse.class)))
    })
    public ResponseEntity<BaseResponse> healthCheck() {
        try {
            this.authService.healthCheck();
            return ResponseEntity.ok(BaseResponse.success("Auth Service Working Fine!"));
        } catch (Exception e) {
            return ResponseEntity.ok(BaseResponse.failure(e.getMessage()));
        }
    }

    @PostMapping("/register")
    @Operation(summary = "Register user", description = "Creates a new user account and returns user details with JWT tokens.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User registered successfully",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "409", description = "User already exists",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "500", description = "Server error",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class)))
    })
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterUserRequestDTO userData) {
        try {
            RegisterUserServiceResponse registerResponse = this.authService.registerUser(userData);

            AuthResponse response = AuthResponse.builder()
                    .success(true)
                    .message("User registered successfully")
                    .user(registerResponse.user)
                    .tokens(registerResponse.tokens)
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (UserAlreadyExistsException ex) {
            AuthResponse response = AuthResponse.builder()
                    .success(false)
                    .message(ex.getMessage())
                    .build();
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        } catch (IllegalArgumentException ex) {
            AuthResponse response = AuthResponse.builder()
                    .success(false)
                    .message(ex.getMessage())
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception ex) {
            AuthResponse response = AuthResponse.builder()
                    .success(false)
                    .message("Failed to register user")
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/forgot-password")
    @Operation(summary = "Forgot password", description = "Accepts an email and starts password reset flow if the account exists.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Password reset request accepted",
                    content = @Content(schema = @Schema(implementation = BaseResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content(schema = @Schema(implementation = BaseResponse.class)))
    })
    public ResponseEntity<BaseResponse> forgotPassword(@Valid @RequestBody ForgotPasswordRequestDTO request) {
        this.authService.forgotPassword(request.getEmail());
        return ResponseEntity.ok(BaseResponse.success("If an account with that email exists, a password reset link has been sent."));
    }

    @PostMapping("/login")
    @Operation(summary = "Login user", description = "Logs in with email or username and password, then returns JWT tokens.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User logged in successfully",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "401", description = "Invalid credentials",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "500", description = "Server error",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class)))
    })
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginUserRequestDTO userData) {
        try {
            RegisterUserServiceResponse loginResponse = this.authService.loginUser(userData);

            AuthResponse response = AuthResponse.builder()
                    .success(true)
                    .message("User logged in successfully")
                    .user(loginResponse.user)
                    .tokens(loginResponse.tokens)
                    .build();

            return ResponseEntity.ok(response);
        } catch (InvalidCredentialsException ex) {
            AuthResponse response = AuthResponse.builder()
                    .success(false)
                    .message(ex.getMessage())
                    .build();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        } catch (IllegalArgumentException ex) {
            AuthResponse response = AuthResponse.builder()
                    .success(false)
                    .message(ex.getMessage())
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception ex) {
            AuthResponse response = AuthResponse.builder()
                    .success(false)
                    .message("Failed to login user")
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
