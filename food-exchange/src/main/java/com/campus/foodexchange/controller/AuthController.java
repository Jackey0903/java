package com.campus.foodexchange.controller;

import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.dto.LoginDTO;
import com.campus.foodexchange.dto.RegisterDTO;
import com.campus.foodexchange.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, String>> login(@Valid @RequestBody LoginDTO loginDTO) {
        try {
            String token = userService.login(loginDTO);
            Map<String, String> map = new HashMap<>();
            map.put("token", token);
            return Result.success(map);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody RegisterDTO registerDTO) {
        try {
            userService.register(registerDTO);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/reset-password")
    public Result<Void> resetPassword(@RequestBody Map<String, String> body) {
        // Simplified reset logic for the graduation project
        String username = body.get("username");
        String realname = body.get("realname");
        String newPassword = body.get("newPassword");

        if (username == null || realname == null || newPassword == null) {
            return Result.error("参数不完整");
        }

        try {
            userService.resetPassword(username, realname, newPassword);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
