
package com.careerguidance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.careerguidance.entity.Career;

@Repository
public interface CareerRepository extends JpaRepository<Career, Long> {

    Optional<Career> findByCareerName(String careerName);

    boolean existsByCareerName(String careerName);

}
