package com.dobrev.sec08.agregator;

import com.dobrev.sec08.externalservice.Client;
import lombok.AllArgsConstructor;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

@AllArgsConstructor
public class AgregatorService {

    private final ExecutorService executorService;

    public CompletableFuture<ProductDto> getProduct(int id) {
        var product = CompletableFuture.supplyAsync(() -> Client.getProduct(id), executorService)
                .exceptionally(ex -> "product not found ");
        var rating = CompletableFuture.supplyAsync(() -> Client.getRating(id),  executorService)
                .exceptionally(ex -> -1)
                .orTimeout(750, TimeUnit.MILLISECONDS)
                .exceptionally(ex -> -2);

        return product.thenCombine(rating, (p, r) -> new ProductDto(id, p, r));
    }
}
