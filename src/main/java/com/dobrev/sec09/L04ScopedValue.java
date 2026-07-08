package com.dobrev.sec09;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class L04ScopedValue {
    private static final ScopedValue<String> SESSION_TOKEN = ScopedValue.newInstance();

    public static void main(String[] args) {
        ScopedValue.where(SESSION_TOKEN, "session-1")
                .run(L04ScopedValue::checkBinding);
    }

    private static void checkBinding(){
        log.info("Is bound: {}", SESSION_TOKEN.isBound());
        log.info("value: {}", SESSION_TOKEN.get());
    }
}
