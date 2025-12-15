package com.smarthome.energy.service;

import com.smarthome.energy.model.Room;
import com.smarthome.energy.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAll() {
        return roomRepository.findAll();
    }

    public Room save(Room r) {
        return roomRepository.save(r);
    }
}
