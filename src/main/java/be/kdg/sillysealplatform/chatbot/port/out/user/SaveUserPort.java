package be.kdg.sillysealplatform.chatbot.port.out.user;

import be.kdg.sillysealplatform.chatbot.domain.value.User;

public interface SaveUserPort {
    User save (User user);
}
