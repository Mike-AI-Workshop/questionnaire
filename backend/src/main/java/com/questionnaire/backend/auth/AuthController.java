package com.questionnaire.backend.auth;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.questionnaire.backend.user.UserService;

import jakarta.validation.Valid;

@RestController
//相当于所有的接口都以/api/auth开头
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    //@RequestBody是反序列化成为RegisterRequest的对象，也就是把JSON改成我们需要的格式
    //@Valid是在不满足规则时会返回400而不是非法数据送进register
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request){
        return userService.register(request);
    }
}
