package com.actionplatformplayground.web_java_spring.api;

import com.actionplatformplayground.web_java_spring.Version;
import com.actionplatformplayground.web_java_spring.dto.Health;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Health. Every API exposes it at the root. */
@RestController
public class HealthController {
    @GetMapping("/health")
    public Health health() {
        return new Health("ok", Version.VERSION);
    }
}
