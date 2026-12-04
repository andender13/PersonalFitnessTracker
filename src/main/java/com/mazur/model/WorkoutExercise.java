package com.mazur.model;

import java.util.ArrayList;
import java.util.List;

public class WorkoutExercise {
    private long id;
    private Exercise exercise;
    private List<ExerciseSet> sets = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    public List<ExerciseSet> getSets() {
        return sets;
    }

    public void setSets(List<ExerciseSet> sets) {
        this.sets = sets;
    }

    @Override
    public String toString() {
        return "WorkoutExercise{" +
                "id=" + id +
                ", exercise=" + exercise +
                ", sets=" + sets +
                '}';
    }
}
