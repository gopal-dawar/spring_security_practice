package com.springSecurity1.controller;

import com.springSecurity1.entity.UserInfo;
import com.springSecurity1.security.JwtUtil;
import com.springSecurity1.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserInfoService userInfoService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserInfo userInfo) {
        return ResponseEntity.ok(userInfoService.register(userInfo));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserInfo userInfo) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userInfo.getUsername(), userInfo.getPassword()));
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", userInfo.getUsername());
        claims.put("Full Name", userInfo.getFullName());
        claims.put("email", userInfo.getEmail());
        claims.put("roles", userInfo.getRole());
        String token = jwtUtil.generateToken(claims, userInfo.getUsername());

        return ResponseEntity.ok(Map.of(
                "msg", "Successfully Login",
                "authToken", token
        ));
    }

}
