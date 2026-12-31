package com.rescuedispatch.common;

/** Mức khẩn cấp và hệ số trọng số mặc định (SRS YC-4.1). */
public enum Urgency {
    LOW(1.0),
    MEDIUM(2.0),
    HIGH(3.0),
    CRITICAL(5.0);

    private final double weightFactor;

    Urgency(double weightFactor) {
        this.weightFactor = weightFactor;
    }

    public double weightFactor() {
        return weightFactor;
    }
}
