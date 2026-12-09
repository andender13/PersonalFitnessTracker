package com.mazur.model;

import com.mazur.model.enums.WorkoutStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Workout {
    private long id;
    private String comment = "";
    private LocalDateTime startedAt = LocalDateTime.now();
    private LocalDateTime finishedAt;
    private final List<WorkoutExercise> workoutExercises = new ArrayList<>();
    private WorkoutStatus status = WorkoutStatus.IN_PROGRESS;

    public Workout(long id, String comment, LocalDateTime startedAt, LocalDateTime finishedAt, WorkoutStatus status) {
        this.id = id;
        this.comment = comment;
        this.startedAt = startedAt;
        this.finishedAt = finishedAt;
        this.status = status;
    }

    public Workout() {
    }

    public void completeWorkout() {
        if (status == WorkoutStatus.COMPLETED) {
            throw new IllegalStateException("Workout is already completed");
        }
        finishedAt = LocalDateTime.now();
        status = WorkoutStatus.COMPLETED;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public long getId() {
        return id;
    }

    public String getComment() {
        return comment;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public List<WorkoutExercise> getWorkoutExercises() {
        return List.copyOf(workoutExercises);
    }

    public WorkoutStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Workout{" +
                "id=" + id +
                ", comment='" + comment + '\'' +
                ", startedAt=" + startedAt +
                ", finishedAt=" + finishedAt +
                ", workoutExercises=" + workoutExercises +
                ", status=" + status +
                '}';
    }

    public void addWorkoutExercise(WorkoutExercise workoutExercise) {
        Objects.requireNonNull(workoutExercise);
        ensureInProgress();

        workoutExercises.add(workoutExercise);
    }

    public void addWorkoutExerciseFromDb(WorkoutExercise workoutExercise) {
        Objects.requireNonNull(workoutExercise);
        workoutExercises.add(workoutExercise);
    }

    public void deleteWorkoutExercise(WorkoutExercise workoutExercise) {
        ensureInProgress();
        Objects.requireNonNull(workoutExercise);

        workoutExercises.remove(workoutExercise);
    }

    public boolean containsExercise(WorkoutExercise workoutExercise) {
        ensureInProgress();
        Objects.requireNonNull(workoutExercise);

        return workoutExercises.contains(workoutExercise);
    }

    private void ensureInProgress() {
        if (status != WorkoutStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Cannot modify completed workout"
            );
        }
    }
}
