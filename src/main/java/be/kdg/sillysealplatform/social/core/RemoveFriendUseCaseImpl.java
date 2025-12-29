package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.port.in.usecase.RemoveFriendUseCase;
import be.kdg.sillysealplatform.social.port.in.dto.command.RemoveFriendCommand;
import be.kdg.sillysealplatform.social.port.out.friendList.LoadFriendListPort;
import be.kdg.sillysealplatform.social.port.out.friendList.SaveFriendListPort;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class RemoveFriendUseCaseImpl implements RemoveFriendUseCase {

    private final LoadFriendListPort loadFriendListPort;
    private final SaveFriendListPort saveFriendListPort;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public void handle(RemoveFriendCommand cmd) {
        var externalRef = ExternalPlayerReference.of(cmd.sub());
        var ownerProjection = loadPlayerProjectionPort.findByExternalReference(externalRef)
                .orElseThrow(() -> new IllegalArgumentException("Player not found for subject ID: " + cmd.sub()));
        var ownerId = ownerProjection.id();

        loadFriendListPort.findByOwnerId(ownerId)
                .ifPresent(friendList -> {
                    friendList.removeFriend(cmd.friendToBeRemoved());
                    saveFriendListPort.save(friendList);
                });

        loadFriendListPort.findByOwnerId(cmd.friendToBeRemoved())
                .ifPresent(friendList -> {
                    friendList.removeFriend(ownerId);
                    saveFriendListPort.save(friendList);
                });
    }
}
