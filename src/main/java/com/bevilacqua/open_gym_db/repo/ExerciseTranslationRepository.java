package com.bevilacqua.open_gym_db.repo;

import com.opengym.catalog.entity.ExerciseTranslation;
import com.opengym.catalog.entity.ExerciseTranslation.ExerciseTranslationId;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseTranslationRepository
        extends JpaRepository<ExerciseTranslation, ExerciseTranslationId> {
    Optional<ExerciseTranslation> findByExerciseIdAndLocale(Integer exerciseId, String locale);
    List<ExerciseTranslation> findByLocale(String locale);
}