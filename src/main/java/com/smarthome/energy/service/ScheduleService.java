package com.smarthome.energy.service;

import com.smarthome.energy.model.Schedule;
import com.smarthome.energy.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public List<Schedule> getAll() { return scheduleRepository.findAll(); }

    public Schedule save(Schedule s) { return scheduleRepository.save(s); }
}
