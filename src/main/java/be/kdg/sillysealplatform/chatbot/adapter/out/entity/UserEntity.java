package be.kdg.sillysealplatform.chatbot.adapter.out.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@NoArgsConstructor
@Getter
public class UserEntity {
    @Id
    private UUID userId;
    private String username;

    public UserEntity(UUID userId, String username) {
        this.userId = userId;
        this.username = username;
    }
}
