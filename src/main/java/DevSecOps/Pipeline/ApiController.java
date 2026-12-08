package DevSecOps.Pipeline;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/api/message")
    public Map<String, String> message() {
        return Map.of(
            "message", "DevSecOps Pipeline is running successfully!",
            "status", "success"
        );
    }
}