package com.scorestream.match.service;

import com.scorestream.match.client.response.OfficialClientResponse;
import com.scorestream.match.client.response.PlayerClientResponse;
import com.scorestream.match.client.response.SeriesClientResponse;
import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.client.response.VenueClientResponse;

public interface ClientValidationService {

    TeamClientResponse getValidTeam(Long teamId);

    PlayerClientResponse getValidPlayer(Long playerId);

    SeriesClientResponse getValidSeries(Long seriesId);

    VenueClientResponse getValidVenue(Long venueId);

    OfficialClientResponse getValidOfficial(Long officialId);
}