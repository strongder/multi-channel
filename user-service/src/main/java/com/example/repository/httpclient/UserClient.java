package com.example.repository.httpclient;


import com.example.config.AuthenticationRequestInterceptor;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "user-service", url = "${user.service.url}",
        configuration = AuthenticationRequestInterceptor.class)
public class UserClient {
}
