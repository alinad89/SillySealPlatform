package be.kdg.sillysealplatform.chatbot.adapter.out.repository;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.ChatJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChatJpaRepository extends JpaRepository<ChatJpaEntity, UUID> {
    List<ChatJpaEntity> findAllByUserUserId(UUID userId);
}
