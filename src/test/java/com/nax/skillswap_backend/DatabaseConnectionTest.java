package com.nax.skillswap_backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:mysql://avnadmin:AVNS_NSO1Nyhzb9JeusoaQYQ@skillswapdb-asifrejamondal6-0937.c.aivencloud.com:14486/defaultdb?ssl-mode=REQUIRED",
        "spring.jpa.hibernate.ddl-auto=update"
})

class DatabaseConnectionTest {

    @Test
    void contextLoads() {
        // This test verifies that the Spring context loads successfully
        // If there are any configuration issues, this test will fail
    }
}
