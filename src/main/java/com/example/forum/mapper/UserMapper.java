package com.example.forum.mapper;

import com.example.forum.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    // 根据用户名查询用户（注册查重、登录校验）
    User selectByUsername(String username);
    // 新增用户（注册功能）
    int insert(User user);
}