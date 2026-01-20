package com.slot.admindoctor.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final String SECRET =
            "e740a599743ee727ea5f4be30a2b2743b15665591af90cb828b12bdf56092021".trim();

    @PostMapping("/login")
    public String login(@RequestParam String username) {

        String token= Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(
                		Keys.hmacShaKeyFor(hexToBytes(SECRET)),
                        SignatureAlgorithm.HS256
                )
                .compact();
        System.out.println("ISSUED TOKEN = " + token);

        return token;
    }
    
    private static byte[] hexToBytes(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) (
                (Character.digit(hex.charAt(i), 16) << 4)
              + Character.digit(hex.charAt(i+1), 16)
            );
        }
        return data;
    }

}
