package be.kdg.sillysealplatform.chatbot.adapter.out.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Entity
@Table(schema = "chatbot")
@Getter
@NoArgsConstructor
public class PlatformInfoEntity {
    @Id
    private Long id =1L;

    @PrePersist
    public void prePersist() {
        this.id = 1L;
    }

    public PlatformInfoEntity(String gameplayInfo, String navigationInfo, String accountManagementInfo) {
        this.gameplayInfo = gameplayInfo;
        this.navigationInfo = navigationInfo;
        this.accountManagementInfo = accountManagementInfo;
    }

    private String gameplayInfo;
    private String navigationInfo;
    private String accountManagementInfo;
}
