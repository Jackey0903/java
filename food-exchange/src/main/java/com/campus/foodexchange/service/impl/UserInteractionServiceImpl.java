package com.campus.foodexchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.entity.UserInteraction;
import com.campus.foodexchange.mapper.UserInteractionMapper;
import com.campus.foodexchange.service.FoodPostService;
import com.campus.foodexchange.service.UserInteractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserInteractionServiceImpl extends ServiceImpl<UserInteractionMapper, UserInteraction>
        implements UserInteractionService {

    @Autowired
    private FoodPostService foodPostService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void toggleLike(Long postId, Long userId) {
        toggleInteraction(postId, userId, 0);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void toggleCollect(Long postId, Long userId) {
        toggleInteraction(postId, userId, 1);
    }

    private void toggleInteraction(Long postId, Long userId, Integer type) {
        LambdaQueryWrapper<UserInteraction> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInteraction::getTargetId, postId)
                .eq(UserInteraction::getUserId, userId)
                .eq(UserInteraction::getType, type);

        UserInteraction interaction = this.getOne(wrapper);
        FoodPost post = foodPostService.getById(postId);

        if (post == null)
            return;

        if (interaction != null) {
            // Already interacted, cancel it
            this.removeById(interaction.getId());
            if (type == 0) {
                post.setLikeCount(Math.max(0, post.getLikeCount() - 1));
            } else {
                post.setCollectCount(Math.max(0, post.getCollectCount() - 1));
            }
        } else {
            // New interaction
            interaction = new UserInteraction();
            interaction.setTargetId(postId);
            interaction.setUserId(userId);
            interaction.setType(type);
            this.save(interaction);

            if (type == 0) {
                post.setLikeCount(post.getLikeCount() + 1);
            } else {
                post.setCollectCount(post.getCollectCount() + 1);
            }
        }

        foodPostService.updateById(post);
    }

    @Override
    public java.util.List<FoodPost> getMyCollects(Long userId) {
        java.util.List<UserInteraction> list = this.list(new LambdaQueryWrapper<UserInteraction>()
                .eq(UserInteraction::getUserId, userId)
                .eq(UserInteraction::getType, 1)
                .orderByDesc(UserInteraction::getCreateTime));

        if (list.isEmpty()) {
            return java.util.Collections.emptyList();
        }

        java.util.List<Long> postIds = list.stream().map(UserInteraction::getTargetId)
                .collect(java.util.stream.Collectors.toList());
        return foodPostService.listByIds(postIds);
    }
}
