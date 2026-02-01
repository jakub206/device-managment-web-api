package org.example.lista12.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class Laptop extends Device{
    private String osType;

    @Override
    public boolean canBeAssignToDev() {
        return osType.equals("linux");
    }
}
