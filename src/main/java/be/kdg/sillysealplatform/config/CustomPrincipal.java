package be.kdg.sillysealplatform.config;

import java.util.Set;

public record CustomPrincipal(
        String subjectId,
        Set<String> roles,
        String email,
        String username
) {}
