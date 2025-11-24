package be.kdg.sillysealplatform.chatbot.port.out;

import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

public interface LoadUserPort {
    User findById(UserId id);
}
