package com.jpapractice.hospitalmanagement.Repository;

import com.jpapractice.hospitalmanagement.Entity.Patient;
import com.jpapractice.hospitalmanagement.dto.BloodGroupResponseEntity;
import jakarta.transaction.Transactional;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,  Long> {
    Patient findByName(String name);

    List<Patient> findByDobOrEmail(LocalDate dob, String email);

    List<Patient> findByDobAndEmail(LocalDate dob, String email);

    @Query("SELECT p FROM Patient p where p.email=?1")
    List<Patient> findByEmail(@Param("email")String email );

    @Query("select p from Patient p where p.dob>:dob")
    List<Patient> findByBornAfterDate(@Param("dob")LocalDate dob);

    @Query("select new com.jpapractice.hospitalmanagement.dto.BloodGroupResponseEntity(p.gender,"
            + "p.Count(p)) p.gender, count(p) from Patient p group by p.gender")
    //List<Object[]> countEachGenderType();

    List<BloodGroupResponseEntity> countEachType();

    //for writing pure sql queries..
    @Query(value = "select * from patient",nativeQuery = true)
    List<Patient> findAllPatients();

    //necessary to tell jpql that it is update query
    @Transactional
    @Modifying
    @Query("update Patient p set p.name=:name where id=:id")
    int updateNameWithId(@Param("name")String name, @Param("id")Long id);
}
