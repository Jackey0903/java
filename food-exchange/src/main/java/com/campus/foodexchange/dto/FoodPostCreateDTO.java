package com.campus.foodexchange.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class FoodPostCreateDTO {
    private Long id;

    @NotBlank(message = "标题不能为空")
    private String title;
    
    @NotBlank(message = "内容描述不能为空")
    private String content;
    
    private List<String> images;
    
    private BigDecimal price;
    private BigDecimal score;
    private Long canteenId;
    private Long dishId;
    private Long flavorId;
    private String location;
}
