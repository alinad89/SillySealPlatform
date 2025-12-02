package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.query.ListIncomingFriendRequestsQuery;
import be.kdg.sillysealplatform.social.ports.out.friendRequest.LoadFriendRequestPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListIncomingFriendRequestsQueryImpl implements ListIncomingFriendRequestsQuery {

    private final LoadFriendRequestPort loadFriendRequestPort;

    @Override
    public List<FriendRequest> listForReceiver(UUID receiverId) {
        var receiver = PlayerId.of(receiverId);

        return loadFriendRequestPort.findAll().stream()
                .filter(request -> request.receiver().equals(receiver))
                .filter(request -> !request.isAccepted())
                .toList();
    }
}
