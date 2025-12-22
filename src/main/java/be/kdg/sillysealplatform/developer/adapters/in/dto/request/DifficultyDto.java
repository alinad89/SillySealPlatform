package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DifficultyDto {
    EASY,
    MEDIUM,
    HARD;

    @JsonValue
    public String toValue() {
        return this.name().toLowerCase();
    }

    @JsonCreator
    public static DifficultyDto fromValue(String value) {
        if (value == null) {
            return MEDIUM; // default
        }
        return valueOf(value.toUpperCase());
    }
}
