package com.dobrev.sec07;

import com.dobrev.sec07.externalservice.Client;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Slf4j
public class L05ConcurrencyLimit {
    public static void main(String[] args) {
        execute(Executors.newFixedThreadPool(5), 20);
    }

    private static void execute(ExecutorService executor, int taskCount) {
        try (executor) {
            for (int i = 1; i <= taskCount; i++) {
                int j = i;
                executor.submit(() -> printProductInfo(j));
            }
            log.info("submitted");
        }
    }

    private static void printProductInfo(int id) {
        log.info("Product id {}, productDto {}", id, Client.getProduct(id));
    }
}
