package com.codegym.springblogjpa.controller;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.codegym.springblogjpa.service.IBlogService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

@WebMvcTest(BlogController.class)
public class BlogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IBlogService blogService;

    @Test
    public void testListPagedBlogs() throws Exception {
        mockMvc.perform(get("/page").param("page", "1"))
                .andExpect(status().isOk());
    }

    @Test
    public void testListPagedBlogsWithoutPageParam() throws Exception {
        mockMvc.perform(get("/page"))
                .andExpect(status().isOk());
    }

    @Test
    public void testSearchBlogsWithQuery() throws Exception {
        mockMvc.perform(get("/search").param("search", "authorName"))
                .andExpect(status().isOk());
    }

    @Test
    public void testSearchBlogsWithoutQuery() throws Exception {
        mockMvc.perform(get("/search"))
                .andExpect(status().isOk());
    }

    @Test
    public void testCreateFormAccess() throws Exception {
        mockMvc.perform(get("/create"))
                .andExpect(status().isForbidden()); // Assuming role-based access control
    }

    @Test
    public void testServiceInteraction() {
        // Example usage of the mocked service
        verify(blogService, never()).findAll(Mockito.any());
    }

    @Test
    public void testServiceInteractionForFindAll() {
        // Verify that the service method is not called during initialization
        verify(blogService, never()).findAll(Mockito.any());
    }
}
