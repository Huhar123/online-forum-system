package com.example.forum.mapper;

import com.example.forum.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PostMapper {
    // 查询所有帖子（关联用户）
    List<Post> selectAll();
    // 根据id查询单条帖子
    Post selectById(Integer id);
    // 新增帖子
    int insert(Post post);
    // 修改帖子
    int update(Post post);
    // 删除帖子
    int deleteById(Integer id);
}