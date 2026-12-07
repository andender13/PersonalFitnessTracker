package com.mazur.repository;

import com.mazur.model.Exercise;

import java.util.List;
import java.util.Optional;

public interface ExerciseRepository {
    List<Exercise> findAll();

    Optional<Exercise> findById(long id);

    Exercise save(Exercise exercise);

}
