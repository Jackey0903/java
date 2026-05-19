package com.campus.foodexchange.controller;

import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.entity.PostComment;
import com.campus.foodexchange.service.PostCommentService;
import com.campus.foodexchange.service.UserInteractionService;
import com.campus.foodexchange.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interaction")
public class InteractionController {

    @Autowired
    private PostCommentService postCommentService;

    @Autowired
    private UserInteractionService userInteractionService;

    @GetMapping("/comments/{postId}")
    public Result<List<PostComment>> getComments(@PathVariable("postId") Long postId) {
        return Result.success(postCommentService.getCommentsByPostId(postId));
    }

    @PostMapping("/comment/add")
    public Result<Void> addComment(@RequestBody PostComment comment, HttpServletRequest request) {
        Long userId = getUserId(request);
        postCommentService.addComment(comment, userId);
        return Result.success();
    }

    @PostMapping("/like/{postId}")
    public Result<Void> toggleLike(@PathVariable("postId") Long postId, HttpServletRequest request) {
        Long userId = getUserId(request);
        userInteractionService.toggleLike(postId, userId);
        return Result.success();
    }

    @PostMapping("/collect/{postId}")
    public Result<Void> toggleCollect(@PathVariable("postId") Long postId, HttpServletRequest request) {
        Long userId = getUserId(request);
        userInteractionService.toggleCollect(postId, userId);
        return Result.success();
    }

    private Long getUserId(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        return JwtUtils.getUserIdFromToken(token);
    }

    @GetMapping("/my/comments")
    public Result<List<PostComment>> getMyComments(HttpServletRequest request) {
        Long userId = getUserId(request);
        return Result.success(postCommentService.getMyComments(userId));
    }

    @DeleteMapping("/comment/{id}")
    public Result<Void> deleteMyComment(@PathVariable("id") Long id, HttpServletRequest request) {
        Long userId = getUserId(request);
        return postCommentService.deleteMyComment(id, userId) ? Result.success() : Result.error("无权删除该评论");
    }

    @GetMapping("/my/collects")
    public Result<List<com.campus.foodexchange.entity.FoodPost>> getMyCollects(HttpServletRequest request) {
        Long userId = getUserId(request);
        return Result.success(userInteractionService.getMyCollects(userId));
    }
}
