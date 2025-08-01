package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodFavor;
import com.project.schoolFoodShare.mapper.FoodFavorMapper;
import com.project.schoolFoodShare.service.FoodFavorService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 收藏service实现类
 */
@Service
public class FoodFavorServiceImpl extends ServiceImpl<FoodFavorMapper, FoodFavor> implements FoodFavorService {
}
