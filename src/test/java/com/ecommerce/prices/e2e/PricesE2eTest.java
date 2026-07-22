package com.ecommerce.prices.e2e;

import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(webEnvironment = RANDOM_PORT)
class PricesE2eTest {

    @LocalServerPort
    private int port;

    @Karate.Test
    Karate prices() {
        return Karate.run("classpath:karate/prices.feature").systemProperty("karate.port", String.valueOf(port));
    }
}