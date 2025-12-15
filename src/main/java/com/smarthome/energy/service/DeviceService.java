package com.smarthome.energy.service;

import com.smarthome.energy.model.Device;
import com.smarthome.energy.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {
    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public List<Device> getAll() { return deviceRepository.findAll(); }

    public Device save(Device d) { return deviceRepository.save(d); }
}
