package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.port.in.query.ListIncomingLobbyInvitationsQuery;
import be.kdg.sillysealplatform.social.port.in.dto.view.LobbyInvitationUserView;
import be.kdg.sillysealplatform.social.port.in.dto.view.LobbyInvitationView;
import be.kdg.sillysealplatform.social.port.out.lobbyInvitation.LoadLobbyInvitationPort;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ListIncomingLobbyInvitationsQueryImpl implements ListIncomingLobbyInvitationsQuery {

    private final LoadLobbyInvitationPort loadLobbyInvitationPort;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public List<LobbyInvitationView> listForReceiver(String receiverExternalReference) {
        var receiverProjection = loadPlayerProjectionPort.findByExternalReference(
                be.kdg.sillysealplatform.social.domain.ExternalPlayerReference.of(receiverExternalReference)
        ).orElseThrow(() -> new IllegalArgumentException("Receiver player not found"));

        var receiverPid = PlayerId.of(receiverProjection.id().value());

        return loadLobbyInvitationPort.findByReceiver(receiverPid).stream()
                .filter(invitation -> !invitation.isAccepted()) // Only show pending invitations
                .map(this::toView)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
    }

    private Optional<LobbyInvitationView> toView(LobbyInvitation invitation) {
        try {
            var senderProjectionOpt = loadPlayerProjectionPort.findById(invitation.getSender());
            var receiverProjectionOpt = loadPlayerProjectionPort.findById(invitation.getReceiver());

            if (senderProjectionOpt.isEmpty()) {
                log.warn("Skipping invitation {} - sender {} not found",
                        invitation.getId().value(), invitation.getSender().value());
                return Optional.empty();
            }

            if (receiverProjectionOpt.isEmpty()) {
                log.warn("Skipping invitation {} - receiver {} not found",
                        invitation.getId().value(), invitation.getReceiver().value());
                return Optional.empty();
            }

            var senderProjection = senderProjectionOpt.get();
            var receiverProjection = receiverProjectionOpt.get();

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

            return Optional.of(new LobbyInvitationView(
                    invitation.getId().value(),
                    sender,
                    receiver,
                    invitation.getLobbyId(),
                    invitation.getIssuedAt()
            ));
        } catch (Exception e) {
            log.error("Error processing invitation {}: {}", invitation.getId().value(), e.getMessage(), e);
            return Optional.empty();
        }
    }
}
