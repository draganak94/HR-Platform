package com.hr;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Candidates", description = "Operations for managing job candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping
    @Operation(summary = "Add a new candidate")
    public ResponseEntity<Candidate> addCandidate(@RequestBody Candidate candidate) {
        Candidate saved = candidateService.addCandidate(candidate);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    @Operation(summary = "Get all candidates")
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        return ResponseEntity.ok(candidateService.getAllCandidates());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get candidate by id")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        return candidateService.getCandidateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update candidate")
    public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestBody Candidate candidate) {
        try {
            Candidate updated = candidateService.updateCandidate(id, candidate);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete candidate")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        try {
            candidateService.deleteCandidate(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Search candidates by name")
    public ResponseEntity<List<Candidate>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(candidateService.searchByName(name));
    }

    @GetMapping("/by-skill")
    @Operation(summary = "Search candidates by skill(s)")
    public ResponseEntity<List<Candidate>> searchBySkills(@RequestParam List<String> skills) {
        return ResponseEntity.ok(candidateService.searchBySkills(skills));
    }

    @PostMapping("/{candidateId}/skills/{skillId}")
    @Operation(summary = "Add skill to candidate")
    public ResponseEntity<Candidate> addSkillToCandidate(@PathVariable Long candidateId,
                                                          @PathVariable Long skillId) {
        try {
            Candidate updated = candidateService.addSkillToCandidate(candidateId, skillId);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{candidateId}/skills/{skillId}")
    @Operation(summary = "Remove skill from candidate")
    public ResponseEntity<Candidate> removeSkillFromCandidate(@PathVariable Long candidateId,
                                                               @PathVariable Long skillId) {
        try {
            Candidate updated = candidateService.removeSkillFromCandidate(candidateId, skillId);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
