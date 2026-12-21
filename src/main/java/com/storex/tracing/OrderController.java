package com.storex.tracing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @PostMapping("/checkout")
    public ResponseEntity<String> checkout(@RequestParam(defaultValue = "guest") String user) {
        log.info("Starting checkout flow for user={}", user);
        log.warn("Validating payment balance for user={}", user);
        log.error("Transaction Failed for user={}", user);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Checkout failed for user: " + user);
    }
}