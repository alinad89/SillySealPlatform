package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.mapper.PlatformInfoMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.PlatformInfoRepository;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.platform.SavePlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SavePlatformInfoJpaAdapter implements SavePlatformInfoPort {

    private final PlatformInfoRepository platformInfoRepository;

    @Override
    public PlatformInfo save(PlatformInfo platformInfo) {
        if (PlatformInfo.isInitialized()) {
            return PlatformInfo.getInstance();
        }
        return PlatformInfoMapper.fromJpa(platformInfoRepository.save(PlatformInfoMapper.toJpa(platformInfo)));
    }
}
