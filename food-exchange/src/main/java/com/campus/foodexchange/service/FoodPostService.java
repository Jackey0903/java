package com.campus.foodexchange.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.foodexchange.dto.FoodPostCreateDTO;
import com.campus.foodexchange.dto.FoodPostQueryDTO;
import com.campus.foodexchange.entity.FoodPost;

public interface FoodPostService extends IService<FoodPost> {
    
    /**
     * 分页查询美食帖子
     */
    Page<FoodPost> getPostPage(FoodPostQueryDTO queryDTO);
    
    /**
     * 发布美食帖子
     */
    void createPost(FoodPostCreateDTO createDTO, Long userId);
}
