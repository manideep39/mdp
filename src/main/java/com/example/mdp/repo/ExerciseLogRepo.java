package com.example.mdp.repo;

import com.example.mdp.model.ExerciseLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExerciseLogRepo extends JpaRepository<ExerciseLog, Long> {
}
