package com.campus.foodexchange.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("sys_notice")
public class SysNotice {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String content;
    private Integer type; // 0-普通通知, 1-美食节/优惠活动, 2-首页轮播图
    private String image;
    private Integer status; // 0-隐藏, 1-显示
    private Integer sort;
    private Date createTime;
    private Date updateTime;
}
