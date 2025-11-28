package be.kdg.sillysealplatform.social.domain;

import be.kdg.sillysealplatform.social.domain.exception.LobbyInvitationException;
import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

import java.time.Instant;
import java.util.UUID;

public class LobbyInvitation {

    private final LobbyInvitationId id;
    private final PlayerId sender;
    private final PlayerId receiver;
    private final UUID lobbyId;
    private final Instant issuedAt;

    private boolean accepted;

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

    public void accept() {
        if (accepted) throw new LobbyInvitationException("Invitation already accepted.");
        accepted = true;
    }

    public LobbyInvitationId id() { return id; }
    public PlayerId sender() { return sender; }
    public PlayerId receiver() { return receiver; }
    public UUID lobbyId() { return lobbyId; }
    public boolean isAccepted() { return accepted; }
    public Instant issuedAt() { return issuedAt; }
}
