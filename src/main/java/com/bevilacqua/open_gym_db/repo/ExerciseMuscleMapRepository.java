package com.bevilacqua.open_gym_db.repo;

import java.util.List;

import com.bevilacqua.open_gym_db.model.ExerciseMuscleMap;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseMuscleMapRepository
        extends JpaRepository<ExerciseMuscleMap, ExerciseMuscleMap.ExerciseMuscleMapId> {
    List<ExerciseMuscleMap> findByExerciseId(Integer exerciseId);
    List<ExerciseMuscleMap> findByMuscle(String muscle);
}