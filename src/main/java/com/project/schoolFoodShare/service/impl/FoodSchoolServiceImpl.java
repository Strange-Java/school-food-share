package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodSchool;
import com.project.schoolFoodShare.mapper.FoodSchoolMapper;
import com.project.schoolFoodShare.service.FoodSchoolService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 学校service实现类
 */
@Service
public class FoodSchoolServiceImpl extends ServiceImpl<FoodSchoolMapper, FoodSchool> implements FoodSchoolService {
}
