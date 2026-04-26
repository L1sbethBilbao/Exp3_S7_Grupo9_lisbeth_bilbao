package com.duoc.backend;

import com.duoc.backend.user.MyUserDetailsService;
import com.duoc.backend.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

class LoginControllerUnitTest {

    @Mock
    private JWTAuthenticationConfig jwtAuthenticationConfig;

    @Mock
    private MyUserDetailsService userDetailsService;

    @InjectMocks
    private LoginController loginController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnTokenWhenCredentialsAreValid() {
        User loginRequest = new User();
        loginRequest.setUsername("prueba");
        loginRequest.setPassword("123456");

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                "prueba",
                "123456",
                java.util.List.of()
        );

        when(userDetailsService.loadUserByUsername("prueba")).thenReturn(userDetails);
        when(jwtAuthenticationConfig.getJWTToken("prueba")).thenReturn("Bearer mocked-token");

        String token = loginController.login(loginRequest);

        assertEquals("Bearer mocked-token", token);
    }

    @Test
    void shouldThrowForbiddenWhenPasswordDoesNotMatch() {
        User loginRequest = new User();
        loginRequest.setUsername("prueba");
        loginRequest.setPassword("wrong");

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                "prueba",
                "123456",
                java.util.List.of()
        );
        when(userDetailsService.loadUserByUsername("prueba")).thenReturn(userDetails);

        assertThrows(ResponseStatusException.class, () -> loginController.login(loginRequest));
    }
}
