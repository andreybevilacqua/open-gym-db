package com.bevilacqua.open_gym_db.repo;

import java.util.List;

import com.bevilacqua.open_gym_db.model.ExerciseInstruction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseInstructionRepository
        extends JpaRepository<ExerciseInstruction, ExerciseInstruction.ExerciseInstructionId> {

    List<ExerciseInstruction> findByExerciseIdOrderByStepNumberAsc(Integer exerciseId);
}