package be.kdg.sillysealplatform.platform.adapter.in.request;

import be.kdg.sillysealplatform.platform.adapter.in.request.dto.FavouriteStatusAction;

public record ChangeFavouriteStatusRequest(
    FavouriteStatusAction action
) {
}
