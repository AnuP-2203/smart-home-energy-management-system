package com.smarthome.energy.controller;

import com.smarthome.energy.model.Device;
import com.smarthome.energy.model.Room;
import com.smarthome.energy.service.DeviceService;
import com.smarthome.energy.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {
    private final DeviceService deviceService;
    private final RoomService roomService;

    public DeviceController(DeviceService deviceService, RoomService roomService) {
        this.deviceService = deviceService;
        this.roomService = roomService;
    }

    @GetMapping
    public ResponseEntity<List<Device>> getAll() { return ResponseEntity.ok(deviceService.getAll()); }

    @PostMapping
    public ResponseEntity<Device> create(@jakarta.validation.Valid @RequestBody com.smarthome.energy.dto.DeviceDto dto) {
        Room room = roomService.getAll().stream().filter(r -> r.getId().equals(dto.getRoomId())).findFirst().orElse(null);
        if (room == null) {
            return ResponseEntity.badRequest().build();
        }
        Device d = new Device();
        d.setName(dto.getName());
        d.setType(dto.getType());
        d.setRoom(room);
        Device saved = deviceService.save(d);
        return ResponseEntity.created(URI.create("/api/devices/" + saved.getId())).body(saved);
    }
}
