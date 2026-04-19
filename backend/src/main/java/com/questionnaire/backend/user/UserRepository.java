package com.questionnaire.backend.user;

import org.springframework.data.jpa.repository.JpaRepository;

//第一个参数是实体的名称，第二个是主键ID的字段类型
public interface UserRepository extends JpaRepository<User,Long>{
    //这是 Spring Data JPA 的派生查询方法，按照方法名约定
    //这是快速的写法，就是判断Email这个字段是否已经存在了
    boolean existsByEmail(String email);
}
