package com.project.schoolFoodShare.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @version 1.0
 * @description: 美食
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@TableName("food_list")
public class FoodList implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 餐厅id
     */
    private String restId;

    @TableField(exist = false)
    private String restaurant;

    /**
     * 学校id
     */
    private String schoolId;

    private String typeId;

    /**
     * 名称
     */
    private String name;

    /**
     * 窗口
     */
    private String address;

    /**
     * 营业时间
     */
    private String open;

    /**
     * 图片
     */
    private String image;

    /**
     * 内容
     */
    private String content;

    /**
     * 状态
     */
    private Integer state;

    private String userId;

    private Integer favor;

    private Integer comment;

    private Integer look;

    private Float star;

    @TableField(exist = false)
    private String schoolName;

    @TableField(exist = false)
    private String restName;

    /**
     * 创建者
     */
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private String createBy;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新者
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableField(exist = false)
    private Integer pageNumber;

    @TableField(exist = false)
    private Integer pageSize;
}
