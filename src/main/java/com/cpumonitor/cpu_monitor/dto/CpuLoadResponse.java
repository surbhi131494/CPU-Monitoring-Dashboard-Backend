package com.cpumonitor.cpu_monitor.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CpuLoadResponse {

    private double normalizedLoad;
    private long timestamp;


    public CpuLoadResponse(double normalizedLoad, long timestamp) {
        this.normalizedLoad = normalizedLoad;
        this.timestamp = timestamp;
    }
}
