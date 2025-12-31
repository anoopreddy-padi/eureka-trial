package com.example.service1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class Service1Controller {
    
    @GetMapping("")
    public ResponseEntity<String> getService1(){
        return ResponseEntity.ok("From service1");
    }
}
