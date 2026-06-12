package com.edi.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.web.filter.OncePerRequestFilter;

public class SnapDeviceFingerprintFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
        if ("/load".equals(request.getRequestURI())) {
            String deviceId = request.getHeader("X-DEVICE-ID");

            if (deviceId != null && !deviceId.isBlank()) {
                Cookie cookie = new Cookie("device_fingerprint", deviceId);
                cookie.setHttpOnly(true);
                cookie.setSecure(true);
                cookie.setPath("/");
                cookie.setMaxAge(-1);

                response.addCookie(cookie);
            }
        }

        filterChain.doFilter(request, response);
    }
}
