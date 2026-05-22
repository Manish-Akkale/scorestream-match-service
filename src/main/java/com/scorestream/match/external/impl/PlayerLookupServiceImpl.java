package com.scorestream.match.external.impl;

import com.scorestream.match.client.PlayerClient;
import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.PlayerClientResponse;
import com.scorestream.match.constant.message.ExternalServiceMessages;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.external.PlayerLookupService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlayerLookupServiceImpl implements PlayerLookupService {

    private final PlayerClient playerClient;

    @Override
    public PlayerClientResponse getActivePlayer(Long playerId) {
        try {
            ClientApiResponse<PlayerClientResponse> response = playerClient.getPlayerById(playerId);

            PlayerClientResponse player = extractPlayer(response);

            if (!player.active()) {
                throw new BadRequestException(ExternalServiceMessages.PLAYER_NOT_ACTIVE);
            }

            return player;

        } catch (FeignException.NotFound exception) {
            throw new BadRequestException(ExternalServiceMessages.PLAYER_NOT_FOUND);
        } catch (FeignException exception) {
            throw new BadRequestException(ExternalServiceMessages.PLAYER_SERVICE_UNAVAILABLE);
        }
    }

    private PlayerClientResponse extractPlayer(ClientApiResponse<PlayerClientResponse> response) {
        if (response == null || !response.success() || response.data() == null) {
            throw new BadRequestException(ExternalServiceMessages.PLAYER_NOT_FOUND);
        }

        return response.data();
    }
}