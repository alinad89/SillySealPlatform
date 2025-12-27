package be.kdg.sillysealplatform.chatbot.adapter.out.repository;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.PlatformInfoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlatformInfoJpaRepository extends JpaRepository<PlatformInfoJpaEntity, Long> {
}
