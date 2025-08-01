package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodRestaurant;
import com.project.schoolFoodShare.mapper.FoodRestaurantMapper;
import com.project.schoolFoodShare.service.FoodRestaurantService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 餐厅service实现类
 */
@Service
public class FoodRestaurantServiceImpl extends ServiceImpl<FoodRestaurantMapper, FoodRestaurant> implements FoodRestaurantService {
}