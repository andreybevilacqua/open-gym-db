package com.bevilacqua.open_gym_db.repo;

import java.util.List;

import com.bevilacqua.open_gym_db.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseRepository extends JpaRepository<Exercise, Integer> {
    List<Exercise> findByBodyPart(String bodyPart);
    List<Exercise> findByEquipment(String equipment);
    List<Exercise> findByTarget(String target);
    List<Exercise> findByCategory(String category);
}