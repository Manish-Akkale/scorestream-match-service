package com.scorestream.match.external;

import com.scorestream.match.client.response.PlayerClientResponse;

public interface PlayerLookupService {

    PlayerClientResponse getActivePlayer(Long playerId);
}