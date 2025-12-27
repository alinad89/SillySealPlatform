package be.kdg.sillysealplatform.social.port.in.command;

import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

public record RemoveFriendCommand(
        String sub,
        PlayerId friendToBeRemoved
) {
}
