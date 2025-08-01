package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodType;
import com.project.schoolFoodShare.mapper.FoodTypeMapper;
import com.project.schoolFoodShare.service.FoodTypeService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 美食类型service实现类
 */
@Service
public class FoodTypeServiceImpl extends ServiceImpl<FoodTypeMapper, FoodType> implements FoodTypeService {
}
