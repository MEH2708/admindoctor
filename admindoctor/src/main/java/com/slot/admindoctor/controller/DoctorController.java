package com.slot.admindoctor.controller;


import com.slot.admindoctor.model.Doctor;
import com.slot.admindoctor.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")

public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Create doctor
    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.createDoctor(doctor);
    }

    // Get doctors by speciality
    @GetMapping("/speciality/{specialityId}")
    public List<Doctor> getDoctorsBySpeciality(@PathVariable String specialityId) {
        return doctorService.getDoctorsBySpeciality(specialityId);
    }
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

}
