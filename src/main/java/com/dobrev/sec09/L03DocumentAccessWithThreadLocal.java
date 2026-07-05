package com.dobrev.sec09;

import com.dobrev.sec09.controller.DocumentController;
import com.dobrev.sec09.security.threadlocal.AuthenticationService;
import com.dobrev.sec09.security.threadlocal.SecurityContextHolder;

public class L03DocumentAccessWithThreadLocal {

    private static final DocumentController documentController = new DocumentController(SecurityContextHolder::getContext);

    public static void main(String[] args) {
        documentAccessWorkFlow(2, "password");
    }

    private static void documentAccessWorkFlow(Integer userId, String password) {
        AuthenticationService.loginAndExecute(userId, password, () -> {
            documentController.read();
            documentController.edit();
            documentController.delete();
        });
    }
}
