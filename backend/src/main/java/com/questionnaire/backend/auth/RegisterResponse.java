package com.questionnaire.backend.auth;

public record RegisterResponse(
    //这个用于返回给前端，只需要告诉ID,Username和Email，不告诉密码，这样写简单
    Long id,
    String username,
    String email
) {   
}
