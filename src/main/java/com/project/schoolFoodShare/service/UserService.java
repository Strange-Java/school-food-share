package com.project.schoolFoodShare.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.schoolFoodShare.domain.User;

/**
 * @version 1.0
 * @description: 用户service
 */
public interface UserService extends IService<User> {

    /**
    * @description: 分页查询用户
    * @param: apeUser
    * @return: Page
    */
    Page<User> getUserPage(User apeUser);

}
