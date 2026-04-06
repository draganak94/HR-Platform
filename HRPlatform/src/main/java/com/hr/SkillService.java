package com.hr;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SkillService {

    @Autowired
    private SkillDao skillDao;

    public Skill addSkill(Skill skill) {
        return skillDao.save(skill);
    }

    public List<Skill> getAllSkills() {
        return skillDao.findAll();
    }

    public void deleteSkill(Long id) {
        skillDao.deleteById(id);
    }
}
