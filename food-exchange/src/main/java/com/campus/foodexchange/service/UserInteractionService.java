package com.campus.foodexchange.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.foodexchange.entity.UserInteraction;

public interface UserInteractionService extends IService<UserInteraction> {

    /**
     * 点赞或取消点赞
     */
    void toggleLike(Long postId, Long userId);

    /**
     * 收藏或取消收藏
     */
    void toggleCollect(Long postId, Long userId);

    /**
     * 获取我收藏的美食帖子
     */
    java.util.List<com.campus.foodexchange.entity.FoodPost> getMyCollects(Long userId);
}
