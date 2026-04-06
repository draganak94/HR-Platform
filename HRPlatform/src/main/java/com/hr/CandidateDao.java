package com.hr;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CandidateDao extends JpaRepository<Candidate, Long> {

    List<Candidate> findByNameContainingIgnoreCase(String name);

    @Query("SELECT DISTINCT c FROM Candidate c JOIN c.skills s WHERE s.name IN :skillNames")
    List<Candidate> findBySkillNames(@Param("skillNames") List<String> skillNames);
}
