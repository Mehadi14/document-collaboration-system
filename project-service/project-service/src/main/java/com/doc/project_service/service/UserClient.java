package com.doc.project_service.service;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "user-service", url = "http://localhost:8082")
public interface UserClient {


    @GetMapping("/users/{id}")
    Object getUserById(@PathVariable String id,
                       @RequestHeader("Authorization") String token);

}
