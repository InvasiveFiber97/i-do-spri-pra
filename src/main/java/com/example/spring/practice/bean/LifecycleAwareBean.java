package com.example.spring.practice.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class LifecycleAwareBean implements InitializingBean, DisposableBean {

    private static final Logger log = LoggerFactory.getLogger(LifecycleAwareBean.class);

    public LifecycleAwareBean() {
        log.info("[1-CONSTRUCTOR] LifecycleAwareBean instantiated - id={}", Integer.toHexString(System.identityHashCode(this)));
    }

    @PostConstruct
    public void postConstruct() {
        log.info("[2-POST_CONSTRUCT] @PostConstruct fired");
    }

    @Override
    public void afterPropertiesSet() {
        log.info("[3-INIT_BEAN] InitializingBean.afterPropertiesSet() called");
    }

    public void onInit() {
        log.info("[4-INIT_METHOD] Custom @Bean initMethod 'onInit' called");
    }

    @PreDestroy
    public void preDestroy() {
        log.info("[5-PRE_DESTROY] @PreDestroy fired");
    }

    @Override
    public void destroy() {
        log.info("[6-DISPOSABLE] DisposableBean.destroy() called");
    }

    public void onDestroy() {
        log.info("[7-DESTROY_METHOD] Custom @Bean destroyMethod 'onDestroy' called");
    }
}

