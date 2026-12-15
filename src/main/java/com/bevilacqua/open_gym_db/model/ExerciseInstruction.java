package com.bevilacqua.open_gym_db.model;

import com.opengym.catalog.entity.Exercise;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "exercise_instructions")
@IdClass(ExerciseInstruction.ExerciseInstructionId.class)
public class ExerciseInstruction {

    @Id
    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    @Id
    @Column(name = "step_number", nullable = false)
    private Integer stepNumber;

    @Column(name = "instruction", nullable = false)
    private String instruction;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Embeddable
    public static class ExerciseInstructionId implements Serializable {
        private Integer exerciseId;
        private Integer stepNumber;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExerciseInstructionId that)) return false;
            return Objects.equals(exerciseId, that.exerciseId)
                    && Objects.equals(stepNumber, that.stepNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(exerciseId, stepNumber);
        }
    }

    public Integer getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Integer exerciseId) {
        this.exerciseId = exerciseId;
    }

    public Integer getStepNumber() {
        return stepNumber;
    }

    public void setStepNumber(Integer stepNumber) {
        this.stepNumber = stepNumber;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}
