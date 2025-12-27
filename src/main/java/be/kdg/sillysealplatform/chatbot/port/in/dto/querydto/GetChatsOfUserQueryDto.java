package be.kdg.sillysealplatform.chatbot.port.in.dto.querydto;

import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

public record GetChatsOfUserQueryDto(
        UserId id
) {
}
