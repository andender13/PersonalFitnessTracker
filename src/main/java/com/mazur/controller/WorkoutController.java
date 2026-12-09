package com.mazur.controller;

import com.mazur.model.Exercise;
import com.mazur.model.ExerciseSet;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.service.ExerciseService;
import com.mazur.service.WorkoutService;
import com.mazur.ui.ConsoleUI;
import com.mazur.utility.InputUtility;

import java.util.List;
import java.util.Optional;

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
                case 2 -> chooseAndDeleteWorkoutExercise(workout);
                case 3 -> chooseAndAddExerciseSet(workout);
                case 4 -> chooseExerciseSetAndDelete(workout);
                case 5 -> showWorkout(workout);
                case 0 -> {
                    isRunning = false;
                    completeWorkout(workout);
                }
                default -> consoleUI.printIncorrectNumber();
            }
        }
    }

    private void chooseExerciseSetAndDelete(Workout workout) {
        var workoutExercise = chooseWorkoutExercise(workout);
        if (workoutExercise.isEmpty()) {
            return;
        }

        var exerciseSet = chooseExerciseSet(workoutExercise.get());
        if (exerciseSet.isEmpty()) {
            return;
        }

        boolean confirm = inputUtility.confirm("Do you really want to delete set (yes,no):");

        if (confirm) {
            workoutService.deleteExerciseSet(workoutExercise.get(), exerciseSet.get());
        }
    }

    private Optional<ExerciseSet> chooseExerciseSet(WorkoutExercise workoutExercise) {

        if (workoutExercise.getSets().isEmpty()) {
            consoleUI.printNoSetsFound();
            return Optional.empty();
        }

        consoleUI.printAvailableExerciseSets(workoutExercise);
        int choice = inputUtility.getIntInRange(1, workoutExercise.getSets().size());
        return Optional.of(workoutExercise.getSets().get(choice - 1));
    }

    private Optional<WorkoutExercise> chooseWorkoutExercise(Workout workout) {
        List<WorkoutExercise> exercises = workout.getWorkoutExercises();

        if (exercises.isEmpty()) {
            consoleUI.printNoExercisesFound();
            return Optional.empty();
        }

        consoleUI.printAvailableExercisesInWorkouts(exercises);

        int choice = inputUtility.getIntInRange(1, exercises.size());
        return Optional.of(exercises.get(choice - 1));
    }

    private void deleteWorkoutExercise(Workout workout, WorkoutExercise workoutExercise) {
        workoutService.deleteWorkoutExercise(workout, workoutExercise);
    }

    private void chooseAndDeleteWorkoutExercise(Workout workout) {
        var workoutExercise = chooseWorkoutExercise(workout);
        if (workoutExercise.isEmpty()) {
            return;
        }

        boolean confirm = inputUtility.confirm("Do you really want to delete exercise (yes,no):");

        if (confirm) {
            deleteWorkoutExercise(workout, workoutExercise.get());
        }
    }

    private Exercise chooseExercise(Workout workout) {
        List<Exercise> excludes = workout.getWorkoutExercises().stream().map(WorkoutExercise::getExercise).toList();

        var exercises = exerciseService.getListOfExercisesExcluding(excludes);

        if (exercises.isEmpty()) {
            consoleUI.printNoExercisesFound();
            return null;
        }

        consoleUI.printExercises(exercises);
        int choice = inputUtility.getIntInRange(1, exercises.size());
        return exercises.get(choice - 1);
    }

    private void createAndAddWorkoutExercise(Workout workout) {
        Exercise exercise = chooseExercise(workout);
        if (exercise == null) {
            return;
        }
        workoutService.addWorkoutExercise(workout, exercise);
    }

    private void createAndAddExerciseSet(Workout workout, WorkoutExercise workoutExercise) {
        consoleUI.print("Enter repetitions:");
        int repetitions = inputUtility.getIntInRange(1, 100);
        consoleUI.print("Enter the note or a comment to set:");
        String notes = inputUtility.getString();
        workoutService.addExerciseSet(workout, workoutExercise, repetitions, notes);
    }

    public void chooseAndAddExerciseSet(Workout workout) {
        var workoutExercise = chooseWorkoutExercise(workout);
        if (workoutExercise.isEmpty()) {
            return;
        }

        createAndAddExerciseSet(workout, workoutExercise.get());
    }

    public void showWorkout(Workout workout) {
        consoleUI.printCurrentWorkout(workout);
    }

    public void showWorkoutHistory() {
        List<Workout> workoutHistory = workoutService.getWorkouts();
        consoleUI.printWorkouts(workoutHistory);
    }

    public void completeWorkout(Workout workout) {
        boolean confirm = inputUtility.confirm("Do you  want to save the workout (yes,no):");

        if (confirm) {
            workoutService.completeWorkout(workout);
        }
    }
}

