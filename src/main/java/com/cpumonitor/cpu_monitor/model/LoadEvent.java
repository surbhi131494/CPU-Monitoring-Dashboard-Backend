package com.cpumonitor.cpu_monitor.model;

import lombok.Getter;
import lombok.Setter;

@Getter
public class LoadEvent {
    private final long timestamp;
    private final String type; // "HIGH_LOAD" or "RECOVERY"

    public LoadEvent(String type, long timestamp) {
        this.type = type;
        this.timestamp = timestamp;
    }

}

