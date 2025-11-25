package be.kdg.sillysealplatform.chatbot.adapter.out.repository;

import be.kdg.sillysealplatform.chatbot.adapter.out.entity.ChatEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChatRepository extends JpaRepository<ChatEntity, UUID> {
    List<ChatEntity> findAllByUserUserId(UUID userId);
}
