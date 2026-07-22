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
public class LoginController {

    @Autowired
    private UserMapper userMapper;

    // 跳转登录页面
    @GetMapping("/login")
    public String toLogin(){
        return "login";
    }

    // 执行登录
    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          Model model,
                          HttpSession session){
        User user = userMapper.selectByUsername(username);
        // 判断账号是否存在 + 密码匹配
        if(user == null || !user.getPassword().equals(password)){
            model.addAttribute("msg","用户名或者密码错误");
            return "login";
        }
        // 登录成功，把用户信息存入会话
        session.setAttribute("loginUser",user);
        // 跳转到论坛主页
        return "redirect:/forum";
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}