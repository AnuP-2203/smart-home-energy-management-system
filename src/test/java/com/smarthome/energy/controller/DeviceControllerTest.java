package com.smarthome.energy.controller;

import com.smarthome.energy.dto.DeviceDto;
import com.smarthome.energy.model.Device;
import com.smarthome.energy.model.Room;
import com.smarthome.energy.service.DeviceService;
import com.smarthome.energy.service.RoomService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeviceControllerTest {

    @Test
    void createDevice_returnsCreated() {
        DeviceDto dto = new DeviceDto();
        dto.setName("Sensor");
        dto.setType("SENSOR");
        dto.setRoomId(1L);

        Device saved = new Device();
        saved.setId(10L);
        saved.setName("Sensor");
        saved.setType("SENSOR");
        Room r = new Room(); r.setId(1L);
        saved.setRoom(r);

        DeviceService stub = new DeviceService(null) {
            @Override
            public Device save(Device d) { return saved; }
        };

        RoomService roomStub = new RoomService(null) {
            @Override
            public java.util.List<Room> getAll() { return java.util.List.of(r); }
        };

        DeviceController controller = new DeviceController(stub, roomStub);

        var resp = controller.create(dto);

        assertEquals(201, resp.getStatusCodeValue());
        assertEquals(10L, resp.getBody().getId());
    }
}
