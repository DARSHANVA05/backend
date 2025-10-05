package com.example.backend.service.eventCoordinator;

import com.example.backend.repository.EventCoordinatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventCoordinatorLoginService {

    @Autowired
    private EventCoordinatorRepository eventCoordinatorRepository;

    public boolean validateLogin(String username, String password) {
        return eventCoordinatorRepository.findByUserNameAndPassword(username, password).isPresent();
    }
}
