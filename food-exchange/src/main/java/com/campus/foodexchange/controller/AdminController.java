package com.campus.foodexchange.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.entity.Category;
import com.campus.foodexchange.entity.FoodPost;
import com.campus.foodexchange.entity.User;
import com.campus.foodexchange.service.CategoryService;
import com.campus.foodexchange.service.FoodPostService;
import com.campus.foodexchange.service.UserService;
import com.campus.foodexchange.entity.PostComment;
import com.campus.foodexchange.service.PostCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private FoodPostService foodPostService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private PostCommentService postCommentService;

    // --- 用户管理 --- //
    @GetMapping("/users")
    public Result<Page<User>> getUsers(@RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam(value = "keyword", required = false) String keyword) {
        Page<User> userPage = new Page<>(page, size);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(User::getUsername, keyword).or().like(User::getRealname, keyword);
        }
        return Result.success(userService.page(userPage, wrapper));
    }

    @PostMapping("/user/ban/{userId}")
    public Result<Void> toggleUserStatus(@PathVariable("userId") Long userId, @RequestParam("status") Integer status) {
        User user = new User();
        user.setId(userId);
        user.setStatus(status); // 0-正常, 1-禁用
        userService.updateById(user);
        return Result.success();
    }

    // --- 帖子审核与管理 --- //
    @GetMapping("/posts")
    public Result<Page<FoodPost>> getPosts(@RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size) {
        return Result.success(foodPostService.page(new Page<>(page, size),
                new LambdaQueryWrapper<FoodPost>().orderByDesc(FoodPost::getCreateTime)));
    }

    @PostMapping("/post/audit/{postId}")
    public Result<Void> auditPost(@PathVariable("postId") Long postId, @RequestParam("status") Integer status) {
        FoodPost post = new FoodPost();
        post.setId(postId);
        post.setStatus(status); // 0-待审核, 1-正常, 2-违规下架
        foodPostService.updateById(post);
        return Result.success();
    }

    // --- 评论管理 --- //
    @GetMapping("/comments")
    public Result<Page<PostComment>> getComments(@RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam(value = "postId", required = false) Long postId) {
        LambdaQueryWrapper<PostComment> wrapper = new LambdaQueryWrapper<>();
        if (postId != null) {
            wrapper.eq(PostComment::getPostId, postId);
        }
        wrapper.orderByDesc(PostComment::getCreateTime);
        return Result.success(postCommentService.page(new Page<>(page, size), wrapper));
    }

    @DeleteMapping("/comment/{id}")
    public Result<Void> deleteComment(@PathVariable("id") Long id) {
        return postCommentService.deleteCommentByAdmin(id) ? Result.success() : Result.error("评论不存在");
    }

    // --- 分类字典管理 --- //
    @PostMapping("/category/add")
    public Result<Void> addCategory(@RequestBody Category category) {
        categoryService.save(category);
        return Result.success();
    }

    @DeleteMapping("/category/{id}")
    public Result<Void> deleteCategory(@PathVariable("id") Long id) {
        categoryService.removeById(id);
        return Result.success();
    }
}
