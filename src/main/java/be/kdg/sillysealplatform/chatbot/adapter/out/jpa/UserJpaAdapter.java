package be.kdg.sillysealplatform.chatbot.adapter.out.jpa;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.UserJpaEntity;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.UserJpaRepository;
import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.out.user.LoadUserPort;
import be.kdg.sillysealplatform.chatbot.port.out.user.SaveUserPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
@RequiredArgsConstructor
public class UserJpaAdapter implements LoadUserPort, SaveUserPort {

    private final UserJpaRepository userJpaRepository;

    @Override
    public User findById(UserId id) {
        var userEntity = userJpaRepository.findById(id.id()).orElseThrow();
        return new User(
                UserId.of(userEntity.getUserId()),
                ExternalUserReference.of(userEntity.getExternalReference()),
                userEntity.getUsername()
        );
    }

    @Override
    public User save(User user) {
        var userEntity = userJpaRepository.save(new UserJpaEntity(
                user.userId().id(),
                user.username(),
                user.externalUserReference().sub()
        ));
        return new User(
                UserId.of(userEntity.getUserId()),
                ExternalUserReference.of(userEntity.getExternalReference()),
                userEntity.getUsername()
        );
    }
}
