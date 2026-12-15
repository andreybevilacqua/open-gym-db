package com.bevilacqua.open_gym_db.model;

import com.opengym.catalog.entity.Exercise;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "exercise_translations")
@IdClass(ExerciseTranslation.ExerciseTranslationId.class)
public class ExerciseTranslation {

    @Id
    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    @Id
    @Column(name = "locale", nullable = false)
    private String locale;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "translation", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stepNumber ASC")
    private List<ExerciseTranslationInstruction> instructions = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Embeddable
    public static class ExerciseTranslationId implements Serializable {
        private Integer exerciseId;
        private String locale;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExerciseTranslationId that)) return false;
            return Objects.equals(exerciseId, that.exerciseId)
                    && Objects.equals(locale, that.locale);
        }

        @Override
        public int hashCode() {
            return Objects.hash(exerciseId, locale);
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ExerciseTranslationInstruction> getInstructions() {
        return instructions;
    }

    public void setInstructions(List<ExerciseTranslationInstruction> instructions) {
        this.instructions = instructions;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}