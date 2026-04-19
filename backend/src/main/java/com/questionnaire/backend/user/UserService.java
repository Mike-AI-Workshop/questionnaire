package com.questionnaire.backend.user;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.questionnaire.backend.auth.RegisterRequest;
import com.questionnaire.backend.auth.RegisterResponse;


//这个是业务层
//Controller负责接请求，会响应
//Service负责业务逻辑
@Service
public class UserService {
    //final表示构造之后不能再被赋值
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //构造函数
    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder){
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    //Transactional是表示这个方法要在数据库事务里执行，用于避免写了一半失败后导致的数据不一致
    @Transactional
    public RegisterResponse register(RegisterRequest request){
        //trim()是用于去掉空白字符
        String username = request.username().trim();
        String email = request.email().trim().toLowerCase();
        String rawPassword = request.password().trim();

        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("该邮箱已被注册");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));

        User savedUser = userRepository.save(user);

        return new RegisterResponse(savedUser.getId(),savedUser.getUsername(),savedUser.getEmail());
    }
}
