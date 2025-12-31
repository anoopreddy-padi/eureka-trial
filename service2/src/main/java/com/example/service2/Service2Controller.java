package com.example.service2;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class Service2Controller {
    
    @GetMapping("")
    public ResponseEntity<String> getService2(){
        return ResponseEntity.ok("From service2");
    }
}
