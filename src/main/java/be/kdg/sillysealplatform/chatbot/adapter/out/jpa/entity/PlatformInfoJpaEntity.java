package be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(schema = "chatbot")
@Getter
@NoArgsConstructor
@Deprecated
public class PlatformInfoJpaEntity {
    @Id
    private Long id =1L;

    @PrePersist
    public void prePersist() {
        this.id = 1L;
    }

    public PlatformInfoJpaEntity(String gameplayInfo, String navigationInfo, String accountManagementInfo) {
        this.gameplayInfo = gameplayInfo;
        this.navigationInfo = navigationInfo;
        this.accountManagementInfo = accountManagementInfo;
    }

    private String gameplayInfo;
    private String navigationInfo;
    private String accountManagementInfo;
}
