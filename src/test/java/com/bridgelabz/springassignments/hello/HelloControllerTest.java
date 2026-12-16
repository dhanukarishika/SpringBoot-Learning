package com.bridgelabz.springassignments.hello;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTest {
    @Autowired private MockMvc mockMvc;

    @Test
    void uc1BasicGet() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello from BridgeLabz"));
    }

    @Test
    void uc2QueryParameter() throws Exception {
        mockMvc.perform(get("/hello/query").param("name", "Mark"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Mark from BridgeLabz"));
    }

    @Test
    void uc3PathVariable() throws Exception {
        mockMvc.perform(get("/hello/param/Mark"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Mark from BridgeLabz"));
    }

    @Test
    void uc4PostBody() throws Exception {
        mockMvc.perform(post("/hello/post")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"firstName\":\"Mark\",\"lastName\":\"Taylor\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Mark Taylor from BridgeLabz"));
    }

    @Test
    void uc5PutPathAndQuery() throws Exception {
        mockMvc.perform(put("/hello/put/Mark/").param("lastName", "Taylor"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Mark Taylor from BridgeLabz"));
    }
}
