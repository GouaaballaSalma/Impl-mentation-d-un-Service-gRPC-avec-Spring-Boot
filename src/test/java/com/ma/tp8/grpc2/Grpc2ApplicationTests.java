package com.ma.tp8.grpc2;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import java.net.ServerSocket;

@SpringBootTest
@DisabledIfEnvironmentVariable(named = "SKIP_GRPC_TESTS", matches = "true")
class Grpc2ApplicationTests {

    private static boolean isPortAvailable(int port) {
        try (ServerSocket ignored = new ServerSocket(port)) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Test
    void contextLoads() {
        assumeTrue(isPortAvailable(9090), "gRPC port 9090 is already in use; skipping test.");
        // actual test (will only run if port 9090 is available)
    }
}
