package com.jpapractice.hospitalmanagement;

import com.jpapractice.hospitalmanagement.Entity.Patient;
import com.jpapractice.hospitalmanagement.Repository.PatientRepository;
import com.jpapractice.hospitalmanagement.Service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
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
       // Patient patient=patientService.getPatientById(1L);
       // System.out.println(patient);



        List<Patient> patients=patientRepository.findByEmail("myfirst@gmail.com");
        System.out.println(patients);
        List<Patient> patients1=patientRepository.findByBornAfterDate(LocalDate.of(2001,01,01));
        System.out.println(patients1);
        //Patient patient=patientRepository.findByName("Harish sharma");
        //System.out.println(patient);

        List<Object[]> genderList=patientRepository.countEachGenderType();
        for(Object[] object:genderList){
            System.out.println( (String) object[0]+" "+ object[1]);
        }
        //List<Patient> patients=patientRepository.findByDobAndEmail(LocalDate.of(2004,8,22),"mysecond@gmail.com");
        //System.out.println(patients);

        int rowsAffected=patientRepository.updateNameWithId("Harish Rathore",1L);
        System.out.println(rowsAffected);
    }
}
// in test classes the function should also be void return type.
