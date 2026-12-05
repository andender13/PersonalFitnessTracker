package com.mazur.ui;

import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;

import java.util.List;

public class UI {
    public static void printMainMenu() {
        System.out.print("""
                ========================================
                             FITNESS TRACKER
                ========================================
                1. Add new workout
                2. Workout history
                3. Exercise management
                4. Statistics
                5. Personal records
                6. Settings
                
                0. Exit
                ========================================
                Choose option:
                """);
    }

    public static void printWorkoutCreationMenu() {
        System.out.print("""
                ========================================
                             CREATE WORKOUT
                ========================================
                1.Add exercise
                2.Add set
                3.Print workout
                
                0.Exit
                ========================================
                Choose option:
                """);
    }

    public static void printChooseMuscleType() {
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
                ========================================
                """);
    }

    public static void printAvailableExercises(Workout workout) {
        System.out.println("=========Choose the exercise============");
        List<WorkoutExercise> workoutExercises = workout.getWorkoutExercises();
        for (int i = 0; i < workoutExercises.size(); i++) {
            System.out.printf("%d.%s\n", i + 1, workoutExercises.get(i).getExercise().getName());
        }
        System.out.println("========================================");
    }

}
