package com.kamal.project.mediguard.repository;

import com.kamal.project.mediguard.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
}
