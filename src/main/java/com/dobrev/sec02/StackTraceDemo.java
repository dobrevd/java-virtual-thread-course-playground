package com.dobrev.sec02;

import com.dobrev.utils.CommonUtils;

import java.time.Duration;

public class StackTraceDemo {

    public static void main(String[] args) {
        var builder = Thread.ofPlatform();
        var builder1 = Thread.ofVirtual().name("virtual-", 1);
        demo(builder1);
        CommonUtils.sleep(Duration.ofSeconds(2));
    }

    private static void demo(Thread.Builder builder) {
        for (int i = 1; i <= 20; i++) {
            int j = i;
            builder.start(() -> Task.execute(j));
        }
    }
}
