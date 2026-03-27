package com.example.spring.practice.actuator;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

@Component
@Endpoint(id = "taskstatus")
public class TaskStatusEndpoint {

    private final ThreadPoolTaskExecutor executor;

    public TaskStatusEndpoint(@Qualifier("threadPoolExecutor") ThreadPoolTaskExecutor executor) {
        this.executor = executor;
    }

    @ReadOperation
    public Map<String, Object> status() {
        ThreadPoolExecutor pool = executor.getThreadPoolExecutor();
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("corePoolSize", executor.getCorePoolSize());
        stats.put("maxPoolSize", executor.getMaxPoolSize());
        stats.put("currentPoolSize", pool.getPoolSize());
        stats.put("activeThreads", executor.getActiveCount());
        stats.put("queueCapacity", executor.getQueueCapacity());
        stats.put("queuedTasks", pool.getQueue().size());
        stats.put("completedTaskCount", pool.getCompletedTaskCount());
        stats.put("largestPoolSize", pool.getLargestPoolSize());
        return stats;
    }
}

