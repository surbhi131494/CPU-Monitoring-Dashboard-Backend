package com.cpumonitor.cpu_monitor.dto;

import com.cpumonitor.cpu_monitor.model.LoadEvent;
import lombok.Getter;

import java.util.List;

@Getter
public class CpuStatusResponse {
    private final boolean inHighLoad;
    private final List<LoadEvent> highLoadEvents;
    private final List<LoadEvent> recoveryEvents;

    public CpuStatusResponse(boolean inHighLoad, List<LoadEvent> highLoadEvents, List<LoadEvent> recoveryEvents) {
        this.inHighLoad = inHighLoad;
        this.highLoadEvents = highLoadEvents;
        this.recoveryEvents = recoveryEvents;
    }

    public boolean isInHighLoad() {
        return inHighLoad;
    }

    public List<LoadEvent> getHighLoadEvents() {
        return highLoadEvents;
    }

    public List<LoadEvent> getRecoveryEvents() {
        return recoveryEvents;
    }
}

