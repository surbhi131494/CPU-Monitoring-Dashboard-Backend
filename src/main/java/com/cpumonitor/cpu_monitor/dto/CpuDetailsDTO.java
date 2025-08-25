package com.cpumonitor.cpu_monitor.dto;


public class CpuDetailsDTO {
        public String processorName;
        public String vendor;
        public String architecture;
        public int physicalCores;
        public int logicalProcessors;
        public long maxFrequency;
        public long currentFrequency;
        public double[] loadAverage; // 1, 5, 15 min
        public long contextSwitches;
        public long interrupts;
        public double temperature;
}
