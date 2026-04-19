package com.questionnaire.backend.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//DTO 是接口输入输出模型
//record相当于快速实现了，专门用来接收数据的一种特殊的class
public record RegisterRequest(

    @NotBlank(message = "用户名不能为空")
    @Size(min = 2,max = 20,message = "用户名需要在 2 到 20 个字符之间")
    String username,

    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    String email,

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度必须在 6 到 20 个字符之间")
    String password
) {
}
