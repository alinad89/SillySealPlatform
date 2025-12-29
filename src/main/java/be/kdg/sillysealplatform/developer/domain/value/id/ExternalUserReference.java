package be.kdg.sillysealplatform.developer.domain.value.id;

public record ExternalUserReference(
        String sub
) {
    public ExternalUserReference {
        if (sub == null || sub.isBlank()) {
            throw new IllegalArgumentException("External reference cannot be null or blank");
        }
    }

    public static ExternalUserReference of(String sub) {
        return new ExternalUserReference(sub);
    }
}
