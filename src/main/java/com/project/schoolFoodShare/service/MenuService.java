package com.project.schoolFoodShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.schoolFoodShare.domain.Menu;

import java.util.List;

/**
 * @version 1.0
 * @description: 菜单service
 */
public interface MenuService extends IService<Menu> {

    /**
    * @description: 根据用户获取菜单权限
    * @param: id
    * @return:
    */
    List<Menu> getMenuByUser(String id);

}
