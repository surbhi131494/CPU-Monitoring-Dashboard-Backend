package com.cpumonitor.cpu_monitor.service;

import com.cpumonitor.cpu_monitor.dto.CpuLoadResponse;
import com.cpumonitor.cpu_monitor.dto.CpuStatusResponse;
import com.cpumonitor.cpu_monitor.model.LoadEvent;
import lombok.Getter;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;


/**
 * This service uses a @Scheduled(fixedRate = 10000) method
 * to poll every 10 seconds and maintain a 10-minute history in memory.
 */
@Service
public class CpuLoadService {

    private final CentralProcessor processor;
    private final int coreCount;
    @Getter
    private final List<CpuLoadResponse> history = new CopyOnWriteArrayList<>();
    private final List<LoadEvent> highLoadEvents = new ArrayList<>();
    private final List<LoadEvent> recoveryEvents = new ArrayList<>();

    private boolean inHighLoad = false;
    private long lastHighLoadStart = -1;
    private long lastRecoveryStart = -1;

    public CpuLoadService() {
        SystemInfo si = new SystemInfo();
        this.processor = si.getHardware().getProcessor();
        this.coreCount = processor.getLogicalProcessorCount();
    }

    public CpuLoadResponse getCurrentLoad() {
        double load = getOneMinuteLoadAverage();
        CpuLoadResponse data = new CpuLoadResponse(load, System.currentTimeMillis());
        return data;
    }

    public CpuStatusResponse getStatus() {
        return new CpuStatusResponse(inHighLoad, highLoadEvents, recoveryEvents);
    }

    private double getOneMinuteLoadAverage() {
        double[] loadAverages = processor.getSystemLoadAverage(3); // 1m, 5m, 15m
        double oneMin = loadAverages[0];
        return oneMin / coreCount; // normalize
    }

    @Scheduled(fixedRate = 10000)
    public void collectCpuLoad() {
        CpuLoadResponse current = getCurrentLoad();
        history.add(current);

        // Keep only last 30 minutes (180 entries)
        if (history.size() > 180) {
            history.remove(0);
        }

        checkForAlerts();
    }

    private void checkForAlerts() {
        long now = System.currentTimeMillis();
        List<CpuLoadResponse> last2min = history.stream()
                .filter(d -> d.getTimestamp() >= now - 2 * 60 * 1000)
                .toList();

        if (last2min.size() < 12) return;

        double avg = last2min.stream().mapToDouble(CpuLoadResponse::getNormalizedLoad).average().orElse(0.0);

        if (avg > 1.0 && !inHighLoad) {
            inHighLoad = true;
            highLoadEvents.add(new LoadEvent("HIGH_LOAD", now));
        }

        if (avg < 1.0 && inHighLoad) {
            inHighLoad = false;
            recoveryEvents.add(new LoadEvent("RECOVERY", now));
        }
    }

    public List<CpuLoadResponse> getHistoryForRange(int rangeMinutes) {
        long now = System.currentTimeMillis();
        long rangeMillis = rangeMinutes * 60 * 1000L;

        return history.stream()
                .filter(data -> data.getTimestamp() >= now - rangeMillis)
                .toList();
    }

}

