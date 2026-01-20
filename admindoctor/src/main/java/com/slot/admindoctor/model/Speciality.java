package com.slot.admindoctor.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "specialities")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Speciality {

    @Id
    private String id;

    private String name;   
}