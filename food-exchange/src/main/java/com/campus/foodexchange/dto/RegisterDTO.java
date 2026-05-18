package com.campus.foodexchange.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterDTO {
    @NotBlank(message = "用户名不能为空")
    @Pattern(regexp = "^[a-zA-Z0-9_-]{4,16}$", message = "用户名需4-16位字母数字下划线减号")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Pattern(regexp = "^[\\w_-]{6,18}$", message = "密码需6-18位且不包含特殊字符")
    private String password;

    private String realname;
    private String email;
    private String phone;
}
