package com.mazur.model;

import com.mazur.model.enums.MuscleGroup;
import com.mazur.model.enums.TrackingType;

import java.util.Objects;

public class Exercise {
    private final long id;
    private final String name;
    private final MuscleGroup muscleGroup;
    private final TrackingType trackingType;

    public Exercise(String name, MuscleGroup muscleGroup, TrackingType trackingType) {
        this(0, name, muscleGroup, trackingType);
    }

    public Exercise(long id, String name, MuscleGroup muscleGroup, TrackingType trackingType) {
        this.id = id;
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.trackingType = trackingType;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public MuscleGroup getMuscleGroup() {
        return muscleGroup;
    }

    public TrackingType getTrackingType() {
        return trackingType;
    }

    @Override
    public String toString() {
        return "Exercise{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", muscleType=" + muscleGroup +
                ", trackingType=" + trackingType +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Exercise exercise = (Exercise) o;
        return id == exercise.id && Objects.equals(name, exercise.name) && muscleGroup == exercise.muscleGroup && trackingType == exercise.trackingType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, muscleGroup, trackingType);
    }
}
