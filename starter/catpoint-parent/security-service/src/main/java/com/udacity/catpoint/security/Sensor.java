package com.udacity.catpoint.security;

import java.util.UUID;

public class Sensor {

    private final UUID id;
    private final String name;
    private final SensorType type;
    private boolean active;

    public Sensor(String name, SensorType type) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.type = type;
        this.active = false;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // ✅ REQUIRED
    public SensorType getType() {
        return type;
    }

    // ✅ REQUIRED
    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
