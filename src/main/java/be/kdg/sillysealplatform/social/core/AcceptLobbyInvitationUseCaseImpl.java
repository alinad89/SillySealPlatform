package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.AcceptLobbyInvitationUseCase;
import be.kdg.sillysealplatform.social.ports.in.command.AcceptLobbyInvitationCommand;
import be.kdg.sillysealplatform.social.ports.out.lobbyInvitation.LoadLobbyInvitationPort;
import be.kdg.sillysealplatform.social.ports.out.lobbyInvitation.SaveLobbyInvitationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AcceptLobbyInvitationUseCaseImpl implements AcceptLobbyInvitationUseCase {

    private final LoadLobbyInvitationPort loadLobbyInvitationPort;
    private final SaveLobbyInvitationPort saveLobbyInvitationPort;

    @Override
    public void handle(AcceptLobbyInvitationCommand command) {
        var invitationId = new LobbyInvitationId(command.invitationId());
        var receiverId = PlayerId.of(command.receiverId());

        var invitation = loadLobbyInvitationPort.findById(invitationId)
                .orElseThrow(() -> new IllegalArgumentException("Lobby invitation not found"));

        invitation.acceptBy(receiverId);

        saveLobbyInvitationPort.save(invitation);
    }
}
