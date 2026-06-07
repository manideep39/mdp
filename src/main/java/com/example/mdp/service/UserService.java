package com.example.mdp.service;

import com.example.mdp.model.User;
import com.example.mdp.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;

    public void createUser(User user) {
        userRepo.save(user);
    }
}
