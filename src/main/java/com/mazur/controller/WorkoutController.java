package com.mazur.controller;

import com.mazur.model.Exercise;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.service.ExerciseService;
import com.mazur.service.WorkoutService;
import com.mazur.ui.ConsoleUI;
import com.mazur.utility.InputUtility;

import java.util.List;

public class WorkoutController {
    private final WorkoutService workoutService;
    private final ExerciseService exerciseService;
    private final ConsoleUI consoleUI;
    private final InputUtility inputUtility;

    public WorkoutController(WorkoutService workoutService, ExerciseService exerciseService, ConsoleUI consoleUI, InputUtility inputUtility) {
        this.workoutService = workoutService;
        this.exerciseService = exerciseService;
        this.consoleUI = consoleUI;
        this.inputUtility = inputUtility;
    }

    public void startWorkout() {
        Workout workout = workoutService.createWorkout();
        boolean isRunning = true;
        while (isRunning) {
            consoleUI.printWorkoutCreationMenu();
            int choice = inputUtility.getInt();
            switch (choice) {
                case 1 -> createAndAddWorkoutExercise(workout);
                case 2 -> chooseWorkoutExerciseAndAddExerciseSet(workout);
                case 3 -> showWorkout(workout);
                case 0 -> {
                    isRunning = false;
                    workoutService.completeWorkout(workout);
                }
                default -> consoleUI.printIncorrectNumber();
            }
        }
    }

    private Exercise chooseExercise() {
        var exercises = exerciseService.getListOfExercises();
        if (exercises.isEmpty()) {
            consoleUI.printNoExcercisesFound();
            return null;
        }
        consoleUI.printExercises(exercises);
        int choice = inputUtility.getIntInRange(1, exercises.size());
        return exercises.get(choice - 1);
    }

    private void createAndAddWorkoutExercise(Workout workout) {
        Exercise exercise = chooseExercise();
        if (exercise == null) {
            return;
        }
        workoutService.addWorkoutExercise(workout, exercise);
    }

    private void createAndAddExerciseSet(WorkoutExercise workoutExercise) {
        System.out.println("Enter repetitions:");
        int repetitions = inputUtility.getIntInRange(1, 100);
        System.out.print("Enter the note or a comment to set:");
        String notes = inputUtility.getString();
        workoutService.addExerciseSet(workoutExercise, repetitions, notes);
    }

    public void chooseWorkoutExerciseAndAddExerciseSet(Workout workout) {
        var workoutExercises = workout.getWorkoutExercises();
        if (workoutExercises.isEmpty()) {
            System.err.println("There are no exercises in this workout.Add some!");
            return;
        }
        consoleUI.printAvailableExercisesInWorkout(workout);
        int choice = inputUtility.getIntInRange(1, workoutExercises.size());
        WorkoutExercise workoutExercise = workout.getWorkoutExercises().get(choice - 1);
        createAndAddExerciseSet(workoutExercise);
    }

    public void showWorkout(Workout workout) {
        consoleUI.printCurrentWorkout(workout);
    }

    public void showWorkoutHistory() {
        List<Workout> workoutHistory = workoutService.getWorkouts();
        consoleUI.printWorkouts(workoutHistory);
    }
}

