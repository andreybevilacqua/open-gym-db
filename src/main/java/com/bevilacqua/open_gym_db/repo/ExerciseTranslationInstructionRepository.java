package com.bevilacqua.open_gym_db.repo;

import java.util.List;

import com.bevilacqua.open_gym_db.model.ExerciseTranslationInstruction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseTranslationInstructionRepository
        extends JpaRepository<ExerciseTranslationInstruction, ExerciseTranslationInstruction.ExerciseTranslationInstructionId> {
    List<ExerciseTranslationInstruction> findByExerciseIdAndLocaleOrderByStepNumberAsc(
            Integer exerciseId, String locale);
}