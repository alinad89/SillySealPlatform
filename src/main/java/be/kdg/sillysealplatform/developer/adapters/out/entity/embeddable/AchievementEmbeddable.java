package be.kdg.sillysealplatform.developer.adapters.out.entity.embeddable;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AchievementEmbeddable {

    private String achievementId;
    private String name;
    private String instructions;
    private String iconUrl;
}
