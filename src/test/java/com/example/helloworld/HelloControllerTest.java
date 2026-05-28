package com.example.helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldReturnPersonalizedGreeting() throws Exception {
        this.mockMvc.perform(get("/api/hello").param("name", "Ivan"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Ivan"));
    }

    @Test
    public void shouldReturnBadRequestWhenNameMissing() throws Exception {
        this.mockMvc.perform(get("/api/hello"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Name parameter is required"));
    }

    @Test
    public void shouldReturnBadRequestWhenNameEmpty() throws Exception {
        this.mockMvc.perform(get("/api/hello").param("name", ""))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Name parameter is required"));
    }

    @Test
    public void shouldReturnBadRequestWhenNameWhitespace() throws Exception {
        this.mockMvc.perform(get("/api/hello").param("name", "   "))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Name parameter is required"));
    }
}
