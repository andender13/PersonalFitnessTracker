package com.mazur;

import com.mazur.controller.AppController;
import com.mazur.controller.ExerciseController;
import com.mazur.controller.WorkoutController;
import com.mazur.database.ConnectionFactory;
import com.mazur.repository.ExerciseRepository;
import com.mazur.repository.WorkoutRepository;
import com.mazur.repository.repository_impl.JDBCExerciseRepository;
import com.mazur.repository.repository_impl.JDBCWorkoutRepository;
import com.mazur.service.ExerciseService;
import com.mazur.service.WorkoutService;
import com.mazur.ui.ConsoleUI;
import com.mazur.utility.InputUtility;


public class Main {


    public static void main(String[] args) {
        InputUtility inputUtility = new InputUtility();
        ConsoleUI consoleUI = new ConsoleUI();

        ConnectionFactory connectionFactory = new ConnectionFactory();

        ExerciseRepository exerciseRepository = new JDBCExerciseRepository(connectionFactory);
        WorkoutRepository workoutRepository = new JDBCWorkoutRepository(connectionFactory);

        ExerciseService exerciseService = new ExerciseService(exerciseRepository);
        WorkoutService workoutService = new WorkoutService(workoutRepository);

        WorkoutController workoutController = new WorkoutController(workoutService, exerciseService, consoleUI, inputUtility);
        ExerciseController exerciseController = new ExerciseController(exerciseService, consoleUI, inputUtility);
        AppController appController = new AppController(exerciseController, workoutController, inputUtility, consoleUI);

        appController.run();
    }
}

