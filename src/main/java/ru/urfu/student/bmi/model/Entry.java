package ru.urfu.student.bmi.model;

public record Entry(HeightUnit unit, double massKg, double height) implements Comparable<Entry> {
    public Entry {
        unit.measurement(massKg, height);
    }

    public Measurement measurement() { return unit.measurement(massKg, height); }

    @Override
    public int compareTo(Entry other) {
        return measurement().compareTo(other.measurement());
    }
}
