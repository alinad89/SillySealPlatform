package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.port.in.usecase.AcceptLobbyInvitationUseCase;
import be.kdg.sillysealplatform.social.port.in.dto.command.AcceptLobbyInvitationCommand;
import be.kdg.sillysealplatform.social.port.out.lobbyInvitation.LoadLobbyInvitationPort;
import be.kdg.sillysealplatform.social.port.out.lobbyInvitation.SaveLobbyInvitationPort;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AcceptLobbyInvitationUseCaseImpl implements AcceptLobbyInvitationUseCase {

    private final LoadPlayerProjectionPort loadPlayerProjectionPort;
    private final LoadLobbyInvitationPort loadLobbyInvitationPort;
    private final List<SaveLobbyInvitationPort> saveLobbyInvitationPorts;

    @Override
    public void handle(AcceptLobbyInvitationCommand command) {
        var receiverProjection = loadPlayerProjectionPort.findByExternalReference(
                ExternalPlayerReference.of(command.receiverExternalReference())
        ).orElseThrow(() -> new IllegalArgumentException("Receiver player not found"));

        var invitationId = LobbyInvitationId.of(command.invitationId());
        var receiverId = PlayerId.of(receiverProjection.id().value());

        log.info("Accepting invitation {} by receiver {}", invitationId.value(), receiverId.value());

        var invitation = loadLobbyInvitationPort.findById(invitationId)
                .orElseThrow(() -> new IllegalArgumentException("Lobby invitation not found"));

        log.info("Found invitation - sender: {}, receiver: {}, attempting to accept with: {}",
                invitation.getSender().value(), invitation.getReceiver().value(), receiverId.value());

        invitation.acceptBy(receiverId);

        saveLobbyInvitationPorts.forEach(port -> port.save(invitation));
    }
}
