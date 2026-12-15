package com.opengym.catalog.entity;

import com.bevilacqua.open_gym_db.model.*;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "exercises")
public class Exercise {

    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "body_part", nullable = false)
    private String bodyPart;

    @Column(name = "equipment", nullable = false)
    private String equipment;

    @Column(name = "target", nullable = false)
    private String target;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stepNumber ASC")
    private List<ExerciseInstruction> instructions = new ArrayList<>();

    @Column(name = "is_hold", nullable = false)
    private Boolean isHold = false;

    @Column(name = "per_side", nullable = false)
    private Boolean perSide = false;

    @Column(name = "assisted", nullable = false)
    private Boolean assisted = false;

    @Column(name = "track")
    private String track;

    @Column(name = "machine_kind")
    private String machineKind;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "female_variant")
    private Exercise femaleVariant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "variant_of")
    private Exercise variantOf;

    @Column(name = "text_source")
    private String textSource;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "raw_json", columnDefinition = "jsonb", nullable = false)
    private String rawJson;

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseSecondaryMuscle> secondaryMuscles = new ArrayList<>();

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseNeed> needs = new ArrayList<>();

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseMuscleMap> muscleMap = new ArrayList<>();

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseTranslation> translations = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBodyPart() {
        return bodyPart;
    }

    public void setBodyPart(String bodyPart) {
        this.bodyPart = bodyPart;
    }

    public String getEquipment() {
        return equipment;
    }

    public void setEquipment(String equipment) {
        this.equipment = equipment;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ExerciseInstruction> getInstructions() {
        return instructions;
    }

    public void setInstructions(List<ExerciseInstruction> instructions) {
        this.instructions = instructions;
    }

    public Boolean getHold() {
        return isHold;
    }

    public void setHold(Boolean hold) {
        isHold = hold;
    }

    public Boolean getPerSide() {
        return perSide;
    }

    public void setPerSide(Boolean perSide) {
        this.perSide = perSide;
    }

    public Boolean getAssisted() {
        return assisted;
    }

    public void setAssisted(Boolean assisted) {
        this.assisted = assisted;
    }

    public String getTrack() {
        return track;
    }

    public void setTrack(String track) {
        this.track = track;
    }

    public String getMachineKind() {
        return machineKind;
    }

    public void setMachineKind(String machineKind) {
        this.machineKind = machineKind;
    }

    public Exercise getFemaleVariant() {
        return femaleVariant;
    }

    public void setFemaleVariant(Exercise femaleVariant) {
        this.femaleVariant = femaleVariant;
    }

    public Exercise getVariantOf() {
        return variantOf;
    }

    public void setVariantOf(Exercise variantOf) {
        this.variantOf = variantOf;
    }

    public String getTextSource() {
        return textSource;
    }

    public void setTextSource(String textSource) {
        this.textSource = textSource;
    }

    public String getRawJson() {
        return rawJson;
    }

    public void setRawJson(String rawJson) {
        this.rawJson = rawJson;
    }

    public List<ExerciseSecondaryMuscle> getSecondaryMuscles() {
        return secondaryMuscles;
    }

    public void setSecondaryMuscles(List<ExerciseSecondaryMuscle> secondaryMuscles) {
        this.secondaryMuscles = secondaryMuscles;
    }

    public List<ExerciseNeed> getNeeds() {
        return needs;
    }

    public void setNeeds(List<ExerciseNeed> needs) {
        this.needs = needs;
    }

    public List<ExerciseMuscleMap> getMuscleMap() {
        return muscleMap;
    }

    public void setMuscleMap(List<ExerciseMuscleMap> muscleMap) {
        this.muscleMap = muscleMap;
    }

    public List<ExerciseTranslation> getTranslations() {
        return translations;
    }

    public void setTranslations(List<ExerciseTranslation> translations) {
        this.translations = translations;
    }
}