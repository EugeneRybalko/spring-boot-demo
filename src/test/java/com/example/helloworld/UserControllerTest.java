package com.example.helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldAddUserWithAuth() throws Exception {
        this.mockMvc.perform(get("/api/users/add")
                .param("u", "Yevhenii")
                .header("Authorization", "super-secret-admin-token-12345"))
                .andExpect(status().isOk())
                .andExpect(content().string("User added successfully"));
    }

    @Test
    public void shouldDenyAddUserWithWrongAuth() throws Exception {
        this.mockMvc.perform(get("/api/users/add")
                .param("u", "Yevhenii")
                .header("Authorization", "wrong-token"))
                .andExpect(status().isOk())
                .andExpect(content().string("Unauthorized"));
    }

    @Test
    public void shouldExportAddedUsers() throws Exception {
        // Pre-add a user via HTTP call
        this.mockMvc.perform(get("/api/users/add")
                .param("u", "Developer")
                .header("Authorization", "super-secret-admin-token-12345"));

        this.mockMvc.perform(get("/api/users/export"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Developer")));
    }
}
