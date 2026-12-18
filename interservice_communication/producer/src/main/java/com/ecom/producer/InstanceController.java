package com.ecom.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class InstanceController {

    private final String instanceId = String.valueOf(UUID.randomUUID());

    @Value("${server.port}")
    private String port;

    @GetMapping("instance-info")
    public String getInstance(){
        System.out.println("Request received at instance running on port: " + port);
        return "Instance served by Port: "+ port + ". Instance ID: " + instanceId;
    }
}
