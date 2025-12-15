package com.smarthome.energy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DeviceDto {
    private Long id;

    @NotBlank(message = "device name is required")
    private String name;

    @NotBlank(message = "device type is required")
    private String type;

    @NotNull(message = "roomId is required")
    private Long roomId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
}
