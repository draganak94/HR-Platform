package com.hr;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Skills", description = "Operations for managing skills")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @PostMapping
    @Operation(summary = "Add a new skill")
    public ResponseEntity<Skill> addSkill(@RequestBody Skill skill) {
        Skill saved = skillService.addSkill(skill);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    @Operation(summary = "Get all skills")
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(skillService.getAllSkills());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete skill")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        skillService.deleteSkill(id);
        return ResponseEntity.ok().build();
    }
}
