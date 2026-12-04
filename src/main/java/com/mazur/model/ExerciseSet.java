package com.mazur.model;

import java.math.BigDecimal;

public class ExerciseSet {
    private long id;
    private int setNumber;
    private int repetitions;
    private BigDecimal extraWeight;
    private String note;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getSetNumber() {
        return setNumber;
    }

    public void setSetNumber(int setNumber) {
        this.setNumber = setNumber;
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
