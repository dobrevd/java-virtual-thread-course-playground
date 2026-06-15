package com.dobrev.sec07;

import com.dobrev.sec07.concurrencyLimiter.ConcurrencyLimiter;
import com.dobrev.sec07.externalservice.Client;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@Slf4j
public class L06ConcurrencyLimitWithSemaphore {
    public static void main(String[] args) throws Exception {
        var factory = Thread.ofVirtual().name("dd", 1).factory();
        var limiter = new ConcurrencyLimiter(Executors.newThreadPerTaskExecutor(factory), 3);
        execute(limiter, 20);
    }

    private static void execute(ConcurrencyLimiter limiter, int taskCount) throws Exception {
        try (limiter) {
            for (int i = 1; i <= taskCount; i++) {
                int j = i;
                limiter.submit(() -> printProductInfo(j));
            }
            log.info("submitted");
        }
    }

    private static String printProductInfo(int id) {
        var product = Client.getProduct(id);
        log.info("Product id {}, productDto {}", id, product);
        return product;
    }
}
