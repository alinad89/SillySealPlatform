package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.repository.UserRepository;
import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.out.LoadUserPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserJpaAdapter implements LoadUserPort {

    private final UserRepository userRepository;

    @Override
    public User findById(UserId id) {
        var userEntity = userRepository.findById(id.id()).orElseThrow();
        return new User(new UserId(userEntity.getUserId()),userEntity.getUsername());
    }
}
