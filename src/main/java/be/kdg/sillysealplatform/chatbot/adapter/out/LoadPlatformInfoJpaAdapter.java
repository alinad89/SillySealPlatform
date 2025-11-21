package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.mapper.PlatformInfoMapper;
import be.kdg.sillysealplatform.chatbot.adapter.out.repository.PlatformInfoRepository;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.LoadPlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.NoSuchElementException;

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
                .map(PlatformInfoMapper::fromJpa)
                .orElseGet(PlatformInfo::init);
    }

}
