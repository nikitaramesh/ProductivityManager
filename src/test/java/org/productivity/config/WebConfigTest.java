package org.productivity.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class WebConfigTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void allowCorsFrom4200 () throws Exception {
        mockMvc.perform(
                options("/api")
                        .header("Origin", "http://localhost:4200")
                        .header("Access-Control-Request-Method", "GET")
        )
        .andExpect(status().isOk())
        .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:4200"));
    }

    @Test
    void rejectCorsFromUnknownOrigin () throws Exception {
        mockMvc.perform(
                options("/api")
                        .header("Origin", "http://xyz.com")
                        .header("Access-Control-Request-Method", "GET")
        )
        .andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
    }
}
