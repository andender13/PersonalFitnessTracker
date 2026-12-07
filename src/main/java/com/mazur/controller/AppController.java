package com.mazur.controller;

import com.mazur.model.Workout;
import com.mazur.ui.ConsoleUI;
import com.mazur.utility.InputUtility;

public class AppController {
    private final ExerciseController exerciseController;
    private final WorkoutController workoutController;
    private final InputUtility inputUtility;
    private final ConsoleUI consoleUI;

    public AppController(ExerciseController exerciseController, WorkoutController workoutController, InputUtility inputUtility, ConsoleUI ui) {
        this.exerciseController = exerciseController;
        this.workoutController = workoutController;
        this.inputUtility = inputUtility;
        this.consoleUI = ui;
    }

    public void run() {
        boolean isRunning = true;
        while (isRunning) {
            consoleUI.printMainMenu();
            int choice = inputUtility.getInt();
            switch (choice) {
                case 1 -> workoutController.startWorkout();
                case 2 -> workoutController.showWorkoutHistory();
                case 0 -> {
                    isRunning = false;
                    consoleUI.printProgramEnding();
                }
                default -> consoleUI.printIncorrectNumber();
            }
        }
    }
}
