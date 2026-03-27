package com.example.spring.practice.service;

import com.example.spring.practice.bean.LifecycleAwareBean;
import com.example.spring.practice.bean.PrototypeScopedBean;
import com.example.spring.practice.bean.RequestScopedBean;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ScopeShowcaseService {

    private final ApplicationContext context;
    private final RequestScopedBean requestScopedBean;
    private final LifecycleAwareBean lifecycleAwareBean;

    public ScopeShowcaseService(ApplicationContext context,
                                RequestScopedBean requestScopedBean,
                                LifecycleAwareBean lifecycleAwareBean) {
        this.context = context;
        this.requestScopedBean = requestScopedBean;
        this.lifecycleAwareBean = lifecycleAwareBean;
    }

    public Map<String, String> prototypeInstances() {
        PrototypeScopedBean first = context.getBean(PrototypeScopedBean.class);
        PrototypeScopedBean second = context.getBean(PrototypeScopedBean.class);
        return Map.of(
                "firstInstanceId", first.getInstanceId(),
                "secondInstanceId", second.getInstanceId(),
                "sameObject", String.valueOf(first == second));
    }

    public String requestBeanId() {
        return requestScopedBean.getInstanceId();
    }

    public Map<String, String> singletonInstances() {
        LifecycleAwareBean a = context.getBean(LifecycleAwareBean.class);
        LifecycleAwareBean b = context.getBean(LifecycleAwareBean.class);
        return Map.of(
                "firstInstanceId", Integer.toHexString(System.identityHashCode(a)),
                "secondInstanceId", Integer.toHexString(System.identityHashCode(b)),
                "sameObject", String.valueOf(a == b));
    }
}

