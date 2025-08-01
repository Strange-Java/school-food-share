package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.FoodRemark;
import com.project.schoolFoodShare.mapper.FoodRemarkMapper;
import com.project.schoolFoodShare.service.FoodRemarkService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 说明信息service实现类
 */
@Service
public class FoodRemarkServiceImpl extends ServiceImpl<FoodRemarkMapper, FoodRemark> implements FoodRemarkService {
}