package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.SendLobbyInvitationUseCase;
import be.kdg.sillysealplatform.social.ports.in.command.SendLobbyInvitationCommand;
import be.kdg.sillysealplatform.social.ports.out.lobbyInvitation.SaveLobbyInvitationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SendLobbyInvitationUseCaseImpl implements SendLobbyInvitationUseCase {

    private final List<SaveLobbyInvitationPort> saveLobbyInvitationPorts;

    @Override
    public LobbyInvitation handle(SendLobbyInvitationCommand command) {
        var sender = PlayerId.of(command.senderId());
        var receiver = PlayerId.of(command.receiverId());

        var invitation = LobbyInvitation.issue(sender, receiver, command.lobbyId());

        LobbyInvitation saved = invitation;
        for (SaveLobbyInvitationPort port : saveLobbyInvitationPorts) {
            saved = port.save(invitation);
        }
        return saved;
    }
}
