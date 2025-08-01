package com.project.schoolFoodShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.schoolFoodShare.domain.RoleMenu;
import org.apache.ibatis.annotations.Param;

import java.util.Set;

/**
 * @version 1.0
 * @description: 角色菜单关系mapper
 */
public interface RoleMenuMapper extends BaseMapper<RoleMenu> {

    /**
    * @description: 根据角色获取权限
    * @param: role
    * @return:
    */
    Set<String> getRoleMenusSet(@Param("role") String role);
}
