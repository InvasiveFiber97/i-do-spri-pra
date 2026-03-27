package com.example.spring.practice.config;

import com.example.spring.practice.bean.EagerConsumerBean;
import com.example.spring.practice.bean.LazyBean;
import com.example.spring.practice.bean.LifecycleAwareBean;
import com.example.spring.practice.bean.PrototypeScopedBean;
import com.example.spring.practice.bean.RequestScopedBean;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.web.context.annotation.RequestScope;

@Configuration
public class AppConfig {

    @Bean(initMethod = "onInit", destroyMethod = "onDestroy")
    public LifecycleAwareBean lifecycleAwareBean() {
        return new LifecycleAwareBean();
    }

    @Bean
    @Scope(BeanDefinition.SCOPE_PROTOTYPE)
    public PrototypeScopedBean prototypeScopedBean() {
        return new PrototypeScopedBean();
    }

    @Bean
    @Lazy
    public LazyBean lazyBean() {
        return new LazyBean();
    }

    @Bean
    public EagerConsumerBean eagerConsumerBean(LazyBean lazyBean) {
        return new EagerConsumerBean(lazyBean);
    }

    @Bean
    @RequestScope
    public RequestScopedBean requestScopedBean() {
        return new RequestScopedBean();
    }
}

