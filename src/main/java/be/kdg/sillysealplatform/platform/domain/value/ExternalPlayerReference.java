package be.kdg.sillysealplatform.platform.domain.value;

public record ExternalPlayerReference(String value) {
    public ExternalPlayerReference {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("External reference cannot be null or blank");
        }
    }

    public static ExternalPlayerReference of(String value) {
        return new ExternalPlayerReference(value);
    }
}
