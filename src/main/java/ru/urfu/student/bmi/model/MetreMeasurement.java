package ru.urfu.student.bmi.model;

public final class MetreMeasurement extends Measurement {
    private final double metres;

    public MetreMeasurement(double massKg, double metres) {
        super(massKg, metres);
        this.metres = metres;
    }

    @Override
    public double heightMetres() {
        return metres;
    }
}
