package be.kdg.sillysealplatform.social.domain;

import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

public record PlayerProjection(
        PlayerId id,
        String username,
        String email
) {}
