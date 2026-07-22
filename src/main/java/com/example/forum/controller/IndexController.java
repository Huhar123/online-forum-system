package com.example.forum.controller;

import com.example.forum.entity.User;
import com.example.forum.mapper.UserMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexController {

    // 自动注入数据库Mapper
    @Autowired
    private UserMapper userMapper;

    // 访问网址打开【注册页面】 对应 register.html
    @GetMapping("/register")
    public String toRegister(){
        return "register";
    }

    // 接收注册表单提交
    @PostMapping("/doRegister")
    public String doRegister(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String repwd,
                             Model model){
        // 1. 判断两次密码是否一致
        if(!password.equals(repwd)){
            model.addAttribute("msg","两次输入密码不一致！");
            return "register";
        }
        // 2. 查询用户名是否已经存在
        User existUser = userMapper.selectByUsername(username);
        if(existUser != null){
            model.addAttribute("msg","该用户名已经被注册");
            return "register";
        }
        // 3. 存入数据库
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        userMapper.insert(user);

        // 注册成功，后续可以跳转登录页，先暂时回到注册页提示成功
        model.addAttribute("msg","注册成功！");
        return "register";
    }

}