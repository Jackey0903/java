package com.campus.foodexchange.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.foodexchange.entity.PostComment;
import java.util.List;

public interface PostCommentService extends IService<PostComment> {

    /**
     * 获取帖子的评论列表
     */
    List<PostComment> getCommentsByPostId(Long postId);

    /**
     * 添加评论
     */
    void addComment(PostComment comment, Long userId);

    /**
     * 获取我发布的评论
     */
    List<PostComment> getMyComments(Long userId);

    /**
     * 后台删除评论，并同步帖子评论数量
     */
    boolean deleteCommentByAdmin(Long id);

    /**
     * 用户删除自己发布的评论，并同步帖子评论数量
     */
    boolean deleteMyComment(Long id, Long userId);
}
