package com.example.demo.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;

@Component  // ✅ Register as a Spring-managed component
public class ApiKeyFilter extends GenericFilterBean {

    private static final String API_KEY_HEADER = "X-API-KEY";

    //  Dynamically load the API key from application.properties
    @Value("${api.key}")
    private String apiKey;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Apply the filter only to /saas/catalog
        String requestURI = httpRequest.getRequestURI();
        if (requestURI.startsWith("/saas/catalog")) {
            String requestApiKey = httpRequest.getHeader(API_KEY_HEADER);

            // validate the API key
            if (requestApiKey == null || !requestApiKey.equals(apiKey)) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Forbidden: Invalid API Key");  // ❌ Reject unauthorized requests
                return;  // Stop processing the request
            }
        }

        chain.doFilter(request, response);
    }
}
