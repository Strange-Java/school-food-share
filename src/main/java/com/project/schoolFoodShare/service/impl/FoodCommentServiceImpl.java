package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodComment;
import com.project.schoolFoodShare.mapper.FoodCommentMapper;
import com.project.schoolFoodShare.service.FoodCommentService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 评论service实现类
 */
@Service
public class FoodCommentServiceImpl extends ServiceImpl<FoodCommentMapper, FoodComment> implements FoodCommentService {
}
