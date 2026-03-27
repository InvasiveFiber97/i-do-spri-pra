package com.example.spring.practice.bean;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class PrototypeScopedBean {

    private static final Logger log = LoggerFactory.getLogger(PrototypeScopedBean.class);

    private final String instanceId = UUID.randomUUID().toString().substring(0, 8);

    public PrototypeScopedBean() {
        log.info("PrototypeScopedBean created - id={}", instanceId);
    }

    @PostConstruct
    public void init() {
        log.info("PrototypeScopedBean @PostConstruct - id={}", instanceId);
    }

    public String getInstanceId() {
        return instanceId;
    }
}

