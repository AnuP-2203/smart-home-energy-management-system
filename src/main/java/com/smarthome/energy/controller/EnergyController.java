package com.smarthome.energy.controller;

import com.smarthome.energy.model.EnergyUsage;
import com.smarthome.energy.service.EnergyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/energy")
public class EnergyController {
    private final EnergyService energyService;

    public EnergyController(EnergyService energyService) {
        this.energyService = energyService;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> summary() {
        Instant end = Instant.now();
        Instant start = end.minusSeconds(3600 * 24); // last 24h
        List<EnergyUsage> usages = energyService.getUsageBetween(start, end);
        double total = usages.stream().mapToDouble(EnergyUsage::getKwh).sum();
        return ResponseEntity.ok(Map.of("total_kwh", total, "count", usages.size()));
    }
}
