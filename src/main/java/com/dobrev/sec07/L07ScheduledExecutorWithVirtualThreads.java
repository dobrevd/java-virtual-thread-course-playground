package com.dobrev.sec07;

import com.dobrev.sec07.externalservice.Client;
import com.dobrev.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Slf4j
public class L07ScheduledExecutorWithVirtualThreads {

    public static void main(String[] args) {
        scheduled();
    }

    private static void scheduled() {
        var scheduler = Executors.newSingleThreadScheduledExecutor();
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        try (scheduler; executor) {
            scheduler.scheduleAtFixedRate(() -> {
                executor.submit(() -> printProductInfo(1));
            }, 0, 2, TimeUnit.SECONDS);
            CommonUtils.sleep(Duration.ofSeconds(10));
        }
    }

    private static void printProductInfo(int id) {
        log.info("id: {} => {}", id, Client.getProduct(id));
    }
}
