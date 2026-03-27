package com.example.spring.practice.web;

import com.example.spring.practice.bean.EagerConsumerBean;
import com.example.spring.practice.service.ScopeShowcaseService;
import com.example.spring.practice.service.TaskService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/demo")
public class DemoController {

    private final TaskService taskService;
    private final ScopeShowcaseService scopeShowcaseService;
    private final EagerConsumerBean eagerConsumerBean;

    public DemoController(TaskService taskService,
                          ScopeShowcaseService scopeShowcaseService,
                          EagerConsumerBean eagerConsumerBean) {
        this.taskService = taskService;
        this.scopeShowcaseService = scopeShowcaseService;
        this.eagerConsumerBean = eagerConsumerBean;
    }

    @GetMapping("/scopes/singleton")
    public Map<String, String> singleton() {
        return scopeShowcaseService.singletonInstances();
    }

    @GetMapping("/scopes/prototype")
    public Map<String, String> prototype() {
        return scopeShowcaseService.prototypeInstances();
    }

    @GetMapping("/scopes/request")
    public Map<String, String> request(HttpServletRequest httpRequest) {
        return Map.of(
                "instanceId", scopeShowcaseService.requestBeanId(),
                "requestUri", httpRequest.getRequestURI(),
                "note", "Call this endpoint twice - each response gets a fresh RequestScopedBean instance");
    }

    @GetMapping("/async/pool")
    public CompletableFuture<String> asyncPool() {
        return taskService.runOnThreadPool("pool-task-" + System.currentTimeMillis());
    }

    @GetMapping("/async/virtual")
    public CompletableFuture<String> asyncVirtual() {
        return taskService.runOnVirtualThread("virtual-task-" + System.currentTimeMillis());
    }

    @GetMapping("/async/direct-virtual")
    public String directVirtual() throws InterruptedException {
        return taskService.runDirectVirtualThread("direct-vt-" + System.currentTimeMillis());
    }

    @GetMapping("/beans/lazy-nuance")
    public Map<String, String> lazyNuance() {
        return Map.of(
                "lazyBeanDescription", eagerConsumerBean.getLazyBeanDescription(),
                "explanation", "LazyBean is @Lazy but was created eagerly at startup because EagerConsumerBean (non-lazy singleton) declared it as a constructor dependency");
    }
}

