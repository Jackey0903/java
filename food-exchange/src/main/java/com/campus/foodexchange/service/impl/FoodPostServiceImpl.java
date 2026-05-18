package com.campus.foodexchange.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.foodexchange.dto.FoodPostCreateDTO;
import com.campus.foodexchange.dto.FoodPostQueryDTO;
import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.mapper.FoodPostMapper;
import com.campus.foodexchange.service.FoodPostService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class FoodPostServiceImpl extends ServiceImpl<FoodPostMapper, FoodPost> implements FoodPostService {

    @Override
    public Page<FoodPost> getPostPage(FoodPostQueryDTO query) {
        Page<FoodPost> page = new Page<>(query.getPage(), query.getSize());

        LambdaQueryWrapper<FoodPost> wrapper = new LambdaQueryWrapper<>();
        // 只能查询状态为正常的帖子 (1)
        wrapper.eq(FoodPost::getStatus, 1);

        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.and(w -> w.like(FoodPost::getTitle, query.getKeyword())
                    .or()
                    .like(FoodPost::getContent, query.getKeyword()));
        }
        if (query.getCanteenId() != null) {
            wrapper.eq(FoodPost::getCanteenId, query.getCanteenId());
        }
        if (query.getDishId() != null) {
            wrapper.eq(FoodPost::getDishId, query.getDishId());
        }
        if (query.getFlavorId() != null) {
            wrapper.eq(FoodPost::getFlavorId, query.getFlavorId());
        }

        if (query.getSortBy() != null && query.getSortBy() == 1) {
            wrapper.orderByAsc(FoodPost::getPrice);
        } else if (query.getSortBy() != null && query.getSortBy() == 2) {
            wrapper.orderByDesc(FoodPost::getPrice);
        } else {
            // 默认按时间倒序
            wrapper.orderByDesc(FoodPost::getCreateTime);
        }

        return this.page(page, wrapper);
    }

    @Override
    public void createPost(FoodPostCreateDTO createDTO, Long userId) {
        FoodPost post = new FoodPost();
        post.setUserId(userId);
        post.setTitle(createDTO.getTitle());
        post.setContent(createDTO.getContent());
        if (createDTO.getImages() != null && !createDTO.getImages().isEmpty()) {
            post.setImages(String.join(",", createDTO.getImages()));
        }
        post.setPrice(createDTO.getPrice());
        post.setScore(createDTO.getScore());
        post.setCanteenId(createDTO.getCanteenId());
        post.setDishId(createDTO.getDishId());
        post.setFlavorId(createDTO.getFlavorId());
        post.setLocation(createDTO.getLocation());

        // 新帖子可以直接设置为正常展示状态，或者设为待审核
        post.setStatus(1);
        post.setViewCount(0);
        post.setLikeCount(0);
        post.setCommentCount(0);
        post.setCollectCount(0);

        this.save(post);
    }
}
