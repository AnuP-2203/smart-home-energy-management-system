package com.smarthome.energy.service;

import com.smarthome.energy.model.Device;
import com.smarthome.energy.repository.DeviceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeviceServiceTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeviceService deviceService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAll_returnsDevices() {
        Device d = new Device();
        d.setId(1L);
        d.setName("Lamp");
        when(deviceRepository.findAll()).thenReturn(List.of(d));

        var res = deviceService.getAll();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Lamp", res.get(0).getName());
    }

    @Test
    void save_delegatesToRepo() {
        Device d = new Device();
        d.setName("Heater");
        Device saved = new Device();
        saved.setId(2L);
        saved.setName("Heater");
        when(deviceRepository.save(d)).thenReturn(saved);

        var res = deviceService.save(d);

        assertEquals(2L, res.getId());
        verify(deviceRepository, times(1)).save(d);
    }
}
