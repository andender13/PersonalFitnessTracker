package com.mazur.controller;

import com.mazur.model.Exercise;
import com.mazur.service.ExerciseService;
import com.mazur.ui.ConsoleUI;
import com.mazur.utility.InputUtility;

public class ExerciseController {
    private final ExerciseService exerciseService;
    private final ConsoleUI consoleUI;
    private final InputUtility inputUtility;

    public ExerciseController(ExerciseService exerciseService, ConsoleUI consoleUI, InputUtility inputUtility) {
        this.exerciseService = exerciseService;
        this.consoleUI = consoleUI;
        this.inputUtility = inputUtility;
    }

}
