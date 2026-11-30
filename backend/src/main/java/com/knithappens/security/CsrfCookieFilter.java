package com.knithappens.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Spring loads the CSRF token lazily, so without this filter the XSRF-TOKEN cookie
 * would not be sent on the first GET. React reads the cookie and sends it back
 * in the X-XSRF-TOKEN header on every POST.
 */
public class CsrfCookieFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        CsrfToken token = (CsrfToken) request.getAttribute("_csrf");
        if (token != null) {
            token.getToken(); // forces the token to be created and the cookie to be written
        }
        filterChain.doFilter(request, response);
    }
}
