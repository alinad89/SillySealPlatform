package be.kdg.sillysealplatform.chatbot.adapter.out.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(schema = "chatbot")
@NoArgsConstructor
@Getter
public class ChatEntity {
    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER)
    private UserEntity user;

    private String chatName;

    @ElementCollection
    @CollectionTable(schema = "chatbot", name = "chat_messages", joinColumns = @JoinColumn(name = "chat_id"))
    private List<MessageEmbeddable> messages = new ArrayList<>();

    public ChatEntity(UUID id,
                      UserEntity user,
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
    public static class MessageEmbeddable {
        private boolean aiMessage;

        @Column(length = 10000)
        private String content;

        private LocalDateTime time;

        public MessageEmbeddable(boolean aiMessage, String content, LocalDateTime time) {
            this.aiMessage = aiMessage;
            this.content = content;
            this.time = time;
        }
    }
}
