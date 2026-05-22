package com.scorestream.match.external.impl;

import com.scorestream.match.client.TeamClient;
import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ExternalServiceMessages;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.external.TeamLookupService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TeamLookupServiceImpl implements TeamLookupService {

    private final TeamClient teamClient;

    @Override
    public TeamClientResponse getActiveTeam(Long teamId) {
        try {
            ClientApiResponse<TeamClientResponse> response = teamClient.getTeamById(teamId);

            TeamClientResponse team = extractTeam(response);

            if (!team.active()) {
                throw new BadRequestException(ExternalServiceMessages.TEAM_NOT_ACTIVE);
            }

            return team;

        } catch (FeignException.NotFound exception) {
            throw new BadRequestException(ExternalServiceMessages.TEAM_NOT_FOUND);
        } catch (FeignException exception) {
            throw new BadRequestException(ExternalServiceMessages.TEAM_SERVICE_UNAVAILABLE);
        }
    }

    private TeamClientResponse extractTeam(
            ClientApiResponse<TeamClientResponse> response
    ) {
        if (response == null || !response.success() || response.data() == null) {
            throw new BadRequestException(ExternalServiceMessages.TEAM_NOT_FOUND);
        }

        return response.data();
    }
}