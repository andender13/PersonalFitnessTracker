package com.mazur.service;

import com.mazur.model.Exercise;
import com.mazur.repository.ExerciseRepository;

import java.util.List;

public class ExerciseService {
    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    public List<Exercise> getListOfExercises() {
        return exerciseRepository.findAll();
    }
}
