package com.campus.foodexchange.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campus.foodexchange.common.Result;
import com.campus.foodexchange.entity.SysNotice;
import com.campus.foodexchange.mapper.SysNoticeMapper;
import com.campus.foodexchange.utils.AssetUrlUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notice")
public class NoticeController {

    @Autowired
    private SysNoticeMapper sysNoticeMapper;

    // 前端展示列表
    @GetMapping("/list")
    public Result<List<SysNotice>> getVisibleNotices(@RequestParam(value = "type", required = false) Integer type) {
        LambdaQueryWrapper<SysNotice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysNotice::getStatus, 1);
        if (type != null) {
            wrapper.eq(SysNotice::getType, type);
        }
        wrapper.orderByAsc(SysNotice::getSort).orderByDesc(SysNotice::getCreateTime);
        List<SysNotice> notices = sysNoticeMapper.selectList(wrapper);
        notices.forEach(AssetUrlUtils::normalizeNotice);
        return Result.success(notices);
    }

    // 后台管理列表：包含隐藏公告，便于管理员继续编辑和恢复显示
    @GetMapping("/admin/list")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<List<SysNotice>> getAdminNotices(@RequestParam(value = "type", required = false) Integer type,
            @RequestParam(value = "status", required = false) Integer status) {
        LambdaQueryWrapper<SysNotice> wrapper = new LambdaQueryWrapper<>();
        if (type != null) {
            wrapper.eq(SysNotice::getType, type);
        }
        if (status != null) {
            wrapper.eq(SysNotice::getStatus, status);
        }
        wrapper.orderByAsc(SysNotice::getSort).orderByDesc(SysNotice::getCreateTime);
        List<SysNotice> notices = sysNoticeMapper.selectList(wrapper);
        notices.forEach(AssetUrlUtils::normalizeNotice);
        return Result.success(notices);
    }

    // 后台管理添加公告
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> addNotice(@RequestBody SysNotice notice) {
        if (notice.getStatus() == null) {
            notice.setStatus(1);
        }
        if (notice.getSort() == null) {
            notice.setSort(0);
        }
        sysNoticeMapper.insert(notice);
        return Result.success();
    }

    // 后台管理修改公告
    @PutMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> updateNotice(@RequestBody SysNotice notice) {
        sysNoticeMapper.updateById(notice);
        return Result.success();
    }

    // 后台管理删除公告
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteNotice(@PathVariable("id") Long id) {
        sysNoticeMapper.deleteById(id);
        return Result.success();
    }
}
