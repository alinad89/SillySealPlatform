package be.kdg.sillysealplatform.chatbot.adapter.out.jpa;

import be.kdg.sillysealplatform.chatbot.adapter.out.jpa.mapper.PlatformInfoJpaMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.PlatformInfoRepository;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.platform.LoadPlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class LoadPlatformInfoJpaAdapter implements LoadPlatformInfoPort {
    private final PlatformInfoRepository platformInfoRepository;

    @Override
    public PlatformInfo load() {
        if (PlatformInfo.isInitialized()) {
            return PlatformInfo.getInstance();
        }

        return platformInfoRepository.findById(1L)
                .map(PlatformInfoJpaMapper::fromJpa)
                .orElseGet(PlatformInfo::init);
    }

}
