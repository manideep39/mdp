package com.example.mdp.service;

import com.example.mdp.model.Exercise;
import com.example.mdp.repo.ExerciseRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseService {
    private final ExerciseRepo exerciseRepo;

    public void createExercise(Exercise exercise) {
        exerciseRepo.save(exercise);
    }

    public List<Exercise> readExercises() {
        return exerciseRepo.findAll();
    }
}
