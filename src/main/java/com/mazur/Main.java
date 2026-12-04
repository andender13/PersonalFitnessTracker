package com.mazur;

import com.mazur.model.Workout;
import com.mazur.service.WorkoutService;
import com.mazur.ui.UI;
import com.mazur.utility.InputUtility;


public class Main {
    private static final InputUtility inputUtility = new InputUtility();
    private static final WorkoutService workoutService = new WorkoutService();

    static void main() {
        boolean isEnded = false;
        while (!isEnded) {
            UI.printMainMenu();
            int choice = inputUtility.getInt();
            switch (choice) {
                case 1: {
                    Workout workout = workoutService.createWorkout();
                    workoutService.handleWorkout(workout);
                    break;
                }
                case 2: {
                    break;
                }
                case 3: {
                    break;
                }
                case 4: {
                    break;
                }
                case 5: {
                    break;
                }
                case 6: {
                    break;
                }
                case 0: {
                    isEnded = true;
                    System.out.println("Ending the program...");
                    break;
                }
                default:
                    System.err.println("Incorrect number!Try again");
                    break;
            }
        }
    }
}

