package com.sibusiso.payment_service.controller;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Key;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private static final String SECRET =
            "mysupersecretkeymysupersecretkey12";

    private static final Key key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    @GetMapping
    public String paymentPage(HttpServletRequest request, Model model) {

        String token = null;

        // 🔹 1. Extract JWT from cookies
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("jwt".equals(cookie.getName())) {
                    token = cookie.getValue();
                }
            }
        }

        if (token == null) {
            return "redirect:/login";
        }

        try {
            // 🔹 2. Parse & validate token
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String username = claims.getSubject();

            // 🔹 3. Use logged-in user
            System.out.println("Logged in user: " + username);
            model.addAttribute("username", username);


            return "payment"; // return payment.jsp

        } catch (Exception e) {
            return "redirect:/login";
        }
    }
}