package be.kdg.sillysealplatform.chatbot.adapter.out.repository;

import be.kdg.sillysealplatform.chatbot.adapter.out.entity.ChatEntity;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChatRepository extends JpaRepository<ChatEntity, UUID> {
}
