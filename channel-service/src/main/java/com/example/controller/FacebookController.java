package com.example.controller;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/facebook")
public class FacebookController {

    @Value("${facebook.app.id}")
    private String appId;

    @Value("${facebook.app.secret}")
    private String appSecret;

    @Value("${facebook.redirect-uri}")
    private String redirectUri;

    @GetMapping("/auth/url")
    public ResponseEntity<?> getUrl(HttpSession session) {
        String state = UUID.randomUUID().toString();
        session.setAttribute("FB_OAUTH_STATE", state);

        String scope = "pages_show_list,pages_read_engagement,pages_manage_posts,pages_read_user_content,pages_manage_engagement,public_profile,email";

        String url = "https://www.facebook.com/v21.0/dialog/oauth?" +
                "client_id=" + appId +
                "&redirect_uri=" + redirectUri +
                "&state=" + state +
                "&scope=" + scope;
        Map<String, String> response = Map.of("url", url);
        return ResponseEntity.ok(response);
    }


//    @GetMapping("/callback")
//    public void facebookCallback(HttpServletRequest request) {
//        // Implementation for handling the callback from Facebook after user authorization
//        String code = request.getParameter("code");
//        request.getSession().
//    }
}
