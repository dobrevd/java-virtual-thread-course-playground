package com.dobrev.sec03;

import com.dobrev.utils.CommonUtils;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Task {

    public static void cpuIntensive(int i) {
        log.info("starting CPU task. Thread info: {}", Thread.currentThread());
        var timeTaken = CommonUtils.timer(() -> Task.findFib(i));
        log.info("CPU task finished {} ms", timeTaken);
    }

    public static long findFib(long input) {
        if (input < 2) {
            return input;
        } else {
            return findFib(input - 1) + findFib(input - 2);
        }
    }
}
