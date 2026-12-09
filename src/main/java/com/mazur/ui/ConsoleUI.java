package com.mazur.ui;

import com.mazur.model.Exercise;
import com.mazur.model.ExerciseSet;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class ConsoleUI {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public void printMainMenu() {
        System.out.print("""
                ========================================
                             FITNESS TRACKER
                ========================================
                1. Add new workout
                2. Workout history
                
                0. Exit
                ========================================
                Choose option:""");
    }

    public void printWorkoutCreationMenu() {
        System.out.print("""
                ========================================
                             CREATE WORKOUT
                ========================================
                1.Add exercise
                2.Delete exercise
                3.Add set
                4.Delete set
                5.Print workout
                
                0.Exit
                ========================================
                Choose option:""");
    }

    public void printChooseMuscleType() {
        System.out.print("""
                ========================================
                1.Arms
                2.Legs
                3.Chest
                4.Back
                5.Triceps
                6.Biceps
                7.Shoulders
                8.Abs
                9.Fullbody
                ========================================""");
    }

    public void printAvailableExercisesInWorkouts(List<WorkoutExercise> exercises) {
        System.out.println("========================================");
        for (int i = 0; i < exercises.size(); i++) {
            System.out.printf("%d.%s\n", i + 1, exercises.get(i).getExercise().getName());
        }
        System.out.print("========================================\nChoose exercise:");
    }

    public void printAvailableExerciseSets(WorkoutExercise workoutExercise) {
        System.out.println("========================================");
        for (int i = 0; i < workoutExercise.getSets().size(); i++) {
            System.out.printf("%d.%s\n", i + 1, workoutExercise.getSets().get(i).getRepetitions());
        }
        System.out.print("========================================\nChoose exercise:");
    }

    public void printExercises(List<Exercise> exercises) {
        System.out.println("========================================");
        for (int i = 0; i < exercises.size(); i++) {
            System.out.printf("%d.%s\n", i + 1, exercises.get(i).getName());
        }
        System.out.print("========================================\nChoose exercise:");
    }

    public void printWorkout(Workout workout) {
        System.out.println("========================================");

        System.out.print("  " + workout.getStartedAt().format(DATE_TIME_FORMATTER) + " - ");
        if (workout.getFinishedAt() != null) {
            System.out.println(workout.getFinishedAt().format(DATE_TIME_FORMATTER));
        } else {
            System.out.println();
        }

        for (WorkoutExercise exercise : workout.getWorkoutExercises()) {
            System.out.println("========================================");
            System.out.println(exercise.getExercise().getName() + " | " + exercise.getExercise().getMuscleGroup());
            for (ExerciseSet set : exercise.getSets()) {
                printExerciseSet(set);
            }
        }
    }

    public void printExerciseSet(ExerciseSet exerciseSet) {
        System.out.printf("%d)Repetitions:%d\n  ExtraWeight:%.2f\n  Notes:%s\n",
                exerciseSet.getSetNumber(),
                exerciseSet.getRepetitions(),
                exerciseSet.getExtraWeight(),
                exerciseSet.getNote());
    }

    public void printWorkouts(List<Workout> list) {
        if (list.isEmpty()) {
            System.err.println("Thera are no workouts to show!");
            return;
        }

        System.out.println("""
                ========================================
                           WORKOUT HISTORY""");
        for (Workout workout : list) {
            printWorkout(workout);
        }
    }

    public void printCurrentWorkout(Workout workout) {
        System.out.println("""
                ========================================
                            CURRENT WORKOUT""");
        printWorkout(workout);
    }

    public void printProgramEnding() {
        System.out.println("Ending the program...");
    }

    public void printIncorrectNumber() {
        System.err.println("Incorrect number!Try again");
    }

    public void printNoExercisesFound() {
        System.err.println("No exercises found!");
    }

    public void printNoSetsFound() {
        System.err.println("No sets found!");
    }

    public void print(String line) {
        System.out.println(line);
    }
}
