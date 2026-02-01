package org.example.lista12.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Laptop.class, name = "laptop"),
        @JsonSubTypes.Type(value = Smartphone.class, name = "smartphone")
})

@Data
public abstract class Device {
    private Long id;
    private String model;
    private String assignedTo = null;

    public abstract boolean canBeAssignToDev();

    public void assignTo(String employee) {
        this.assignedTo = employee;
    }

    public void makeFree() {
        this.assignedTo = null;
    }
}
