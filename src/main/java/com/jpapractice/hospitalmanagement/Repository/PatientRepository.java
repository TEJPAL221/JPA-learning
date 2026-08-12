package com.jpapractice.hospitalmanagement.Repository;

import com.jpapractice.hospitalmanagement.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,  Long> {
}
