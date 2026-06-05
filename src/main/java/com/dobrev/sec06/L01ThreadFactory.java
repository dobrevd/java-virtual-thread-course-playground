package com.dobrev.sec06;

import com.dobrev.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.concurrent.ThreadFactory;

@Slf4j
public class L01ThreadFactory {

    public static void main(String[] args) {
        demo(Thread.ofVirtual().name("dd", 1).factory());

        CommonUtils.sleep(Duration.ofSeconds(3));
    }

    private static void demo(ThreadFactory factory) {
        for (int i = 0; i < 3; i++) {
            var thread = factory.newThread(() -> {
                log.info("thread-{} is starting {}.", Thread.currentThread().getName(), Thread.currentThread());
                var childThread = factory.newThread(() -> {
                    log.info("child thread-{} is starting {}.", Thread.currentThread().getName(), Thread.currentThread());
                    CommonUtils.sleep(Duration.ofSeconds(2));
                    log.info("child thread-{} has finished {}.", Thread.currentThread().getName(), Thread.currentThread());
                });
                childThread.start();
                log.info("thread-{} has finished {}.", Thread.currentThread().getName(), Thread.currentThread());
            });
            thread.start();
        }
    }
}
