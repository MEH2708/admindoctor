package com.slot.admindoctor.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.slot.admindoctor.model.Speciality;

public interface SpecialityRepository extends MongoRepository<Speciality, String> {

}
