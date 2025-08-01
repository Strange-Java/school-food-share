package com.project.schoolFoodShare.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RelateDTO {
    /** 电影id */
    private String itemId;
    /** 评分 */
    private Double index;
}
