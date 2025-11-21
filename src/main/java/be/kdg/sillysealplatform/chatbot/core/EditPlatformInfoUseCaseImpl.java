package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.in.EditPlatformInfoUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.EditPlatformInfoCommand;
import be.kdg.sillysealplatform.chatbot.port.out.LoadPlatformInfoPort;
import be.kdg.sillysealplatform.chatbot.port.out.SavePlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class EditPlatformInfoUseCaseImpl implements EditPlatformInfoUseCase {

    private final LoadPlatformInfoPort loadPlatformInfoPort;
    private final SavePlatformInfoPort savePlatformInfoPort;

    @Override
    public void handle(EditPlatformInfoCommand command) {
        var platformInfo = loadPlatformInfoPort.load();
        platformInfo.changeGameplayInfo(command.gameplayInfo());
        platformInfo.changeNavigationInfo(command.navigationInfo());
        platformInfo.changeAccountManagementInfo(command.accountManagement());
        savePlatformInfoPort.save(platformInfo);
    }
}
