package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.RoleMenu;
import com.project.schoolFoodShare.mapper.RoleMenuMapper;
import com.project.schoolFoodShare.service.RoleMenuService;
import org.springframework.stereotype.Service;

import java.util.Set;

/**
 * @version 1.0
 * @description: 角色菜单关系service实现类
 */
@Service
public class RoleMenuServiceImpl extends ServiceImpl<RoleMenuMapper, RoleMenu> implements RoleMenuService {

    /**
    *  根据角色获取权限
    */
    @Override
    public Set<String> getRoleMenusSet(String role) {
        return baseMapper.getRoleMenusSet(role);
    }
}
