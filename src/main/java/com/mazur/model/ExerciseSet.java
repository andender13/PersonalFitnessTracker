package com.mazur.model;

import java.math.BigDecimal;

public class ExerciseSet {
    private long id;
    private final int setNumber;
    private int repetitions;
    private BigDecimal extraWeight = BigDecimal.ZERO;
    private String note = "";

    public ExerciseSet(long id, int setNumber, int repetitions, BigDecimal extraWeight, String note) {
        this.id = id;
        this.setNumber = setNumber;
        this.repetitions = repetitions;
        this.extraWeight = extraWeight;
        this.note = note;
    }

    public ExerciseSet(int setNumber, int repetitions, String note) {
        this.setNumber = setNumber;
        this.repetitions = repetitions;
        this.note = note;
    }

    public long getId() {
        return id;
    }

    public int getSetNumber() {
        return setNumber;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public BigDecimal getExtraWeight() {
        return extraWeight;
    }

    public void setExtraWeight(BigDecimal extraWeight) {
        this.extraWeight = extraWeight;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "ExerciseSet{" +
                "id=" + id +
                ", setNumber=" + setNumber +
                ", repetitions=" + repetitions +
                ", extraWeight=" + extraWeight +
                ", note='" + note + '\'' +
                '}';
    }
}
