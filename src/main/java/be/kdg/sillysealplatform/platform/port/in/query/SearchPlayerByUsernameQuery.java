package be.kdg.sillysealplatform.platform.port.in.query;

public record SearchPlayerByUsernameQuery(
        String currentUserSub,
        String username
) {
}
