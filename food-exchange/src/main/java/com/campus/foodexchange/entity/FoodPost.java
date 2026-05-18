package com.campus.foodexchange.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("food_post")
public class FoodPost {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String title;
    private String content;
    private String images;
    private BigDecimal price;
    private BigDecimal score;
    private Long canteenId;
    private Long dishId;
    private Long flavorId;
    private String location;
    private Integer status; // 0-待审核, 1-正常, 2-违规下架
    private Integer viewCount;
    private Integer likeCount;
    private Integer commentCount;
    private Integer collectCount;
    private Date createTime;
    private Date updateTime;
}
