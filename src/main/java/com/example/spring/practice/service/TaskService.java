package com.example.spring.practice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    @Async("threadPoolExecutor")
    public CompletableFuture<String> runOnThreadPool(String taskName) {
        log.info("runOnThreadPool - task={} thread={} virtual={}", taskName,
                Thread.currentThread().getName(), Thread.currentThread().isVirtual());
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture(
                "task=%s | thread=%s | virtual=%s".formatted(
                        taskName, Thread.currentThread().getName(), Thread.currentThread().isVirtual()));
    }

    @Async("virtualExecutor")
    public CompletableFuture<String> runOnVirtualThread(String taskName) {
        log.info("runOnVirtualThread - task={} thread={} virtual={}", taskName,
                Thread.currentThread().getName(), Thread.currentThread().isVirtual());
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture(
                "task=%s | thread=%s | virtual=%s".formatted(
                        taskName, Thread.currentThread().getName(), Thread.currentThread().isVirtual()));
    }

    public String runDirectVirtualThread(String taskName) throws InterruptedException {
        AtomicReference<String> result = new AtomicReference<>();
        CountDownLatch latch = new CountDownLatch(1);

        Thread.ofVirtual().name("demo-vt-" + taskName).start(() -> {
            log.info("Direct virtual thread - task={} thread={} virtual={}", taskName,
                    Thread.currentThread().getName(), Thread.currentThread().isVirtual());
            result.set("task=%s | thread=%s | virtual=%s".formatted(
                    taskName, Thread.currentThread().getName(), Thread.currentThread().isVirtual()));
            latch.countDown();
        });

        latch.await();
        return result.get();
    }
}

