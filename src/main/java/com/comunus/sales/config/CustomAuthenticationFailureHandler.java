package com.comunus.sales.config;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        // Add attributes to the request scope
//        request.setAttribute("errorMessage", "Invalid username or password");
        request.getSession().setAttribute("errorMessage", exception.getMessage());
        // Redirect to login page with error parameter
        response.sendRedirect("login?error=fromhandler");
    }
}
