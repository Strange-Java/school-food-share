package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.Role;
import com.project.schoolFoodShare.mapper.RoleMapper;
import com.project.schoolFoodShare.service.RoleService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 角色service实现类
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
}
