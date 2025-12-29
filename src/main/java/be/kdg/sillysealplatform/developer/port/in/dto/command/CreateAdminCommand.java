package be.kdg.sillysealplatform.developer.port.in.dto.command;

public record CreateAdminCommand(
        String email,
        String sub
) {
}
