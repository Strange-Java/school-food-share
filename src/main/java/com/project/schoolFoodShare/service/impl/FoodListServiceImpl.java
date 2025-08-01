package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodList;
import com.project.schoolFoodShare.mapper.FoodListMapper;
import com.project.schoolFoodShare.service.FoodListService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 美食service实现类
 */
@Service
public class FoodListServiceImpl extends ServiceImpl<FoodListMapper, FoodList> implements FoodListService {
}
