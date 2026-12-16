package com.bridgelabz.springassignments.hello;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void uc5PutPathAndQuery() throws Exception {
        mockMvc.perform(put("/hello/put/Mark/").param("lastName", "Taylor"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Mark Taylor from BridgeLabz"));
    }
}
