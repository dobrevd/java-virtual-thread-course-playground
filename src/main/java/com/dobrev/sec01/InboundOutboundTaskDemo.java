package com.dobrev.sec01;

import java.util.concurrent.CountDownLatch;

public class InboundOutboundTaskDemo {

    private static final int MAX_PLATFORM = 10;

    public static void main(String[] args) {
        platformThreadDemo2();

    }

    private static void platformThreadDemo1() {
        for (int i = 0; i < MAX_PLATFORM; i++) {
            int taskId = i;
            new Thread(() -> Task.ioIntensive(taskId)).start();
        }
    }

    private static void platformThreadDemo2() {
        var builder = Thread.ofPlatform().name("dd-", 1);
        for (int i = 0; i < MAX_PLATFORM; i++) {
            int taskId = i;
            builder.unstarted(() -> Task.ioIntensive(taskId))
                    .start();
        }
    }

    private static void platformThreadDemo3() throws InterruptedException {
        var latch = new CountDownLatch(MAX_PLATFORM);

        var builder = Thread.ofPlatform().daemon().name("daemon-", 1);
        for (int i = 0; i < MAX_PLATFORM; i++) {
            int taskId = i;
            builder.unstarted(() -> {
                Task.ioIntensive(taskId);
                latch.countDown();
            })
                    .start();
        }
        latch.await();
    }


}
