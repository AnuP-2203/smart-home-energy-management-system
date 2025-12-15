package com.smarthome.energy.service;

import com.smarthome.energy.model.Room;
import com.smarthome.energy.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomServiceTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RoomService roomService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAll_returnsListFromRepository() {
        Room r = new Room();
        r.setId(1L);
        r.setName("Test Room");
        when(roomRepository.findAll()).thenReturn(List.of(r));

        var res = roomService.getAll();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Test Room", res.get(0).getName());
        verify(roomRepository, times(1)).findAll();
    }

    @Test
    void save_delegatesToRepository() {
        Room r = new Room();
        r.setName("New Room");
        Room saved = new Room();
        saved.setId(2L);
        saved.setName("New Room");
        when(roomRepository.save(r)).thenReturn(saved);

        var res = roomService.save(r);

        assertNotNull(res);
        assertEquals(2L, res.getId());
        verify(roomRepository, times(1)).save(r);
    }
}
