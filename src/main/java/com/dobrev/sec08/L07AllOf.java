package com.dobrev.sec08;

import com.dobrev.sec08.agregator.AgregatorService;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

@Slf4j
public class L07AllOf {

    public static void main(String[] args) {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AgregatorService(executor);

        var futures = IntStream.rangeClosed(1, 50)
                .mapToObj(id -> CompletableFuture.supplyAsync(() -> aggregator.getProduct(id), executor))
                .toList();

        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();

        var list = futures.stream()
                .map(CompletableFuture::join)
                .toList();

        log.info("list: {}", list);

    }
}
