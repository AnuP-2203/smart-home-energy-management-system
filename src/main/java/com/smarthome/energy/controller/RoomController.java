package com.smarthome.energy.controller;

import com.smarthome.energy.model.Room;
import com.smarthome.energy.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        return ResponseEntity.ok(roomService.getAll());
    }

    @PostMapping
    public ResponseEntity<Room> create(@jakarta.validation.Valid @RequestBody com.smarthome.energy.dto.RoomDto dto) {
        Room r = new Room();
        r.setName(dto.getName());
        r.setLocation(dto.getLocation());
        Room saved = roomService.save(r);
        return ResponseEntity.created(URI.create("/api/rooms/" + saved.getId())).body(saved);
    }
}
