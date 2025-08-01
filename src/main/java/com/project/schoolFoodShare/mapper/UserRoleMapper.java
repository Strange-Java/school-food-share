package com.project.schoolFoodShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.schoolFoodShare.domain.UserRole;
import org.apache.ibatis.annotations.Param;

import java.util.Set;

/**
 * @version 1.0
 * @description: 用户角色关系mapper
 */
public interface UserRoleMapper extends BaseMapper<UserRole> {

    /**
     * 根据账号获取角色
     */
    Set<String> getUserRolesSet(@Param("loginAccount") String loginAccount);
}
