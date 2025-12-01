package be.kdg.sillysealplatform.platform.port.in.command;

public record RegisterPlayerCommand(
        String email, String username, String sub
) {
}
