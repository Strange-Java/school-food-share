package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.UserRole;
import com.project.schoolFoodShare.mapper.UserRoleMapper;
import com.project.schoolFoodShare.service.UserRoleService;
import org.springframework.stereotype.Service;

import java.util.Set;

/**
 * @version 1.0
 * @description: 用户角色关系service实现类
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {

    /**
     * 根据账号获取角色
     */
    @Override
    public Set<String> getUserRolesSet(String loginAccount) {
        return baseMapper.getUserRolesSet(loginAccount);
    }

}
