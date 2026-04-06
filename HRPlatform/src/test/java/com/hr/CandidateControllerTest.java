package com.hr;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CandidateController.class)
public class CandidateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CandidateService candidateService;

    private ObjectMapper objectMapper;
    private Candidate candidate;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        candidate = new Candidate();
        candidate.setId(1L);
        candidate.setName("Milan Milanovic");
        candidate.setDateOfBirth(LocalDate.of(1998, 5, 15));
        candidate.setContactNumber("0641234567");
        candidate.setEmail("milan@gmail.com");
    }

    @Test
    void testAddCandidate() throws Exception {
        when(candidateService.addCandidate(any(Candidate.class))).thenReturn(candidate);

        mockMvc.perform(post("/api/candidates")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(candidate)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Milan Milanovic"));
    }

    @Test
    void testGetAllCandidates() throws Exception {
        when(candidateService.getAllCandidates()).thenReturn(Arrays.asList(candidate));

        mockMvc.perform(get("/api/candidates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Milan Milanovic"));
    }

    @Test
    void testGetCandidateById() throws Exception {
        when(candidateService.getCandidateById(1L)).thenReturn(Optional.of(candidate));

        mockMvc.perform(get("/api/candidates/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("milan@gmail.com"));
    }

    @Test
    void testGetCandidateById_notFound() throws Exception {
        when(candidateService.getCandidateById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/candidates/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteCandidate() throws Exception {
        mockMvc.perform(delete("/api/candidates/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchByName() throws Exception {
        when(candidateService.searchByName("milan")).thenReturn(Arrays.asList(candidate));

        mockMvc.perform(get("/api/candidates/search").param("name", "milan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Milan Milanovic"));
    }

    @Test
    void testSearchBySkills() throws Exception {
        when(candidateService.searchBySkills(Arrays.asList("Java")))
                .thenReturn(Arrays.asList(candidate));

        mockMvc.perform(get("/api/candidates/by-skill").param("skills", "Java"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Milan Milanovic"));
    }

    @Test
    void testAddSkillToCandidate() throws Exception {
        Skill skill = new Skill("Java");
        skill.setId(1L);
        candidate.getSkills().add(skill);

        when(candidateService.addSkillToCandidate(1L, 1L)).thenReturn(candidate);

        mockMvc.perform(post("/api/candidates/1/skills/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skills[0].name").value("Java"));
    }

    @Test
    void testRemoveSkillFromCandidate() throws Exception {
        when(candidateService.removeSkillFromCandidate(anyLong(), anyLong())).thenReturn(candidate);

        mockMvc.perform(delete("/api/candidates/1/skills/1"))
                .andExpect(status().isOk());
    }
}
