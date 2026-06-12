package com.edi.web.rest;

import com.edi.security.SnapSecurityUtils;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SnapHandshakeResource {

    @GetMapping("/load")
    public void handshake(@RequestParam("nonce") String nonce, HttpServletResponse response, HttpSession session) throws IOException {
        if (!SnapSecurityUtils.validateNonce(nonce)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid nonce");
            return;
        }

        // SNAP session bootstrap
        session.setAttribute("SNAP_HANDSHAKE", Boolean.TRUE);

        response.setHeader(HttpHeaders.LOCATION, "/landing");
        response.setHeader(HttpHeaders.CACHE_CONTROL, "no-store, no-cache, must-revalidate, max-age=0");
        response.setHeader(HttpHeaders.EXPIRES, "0");

        response.setStatus(HttpServletResponse.SC_FOUND); // 302
    }

    @GetMapping("/landing")
    public String landing() {
        return "SNAP handshake success";
    }
}
