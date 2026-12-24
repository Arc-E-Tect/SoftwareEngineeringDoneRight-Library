package com.example.orders;

import com.example.contract.microcks.AsyncConformanceHarness;
import org.junit.jupiter.api.AfterAll;
import org.testcontainers.containers.ComposeContainer;
import org.testcontainers.containers.wait.strategy.Wait;

import java.io.File;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Optional;

/**
 * Checks what {@link OrderEvents} publishes against the orders contract, with the Microcks of
 * the project's own test environment, compose.yaml, rather than one the harness starts.
 */
class OrderPlacedConformanceTest implements AsyncConformanceHarness {

    /*
     * The harness's @BeforeAll asks microcksEndpoint() for Microcks before any @BeforeAll of
     * this class runs, so the stack starts when the class is loaded, before that.
     * Testcontainers stops it when the JVM exits.
     *
     * The async minion is not waited for: it exits while Microcks is still starting, and
     * Compose restarts it. The harness waits until it is ready for a test.
     */
    private static final ComposeContainer STACK = new ComposeContainer(new File("compose.yaml"))
            .waitingFor("kafka", Wait.forLogMessage(".*Kafka Server started.*", 1))
            .waitingFor("microcks", Wait.forLogMessage(".*Started MicrocksApplication.*", 1))
            .withStartupTimeout(Duration.ofMinutes(5));

    static {
        STACK.start();
    }

    /** The application, publishing to Kafka as the stack publishes it to the host. */
    private final OrderEvents orderEvents = new OrderEvents("localhost:19092");

    @Override
    public Optional<String> microcksEndpoint() {
        return Optional.of("http://localhost:18080");   // Microcks' port, as compose.yaml publishes it
    }

    @Override
    public Path contractFile() {
        return Path.of("build/api-spec/orders/asyncapi.yaml");   // where the Subscriber fetched it
    }

    @Override
    public String endpoint(String suffixedChannel) {
        return "kafka://kafka:9092/" + suffixedChannel + "?startOffset=0";   // as the async minion reaches Kafka
    }

    @Override
    public void publishOrderPlaced(String suffixedChannel) {
        orderEvents.orderPlaced(suffixedChannel, "ORD-1042", 2);
    }

    @AfterAll
    void closeTheApplication() {
        orderEvents.close();
    }
}
