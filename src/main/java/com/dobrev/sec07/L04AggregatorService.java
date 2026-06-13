package com.dobrev.sec07;

import com.dobrev.sec07.agregator.AgregatorService;
import com.dobrev.sec07.agregator.ProductDto;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

@Slf4j
public class L04AggregatorService {

    public static void main(String[] args) throws Exception {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AgregatorService(executor);

        var futures = IntStream.rangeClosed(1, 50)
                .mapToObj(id -> executor.submit(() -> aggregator.getProduct(id)))
                .toList();

        var list = futures.stream()
                .map(L04AggregatorService::toDto)
                 .toList();

        log.info("product-1: {}", aggregator.getProduct(1));
    }

    private static ProductDto toDto(Future<ProductDto> future) {
        try {
            return future.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
