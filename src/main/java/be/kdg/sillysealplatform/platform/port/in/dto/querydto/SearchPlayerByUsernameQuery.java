package be.kdg.sillysealplatform.platform.port.in.dto.querydto;

public record SearchPlayerByUsernameQuery(
        String currentUserSub,
        String username
) {
}
