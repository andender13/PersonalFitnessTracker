package com.mazur.service;

import com.mazur.model.Exercise;
import com.mazur.model.MuscleType;
import com.mazur.model.TrackingType;
import com.mazur.ui.UI;
import com.mazur.utility.InputUtility;

public class ExerciseService {
    private final InputUtility inputUtility = new InputUtility();

    public static MuscleType chooseMuscletype() {
        InputUtility inputUtility = new InputUtility();
        boolean isEnded = false;
        while (!isEnded) {
            UI.printChooseMuscleType();
            switch (inputUtility.getInt()) {
                case 1 -> {
                    return MuscleType.ARMS;
                }
                case 2 -> {
                    return MuscleType.LEGS;
                }
                case 3 -> {
                    return MuscleType.CHEST;
                }
                case 4 -> {
                    return MuscleType.BACK;
                }
                case 5 -> {
                    return MuscleType.TRICEPS;
                }
                case 6 -> {
                    return MuscleType.BICEPS;
                }
                case 7 -> {
                    return MuscleType.SHOULDERS;
                }
                case 8 -> {
                    return MuscleType.ABS;
                }
                case 9 -> {
                    return MuscleType.FULL_BODY;
                }
                default -> System.out.println("Incorrect number!Try again");
            }
        }
        return MuscleType.ARMS;
    }

    public Exercise createExercise() {
        Exercise exercise = new Exercise();
        System.out.println("Name of exercise:");
        exercise.setName(inputUtility.getString());
        exercise.setMuscleType(chooseMuscletype());
        exercise.setTrackingType(TrackingType.REPETITIONS);
        return exercise;
    }
}
