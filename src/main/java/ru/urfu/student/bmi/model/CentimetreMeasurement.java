package ru.urfu.student.bmi.model;

public final class CentimetreMeasurement extends Measurement {
    private final double centimetres;

    public CentimetreMeasurement(double massKg, double centimetres) {
        super(massKg, centimetres);
        this.centimetres = centimetres;
    }

    @Override
    public double heightMetres() {
        return centimetres / 100;
    }
}
