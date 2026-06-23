package com.dobrev.sec08;

import com.dobrev.sec08.externalservice.Client;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

@Slf4j
public class L04GetProducts {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        try(var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var future1 = CompletableFuture.supplyAsync(() -> Client.getProduct(1), executor);
            var future2 = CompletableFuture.supplyAsync(() -> Client.getProduct(2), executor);
            var future3 = CompletableFuture.supplyAsync(() -> Client.getProduct(3), executor);

            log.info("product - 1: {}", future1.get());
            log.info("product - 2: {}", future2.get());
            log.info("product - 3: {}", future3.get());
        }
    }
}
