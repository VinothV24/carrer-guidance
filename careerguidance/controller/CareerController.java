
package com.careerguidance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.careerguidance.entity.Career;
import com.careerguidance.service.CareerService;

@RestController
@RequestMapping("/api/careers")
public class CareerController {

    private final CareerService careerService;

    public CareerController(CareerService careerService) {
        this.careerService = careerService;
    }

    // Get all careers
    @GetMapping
    public ResponseEntity<List<Career>> getAllCareers() {
        return ResponseEntity.ok(careerService.getAllCareers());
    }

    // Get career by ID
    @GetMapping("/{id}")
    public ResponseEntity<Career> getCareerById(@PathVariable Long id) {
        return ResponseEntity.ok(careerService.getCareerById(id));
    }

    // Add new career
    @PostMapping
    public ResponseEntity<Career> addCareer(@RequestBody Career career) {
        Career savedCareer = careerService.addCareer(career);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCareer);
    }

    // Update career
    @PutMapping("/{id}")
    public ResponseEntity<Career> updateCareer(
            @PathVariable Long id,
            @RequestBody Career career) {

        return ResponseEntity.ok(careerService.updateCareer(id, career));
    }

    // Delete career
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCareer(@PathVariable Long id) {
        careerService.deleteCareer(id);
        return ResponseEntity.ok("Career deleted successfully");
    }
}
