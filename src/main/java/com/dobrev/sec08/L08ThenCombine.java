package com.dobrev.sec08;

import com.dobrev.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
public class L08ThenCombine {


    public static void main(String[] args) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var cf1 = getDeltaAirfare(executor);
            var cf2 = getFrontierAirfare(executor);
            var bestDeal = cf1.thenCombine(cf2, (a, b) -> a.amount <= b.amount ? a : b)
                    .thenApply(af -> new Airfare(af.airplane, (int) (af.amount * (0.9))));

            bestDeal.thenAccept(af -> log.info("best deal={}", af))
                    .join();
        }
    }

    private static CompletableFuture<Airfare> getDeltaAirfare(ExecutorService executor) {
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100, 1000);
            CommonUtils.sleep(Duration.ofMillis(random));
            log.info("Delta={}", random);
            return new Airfare("Delta", random);
        }, executor);
    }

    private static CompletableFuture<Airfare> getFrontierAirfare(ExecutorService executor) {
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100, 1000);
            CommonUtils.sleep(Duration.ofMillis(random));
            log.info("Frontier={}", random);
            return new Airfare("Frontier", random);
        }, executor);
    }

    record Airfare(String airplane, int amount) {
    }
}
