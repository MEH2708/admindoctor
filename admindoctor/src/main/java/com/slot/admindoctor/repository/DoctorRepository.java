package com.slot.admindoctor.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.slot.admindoctor.model.Doctor;

public interface DoctorRepository extends MongoRepository<Doctor, String> {

    List<Doctor> findBySpecialityId(String specialityId);
}