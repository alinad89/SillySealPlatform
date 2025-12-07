package be.kdg.sillysealplatform.social.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.social.LobbyInvitationAcceptedEvent;
import be.kdg.sillysealplatform.social.domain.exception.LobbyInvitationException;
import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import lombok.Getter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class LobbyInvitation {

    private final LobbyInvitationId id;
    private final PlayerId sender;
    private final PlayerId receiver;
    private final UUID lobbyId;
    private final Instant issuedAt;

    private boolean accepted;
    private final List<DomainEvent> events = new ArrayList<>();

    private final List<DomainEvent> events = new ArrayList<>();

    private LobbyInvitation(LobbyInvitationId id,
                            PlayerId sender,
                            PlayerId receiver,
                            UUID lobbyId,
                            Instant issuedAt) {

        if (sender.equals(receiver)) {
            throw new LobbyInvitationException("You cannot invite yourself to a lobby.");
        }

        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.lobbyId = lobbyId;
        this.issuedAt = issuedAt;
        this.accepted = false;
    }

    public static LobbyInvitation issue(PlayerId sender, PlayerId receiver, UUID lobbyId) {
        return new LobbyInvitation(
                LobbyInvitationId.random(),
                sender,
                receiver,
                lobbyId,
                Instant.now()
        );
    }

    public static LobbyInvitation rehydrate(LobbyInvitationId id, PlayerId sender, PlayerId receiver,
                                            UUID lobbyId, Instant issuedAt, boolean accepted) {
        LobbyInvitation invitation = new LobbyInvitation(id, sender, receiver, lobbyId, issuedAt);
        if (accepted) {
            invitation.accepted = true;
        }
        return invitation;
    }

    public void acceptBy(PlayerId receiverAttemptingToAccept) {
        if (!this.receiver.equals(receiverAttemptingToAccept)) {
            throw new LobbyInvitationException("Invitation does not belong to this receiver.");
        }
        if (accepted) {
            throw new LobbyInvitationException("Invitation already accepted.");
        }
        accepted = true;

        // Publish event for Platform BC to handle joining the lobby
        registerEvent(new LobbyInvitationAcceptedEvent(
                this.id.value(),
                this.sender.value(),
                this.receiver.value(),
                this.lobbyId
        ));
    }

    @Deprecated
    public void accept() {
        if (accepted) throw new LobbyInvitationException("Invitation already accepted.");
        accepted = true;
    }

    private void registerEvent(DomainEvent event) {
        events.add(event);
    }

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copy = List.copyOf(events);
        events.clear();
        return copy;
    }
}
