package be.kdg.sillysealplatform.chatbot.adapter.out.jpa;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.mapper.PlatformInfoJpaMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.PlatformInfoRepository;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.platform.SavePlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Repository;

@Order(1)
@Repository
@RequiredArgsConstructor
public class SavePlatformInfoJpaAdapter implements SavePlatformInfoPort {

    private final PlatformInfoRepository platformInfoRepository;

    @Override
    public PlatformInfo save(PlatformInfo platformInfo) {
        if (PlatformInfo.isInitialized()) {
            return PlatformInfo.getInstance();
        }
        return PlatformInfoJpaMapper.fromJpa(platformInfoRepository.save(PlatformInfoJpaMapper.toJpa(platformInfo)));
    }
}
