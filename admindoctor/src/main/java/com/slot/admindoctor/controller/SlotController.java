package com.slot.admindoctor.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.slot.admindoctor.model.Slot;
import com.slot.admindoctor.service.SlotService;

@RestController
@RequestMapping("/api/slots")

public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    // Create slot (Admin)
    @PostMapping("/create")
    public Slot createSlot(@RequestParam String adminId,
                           @RequestParam String doctorId,
                           @RequestParam LocalDate date,
                           @RequestParam LocalTime startTime,
                           @RequestParam LocalTime endTime) {

        return slotService.createSlot(adminId, doctorId, date, startTime, endTime);
    }


    // Book slot
    @PutMapping("/book/{slotId}")
    public Slot bookSlot(@PathVariable String slotId) {
        return slotService.bookSlot(slotId);
    }

    // Cancel slot
    @PutMapping("/cancel/{slotId}")
    public Slot cancelSlot(@PathVariable String slotId) {
        return slotService.cancelSlot(slotId);
    }

    // Reschedule slot
    @PutMapping("/reschedule/{slotId}")
    public Slot rescheduleSlot(@PathVariable String slotId,
                               @RequestParam LocalDate newDate,
                               @RequestParam LocalTime newStartTime,
                               @RequestParam LocalTime newEndTime) {

        return slotService.rescheduleSlot(slotId, newDate, newStartTime, newEndTime);
    }

    // Get slots by doctor
    @GetMapping("/doctor/{doctorId}")
    public List<Slot> getSlotsByDoctor(@PathVariable String doctorId) {
        return slotService.getSlotsByDoctor(doctorId);
    }
}
