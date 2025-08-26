package com.marvin.user.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.marvin.user.exception.APIErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAuthEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException)
            throws IOException {

        String message = "Authentication failed";
        Throwable cause = authException.getCause();

        if(cause instanceof io.jsonwebtoken.ExpiredJwtException){
            message = "Token has expired";
        } else if (cause instanceof io.jsonwebtoken.MalformedJwtException) {
            message = "Invalid token format";
        } else if (cause instanceof IllegalArgumentException) {
            message = "Token is missing or empty";
        }

        APIErrorResponse responseBody = new APIErrorResponse(
                HttpServletResponse.SC_UNAUTHORIZED,
                message,
                request.getRequestURI()
        );
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        ObjectMapper mapper = new ObjectMapper();
        response.getWriter().write(mapper.writeValueAsString(responseBody));
    }
}
