package com.knithappens.controller;

import com.knithappens.dto.ErrorResponse;
import com.knithappens.dto.LoginRequest;
import com.knithappens.dto.MeResponse;
import com.knithappens.dto.RegisterRequest;
import com.knithappens.dto.RegisterResponse;
import com.knithappens.dto.UserResponse;
import com.knithappens.model.User;
import com.knithappens.security.KnitUserDetails;
import com.knithappens.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Controller layer: receives the request, calls the service, returns JSON. No business rules here. */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;

    public AuthController(UserService userService, AuthenticationManager authenticationManager,
                          SecurityContextRepository securityContextRepository) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
    }

    /** UC1: Create account. */
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request.email(), request.username(), request.password());
        RegisterResponse body = new RegisterResponse("Account created successfully.",
                new UserResponse(user.getId(), user.getUsername()));
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    /** UC2: Log in. One generic error for a wrong email and a wrong password. */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request,
                                   HttpServletRequest httpRequest, HttpServletResponse httpResponse) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    UsernamePasswordAuthenticationToken.unauthenticated(
                            request.email().trim().toLowerCase(Locale.ROOT), request.password()));

            if (httpRequest.getSession(false) != null) {
                httpRequest.changeSessionId(); // protects against session fixation
            }
            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);
            securityContextRepository.saveContext(context, httpRequest, httpResponse);

            KnitUserDetails user = (KnitUserDetails) authentication.getPrincipal();
            return ResponseEntity.ok(new MeResponse(UserResponse.from(user)));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Email or password is incorrect."));
        }
    }

    /** Who is logged in? 200 with user = null for a visitor (no error in the browser console). */
    @GetMapping("/me")
    public MeResponse me(@AuthenticationPrincipal KnitUserDetails user) {
        return new MeResponse(user == null ? null : UserResponse.from(user));
    }

    // Logout (POST /api/auth/logout) is handled by Spring Security, see SecurityConfig.
}
