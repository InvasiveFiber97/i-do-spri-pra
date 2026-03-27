package com.example.spring.practice.bean;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class RequestScopedBean {

    private static final Logger log = LoggerFactory.getLogger(RequestScopedBean.class);

    private final String instanceId = UUID.randomUUID().toString().substring(0, 8);

    public RequestScopedBean() {
        log.info("RequestScopedBean created - id={}", instanceId);
    }

    public String getInstanceId() {
        return instanceId;
    }
}

