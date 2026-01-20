package com.slot.admindoctor.model;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "slots")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Slot {

    @Id
    private String id;
    private String adminId;

    private String doctorId;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private SlotStatus status = SlotStatus.EMPTY;
}