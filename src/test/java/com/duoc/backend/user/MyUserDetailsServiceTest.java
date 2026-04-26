package com.duoc.backend.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

class MyUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private MyUserDetailsService myUserDetailsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnUserDetailsWhenUserExists() {
        User user = new User();
        user.setUsername("prueba");
        when(userRepository.findByUsername("prueba")).thenReturn(user);

        UserDetails result = myUserDetailsService.loadUserByUsername("prueba");

        assertInstanceOf(User.class, result);
    }

    @Test
    void shouldThrowWhenUserDoesNotExist() {
        when(userRepository.findByUsername("inexistente")).thenReturn(null);

        assertThrows(UsernameNotFoundException.class,
                () -> myUserDetailsService.loadUserByUsername("inexistente"));
    }

    @Test
    void shouldCreateBCryptPasswordEncoder() {
        PasswordEncoder encoder = myUserDetailsService.passwordEncoder();

        assertInstanceOf(org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder.class, encoder);
    }
}
