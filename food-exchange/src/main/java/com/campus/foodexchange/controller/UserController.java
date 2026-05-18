package com.campus.foodexchange.controller;

import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.entity.User;
import com.campus.foodexchange.service.UserService;
import com.campus.foodexchange.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/info")
    public Result<User> getUserInfo(HttpServletRequest request) {
        Long userId = getUserId(request);
        User user = userService.getById(userId);
        if (user != null) {
            user.setPassword(null); // Hide password
        }
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result<Void> updateUserInfo(@RequestBody User user, HttpServletRequest request) {
        Long userId = getUserId(request);
        user.setId(userId);
        user.setPassword(null); // Do not update password here
        user.setRole(null); // Do not update role here
        userService.updateById(user);
        return Result.success();
    }

    private Long getUserId(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        return JwtUtils.getUserIdFromToken(token);
    }
}
