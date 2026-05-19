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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/post")
public class FoodPostController {

    @Autowired
    private FoodPostService foodPostService;

    @Value("${app.upload-dir:uploads}")
    private String uploadDir;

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

    @PostMapping("/upload-image")
    public Result<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("请选择图片");
        }

        String contentType = file.getContentType();
        Set<String> allowTypes = Set.of("image/jpeg", "image/png", "image/gif", "image/webp", "image/svg+xml");
        if (contentType == null || !allowTypes.contains(contentType)) {
            return Result.error("仅支持 jpg、png、gif、webp、svg 图片");
        }

        String extension = getExtension(file.getOriginalFilename(), contentType);
        String fileName = UUID.randomUUID() + extension;
        Path dir = Path.of(uploadDir, "post-images").toAbsolutePath().normalize();
        Files.createDirectories(dir);
        Files.copy(file.getInputStream(), dir.resolve(fileName));

        return Result.success(Map.of("url", "/uploads/post-images/" + fileName));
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
    public Result<Void> updatePost(@Valid @RequestBody FoodPostCreateDTO post, HttpServletRequest request) {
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
        existing.setCanteenId(post.getCanteenId());
        existing.setDishId(post.getDishId());
        existing.setFlavorId(post.getFlavorId());
        List<String> images = post.getImages();
        existing.setImages(images == null || images.isEmpty() ? null : String.join(",", images));

        foodPostService.updateById(existing);
        return Result.success();
    }

    private String getExtension(String originalName, String contentType) {
        if (StringUtils.hasText(originalName) && originalName.contains(".")) {
            String extension = originalName.substring(originalName.lastIndexOf(".")).toLowerCase();
            if (extension.matches("\\.(jpg|jpeg|png|gif|webp|svg)")) {
                return extension;
            }
        }
        return switch (contentType) {
            case "image/png" -> ".png";
            case "image/gif" -> ".gif";
            case "image/webp" -> ".webp";
            case "image/svg+xml" -> ".svg";
            default -> ".jpg";
        };
    }
}
