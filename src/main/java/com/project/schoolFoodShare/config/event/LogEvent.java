package com.project.schoolFoodShare.config.event;

import com.project.schoolFoodShare.domain.OperateLog;
import org.springframework.context.ApplicationEvent;

/**
 * @version 1.0
 * @description: 操作日志监听类
 */
public class LogEvent extends ApplicationEvent {

    private OperateLog source;

    public LogEvent(OperateLog source) {
        super(source);
        this.source = source;
    }

    @Override
    public OperateLog getSource() {
        return source;
    }

    public void setSource(OperateLog source) {
        this.source = source;
    }
}
