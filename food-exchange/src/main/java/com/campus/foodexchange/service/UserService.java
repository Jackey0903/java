package com.campus.foodexchange.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.foodexchange.dto.LoginDTO;
import com.campus.foodexchange.dto.RegisterDTO;
import com.campus.foodexchange.entity.User;

public interface UserService extends IService<User> {

    /**
     * 用户登录
     */
    String login(LoginDTO loginDTO);

    /**
     * 用户注册
     */
    void register(RegisterDTO registerDTO);

    /**
     * 重置密码
     */
    void resetPassword(String username, String realname, String newPassword);
}
