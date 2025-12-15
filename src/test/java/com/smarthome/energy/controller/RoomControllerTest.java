package com.smarthome.energy.controller;

import com.smarthome.energy.dto.RoomDto;
import com.smarthome.energy.model.Room;
import com.smarthome.energy.service.RoomService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RoomControllerTest {

    @Test
    void getAll_returnsOkAndList() {
        Room r = new Room();
        r.setId(1L);
        r.setName("R1");

        RoomService stubService = new RoomService(null) {
            @Override
            public List<Room> getAll() {
                return List.of(r);
            }
        };

        RoomController controller = new RoomController(stubService);

        ResponseEntity<List<Room>> resp = controller.getAll();

        assertEquals(200, resp.getStatusCodeValue());
        assertNotNull(resp.getBody());
        assertEquals(1, resp.getBody().size());
    }

    @Test
    void create_returnsCreatedResponse() {
        RoomDto dto = new RoomDto();
        dto.setName("New");
        dto.setLocation("First Floor");

        Room saved = new Room();
        saved.setId(5L);
        saved.setName("New");
        saved.setLocation("First Floor");

        RoomService stubService = new RoomService(null) {
            @Override
            public Room save(Room r) {
                return saved;
            }
        };

        RoomController controller = new RoomController(stubService);

        var resp = controller.create(dto);

        assertEquals(201, resp.getStatusCodeValue());
        assertNotNull(resp.getBody());
        assertEquals(5L, resp.getBody().getId());
        assertTrue(resp.getHeaders().getLocation().toString().contains("/api/rooms/5"));
    }

    @Test
    void create_whenServiceThrows_propagatesException() {
        RoomDto dto = new RoomDto();
        dto.setName("New");

        RoomService stubService = new RoomService(null) {
            @Override
            public Room save(Room r) {
                throw new RuntimeException("db down");
            }
        };

        RoomController controller = new RoomController(stubService);

        assertThrows(RuntimeException.class, () -> controller.create(dto));
    }
}
