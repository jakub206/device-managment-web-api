package org.example.lista12.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class Smartphone extends Device {
    private double numInches;

    @Override
    public boolean canBeAssignToDev() {
        return true;
    }
}
