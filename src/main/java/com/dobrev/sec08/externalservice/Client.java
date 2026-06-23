package com.dobrev.sec08.externalservice;

import lombok.extern.slf4j.Slf4j;

import java.net.URI;

@Slf4j
public class Client {

    private static final String PRODUCT_REQUEST_FORMAT = "http://localhost:7070/sec01/product/%s";
    private static final String RATING_REQUEST_FORMAT = "http://localhost:7070/sec01/rating/%s";

    public static String getProduct(int id) {
        return callExternalService(PRODUCT_REQUEST_FORMAT.formatted(id));
    }

    public static Integer getRating(int id) {
        return Integer.parseInt(
                callExternalService(RATING_REQUEST_FORMAT.formatted(id))
        );
    }

    private static String callExternalService(String url) {
        log.info("call external service {}.", url);
        try (var stream = URI.create(url).toURL().openStream()) {
            return new String(stream.readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
