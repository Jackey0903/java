package com.campus.foodexchange.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.dto.FoodPostCreateDTO;
import com.campus.foodexchange.dto.FoodPostQueryDTO;
import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.service.FoodPostService;
import com.campus.foodexchange.utils.AssetUrlUtils;
import com.campus.foodexchange.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/post")
public class FoodPostController {

    @Autowired
    private FoodPostService foodPostService;

    @GetMapping("/page")
    public Result<Page<FoodPost>> page(FoodPostQueryDTO queryDTO) {
        Page<FoodPost> page = foodPostService.getPostPage(queryDTO);
        page.getRecords().forEach(AssetUrlUtils::normalizePost);
        return Result.success(page);
    }

    @PostMapping("/create")
    public Result<Void> create(@Valid @RequestBody FoodPostCreateDTO createDTO, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtils.getUserIdFromToken(token);

        foodPostService.createPost(createDTO, userId);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<FoodPost> getById(@PathVariable("id") Long id) {
        FoodPost post = foodPostService.getById(id);
        if (post != null) {
            // Update view count
            post.setViewCount(post.getViewCount() + 1);
            foodPostService.updateById(post);
            AssetUrlUtils.normalizePost(post);
        }
        return Result.success(post);
    }

    @GetMapping("/my")
    public Result<Page<FoodPost>> myPosts(FoodPostQueryDTO queryDTO, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtils.getUserIdFromToken(token);

        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<FoodPost> wrapper = new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.eq(FoodPost::getUserId, userId);
        wrapper.orderByDesc(FoodPost::getCreateTime);

        Page<FoodPost> page = new Page<>(queryDTO.getPage(), queryDTO.getSize());
        Page<FoodPost> result = foodPostService.page(page, wrapper);
        result.getRecords().forEach(AssetUrlUtils::normalizePost);
        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deletePost(@PathVariable("id") Long id, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtils.getUserIdFromToken(token);

        FoodPost post = foodPostService.getById(id);
        if (post == null || !post.getUserId().equals(userId)) {
            return Result.error("无权删除");
        }

        foodPostService.removeById(id);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> updatePost(@RequestBody FoodPost post, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtils.getUserIdFromToken(token);

        FoodPost existing = foodPostService.getById(post.getId());
        if (existing == null || !existing.getUserId().equals(userId)) {
            return Result.error("无权修改");
        }

        // 只允许修改部分字段
        existing.setTitle(post.getTitle());
        existing.setContent(post.getContent());
        existing.setPrice(post.getPrice());
        existing.setScore(post.getScore());
        existing.setLocation(post.getLocation());

        foodPostService.updateById(existing);
        return Result.success();
    }
}
