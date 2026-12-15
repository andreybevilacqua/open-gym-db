package com.bevilacqua.open_gym_db.model;

import com.opengym.catalog.entity.Exercise;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "exercise_muscle_map")
@IdClass(ExerciseMuscleMap.ExerciseMuscleMapId.class)
public class ExerciseMuscleMap {

    @Id
    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    @Id
    @Column(name = "muscle", nullable = false)
    private String muscle;

    @Column(name = "weight", precision = 4, scale = 3, nullable = false)
    private BigDecimal weight;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Embeddable
    public static class ExerciseMuscleMapId implements Serializable {
        private Integer exerciseId;
        private String muscle;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExerciseMuscleMapId that)) return false;
            return Objects.equals(exerciseId, that.exerciseId)
                    && Objects.equals(muscle, that.muscle);
        }

        @Override
        public int hashCode() {
            return Objects.hash(exerciseId, muscle);
        }
    }

    public Integer getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Integer exerciseId) {
        this.exerciseId = exerciseId;
    }

    public String getMuscle() {
        return muscle;
    }

    public void setMuscle(String muscle) {
        this.muscle = muscle;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}