package com.smarthome.energy.repository;

import com.smarthome.energy.model.EnergyUsage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface EnergyUsageRepository extends JpaRepository<EnergyUsage, Long> {
    List<EnergyUsage> findByTimestampBetween(Instant start, Instant end);
}
