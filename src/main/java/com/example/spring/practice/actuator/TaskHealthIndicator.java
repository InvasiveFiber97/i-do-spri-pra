package com.example.spring.practice.actuator;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

@Component
public class TaskHealthIndicator implements HealthIndicator {

    private final ThreadPoolTaskExecutor executor;

    public TaskHealthIndicator(@Qualifier("threadPoolExecutor") ThreadPoolTaskExecutor executor) {
        this.executor = executor;
    }

    @Override
    public Health health() {
        int active = executor.getActiveCount();
        int max = executor.getMaxPoolSize();
        int queued = executor.getThreadPoolExecutor().getQueue().size();
        long completed = executor.getThreadPoolExecutor().getCompletedTaskCount();

        if (active >= max) {
            return Health.down()
                    .withDetail("activeThreads", active)
                    .withDetail("maxPoolSize", max)
                    .withDetail("queuedTasks", queued)
                    .withDetail("completedTasks", completed)
                    .withDetail("reason", "Thread pool at capacity")
                    .build();
        }

        return Health.up()
                .withDetail("activeThreads", active)
                .withDetail("maxPoolSize", max)
                .withDetail("queuedTasks", queued)
                .withDetail("completedTasks", completed)
                .build();
    }
}


