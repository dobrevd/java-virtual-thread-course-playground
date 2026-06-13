package com.dobrev.sec07.agregator;

import com.dobrev.sec07.externalservice.Client;
import lombok.AllArgsConstructor;

import java.util.concurrent.ExecutorService;

@AllArgsConstructor
public class AgregatorService {

    private final ExecutorService executorService;

    public ProductDto getProduct(int id) throws Exception {
        var product = executorService.submit(() -> Client.getProduct(id));
        var rating = executorService.submit(() -> Client.getRating(id));
        return new ProductDto(id, product.get(), rating.get());
    }
}
