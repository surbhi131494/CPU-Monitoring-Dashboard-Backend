package com.cpumonitor.cpu_monitor.service;


import com.cpumonitor.cpu_monitor.dto.CpuDetailsDTO;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.hardware.Sensors;
import oshi.software.os.OperatingSystem;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CpuInfoService {

    private final SystemInfo systemInfo = new SystemInfo();
    private final HardwareAbstractionLayer hal = systemInfo.getHardware();
    private final CentralProcessor processor = hal.getProcessor();
    private final Sensors sensors = hal.getSensors();

    public CpuDetailsDTO getCpuInfo() {
        CpuDetailsDTO dto = new CpuDetailsDTO();

        dto.processorName = processor.getProcessorIdentifier().getName();
        dto.vendor = processor.getProcessorIdentifier().getVendor();
        dto.architecture = processor.getProcessorIdentifier().getMicroarchitecture();
        dto.physicalCores = processor.getPhysicalProcessorCount();
        dto.logicalProcessors = processor.getLogicalProcessorCount();
        dto.maxFrequency = processor.getMaxFreq(); // in Hz
        dto.currentFrequency = processor.getCurrentFreq()[0]; // assuming average freq
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

        dto.loadAverage = processor.getSystemLoadAverage(3); // 1, 5, 15 minutes


        dto.contextSwitches = processor.getContextSwitches();
        dto.interrupts = processor.getInterrupts();

        dto.temperature = sensors.getCpuTemperature();

        return dto;
    }
}
