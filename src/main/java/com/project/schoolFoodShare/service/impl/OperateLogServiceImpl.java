package com.project.schoolFoodShare.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.schoolFoodShare.domain.OperateLog;
import com.project.schoolFoodShare.mapper.OperateLogMapper;
import com.project.schoolFoodShare.service.OperateLogService;
import org.springframework.stereotype.Service;

/**
 * @version 1.0
 * @description: 操作日志service实现类
 */
@Service
public class OperateLogServiceImpl extends ServiceImpl<OperateLogMapper, OperateLog> implements OperateLogService {
}
