package com.mazur.repository;

import com.mazur.model.Workout;

import java.util.List;
import java.util.Optional;

public interface WorkoutRepository {
    List<Workout> findAll();

    Optional<Workout> findById(long id);

    Workout save(Workout workout);
}
