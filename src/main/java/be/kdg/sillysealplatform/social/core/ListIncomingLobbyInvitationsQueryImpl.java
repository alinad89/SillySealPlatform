package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.ListIncomingLobbyInvitationsQuery;
import be.kdg.sillysealplatform.social.ports.in.view.LobbyInvitationUserView;
import be.kdg.sillysealplatform.social.ports.in.view.LobbyInvitationView;
import be.kdg.sillysealplatform.social.ports.out.lobbyInvitation.LoadLobbyInvitationPort;
import be.kdg.sillysealplatform.social.ports.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListIncomingLobbyInvitationsQueryImpl implements ListIncomingLobbyInvitationsQuery {

    private final LoadLobbyInvitationPort loadLobbyInvitationPort;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public List<LobbyInvitationView> listForReceiver(UUID receiverId) {
        var receiverPid = PlayerId.of(receiverId);

        return loadLobbyInvitationPort.findByReceiver(receiverPid).stream()
                .map(this::toView)
                .toList();
    }

    private LobbyInvitationView toView(LobbyInvitation invitation) {
        var senderProjection = loadPlayerProjectionPort.findById(invitation.getSender())
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));

        var receiverProjection = loadPlayerProjectionPort.findById(invitation.getReceiver())
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        var sender = new LobbyInvitationUserView(
                senderProjection.id().value(),
                senderProjection.username(),
                senderProjection.email()
        );

        var receiver = new LobbyInvitationUserView(
                receiverProjection.id().value(),
                receiverProjection.username(),
                receiverProjection.email()
        );

        return new LobbyInvitationView(
                invitation.getId().value(),
                sender,
                receiver,
                invitation.getLobbyId(),
                invitation.getIssuedAt()
        );
    }
}
