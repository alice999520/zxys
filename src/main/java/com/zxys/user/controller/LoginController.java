package com.zxys.user.controller;

import com.zxys.common.utils.JwtUtil;
import com.zxys.user.joint.dto.LoginDto;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;


/**
 * 登录
 *
 * @author fu qiang
 * @date 2025/4/9
 */
@RestController
@RequestMapping("/auth")
public class LoginController {
    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private JwtUtil jwtUtil;

    @Operation(summary = "登录", description = "登录")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(loginDto.getLoginName(), loginDto.getPassword());
        Authentication authResult = authenticationManager.authenticate(authentication);
        String token = jwtUtil.generateToken((UserDetails) authResult.getPrincipal());
        return ResponseEntity.ok(Collections.singletonMap("token", token));
    }

    public static class PasswordGenerator {
        public static void main(String[] args) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            System.out.println(encoder.encode("111")); //
        }
    }

}
