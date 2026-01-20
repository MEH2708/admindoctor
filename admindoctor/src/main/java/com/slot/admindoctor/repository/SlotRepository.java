package com.slot.admindoctor.repository;


import com.slot.admindoctor.model.Slot;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface SlotRepository extends MongoRepository<Slot, String> {

    List<Slot> findByDoctorId(String doctorId);

    List<Slot> findByDoctorIdAndDate(String doctorId, LocalDate date);
}
