package com.app.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.app.authservice.repo.UserRepo;
import com.app.authservice.model.AppUser;
import com.app.authservice.security.JwtUtil;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired UserRepo repo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body) {
        String username = body.get("username");
        String password = body.get("password");
        AppUser u = repo.findByUsername(username);
        if (u == null) {
            // create a default user if not exists (for demo)
            AppUser nu = new AppUser(); nu.setUsername(username); nu.setPassword(password); nu.setRole("USER");
            repo.save(nu);
            u = nu;
        }
        // NOTE: plain-text password for demo ONLY
        if (!u.getPassword().equals(password)) return ResponseEntity.status(401).body(Map.of("error","invalid"));
        String token = JwtUtil.generateToken(username);
        return ResponseEntity.ok(Map.of("accessToken", token));
    }
}
