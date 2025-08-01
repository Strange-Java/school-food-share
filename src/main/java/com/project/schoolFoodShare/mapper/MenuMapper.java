package com.project.schoolFoodShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.schoolFoodShare.domain.Menu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @version 1.0
 * @description: 菜单mapper
 */
public interface MenuMapper extends BaseMapper<Menu> {

    /**
    * @description: 根据用户获取菜单权限
    * @param: id
    * @return:
    */
    List<Menu> getMenuByUser(@Param("id") String id);

}
