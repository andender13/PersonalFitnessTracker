package com.mazur.service;

import com.mazur.model.Exercise;
import com.mazur.model.ExerciseSet;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.model.enums.WorkoutStatus;
import com.mazur.repository.WorkoutRepository;

import java.util.List;
import java.util.Objects;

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
        validateInProgress(workout);
        Objects.requireNonNull(exercise, "exercise cannot be null");

        WorkoutExercise workoutExercise = new WorkoutExercise(exercise);
        workout.addWorkoutExercise(workoutExercise);
    }

    public void addExerciseSet(Workout workout, WorkoutExercise workoutExercise, int repetitions, String note) {
        Objects.requireNonNull(workoutExercise, "workoutExercise cannot be null");
        Objects.requireNonNull(workout, "workout cannot be null");

        validateContains(workout, workoutExercise);

        int setNumber = workoutExercise.getNextSetNumber();
        ExerciseSet exerciseSet = new ExerciseSet(setNumber, repetitions, note);
        workoutExercise.addSet(exerciseSet);
    }

    public Workout completeWorkout(Workout workout) {
        validateInProgress(workout);
        if (workout.getWorkoutExercises().isEmpty()) {
            throw new IllegalStateException(
                    "Cannot complete an empty workout"
            );
        }
        workout.completeWorkout();
        return workoutRepository.save(workout);
    }

    public void deleteWorkoutExercise(Workout workout, WorkoutExercise workoutExercise) {
        validateInProgress(workout);
        Objects.requireNonNull(workoutExercise, "workoutExercise cannot be null");

        workout.deleteWorkoutExercise(workoutExercise);
    }

    public void deleteExerciseSet(WorkoutExercise workoutExercise, ExerciseSet exerciseSet) {
        Objects.requireNonNull(workoutExercise, "exercise cannot be null");
        Objects.requireNonNull(exerciseSet, "exerciseSet cannot be null");

        workoutExercise.deleteSet(exerciseSet);
    }

    private void validateInProgress(Workout workout) {
        Objects.requireNonNull(workout, "Workout cannot be null");

        if (workout.getStatus() != WorkoutStatus.IN_PROGRESS) {
            throw new IllegalStateException("Workout is not in progress");
        }
    }

    private void validateContains(Workout workout, WorkoutExercise workoutExercise) {
        if (!workout.containsExercise(workoutExercise)) {
            throw new IllegalArgumentException(
                    "Exercise does not belong to this workout"
            );
        }
    }
}
