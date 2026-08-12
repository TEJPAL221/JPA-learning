package com.jpapractice.hospitalmanagement;

import com.jpapractice.hospitalmanagement.Entity.Patient;
import com.jpapractice.hospitalmanagement.Repository.PatientRepository;
import com.jpapractice.hospitalmanagement.Service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private  PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;
    @Test
    public void testPatientRepository(){
        List<Patient> patients=patientRepository.findAll();
        System.out.println(patients);
    }
    @Test
    public void testTransactionMethods(){
        Patient patient=patientService.getPatientById(1L);
        System.out.println(patient);
    }
}
// in test classes the function should also be void return type.
