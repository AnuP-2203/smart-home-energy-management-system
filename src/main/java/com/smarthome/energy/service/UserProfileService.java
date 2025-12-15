package com.smarthome.energy.service;

import com.smarthome.energy.model.UserProfile;
import com.smarthome.energy.repository.UserProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;

    public UserProfileService(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    public List<UserProfile> getAll() { return userProfileRepository.findAll(); }

    public UserProfile save(UserProfile u) { return userProfileRepository.save(u); }
}
