package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.port.in.EditPlatformInfoUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.EditPlatformInfoCommand;
import be.kdg.sillysealplatform.chatbot.port.out.platform.LoadPlatformInfoPort;
import be.kdg.sillysealplatform.chatbot.port.out.platform.SavePlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
