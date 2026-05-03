package com.dobrev.sec03;

import java.util.concurrent.CountDownLatch;

public class CPUTaskDemo {

    private static final int TASKS_FINAL = 3 * Runtime.getRuntime().availableProcessors();

    public static void main(String[] args) {
        demo(Thread.ofVirtual());
    }

    private static void demo(Thread.Builder builder) {
        var latch = new CountDownLatch(TASKS_FINAL);
        for (int i = 0; i < TASKS_FINAL; i++) {
            builder.start(() -> {
                        Task.cpuIntensive(45);
                        latch.countDown();
                    });
        }
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
