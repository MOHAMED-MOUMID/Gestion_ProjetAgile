package com.gestionprojetagile.ProjetAgile.web.filter;

import com.auth0.jwt.JWT;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestionprojetagile.projetpgile.web.filter.JwtAuthentificationFilter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JwtAuthentificationFilterTest {

    private AuthenticationManager authenticationManager;
    private JwtAuthentificationFilter filter;

    @BeforeEach
    void setUp() {
        authenticationManager = mock(AuthenticationManager.class);
        filter = new JwtAuthentificationFilter(authenticationManager);
    }

    @Test
    void testAttemptAuthentication() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        when(request.getParameter("email")).thenReturn("user@example.com");
        when(request.getParameter("password")).thenReturn("password123");

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                "user@example.com", "password123");

        when(authenticationManager.authenticate(any(Authentication.class))).thenReturn(authToken);

        Authentication result = filter.attemptAuthentication(request, response);

        assertNotNull(result);
        assertEquals("user@example.com", result.getPrincipal());
        assertEquals("password123", result.getCredentials());

        ArgumentCaptor<Authentication> captor = ArgumentCaptor.forClass(Authentication.class);
        verify(authenticationManager).authenticate(captor.capture());
        assertEquals("user@example.com", captor.getValue().getPrincipal());
    }

    @Test
    void testSuccessfulAuthentication() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(request.getRequestURI()).thenReturn("/login");

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        when(response.getOutputStream()).thenReturn(new ServletOutputStream() {
            @Override
            public void write(int b) throws IOException {
                outputStream.write(b);
            }

            @Override
            public boolean isReady() {
                // Always ready for unit tests
                return true;
            }

            @Override
            public void setWriteListener(WriteListener writeListener) {
                // Not needed for unit test
            }
        });

        User userPrincipal = new User(
                "user@example.com",
                "password",
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );

        Authentication auth = mock(Authentication.class);
        when(auth.getPrincipal()).thenReturn(userPrincipal);
        when(auth.getName()).thenReturn("user@example.com");

        filter.successfulAuthentication(request, response, chain, auth);

        String responseContent = outputStream.toString();
        assertTrue(responseContent.contains("Accesstoken"));
        assertTrue(responseContent.contains("Refreshtoken"));

        // Vérifier que le JWT contient le nom d'utilisateur
        Map<String, String> tokens = new ObjectMapper().readValue(responseContent, Map.class);
        String accessToken = tokens.get("Accesstoken");
        assertEquals("user@example.com", JWT.decode(accessToken).getSubject());
    }

    @Test
    void testAttemptAuthenticationWithNullParams() throws Exception {
        // Cas où email ou password est null
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        when(request.getParameter("email")).thenReturn(null);
        when(request.getParameter("password")).thenReturn(null);

        Authentication result = filter.attemptAuthentication(request, response);

        assertNull(result, "Authentication should be null when credentials are missing");
    }
}
