package com.mazur.repository.repository_impl;

import com.mazur.database.ConnectionFactory;
import com.mazur.model.Exercise;
import com.mazur.model.enums.MuscleGroup;
import com.mazur.model.enums.TrackingType;
import com.mazur.repository.ExerciseRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JDBCExerciseRepository implements ExerciseRepository {
    private final ConnectionFactory connectionFactory;

    public JDBCExerciseRepository(ConnectionFactory factory) {
        this.connectionFactory = factory;
    }

    @Override
    public List<Exercise> findAll() {
        String sql = """
                SELECT id, name, muscle_group,tracking_type
                FROM exercises
                ORDER BY id
                """;

        List<Exercise> exercises = new ArrayList<>();

        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Exercise exercise = new Exercise(
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        MuscleGroup.valueOf(resultSet.getString("muscle_group")),
                        TrackingType.valueOf(resultSet.getString("tracking_type"))
                );
                exercises.add(exercise);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve exercises", e);
        }
        return exercises;
    }

    @Override
    public Optional<Exercise> findById(long id) {
        String sql = """
                SELECT id, name, muscle_group, tracking_type
                FROM exercises
                WHERE id=?
                """;

        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                } else {
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve exercise by id " + id, e);
        }

    }

    @Override
    public Exercise save(Exercise exercise) {
        String sql = """
            INSERT INTO exercises (name, muscle_group, tracking_type)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, exercise.getName());
            statement.setString(2, exercise.getMuscleGroup().name());
            statement.setString(3, exercise.getTrackingType().name());

            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long id = generatedKeys.getLong(1);

                    return new Exercise(
                            id,
                            exercise.getName(),
                            exercise.getMuscleGroup(),
                            exercise.getTrackingType()
                    );
                }

                throw new SQLException("Failed to retrieve generated ID");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save exercise", e);
        }
    }

    private Exercise mapRow(ResultSet resultSet) throws SQLException {
        return new Exercise(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                MuscleGroup.valueOf(resultSet.getString("muscle_group")),
                TrackingType.valueOf(resultSet.getString("tracking_type"))
        );
    }
}
