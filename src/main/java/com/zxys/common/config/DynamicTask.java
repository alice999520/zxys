package com.zxys.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;

/**
 * 定时任务
 *
 * @author fuqiang
 */
@Component
@EnableScheduling
public class DynamicTask implements SchedulingConfigurer {
    @Value("${scheduling.tasks.pennant-task.cron}")
    private String cron;

    @Override
    public void configureTasks(ScheduledTaskRegistrar registrar) {
        registrar.addTriggerTask(
                this::syncPennant,
                triggerContext -> new CronTrigger(cron).nextExecution(triggerContext)
        );
    }

    public void updateCron(String newCron) {
        this.cron = newCron;
    }

    public void syncPennant() {
        System.out.println("======定时同步开始======");
        System.out.println("======定时同步结束======");
    }
}
