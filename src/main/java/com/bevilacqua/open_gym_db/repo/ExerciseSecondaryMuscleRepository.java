package com.bevilacqua.open_gym_db.repo;

import java.util.List;

import com.bevilacqua.open_gym_db.model.ExerciseSecondaryMuscle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseSecondaryMuscleRepository
        extends JpaRepository<ExerciseSecondaryMuscle, ExerciseSecondaryMuscle.ExerciseSecondaryMuscleId> {
    List<ExerciseSecondaryMuscle> findByExerciseId(Integer exerciseId);
    List<ExerciseSecondaryMuscle> findByMuscle(String muscle);
}