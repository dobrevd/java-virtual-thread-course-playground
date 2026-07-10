package com.dobrev.sec09;

import com.dobrev.sec09.controller.DocumentController;
import com.dobrev.sec09.security.scopedvalue.AuthenticationService;
import com.dobrev.sec09.security.scopedvalue.SecurityContextHolder;
import com.dobrev.utils.CommonUtils;

import java.time.Duration;

public class L07DocumentAccessWithScopedValue {

    private static final DocumentController documentController = new DocumentController(SecurityContextHolder::getContext);

    public static void main(String[] args) {
        Thread.ofVirtual().name("admin").start(() -> documentAccessWorkFlow(1, "password"));
        Thread.ofVirtual().name("editor").start(() -> documentAccessWorkFlow(2, "password"));

        CommonUtils.sleep(Duration.ofSeconds(1));
    }

    private static void documentAccessWorkFlow(Integer userId, String password) {
        AuthenticationService.loginAndExecute(userId, password, () -> {
            documentController.read();
            documentController.edit();
            documentController.delete();
        });
    }
}
