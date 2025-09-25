package com.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class ChannelAccountController {

        @RequestMapping("/info")
        public String getAccountInfo() {
            return "Channel Account Information";
        }
}
