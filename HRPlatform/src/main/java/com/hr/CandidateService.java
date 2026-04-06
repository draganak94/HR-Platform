package com.hr;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CandidateService {

    @Autowired
    private CandidateDao candidateDao;

    @Autowired
    private SkillDao skillDao;

    public Candidate addCandidate(Candidate candidate) {
        return candidateDao.save(candidate);
    }

    public Candidate updateCandidate(Long id, Candidate updated) {
        Candidate existing = candidateDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + id));

        existing.setName(updated.getName());
        existing.setDateOfBirth(updated.getDateOfBirth());
        existing.setContactNumber(updated.getContactNumber());
        existing.setEmail(updated.getEmail());

        return candidateDao.save(existing);
    }

    public void deleteCandidate(Long id) {
        if (!candidateDao.existsById(id)) {
            throw new RuntimeException("Candidate not found with id: " + id);
        }
        candidateDao.deleteById(id);
    }

    public Optional<Candidate> getCandidateById(Long id) {
        return candidateDao.findById(id);
    }

    public List<Candidate> getAllCandidates() {
        return candidateDao.findAll();
    }

    public List<Candidate> searchByName(String name) {
        return candidateDao.findByNameContainingIgnoreCase(name);
    }

    public List<Candidate> searchBySkills(List<String> skillNames) {
        return candidateDao.findBySkillNames(skillNames);
    }

    public Candidate addSkillToCandidate(Long candidateId, Long skillId) {
        Candidate candidate = candidateDao.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + candidateId));

        Skill skill = skillDao.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));

        if (!candidate.getSkills().contains(skill)) {
            candidate.getSkills().add(skill);
        }

        return candidateDao.save(candidate);
    }

    public Candidate removeSkillFromCandidate(Long candidateId, Long skillId) {
        Candidate candidate = candidateDao.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + candidateId));

        candidate.getSkills().removeIf(s -> s.getId().equals(skillId));

        return candidateDao.save(candidate);
    }
}
