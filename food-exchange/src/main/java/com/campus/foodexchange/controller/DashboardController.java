package com.campus.foodexchange.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.service.FoodPostService;
import com.campus.foodexchange.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@PreAuthorize("hasRole('ADMIN')")
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private FoodPostService foodPostService;

    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();

        // 用户总数
        long userCount = userService.count();
        stats.put("totalUsers", userCount);

        // 帖子总数
        long postCount = foodPostService.count();
        stats.put("totalPosts", postCount);

        // 待审核帖子数
        long pendingPosts = foodPostService.count(new LambdaQueryWrapper<FoodPost>().eq(FoodPost::getStatus, 0));
        stats.put("pendingPosts", pendingPosts);

        // 热门美食排行 (浏览量 + 点赞量)
        LambdaQueryWrapper<FoodPost> hotWrapper = new LambdaQueryWrapper<>();
        hotWrapper.eq(FoodPost::getStatus, 1);
        hotWrapper.orderByDesc(FoodPost::getViewCount, FoodPost::getLikeCount);
        hotWrapper.last("limit 10");
        stats.put("hotPosts", foodPostService.list(hotWrapper));

        return Result.success(stats);
    }
}
