package be.kdg.sillysealplatform.chatbot.adapter.out.mapper;

import be.kdg.sillysealplatform.chatbot.adapter.out.entity.PlatformInfoEntity;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;

public class PlatformInfoMapper {
    public static PlatformInfo fromJpa(PlatformInfoEntity entity) {
        return PlatformInfo.init(entity.getGameplayInfo(), entity.getNavigationInfo(), entity.getAccountManagementInfo());
    }

    public static PlatformInfoEntity toJpa(PlatformInfo platformInfo) {
        return new PlatformInfoEntity(platformInfo.getGameplayInfo(), platformInfo.getNavigationInfo(),
                platformInfo.getAccountManagementInfo());
    }
}
