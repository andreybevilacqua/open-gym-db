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
import java.util.Objects;

@Entity
@Table(name = "exercise_needs")
@IdClass(ExerciseNeed.ExerciseNeedId.class)
public class ExerciseNeed {

    @Id
    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    @Id
    @Column(name = "equipment", nullable = false)
    private String equipment;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Embeddable
    public static class ExerciseNeedId implements Serializable {
        private Integer exerciseId;
        private String equipment;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExerciseNeedId that)) return false;
            return Objects.equals(exerciseId, that.exerciseId)
                    && Objects.equals(equipment, that.equipment);
        }

        @Override
        public int hashCode() {
            return Objects.hash(exerciseId, equipment);
        }
    }


}