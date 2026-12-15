package com.bevilacqua.open_gym_db.repo;

import java.util.List;

import com.bevilacqua.open_gym_db.model.ExerciseNeed;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseNeedRepository
        extends JpaRepository<ExerciseNeed, ExerciseNeed.ExerciseNeedId> {
    List<ExerciseNeed> findByExerciseId(Integer exerciseId);
    List<ExerciseNeed> findByEquipment(String equipment);
}