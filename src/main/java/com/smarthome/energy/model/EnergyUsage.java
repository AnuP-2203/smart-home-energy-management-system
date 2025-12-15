package com.smarthome.energy.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "energy_usage")
public class EnergyUsage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "device_id")
    private Device device;

    private Instant timestamp;
    private double kwh;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Device getDevice() { return device; }
    public void setDevice(Device device) { this.device = device; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }

    public double getKwh() { return kwh; }
    public void setKwh(double kwh) { this.kwh = kwh; }
}
