package com.mazur.service;

import com.mazur.model.Exercise;
import com.mazur.model.ExerciseSet;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.repository.WorkoutRepository;

import java.util.List;

public class WorkoutService {
    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    public Workout createWorkout() {
        return new Workout();
    }

    public List<Workout> getWorkouts() {
        return workoutRepository.findAll();
    }

    public void addWorkoutExercise(Workout workout, Exercise exercise) {
        WorkoutExercise workoutExercise = new WorkoutExercise(exercise);
        workout.addWorkoutExercise(workoutExercise);
    }

    public void addExerciseSet(WorkoutExercise workoutExercise, int repetitions, String note) {
        int setNumber = workoutExercise.getSets().size() + 1;
        ExerciseSet exerciseSet = new ExerciseSet(setNumber, repetitions);
        exerciseSet.setNote(note);
        workoutExercise.addSet(exerciseSet);
    }

    public void completeWorkout(Workout workout) {
        workout.completeWorkout();
        if (!workout.getWorkoutExercises().isEmpty()) workoutRepository.save(workout);
    }
}
