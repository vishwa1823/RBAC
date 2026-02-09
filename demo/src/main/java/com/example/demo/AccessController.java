package com.example.demo;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccessController {

    private final AccessService accessService;

    public AccessController(AccessService accessService) {
        this.accessService = accessService;
    }

    @GetMapping("/check")
    public String checkAccess(@RequestParam String username,
                              @RequestParam String permission) {

        boolean allowed = accessService.canAccess(username, permission);
        return allowed ? "ALLOWED" : "DENIED";
    }
}

