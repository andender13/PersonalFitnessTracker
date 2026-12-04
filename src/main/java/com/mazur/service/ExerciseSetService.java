package com.mazur.service;

import com.mazur.model.*;
import com.mazur.utility.InputUtility;

public class ExerciseSetService {
    private static final InputUtility inputUtility = new InputUtility();

    public ExerciseSet createExerciseSet(WorkoutExercise workoutExercise) {
        ExerciseSet exerciseSet = new ExerciseSet();
        exerciseSet.setSetNumber(workoutExercise.getSets().size() + 1);
        System.out.println("Enter repetitions:");
        exerciseSet.setRepetitions(inputUtility.getIntInRange(0, 50));
        System.out.print("Enter the note or a comment to set:");
        exerciseSet.setNote(inputUtility.getString());
        return exerciseSet;
    }
}
