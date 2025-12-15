package com.smarthome.energy.service;

import com.smarthome.energy.model.EnergyUsage;
import com.smarthome.energy.repository.EnergyUsageRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class EnergyService {
    private final EnergyUsageRepository usageRepository;

    public EnergyService(EnergyUsageRepository usageRepository) {
        this.usageRepository = usageRepository;
    }

    public List<EnergyUsage> getUsageBetween(Instant start, Instant end) {
        return usageRepository.findByTimestampBetween(start, end);
    }
}
