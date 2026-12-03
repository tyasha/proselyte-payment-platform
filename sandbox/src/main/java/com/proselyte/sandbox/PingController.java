package com.proselyte.sandbox;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class PingController {

    public record PingResponse(String status) {
    }

    @GetMapping("/ping")
    public PingResponse ping() {
        return new PingResponse("ok");
    }
}
