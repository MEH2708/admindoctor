package com.slot.admindoctor.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.slot.admindoctor.messaging.SlotNotificationProducer;
import com.slot.admindoctor.model.Slot;
import com.slot.admindoctor.model.SlotStatus;
import com.slot.admindoctor.repository.SlotRepository;

@Service
public class SlotService {

    private final SlotRepository slotRepository;
    private final SlotNotificationProducer notificationProducer;

    public SlotService(SlotRepository slotRepository,
                       SlotNotificationProducer notificationProducer) {
        this.slotRepository = slotRepository;
        this.notificationProducer = notificationProducer;
    }

    // Admin creates slot
    public Slot createSlot(String adminId, String doctorId,
                           LocalDate date, LocalTime startTime, LocalTime endTime) {

        Slot slot = new Slot();
        slot.setAdminId(adminId);
        slot.setDoctorId(doctorId);
        slot.setDate(date);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);
        slot.setStatus(SlotStatus.EMPTY);

        return slotRepository.save(slot);
    }

    // Admin books slot
    public Slot bookSlot(String slotId) {
        Slot slot = getSlot(slotId);

        if (slot.getStatus() != SlotStatus.EMPTY) {
            throw new RuntimeException("Slot not available");
        }

        slot.setStatus(SlotStatus.BOOKED);
        Slot savedSlot = slotRepository.save(slot);

        // 🔔 ASYNC STRING NOTIFICATION
        notificationProducer.sendNotification(
                "Slot " + savedSlot.getId()
                        + " BOOKED for Doctor " + savedSlot.getDoctorId()
        );

        return savedSlot;
    }

    // Admin cancels slot
    public Slot cancelSlot(String slotId) {
        Slot slot = getSlot(slotId);

        if (slot.getStatus() != SlotStatus.BOOKED) {
            throw new RuntimeException("Only booked slots can be cancelled");
        }

        slot.setStatus(SlotStatus.CANCELLED);
        Slot savedSlot = slotRepository.save(slot);

        notificationProducer.sendNotification(
                "Slot " + savedSlot.getId() + " CANCELLED"
        );

        return savedSlot;
    }

    // Admin reschedules slot
    public Slot rescheduleSlot(String slotId, LocalDate newDate,
                               LocalTime newStartTime, LocalTime newEndTime) {

        Slot slot = getSlot(slotId);

        if (slot.getStatus() != SlotStatus.BOOKED) {
            throw new RuntimeException("Only booked slots can be rescheduled");
        }

        slot.setDate(newDate);
        slot.setStartTime(newStartTime);
        slot.setEndTime(newEndTime);
        slot.setStatus(SlotStatus.RESCHEDULED);

        Slot savedSlot = slotRepository.save(slot);

        notificationProducer.sendNotification(
                "Slot " + savedSlot.getId() + " RESCHEDULED"
        );

        return savedSlot;
    }

    public List<Slot> getSlotsByDoctor(String doctorId) {
        return slotRepository.findByDoctorId(doctorId);
    }

    private Slot getSlot(String slotId) {
        return slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
    }
}

