package com.hrsh.orderengine.orderexecutionengine.config;

import java.util.concurrent.Executor;


@Configuration
@EnableAsync
public class AsyncConfig {
    @Bean
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor exec = new ThreadPoolTaskExecutor();
        exec.setCorePoolSize(5);
        exec.setMaxPoolSize(10);
        exec.setQueueCapacity(100);
        exec.initialize();
        return exec;
    }
}
