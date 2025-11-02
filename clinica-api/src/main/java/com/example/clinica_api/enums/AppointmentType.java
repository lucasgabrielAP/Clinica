package com.example.clinica_api.enums;

import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum AppointmentType {
    PRESENCIAL( "Consulta presencial", "PRESENCIAL"),
    VIRTUAL( "Consulta virtual", "VIRTUAL");

   
    private String description;
    private String value;
 
    AppointmentType(String description, String value) {
        this.value = value;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public String getValue() {
        return value;
    }

}

