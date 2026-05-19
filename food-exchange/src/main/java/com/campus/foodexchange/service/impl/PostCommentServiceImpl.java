package com.campus.foodexchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.entity.PostComment;
import com.campus.foodexchange.mapper.PostCommentMapper;
import com.campus.foodexchange.service.FoodPostService;
import com.campus.foodexchange.service.PostCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PostCommentServiceImpl extends ServiceImpl<PostCommentMapper, PostComment> implements PostCommentService {

    @Autowired
    private FoodPostService foodPostService;

    @Override
    public List<PostComment> getCommentsByPostId(Long postId) {
        return this.list(new LambdaQueryWrapper<PostComment>()
                .eq(PostComment::getPostId, postId)
                .eq(PostComment::getStatus, 0)
                .orderByAsc(PostComment::getCreateTime));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addComment(PostComment comment, Long userId) {
        comment.setUserId(userId);
        comment.setStatus(0);
        this.save(comment);

        FoodPost post = foodPostService.getById(comment.getPostId());
        if (post != null) {
            int currentCount = post.getCommentCount() == null ? 0 : post.getCommentCount();
            post.setCommentCount(currentCount + 1);
            foodPostService.updateById(post);
        }
    }

    @Override
    public List<PostComment> getMyComments(Long userId) {
        return this.list(new LambdaQueryWrapper<PostComment>()
                .eq(PostComment::getUserId, userId)
                .eq(PostComment::getStatus, 0)
                .orderByDesc(PostComment::getCreateTime));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteCommentByAdmin(Long id) {
        PostComment comment = this.getById(id);
        if (comment == null) {
            return false;
        }
        if (comment.getStatus() != null && comment.getStatus() == 1) {
            return true;
        }

        boolean updated = this.update(new LambdaUpdateWrapper<PostComment>()
                .eq(PostComment::getId, id)
                .set(PostComment::getStatus, 1));
        if (!updated) {
            return false;
        }

        FoodPost post = foodPostService.getById(comment.getPostId());
        if (post != null) {
            int currentCount = post.getCommentCount() == null ? 0 : post.getCommentCount();
            post.setCommentCount(Math.max(0, currentCount - 1));
            foodPostService.updateById(post);
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteMyComment(Long id, Long userId) {
        PostComment comment = this.getById(id);
        if (comment == null || !comment.getUserId().equals(userId)) {
            return false;
        }
        return deleteCommentByAdmin(id);
    }
}
