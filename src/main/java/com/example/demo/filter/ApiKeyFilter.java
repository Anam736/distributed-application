package com.example.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;

@WebFilter("/saas/catalog")
public class ApiKeyFilter implements Filter {

    private static final String API_KEY_HEADER = "X-API-KEY";
    private static final String API_KEY = "YOUR_SECRET_API_KEY"; // This should be loaded from application.properties

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String apiKey = httpRequest.getHeader(API_KEY_HEADER);

        if (apiKey == null || !apiKey.equals(API_KEY)) {
            throw new ServletException("Forbidden: Invalid API Key");
        }

        // Continue with the request if the API key is valid
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}

