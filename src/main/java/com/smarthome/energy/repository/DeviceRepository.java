package com.smarthome.energy.repository;

import com.smarthome.energy.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
