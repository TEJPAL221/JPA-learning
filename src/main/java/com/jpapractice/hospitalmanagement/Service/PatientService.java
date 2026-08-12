package com.jpapractice.hospitalmanagement.Service;


import com.jpapractice.hospitalmanagement.Entity.Patient;
import com.jpapractice.hospitalmanagement.Repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service

@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    //to enable persistent features
    @Transactional
    public Patient getPatientById(Long id) {
        Patient p1=patientRepository.findById(id).orElseThrow();
        Patient p2=patientRepository.findById(id).orElseThrow();
        //this will automatically update the name because its in transactional state currently by dirty checking
        p1.setName("yoyo");
        return p1;
    }
}
