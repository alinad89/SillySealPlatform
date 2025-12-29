package be.kdg.sillysealplatform.platform.port.in.dto.command;

public record RegisterPlayerCommand(
        String email, String username, String sub
) {
}
