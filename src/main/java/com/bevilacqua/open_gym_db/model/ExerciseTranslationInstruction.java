package com.bevilacqua.open_gym_db.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "exercise_translation_instructions")
@IdClass(ExerciseTranslationInstruction.ExerciseTranslationInstructionId.class)
public class ExerciseTranslationInstruction {

    @Id
    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    @Id
    @Column(name = "locale", nullable = false)
    private String locale;

    @Id
    @Column(name = "step_number", nullable = false)
    private Integer stepNumber;

    @Column(name = "instruction", nullable = false)
    private String instruction;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("exerciseTranslationId")
    @JoinColumns({
            @JoinColumn(name = "exercise_id", referencedColumnName = "exercise_id", nullable = false),
            @JoinColumn(name = "locale", referencedColumnName = "locale", nullable = false)
    })
    private ExerciseTranslation translation;

    @Embeddable
    public static class ExerciseTranslationInstructionId implements Serializable {
        private Integer exerciseId;
        private String locale;
        private Integer stepNumber;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExerciseTranslationInstructionId that)) return false;
            return Objects.equals(exerciseId, that.exerciseId)
                    && Objects.equals(locale, that.locale)
                    && Objects.equals(stepNumber, that.stepNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(exerciseId, locale, stepNumber);
        }
    }

    public Integer getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Integer exerciseId) {
        this.exerciseId = exerciseId;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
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

    public ExerciseTranslation getTranslation() {
        return translation;
    }

    public void setTranslation(ExerciseTranslation translation) {
        this.translation = translation;
    }
}
