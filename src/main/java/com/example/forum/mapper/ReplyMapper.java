package com.example.forum.mapper;

import com.example.forum.entity.Reply;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ReplyMapper {
    List<Reply> selectByPostId(Integer postId);
    Reply selectById(Integer id);
    int insert(Reply reply);
    int deleteById(Integer id);
}