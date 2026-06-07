package com.example.mdp.controller;

import com.example.mdp.model.ExerciseLog;
import com.example.mdp.service.ExerciseLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ExerciseLogController {
    private final ExerciseLogService exerciseLogService;

    @PostMapping("/exercise-log")
    public ResponseEntity<Void> createExerciseLog(@RequestBody ExerciseLog exerciseLog) {
        exerciseLogService.createExerciseLog(exerciseLog);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/exercise-log")
    public ResponseEntity<List<ExerciseLog>> readExerciseLog() {
        List<ExerciseLog> exerciseLogs = exerciseLogService.readExerciseLog();
        return ResponseEntity.ok(exerciseLogs);
    }
}
