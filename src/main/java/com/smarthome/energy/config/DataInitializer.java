package com.smarthome.energy.config;

import com.smarthome.energy.model.Device;
import com.smarthome.energy.model.EnergyUsage;
import com.smarthome.energy.model.Room;
import com.smarthome.energy.model.UserProfile;
import com.smarthome.energy.repository.DeviceRepository;
import com.smarthome.energy.repository.EnergyUsageRepository;
import com.smarthome.energy.repository.RoomRepository;
import com.smarthome.energy.repository.UserProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(RoomRepository roomRepo, DeviceRepository deviceRepo, EnergyUsageRepository usageRepo, UserProfileRepository userRepo) {
        return args -> {
            Room living = new Room(); living.setName("Living Room"); living.setLocation("First Floor");
            Room kitchen = new Room(); kitchen.setName("Kitchen"); kitchen.setLocation("First Floor");
            roomRepo.save(living);
            roomRepo.save(kitchen);

            Device light = new Device(); light.setName("Ceiling Light"); light.setType("Light"); light.setRoom(living);
            Device ac = new Device(); ac.setName("AC"); ac.setType("HVAC"); ac.setRoom(living);
            Device fridge = new Device(); fridge.setName("Fridge"); fridge.setType("Appliance"); fridge.setRoom(kitchen);
            deviceRepo.save(light);
            deviceRepo.save(ac);
            deviceRepo.save(fridge);

            usageRepo.save(createUsage(light, 0.05));
            usageRepo.save(createUsage(ac, 1.2));
            usageRepo.save(createUsage(fridge, 0.8));

            UserProfile u = new UserProfile(); u.setUsername("tester"); u.setEmail("tester@example.com");
            userRepo.save(u);
        };
    }

    private EnergyUsage createUsage(Device d, double kwh) {
        EnergyUsage e = new EnergyUsage();
        e.setDevice(d);
        e.setKwh(kwh);
        e.setTimestamp(Instant.now());
        return e;
    }
}
