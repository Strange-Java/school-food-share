package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.Menu;
import com.project.schoolFoodShare.mapper.MenuMapper;
import com.project.schoolFoodShare.service.MenuService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @version 1.0
 * @description: 菜单service实现类
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {

    /**
    * 根据用户获取菜单权限
    */
    @Override
    public List<Menu> getMenuByUser(String id) {
        return baseMapper.getMenuByUser(id);
    }
}
