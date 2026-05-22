package com.scorestream.match.external;

import com.scorestream.match.client.response.TeamClientResponse;

public interface TeamLookupService {

    TeamClientResponse getActiveTeam(Long teamId);
}