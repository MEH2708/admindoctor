package com.slot.admindoctor.service;

import com.slot.admindoctor.model.Doctor;
import com.slot.admindoctor.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getDoctorsBySpeciality(String specialityId) {
        return doctorRepository.findBySpecialityId(specialityId);
    }
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

}
