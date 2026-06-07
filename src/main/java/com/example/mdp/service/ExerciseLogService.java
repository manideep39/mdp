package com.example.mdp.service;

import com.example.mdp.model.Exercise;
import com.example.mdp.model.ExerciseLog;
import com.example.mdp.model.User;
import com.example.mdp.repo.ExerciseLogRepo;
import com.example.mdp.repo.ExerciseRepo;
import com.example.mdp.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExerciseLogService {
    private final ExerciseLogRepo exerciseLogRepo;
    private final UserRepo userRepo;
    private final ExerciseRepo exerciseRepo;

    public void createExerciseLog(ExerciseLog exerciseLog) {
        exerciseLogRepo.save(exerciseLog);
    }

    public List<ExerciseLog> readExerciseLog() {
        return exerciseLogRepo.findAll();
    }
}
