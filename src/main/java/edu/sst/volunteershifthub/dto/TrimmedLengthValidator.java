package edu.sst.volunteershifthub.dto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TrimmedLengthValidator implements ConstraintValidator<TrimmedLength, String> {
    private int min;
    private int max;

    @Override public void initialize(TrimmedLength constraint) {
        min = constraint.min();
        max = constraint.max();
    }

    @Override public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;
        int length = value.trim().length();
        return length >= min && length <= max;
    }
}
