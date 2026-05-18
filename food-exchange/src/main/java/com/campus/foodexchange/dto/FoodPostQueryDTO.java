package com.campus.foodexchange.dto;

import lombok.Data;

@Data
public class FoodPostQueryDTO {
    private Integer page = 1;
    private Integer size = 10;
    private String keyword;
    private Long canteenId;
    private Long dishId;
    private Long flavorId;
    private Integer sortBy; // 0: default, 1: price asc, 2: price desc
}
