package com.hr;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CandidateServiceTest {

    @Mock
    private CandidateDao candidateDao;

    @Mock
    private SkillDao skillDao;

    @InjectMocks
    private CandidateService candidateService;

    private Candidate candidate;
    private Skill skill;

    @BeforeEach
    void setUp() {
        skill = new Skill("Java programming");
        skill.setId(1L);

        candidate = new Candidate();
        candidate.setId(1L);
        candidate.setName("Marko Markovic");
        candidate.setDateOfBirth(LocalDate.of(1998, 5, 15));
        candidate.setContactNumber("0641234567");
        candidate.setEmail("marko@gmail.com");
    }

    @Test
    void testAddCandidate() {
        when(candidateDao.save(any(Candidate.class))).thenReturn(candidate);

        Candidate result = candidateService.addCandidate(candidate);

        assertNotNull(result);
        assertEquals("Marko Markovic", result.getName());
        verify(candidateDao, times(1)).save(candidate);
    }

    @Test
    void testGetAllCandidates() {
        List<Candidate> list = Arrays.asList(candidate);
        when(candidateDao.findAll()).thenReturn(list);

        List<Candidate> result = candidateService.getAllCandidates();

        assertEquals(1, result.size());
        assertEquals("Marko Markovic", result.get(0).getName());
    }

    @Test
    void testSearchByName() {
        when(candidateDao.findByNameContainingIgnoreCase("marko")).thenReturn(Arrays.asList(candidate));

        List<Candidate> result = candidateService.searchByName("marko");

        assertEquals(1, result.size());
    }

    @Test
    void testSearchBySkills() {
        when(candidateDao.findBySkillNames(Arrays.asList("Java programming"))).thenReturn(Arrays.asList(candidate));

        List<Candidate> result = candidateService.searchBySkills(Arrays.asList("Java programming"));

        assertEquals(1, result.size());
    }

    @Test
    void testUpdateCandidate() {
        Candidate updated = new Candidate();
        updated.setName("Marko Petrovic");
        updated.setEmail("marko2@gmail.com");
        updated.setContactNumber("0651234567");
        updated.setDateOfBirth(LocalDate.of(1998, 5, 15));

        when(candidateDao.findById(1L)).thenReturn(Optional.of(candidate));
        when(candidateDao.save(any(Candidate.class))).thenReturn(candidate);

        Candidate result = candidateService.updateCandidate(1L, updated);

        assertNotNull(result);
        verify(candidateDao, times(1)).save(any(Candidate.class));
    }

    @Test
    void testUpdateCandidate_notFound() {
        when(candidateDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> candidateService.updateCandidate(99L, candidate));
    }

    @Test
    void testDeleteCandidate() {
        when(candidateDao.existsById(1L)).thenReturn(true);
        doNothing().when(candidateDao).deleteById(1L);

        candidateService.deleteCandidate(1L);

        verify(candidateDao, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteCandidate_notFound() {
        when(candidateDao.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> candidateService.deleteCandidate(99L));
    }

    @Test
    void testAddSkillToCandidate() {
        when(candidateDao.findById(1L)).thenReturn(Optional.of(candidate));
        when(skillDao.findById(1L)).thenReturn(Optional.of(skill));
        when(candidateDao.save(any(Candidate.class))).thenReturn(candidate);

        Candidate result = candidateService.addSkillToCandidate(1L, 1L);

        assertNotNull(result);
        assertTrue(result.getSkills().contains(skill));
    }

    @Test
    void testRemoveSkillFromCandidate() {
        candidate.getSkills().add(skill);
        when(candidateDao.findById(1L)).thenReturn(Optional.of(candidate));
        when(candidateDao.save(any(Candidate.class))).thenReturn(candidate);

        Candidate result = candidateService.removeSkillFromCandidate(1L, 1L);

        assertNotNull(result);
        verify(candidateDao, times(1)).save(candidate);
    }
}
