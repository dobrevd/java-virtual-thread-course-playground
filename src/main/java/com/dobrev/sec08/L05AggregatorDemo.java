package com.dobrev.sec08;

import com.dobrev.sec08.agregator.AgregatorService;
import com.dobrev.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.concurrent.Executors;

@Slf4j
public class L05AggregatorDemo {

    public static void main(String[] args) {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AgregatorService(executor);

//        log.info("product: {}", aggregator.getProduct(1)
//                .thenAccept(dto -> log.info("product: {}", dto)));

        CommonUtils.sleep(Duration.ofSeconds(2));

    }
}
