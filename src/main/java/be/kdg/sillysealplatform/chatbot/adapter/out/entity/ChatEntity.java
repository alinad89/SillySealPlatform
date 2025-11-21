package be.kdg.sillysealplatform.chatbot.adapter.out.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@NoArgsConstructor
@Getter
public class ChatEntity {
    @Id
    private UUID id;

    @Embedded
    private UserEmbeddable user;

    private String chatName;

    @ElementCollection
    @CollectionTable(name = "chat_messages", joinColumns = @JoinColumn(name = "chat_id"))
    private List<MessageEmbeddable> messages = new ArrayList<>();

    public ChatEntity(UUID id,
                      UserEmbeddable user,
                      String chatName,
                      List<MessageEmbeddable> messages) {
        this.id = id;
        this.user = user;
        this.chatName = chatName;
        this.messages = messages;
    }

    @Embeddable
    @NoArgsConstructor
    @Getter
    public static class UserEmbeddable {
        private UUID userId;
        private String username;

        public UserEmbeddable(UUID userId, String username) {
            this.userId = userId;
            this.username = username;
        }
    }

    @Embeddable
    @NoArgsConstructor
    @Getter
    public static class MessageEmbeddable {
        private boolean aiMessage;

        @Column(length = 2000)
        private String content;

        public MessageEmbeddable(boolean aiMessage, String content) {
            this.aiMessage = aiMessage;
            this.content = content;
        }
    }
}
