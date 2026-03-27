package com.example.spring.practice.bean;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EagerConsumerBean {

    private static final Logger log = LoggerFactory.getLogger(EagerConsumerBean.class);

    private final LazyBean lazyBean;

    public EagerConsumerBean(LazyBean lazyBean) {
        this.lazyBean = lazyBean;
        log.info("EagerConsumerBean instantiated - holds reference to {}", lazyBean.describe());
    }

    public String getLazyBeanDescription() {
        return lazyBean.describe();
    }
}

