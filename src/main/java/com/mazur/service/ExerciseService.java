package com.mazur.service;

import com.mazur.model.Exercise;
import com.mazur.repository.ExerciseRepository;

import java.util.List;
import java.util.stream.Collectors;

public class ExerciseService {
    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    public List<Exercise> getListOfExercises() {
        return exerciseRepository.findAll();
    }

    public List<Exercise> getListOfExercisesExcluding(List<Exercise> listOfExcludes) {
        var allExercises = exerciseRepository.findAll();
        return allExercises.stream().filter(exercise -> !listOfExcludes.contains(exercise)).toList();
    }
}
