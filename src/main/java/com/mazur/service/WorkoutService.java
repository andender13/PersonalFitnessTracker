package com.mazur.service;

import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.ui.UI;
import com.mazur.utility.InputUtility;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WorkoutService {
    private List<Workout> workouts = new ArrayList<>();
    private final InputUtility inputUtility = new InputUtility();
    private final WorkoutExerciseService workoutExerciseService = new WorkoutExerciseService();

    public Workout createWorkout() {
        Workout workout = new Workout(workouts.size() + 1);
        workouts.add(workout);
        return workout;
    }

    public void handleWorkout(Workout workout) {
        boolean isEnded = false;
        while (!isEnded) {
            UI.printWorkoutCreationMenu();
            int choice = inputUtility.getInt();
            switch (choice) {
                case 1 -> {
                    WorkoutExercise exercise = workoutExerciseService.createWorkoutExercise();
                    if (workout.getWorkoutExercises().stream().
                            noneMatch(i -> Objects.equals(i.getExercise().getName(), exercise.getExercise().getName()))) {
                        workout.getWorkoutExercises().add(exercise);
                    } else {
                        System.err.println("This exercise already exists!");
                    }
                }
                case 2 -> {
                    workoutExerciseService.addExerciseSet(workoutExerciseService.chooseWorkoutExercise(workout));
                }
                case 3 -> {
                    System.out.println(workout);
                }
                case 0 -> {
                    isEnded = true;
                }
                default -> System.err.println("Incorrect number!Try again");
            }
        }
    }
}
