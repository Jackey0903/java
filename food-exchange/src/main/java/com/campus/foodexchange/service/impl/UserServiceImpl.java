package com.campus.foodexchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.foodexchange.dto.LoginDTO;
import com.campus.foodexchange.dto.RegisterDTO;
import com.campus.foodexchange.entity.User;
import com.campus.foodexchange.mapper.UserMapper;
import com.campus.foodexchange.service.UserService;
import com.campus.foodexchange.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String login(LoginDTO loginDTO) {
        // Query user by username
        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, loginDTO.getUsername()));
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // Check password
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // Check status
        if (user.getStatus() == 1) {
            throw new RuntimeException("账号已被封禁");
        }

        // Generate JWT Token
        return JwtUtils.generateToken(user.getUsername(), user.getId(), user.getRole());
    }

    @Override
    public void register(RegisterDTO registerDTO) {
        // Check if username exists
        long count = this.count(new LambdaQueryWrapper<User>().eq(User::getUsername, registerDTO.getUsername()));
        if (count > 0) {
            throw new RuntimeException("用户名已存在");
        }

        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setRealname(registerDTO.getRealname());
        user.setEmail(registerDTO.getEmail());
        user.setPhone(registerDTO.getPhone());
        user.setRole(0); // Default to normal user
        user.setStatus(0); // Default to normal status

        this.save(user);
    }

    @Override
    public void resetPassword(String username, String realname, String newPassword) {
        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)
                .eq(User::getRealname, realname));

        if (user == null) {
            throw new RuntimeException("用户名或真实姓名不匹配");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        this.updateById(user);
    }
}
