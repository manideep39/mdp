package com.example.mdp.controller;

import com.example.mdp.model.Exercise;
import com.example.mdp.service.ExerciseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ExerciseController {
    private final ExerciseService exerciseService;

    @PostMapping("/exercise")
    public ResponseEntity<Void> createExercise(@Valid @RequestBody Exercise exercise) {
        exerciseService.createExercise(exercise);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/exercises")
    public ResponseEntity<List<Exercise>> readExercises() {
        List<Exercise> exercises = exerciseService.readExercises();
        return ResponseEntity.ok(exercises);
    }
}
