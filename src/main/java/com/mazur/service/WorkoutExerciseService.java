package com.mazur.service;

import com.mazur.model.Exercise;
import com.mazur.model.ExerciseSet;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.ui.UI;
import com.mazur.utility.InputUtility;

public class WorkoutExerciseService {
    private final InputUtility inputUtility = new InputUtility();
    private final ExerciseService exerciseService = new ExerciseService();
    private final ExerciseSetService exerciseSetService = new ExerciseSetService();
    private int numOfWorkoutExercises = 1;

    public WorkoutExercise createWorkoutExercise() {
        WorkoutExercise workoutExercise = new WorkoutExercise();
        Exercise exercise = exerciseService.createExercise();
        workoutExercise.setExercise(exercise);
        workoutExercise.setId(numOfWorkoutExercises++);
        return workoutExercise;
    }

    public void addExerciseSet(WorkoutExercise workoutExercise) {
        if (workoutExercise == null) return;
        ExerciseSet set = exerciseSetService.createExerciseSet(workoutExercise);
        workoutExercise.getSets().add(set);
    }

    public WorkoutExercise chooseWorkoutExercise(Workout workout) {
        if(workout.getWorkoutExercises().isEmpty()) return null;
        UI.printAvailableExercises(workout);
        int choice = inputUtility.getIntInRange(1, workout.getWorkoutExercises().size());
        return workout.getWorkoutExercises().get(choice - 1);
    }
}
