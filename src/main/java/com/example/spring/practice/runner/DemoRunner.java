package com.example.spring.practice.runner;

import com.example.spring.practice.bean.EagerConsumerBean;
import com.example.spring.practice.bean.LifecycleAwareBean;
import com.example.spring.practice.bean.PrototypeScopedBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoRunner.class);

    private final ApplicationContext context;
    private final EagerConsumerBean eagerConsumerBean;

    public DemoRunner(ApplicationContext context, EagerConsumerBean eagerConsumerBean) {
        this.context = context;
        this.eagerConsumerBean = eagerConsumerBean;
    }

    @Override
    public void run(String... args) {
        log.info("========== SINGLETON SCOPE ==========");
        LifecycleAwareBean s1 = context.getBean(LifecycleAwareBean.class);
        LifecycleAwareBean s2 = context.getBean(LifecycleAwareBean.class);
        log.info("Singleton - s1 id={} | s2 id={} | same={}",
                Integer.toHexString(System.identityHashCode(s1)),
                Integer.toHexString(System.identityHashCode(s2)),
                s1 == s2);

        log.info("========== PROTOTYPE SCOPE ==========");
        PrototypeScopedBean p1 = context.getBean(PrototypeScopedBean.class);
        PrototypeScopedBean p2 = context.getBean(PrototypeScopedBean.class);
        log.info("Prototype - p1 id={} | p2 id={} | same={}",
                p1.getInstanceId(), p2.getInstanceId(), p1 == p2);

        log.info("========== LAZY BEAN NUANCE ==========");
        log.info("EagerConsumerBean was created at startup (non-lazy).");
        log.info("LazyBean was forced into existence as its dependency: {}",
                eagerConsumerBean.getLazyBeanDescription());
        log.info("Despite @Lazy on LazyBean, it was instantiated eagerly because a non-lazy bean depends on it.");

        log.info("========== AVAILABLE ENDPOINTS ==========");
        log.info("GET /demo/scopes/singleton        - singleton scope demo");
        log.info("GET /demo/scopes/prototype        - prototype scope demo");
        log.info("GET /demo/scopes/request          - request scope demo (call twice)");
        log.info("GET /demo/async/pool              - @Async on ThreadPoolTaskExecutor");
        log.info("GET /demo/async/virtual           - @Async on virtual-thread executor");
        log.info("GET /demo/async/direct-virtual    - Thread.ofVirtual() direct usage");
        log.info("GET /demo/beans/lazy-nuance       - lazy vs eager nuance");
        log.info("GET /actuator/health              - actuator health (includes taskHealthIndicator)");
        log.info("GET /actuator/taskstatus          - custom actuator endpoint: thread pool stats");
        log.info("GET /actuator/beans               - all registered Spring beans");
    }
}

