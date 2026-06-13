package com.dobrev.sec07;

import com.dobrev.sec07.externalservice.Client;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

@Slf4j
public class L03AccessResponseUsingFuture {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        try(var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var future1 = executor.submit(() -> Client.getProduct(1));
            var future2 = executor.submit(() -> Client.getProduct(2));
            var future3 = executor.submit(() -> Client.getProduct(3));

            log.info("product - 1: {}", future1.get());
            log.info("product - 2: {}", future2.get());
            log.info("product - 3: {}", future3.get());
        }
    }
}
