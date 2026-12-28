package com.get.student.controller;

import com.get.student.dto.GradeResponse;
import com.get.student.service.GradeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GradeController.class)
class GradeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GradeService gradeService;

    @Test
    void shouldReturnGradeEndpointResponse() throws Exception {
        when(gradeService.getGrade(1L))
                .thenReturn(new GradeResponse(
                        1L, "Arun", 85, "DISTINCTION"));

        mockMvc.perform(get("/api/v1/students/1/grade")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName").value("Arun"))
                .andExpect(jsonPath("$.marks").value(85))
                .andExpect(jsonPath("$.grade").value("DISTINCTION"));
    }
}