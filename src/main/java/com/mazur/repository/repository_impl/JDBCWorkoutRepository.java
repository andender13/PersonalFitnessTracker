package com.mazur.repository.repository_impl;

import com.mazur.database.ConnectionFactory;
import com.mazur.model.Exercise;
import com.mazur.model.ExerciseSet;
import com.mazur.model.Workout;
import com.mazur.model.WorkoutExercise;
import com.mazur.model.enums.MuscleGroup;
import com.mazur.model.enums.TrackingType;
import com.mazur.model.enums.WorkoutStatus;
import com.mazur.repository.WorkoutRepository;

import java.sql.*;
import java.util.*;

public class JDBCWorkoutRepository implements WorkoutRepository {
    private final ConnectionFactory connectionFactory;

    public JDBCWorkoutRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public List<Workout> findAll() {
        Map<Long, Workout> workoutMap = new LinkedHashMap<>();
        Map<Long, WorkoutExercise> workoutExerciseMap = new HashMap<>();

        String sql1 = """
                SELECT id, comment, started_at, finished_at, status
                FROM workouts
                ORDER BY started_at, id
                """;
        String sql2 = """
                SELECT we.id, we.exercise_id, we.workout_id, e.name, e.muscle_group, e.tracking_type
                FROM workout_exercises we
                INNER JOIN exercises e ON we.exercise_id = e.id
                """;
        String sql3 = """
                SELECT id, workout_exercise_id, set_number, repetitions, extra_weight, notes
                FROM exercise_sets
                ORDER BY exercise_sets.workout_exercise_id,set_number
                """;

        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement statement1 = connection.prepareStatement(sql1);
             ResultSet resultSet = statement1.executeQuery()) {

            while (resultSet.next()) {
                Timestamp finishedAt = resultSet.getTimestamp("finished_at");

                workoutMap.put(resultSet.getLong("id"),
                        new Workout(
                                resultSet.getLong("id"),
                                resultSet.getString("comment"),
                                resultSet.getTimestamp("started_at").toLocalDateTime(),
                                finishedAt == null ? null : finishedAt.toLocalDateTime(),
                                WorkoutStatus.valueOf(resultSet.getString("status"))
                        ));
            }

            try (PreparedStatement statement2 = connection.prepareStatement(sql2);
                 ResultSet resultSet2 = statement2.executeQuery()) {

                while (resultSet2.next()) {

                    WorkoutExercise workoutExercise = new WorkoutExercise(
                            resultSet2.getLong("id"),
                            new Exercise(
                                    resultSet2.getString("name"),
                                    MuscleGroup.valueOf(resultSet2.getString("muscle_group")),
                                    TrackingType.valueOf(resultSet2.getString("tracking_type"))));

                    workoutExerciseMap.put(resultSet2.getLong("id"), workoutExercise);
                    workoutMap.get(resultSet2.getLong("workout_id")).addWorkoutExercise(workoutExercise);
                }
            }

            try (PreparedStatement statement3 = connection.prepareStatement(sql3);
                 ResultSet resultSet3 = statement3.executeQuery()) {

                while (resultSet3.next()) {
                    workoutExerciseMap.get(resultSet3.getLong("workout_exercise_id")).
                            addSet(new ExerciseSet(
                                    resultSet3.getLong("id"),
                                    resultSet3.getInt("set_number"),
                                    resultSet3.getInt("repetitions"),
                                    resultSet3.getBigDecimal("extra_weight"),
                                    resultSet3.getString("notes")
                            ));

                }
            }

            return new ArrayList<>(workoutMap.values());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Workout> findById(long id) {
        return Optional.empty();
    }

    @Override
    public Workout save(Workout workout) {
        String workoutSql = """
            INSERT INTO workouts (comment, started_at, finished_at, status)
            VALUES (?, ?, ?, ?)
            """;

        String workoutExerciseSql = """
            INSERT INTO workout_exercises (workout_id, exercise_id)
            VALUES (?, ?)
            """;

        String exerciseSetSql = """
            INSERT INTO exercise_sets
                (workout_exercise_id, set_number, repetitions, extra_weight, notes)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection = connectionFactory.getConnection()) {
            connection.setAutoCommit(false);

            try {
                long workoutId;

                try (PreparedStatement statement = connection.prepareStatement(
                        workoutSql, Statement.RETURN_GENERATED_KEYS)) {

                    statement.setString(1, workout.getComment());
                    statement.setTimestamp(2, Timestamp.valueOf(workout.getStartedAt()));

                    if (workout.getFinishedAt() != null) {
                        statement.setTimestamp(3, Timestamp.valueOf(workout.getFinishedAt()));
                    } else {
                        statement.setNull(3, Types.TIMESTAMP);
                    }

                    statement.setString(4, workout.getStatus().name());

                    statement.executeUpdate();
                    workoutId = getGeneratedId(statement);
                }

                // Создаём объект с ID, полученным из БД
                Workout savedWorkout = new Workout(
                        workoutId,
                        workout.getComment(),
                        workout.getStartedAt(),
                        workout.getFinishedAt(),
                        workout.getStatus()
                );

                // 2. Сохраняем WorkoutExercise
                for (WorkoutExercise workoutExercise : workout.getWorkoutExercises()) {
                    long workoutExerciseId;

                    try (PreparedStatement statement = connection.prepareStatement(
                            workoutExerciseSql, Statement.RETURN_GENERATED_KEYS)) {

                        statement.setLong(1, workoutId);
                        statement.setLong(2, workoutExercise.getExercise().getId());

                        statement.executeUpdate();
                        workoutExerciseId = getGeneratedId(statement);
                    }

                    WorkoutExercise savedWorkoutExercise = new WorkoutExercise(
                            workoutExerciseId,
                            workoutExercise.getExercise()
                    );

                    // 3. Сохраняем ExerciseSet
                    for (ExerciseSet exerciseSet : workoutExercise.getSets()) {
                        long exerciseSetId;

                        try (PreparedStatement statement = connection.prepareStatement(
                                exerciseSetSql, Statement.RETURN_GENERATED_KEYS)) {

                            statement.setLong(1, workoutExerciseId);
                            statement.setInt(2, exerciseSet.getSetNumber());
                            statement.setInt(3, exerciseSet.getRepetitions());
                            statement.setBigDecimal(4, exerciseSet.getExtraWeight());
                            statement.setString(5, exerciseSet.getNote());

                            statement.executeUpdate();
                            exerciseSetId = getGeneratedId(statement);
                        }

                        savedWorkoutExercise.addSet(new ExerciseSet(
                                exerciseSetId,
                                exerciseSet.getSetNumber(),
                                exerciseSet.getRepetitions(),
                                exerciseSet.getExtraWeight(),
                                exerciseSet.getNote()
                        ));
                    }

                    savedWorkout.addWorkoutExercise(savedWorkoutExercise);
                }

                connection.commit();

                return savedWorkout;

            } catch (SQLException | RuntimeException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }

                throw new RuntimeException("Failed to save workout", e);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Database connection error", e);
        }
    }
    private long getGeneratedId(PreparedStatement statement) throws SQLException {
        try (ResultSet resultSet = statement.getGeneratedKeys()) {
            if (resultSet.next()) {
                return resultSet.getLong(1);
            }

            throw new SQLException("Failed to retrieve generated ID");
        }
    }
}
