package com.example.service3;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import org.springframework.cloud.client.discovery.DiscoveryClient;


@RestController
@RequestMapping("/api/demo")
public class Service3Controller {

    private DiscoveryClient discoveryClient;
    private RestTemplate restTemplate;

    @Autowired
    public Service3Controller(DiscoveryClient discoveryClient, RestTemplate restTemplate){
        this.discoveryClient=discoveryClient;
        this.restTemplate=restTemplate;
    }
    
    @GetMapping("/service1")
    public ResponseEntity<String> getService3(){
        List<ServiceInstance> serviceInstances = discoveryClient.getInstances("service1");
        
        ServiceInstance instance = serviceInstances.get(0);

        String url = instance.getUri() + "/api/demo";
        System.out.println(url);

        String response = restTemplate.getForObject(url,String.class);

        return ResponseEntity.ok(response);

    }

    @GetMapping("")
    public ResponseEntity<String> getService(){
        return ResponseEntity.ok("From service3");

    }

}
