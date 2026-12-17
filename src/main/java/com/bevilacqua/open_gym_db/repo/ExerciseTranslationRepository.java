package com.bevilacqua.open_gym_db.repo;

import java.util.List;
import java.util.Optional;

import com.bevilacqua.open_gym_db.model.ExerciseTranslation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseTranslationRepository
        extends JpaRepository<ExerciseTranslation, ExerciseTranslation.ExerciseTranslationId> {
    Optional<ExerciseTranslation> findByExerciseIdAndLocale(Integer exerciseId, String locale);
    List<ExerciseTranslation> findByLocale(String locale);
}