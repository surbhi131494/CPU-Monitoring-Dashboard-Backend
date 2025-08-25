package com.cpumonitor.cpu_monitor.controller;

import com.cpumonitor.cpu_monitor.dto.CpuDetailsDTO;
import com.cpumonitor.cpu_monitor.dto.CpuLoadResponse;
import com.cpumonitor.cpu_monitor.dto.CpuStatusResponse;
import com.cpumonitor.cpu_monitor.service.CpuInfoService;
import com.cpumonitor.cpu_monitor.service.CpuLoadService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cpu")
public class CpuController {

    private final CpuLoadService cpuLoadService;
    private final CpuInfoService cpuInfoService;

    public CpuController(CpuLoadService cpuLoadService, CpuInfoService cpuInfoService) {
        this.cpuLoadService = cpuLoadService;
        this.cpuInfoService = cpuInfoService;
    }

    @GetMapping(value = "/load", produces = MediaType.APPLICATION_JSON_VALUE)
    public CpuLoadResponse getCurrentLoad() {
        return cpuLoadService.getCurrentLoad();
    }

    @GetMapping("/history")
    public List<CpuLoadResponse> getHistory(@RequestParam(defaultValue = "10") int rangeMinutes) {
        if (rangeMinutes <= 0 || rangeMinutes > 60) {
            throw new IllegalArgumentException("Range must be between 1 and 60 minutes.");
        }

        return cpuLoadService.getHistoryForRange(rangeMinutes);
    }

    @GetMapping("/status")
    public CpuStatusResponse getStatus() {
        return cpuLoadService.getStatus();
    }



    @GetMapping("/cpu-info")
    public CpuDetailsDTO getCpuDetails() {
        return cpuInfoService.getCpuInfo();
    }
}

