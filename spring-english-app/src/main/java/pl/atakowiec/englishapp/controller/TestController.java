package pl.atakowiec.englishapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/test/protected")
    public Map<String, String> protectedEndpoint(Principal principal) {
        return Map.of("message", "You are authenticated", "user", principal.getName());
    }
}
