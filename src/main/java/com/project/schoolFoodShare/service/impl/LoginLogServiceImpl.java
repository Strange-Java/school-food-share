package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.LoginLog;
import com.project.schoolFoodShare.mapper.LoginLogMapper;
import com.project.schoolFoodShare.service.LoginLogService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 登陆日志service实现类
 */
@Service
public class LoginLogServiceImpl extends ServiceImpl<LoginLogMapper, LoginLog> implements LoginLogService {

}
