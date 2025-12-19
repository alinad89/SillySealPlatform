package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.entity.UserEntity;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.UserRepository;
import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.out.user.LoadUserPort;
import be.kdg.sillysealplatform.chatbot.port.out.user.SaveUserPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserJpaAdapter implements LoadUserPort, SaveUserPort {

    private final UserRepository userRepository;

    @Override
    public User findById(UserId id) {
        var userEntity = userRepository.findById(id.id()).orElseThrow();
        return new User(new UserId(userEntity.getUserId()),userEntity.getUsername());
    }

    @Override
    public User save(User user) {
        var userEntity = userRepository.save(new UserEntity(user.userId().id(),user.username()));
        return new User(new UserId(userEntity.getUserId()),userEntity.getUsername());
    }
}
