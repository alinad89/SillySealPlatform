package be.kdg.sillysealplatform.chatbot.adapter.out.jpa.mapper;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity.PlatformInfoJpaEntity;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;

public class PlatformInfoJpaMapper {
    public static PlatformInfo fromJpa(PlatformInfoJpaEntity entity) {
        return PlatformInfo.init(entity.getGameplayInfo(), entity.getNavigationInfo(), entity.getAccountManagementInfo());
    }

    public static PlatformInfoJpaEntity toJpa(PlatformInfo platformInfo) {
        return new PlatformInfoJpaEntity(platformInfo.getGameplayInfo(), platformInfo.getNavigationInfo(),
                platformInfo.getAccountManagementInfo());
    }
}
