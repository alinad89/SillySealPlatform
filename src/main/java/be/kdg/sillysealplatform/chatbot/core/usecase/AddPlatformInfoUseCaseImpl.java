package be.kdg.sillysealplatform.chatbot.core.usecase;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.platform.SavePlatformInfoPort;
import be.kdg.sillysealplatform.chatbot.port.in.usecase.AddPlatformInfoUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.AddRagContentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AddPlatformInfoUseCaseImpl implements AddPlatformInfoUseCase {

    private final SavePlatformInfoPort savePlatformInfoPort;

    @Override
    public PlatformInfo handle(AddRagContentCommand command) {
        var rag= PlatformInfo.getInstance();
        if (command.autoChunk()) {
            rag.turnOnAutoChunk();
        } else {
            rag.turnOffAutoChunk();
        }
        rag.replaceRagVaultContent(List.of(command.content()));
        return savePlatformInfoPort.save(rag);
    }
}
