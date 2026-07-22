package com.example.forum.controller;

import com.example.forum.entity.Post;
import com.example.forum.entity.Reply;
import com.example.forum.entity.User;
import com.example.forum.mapper.PostMapper;
import com.example.forum.mapper.ReplyMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ForumController {

    @Autowired
    private PostMapper postMapper;
    @Autowired
    private ReplyMapper replyMapper;

    // 论坛主页
    @GetMapping("/forum")
    public String forumPage(HttpSession session, Model model){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser == null){
            return "redirect:/login";
        }
        List<Post> postList = postMapper.selectAll();
        for(Post post : postList){
            List<Reply> replyList = replyMapper.selectByPostId(post.getId());
            post.setReplyList(replyList);
        }
        model.addAttribute("postList",postList);
        model.addAttribute("loginUser",loginUser);
        return "forum";
    }

    // 发布帖子
    @PostMapping("/publishPost")
    public String publishPost(@RequestParam String content, HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        Post post = new Post();
        post.setUserId(loginUser.getId());
        post.setContent(content);
        postMapper.insert(post);
        return "redirect:/forum";
    }

    // 回复帖子
    @PostMapping("/publishReply")
    public String publishReply(@RequestParam Integer postId,
                               @RequestParam String content,
                               HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        Reply reply = new Reply();
        reply.setPostId(postId);
        reply.setUserId(loginUser.getId());
        reply.setContent(content);
        replyMapper.insert(reply);
        return "redirect:/forum";
    }

    // 删除帖子
    @GetMapping("/deletePost")
    public String deletePost(@RequestParam Integer id,HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        Post post = postMapper.selectById(id);
        if(post == null){
            return "redirect:/forum";
        }
        // =====临时注释权限校验，无条件删除，用于测试=====
        //if(loginUser.getId().equals(post.getUserId())){
        postMapper.deleteById(id);
        //}
        return "redirect:/forum";
    }

    // 删除回复
    @GetMapping("/deleteReply")
    public String deleteReply(@RequestParam Integer id, HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser == null){
            return "redirect:/login";
        }
        Reply reply = replyMapper.selectById(id);
        if(reply == null){
            return "redirect:/forum";
        }
        Post post = postMapper.selectById(reply.getPostId());
        if(post == null){
            return "redirect:/forum";
        }
        // =====临时注释权限校验，无条件删除，用于测试=====
        //if(loginUser.getId().equals(reply.getUserId()) || loginUser.getId().equals(post.getUserId())){
        replyMapper.deleteById(id);
        //}
        return "redirect:/forum";
    }

}