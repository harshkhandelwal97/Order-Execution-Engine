package com.hrsh.orderengine.orderexecutionengine.service;

import java.util.UUID;

@EnableRetry
@Service
public class ExecutionService {

    @Retryable(
            maxAttempts = 3,
            backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public String execute(String dex) throws InterruptedException {
        if (Math.random() < 0.3) {
            throw new RuntimeException("Network failure");
        }
        Thread.sleep(2000);
        return UUID.randomUUID().toString();
    }
}

