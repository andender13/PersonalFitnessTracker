package com.mazur.model;

import java.util.ArrayList;
import java.util.List;

public class WorkoutExercise {
    private long id;
    private final Exercise exercise;
    private List<ExerciseSet> sets = new ArrayList<>();

    public WorkoutExercise(long id, Exercise exercise) {
        this.id = id;
        this.exercise = exercise;
    }


    public WorkoutExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    public long getId() {
        return id;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public List<ExerciseSet> getSets() {
        return List.copyOf(sets);
    }

    @Override
    public String toString() {
        return "WorkoutExercise{" +
                "id=" + id +
                ", exercise=" + exercise +
                ", sets=" + sets +
                '}';
    }

    public void addSet(ExerciseSet set) {
        sets.add(set);
    }
}
