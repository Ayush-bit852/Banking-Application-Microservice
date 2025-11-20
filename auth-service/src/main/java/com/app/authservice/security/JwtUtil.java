package com.app.authservice.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import java.util.Date;

public class JwtUtil {
    private static final String SECRET = "super-secret-key-please-change";
    public static String generateToken(String username) {
        Algorithm algorithm = Algorithm.HMAC256(SECRET);
        return JWT.create().withSubject(username).withIssuedAt(new Date())
            .withExpiresAt(new Date(System.currentTimeMillis()+1000L*60*60*8)).sign(algorithm);
    }
    public static String getSecret() { return SECRET; }
}
