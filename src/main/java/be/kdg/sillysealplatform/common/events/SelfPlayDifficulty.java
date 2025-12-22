package be.kdg.sillysealplatform.common.events;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SelfPlayDifficulty {
    EASY,
    MEDIUM,
    HARD;

    @JsonValue
    public String toValue() {
        return this.name().toLowerCase();
    }

    @JsonCreator
    public static SelfPlayDifficulty fromValue(String value) {
        if (value == null) {
            return MEDIUM; // default
        }
        return valueOf(value.toUpperCase());
    }
}