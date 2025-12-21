package com.hrsh.orderengine.orderexecutionengine.service;

@Service
public class QueueService {
    @Async
    public void submit(Runnable task) {
        task.run();
    }
}
