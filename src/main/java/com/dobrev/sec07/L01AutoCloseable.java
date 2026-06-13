package com.dobrev.sec07;

import com.dobrev.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.concurrent.Executors;

@Slf4j
public class L01AutoCloseable {

    public static void main(String[] args) {
        var executorService = Executors.newSingleThreadExecutor();
        executorService.submit(L01AutoCloseable::task);
        log.info("main has finished {}.", Thread.currentThread());

        executorService.shutdown();
    }

    private static void task() {
        CommonUtils.sleep(Duration.ofSeconds(1));
        log.info("task has finished {}.", Thread.currentThread());
    }
}
