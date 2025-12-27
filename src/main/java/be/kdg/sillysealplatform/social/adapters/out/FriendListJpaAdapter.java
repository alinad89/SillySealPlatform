package be.kdg.sillysealplatform.social.adapters.out;

import be.kdg.sillysealplatform.social.adapters.out.entity.mappers.FriendListJpaMapper;
import be.kdg.sillysealplatform.social.adapters.out.repository.FriendListJpaRepository;
import be.kdg.sillysealplatform.social.domain.FriendList;
import be.kdg.sillysealplatform.social.domain.ids.FriendListId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.out.friendList.LoadFriendListPort;
import be.kdg.sillysealplatform.social.ports.out.friendList.SaveFriendListPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class FriendListJpaAdapter implements LoadFriendListPort, SaveFriendListPort {

    private final FriendListJpaRepository repository;

    @Override
    public Optional<FriendList> findById(FriendListId id) {
        return repository.findById(id.value())
                .map(FriendListJpaMapper::fromJpa);
    }

    @Override
    public Optional<FriendList> findByOwnerId(PlayerId ownerId) {
        return repository.findByOwnerId(ownerId.value())
                .map(FriendListJpaMapper::fromJpa);
    }

    @Override
    public List<FriendList> findAll() {
        return repository.findAll().stream()
                .map(FriendListJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public FriendList save(FriendList friendList) {
        var entity = FriendListJpaMapper.toJpa(friendList);
        var saved = repository.save(entity);
        return FriendListJpaMapper.fromJpa(saved);
    }
}
