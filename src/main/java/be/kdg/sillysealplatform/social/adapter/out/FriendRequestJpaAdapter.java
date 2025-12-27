package be.kdg.sillysealplatform.social.adapter.out;

import be.kdg.sillysealplatform.social.adapter.out.entity.mappers.FriendRequestJpaMapper;
import be.kdg.sillysealplatform.social.adapter.out.repository.FriendRequestJpaRepository;
import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.FriendRequestId;
import be.kdg.sillysealplatform.social.port.out.friendRequest.LoadFriendRequestPort;
import be.kdg.sillysealplatform.social.port.out.friendRequest.SaveFriendRequestPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class FriendRequestJpaAdapter implements LoadFriendRequestPort, SaveFriendRequestPort {

    private final FriendRequestJpaRepository repository;

    @Override
    public Optional<FriendRequest> findById(FriendRequestId id) {
        return repository.findById(id.value())
                .map(FriendRequestJpaMapper::fromJpa);
    }

    @Override
    public List<FriendRequest> findAll() {
        return repository.findAll().stream()
                .map(FriendRequestJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public FriendRequest save(FriendRequest friendRequest) {
        var entity = FriendRequestJpaMapper.toJpa(friendRequest);
        var saved = repository.save(entity);
        return FriendRequestJpaMapper.fromJpa(saved);
    }
}
