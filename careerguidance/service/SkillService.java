
package com.careerguidance.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.careerguidance.entity.Skill;
import com.careerguidance.repository.SkillRepository;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    // Add new skill
    public Skill addSkill(Skill skill) {

        if (skillRepository.existsBySkillName(skill.getSkillName())) {
            throw new RuntimeException("Skill already exists");
        }

        return skillRepository.save(skill);
    }

    // Get all skills
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    // Get skill by ID
    public Skill getSkillById(Long id) {

        return skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found"));
    }

    // Update skill
    public Skill updateSkill(Long id, Skill updatedSkill) {

        Skill existingSkill = getSkillById(id);

        existingSkill.setSkillName(updatedSkill.getSkillName());
        existingSkill.setCategory(updatedSkill.getCategory());
        existingSkill.setDescription(updatedSkill.getDescription());
        existingSkill.setAssessmentQuestions(
                updatedSkill.getAssessmentQuestions());

        return skillRepository.save(existingSkill);
    }

    // Delete skill
    public void deleteSkill(Long id) {

        if (!skillRepository.existsById(id)) {
            throw new RuntimeException("Skill not found");
        }

        skillRepository.deleteById(id);
    }
}
