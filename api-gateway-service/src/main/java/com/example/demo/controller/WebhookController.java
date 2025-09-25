package com.example.demo.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private static final String VERIFY_TOKEN = "my_token_key"; // token bạn đặt trong FB Developer

    // Facebook sẽ gọi GET để verify
    @GetMapping
    public String verifyWebhook(
            @RequestParam(name = "hub.mode", required = false) String mode,
            @RequestParam(name = "hub.verify_token", required = false) String token,
            @RequestParam(name = "hub.challenge", required = false) String challenge) {

        if (mode != null && token != null) {
            if (mode.equals("subscribe") && token.equals(VERIFY_TOKEN)) {
                // Trả về challenge cho FB
                return challenge;
            } else {
                return "Verification token mismatch";
            }
        }
        System.out.println("Webhook verified successfully.");
        return "Hello, this is webhook endpoint!";
    }

    // Nhận event khi có tin nhắn
    @PostMapping
    public ResponseEntity<String> handleMessage(@RequestBody String payload) {
        System.out.println("Webhook payload: " + payload);
        return ResponseEntity.ok("EVENT_RECEIVED");
    }
}