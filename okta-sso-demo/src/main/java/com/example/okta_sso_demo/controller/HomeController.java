package com.example.okta_sso_demo.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class HomeController {

    @GetMapping("/")
    public String publicPage() {
        return "Public Page — No Login Needed";
    }

    @GetMapping("/secure")
    public String securePage(OAuth2AuthenticationToken auth) {
        return "Secure Page — Logged in as: " + auth.getPrincipal().getAttributes();
    }

    private static final String AUTH0_DOMAIN = "YOUR_DOMAIN"; // ⚠ Replace with your Auth0 domain
    private static final String LOGOUT_REDIRECT_URL = "http://localhost:8080/";     // Redirect after logout

    @GetMapping("/auth0logout")
    public void auth0Logout(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.logout();
        String logoutUrl = "https://" + AUTH0_DOMAIN +
                "/v2/logout?returnTo=" + LOGOUT_REDIRECT_URL;
        response.sendRedirect(logoutUrl);
    }


}