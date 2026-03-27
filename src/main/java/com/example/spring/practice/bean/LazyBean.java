package com.example.spring.practice.bean;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LazyBean {

    private static final Logger log = LoggerFactory.getLogger(LazyBean.class);

    public LazyBean() {
        log.info("LazyBean instantiated - id={}", Integer.toHexString(System.identityHashCode(this)));
    }

    public String describe() {
        return "LazyBean@" + Integer.toHexString(System.identityHashCode(this));
    }
}

