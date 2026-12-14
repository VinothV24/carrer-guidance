
package com.careerguidance.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.careerguidance.entity.Career;
import com.careerguidance.repository.CareerRepository;

@Service
public class CareerService {

    private final CareerRepository careerRepository;

    public CareerService(CareerRepository careerRepository) {
        this.careerRepository = careerRepository;
    }

    // Add new career
    public Career addCareer(Career career) {

        if (careerRepository.existsByCareerName(career.getCareerName())) {
            throw new RuntimeException("Career already exists");
        }

        return careerRepository.save(career);
    }

    // Get all careers
    public List<Career> getAllCareers() {
        return careerRepository.findAll();
    }

    // Get career by ID
    public Career getCareerById(Long id) {

        return careerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Career not found"));
    }

    // Update career
    public Career updateCareer(Long id, Career updatedCareer) {

        Career existingCareer = getCareerById(id);

        existingCareer.setCareerName(updatedCareer.getCareerName());
        existingCareer.setDescription(updatedCareer.getDescription());
        existingCareer.setRequiredSkills(updatedCareer.getRequiredSkills());
        existingCareer.setEducationRequirement(
                updatedCareer.getEducationRequirement());

        return careerRepository.save(existingCareer);
    }

    // Delete career
    public void deleteCareer(Long id) {

        if (!careerRepository.existsById(id)) {
            throw new RuntimeException("Career not found");
        }

        careerRepository.deleteById(id);
    }
}
