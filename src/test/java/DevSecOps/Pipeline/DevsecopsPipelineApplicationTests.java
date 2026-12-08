package DevSecOps.Pipeline;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class DevsecopsPipelineApplicationTests {

    private final ApiController controller = new ApiController();

    @Test
    void testHealthEndpoint() {
        Map<String, String> response = controller.health();

        assertEquals("UP", response.get("status"));
    }

    @Test
    void testMessageEndpoint() {
        Map<String, String> response = controller.message();

        assertEquals("success", response.get("status"));

        assertEquals(
            "DevSecOps Pipeline is running successfully!",
            response.get("message")
        );
    }
}