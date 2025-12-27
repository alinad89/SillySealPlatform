package be.kdg.sillysealplatform.chatbot.adapter.out.repository;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserJpaEntity, UUID> {
}
