package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.SeriesClientResponse;
import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.client.response.VenueClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CreateMatchRequest;
import com.scorestream.match.dto.request.UpdateMatchRequest;
import com.scorestream.match.dto.request.UpdateMatchStatusRequest;
import com.scorestream.match.dto.response.MatchResponse;
import com.scorestream.match.entity.Match;
import com.scorestream.match.enums.MatchStatus;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.SeriesLookupService;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.external.VenueLookupService;
import com.scorestream.match.mapper.MatchMapper;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MatchServiceImpl implements MatchService {

    private final MatchRepository matchRepository;
    private final MatchMapper matchMapper;

    private final SeriesLookupService seriesLookupService;
    private final VenueLookupService venueLookupService;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public MatchResponse createMatch(CreateMatchRequest request) {

        SeriesClientResponse series = seriesLookupService.getActiveSeries(request.seriesId());

        VenueClientResponse venue = venueLookupService.getActiveVenue(request.venueId());

        TeamClientResponse homeTeam = teamLookupService.getActiveTeam(request.homeTeamId());

        TeamClientResponse awayTeam = teamLookupService.getActiveTeam(request.awayTeamId());

        validateDifferentTeams(homeTeam.id(), awayTeam.id());

        Match match = Match.builder()
                .seriesId(series.id())
                .seriesName(series.name())
                .venueId(venue.id())
                .venueName(venue.name())
                .homeTeamId(homeTeam.id())
                .homeTeamName(homeTeam.name())
                .awayTeamId(awayTeam.id())
                .awayTeamName(awayTeam.name())
                .matchNumber(request.matchNumber())
                .title(request.title())
                .startTime(request.startTime())
                .build();

        Match savedMatch = matchRepository.save(match);
        return matchMapper.toResponse(savedMatch);
    }

    @Override
    public MatchResponse getMatchById(Long id) {
        Match match = findMatchById(id);
        return matchMapper.toResponse(match);
    }

    @Override
    public Page<MatchResponse> getAllMatches(Pageable pageable) {
        return matchRepository.findAll(pageable).map(matchMapper::toResponse);
    }

    @Override
    @Transactional
    public MatchResponse updateMatch(Long id, UpdateMatchRequest request) {
        Match match = findMatchById(id);

        Long resolvedSeriesId = match.getSeriesId();
        String resolvedSeriesName = match.getSeriesName();

        Long resolvedVenueId = match.getVenueId();
        String resolvedVenueName = match.getVenueName();

        Long resolvedHomeTeamId = match.getHomeTeamId();
        String resolvedHomeTeamName = match.getHomeTeamName();

        Long resolvedAwayTeamId = match.getAwayTeamId();
        String resolvedAwayTeamName = match.getAwayTeamName();

        if (request.seriesId() != null) {
            SeriesClientResponse series = seriesLookupService.getActiveSeries(request.seriesId());

            resolvedSeriesId = series.id();
            resolvedSeriesName = series.name();
        }

        if (request.venueId() != null) {
            VenueClientResponse venue = venueLookupService.getActiveVenue(request.venueId());

            resolvedVenueId = venue.id();
            resolvedVenueName = venue.name();
        }

        if (request.homeTeamId() != null) {
            TeamClientResponse homeTeam = teamLookupService.getActiveTeam(request.homeTeamId());

            resolvedHomeTeamId = homeTeam.id();
            resolvedHomeTeamName = homeTeam.name();
        }

        if (request.awayTeamId() != null) {
            TeamClientResponse awayTeam = teamLookupService.getActiveTeam(request.awayTeamId());

            resolvedAwayTeamId = awayTeam.id();
            resolvedAwayTeamName = awayTeam.name();
        }

        validateDifferentTeams(resolvedHomeTeamId, resolvedAwayTeamId);

        match.updateSeriesSnapshot(resolvedSeriesId, resolvedSeriesName);

        match.updateVenueSnapshot(resolvedVenueId, resolvedVenueName);

        match.updateTeamsSnapshot(resolvedHomeTeamId, resolvedHomeTeamName, resolvedAwayTeamId, resolvedAwayTeamName);

        match.updateBasicInformation(request.matchNumber() != null ? request.matchNumber() : match.getMatchNumber(),

                request.title() != null ? request.title() : match.getTitle(),

                request.startTime() != null ? request.startTime() : match.getStartTime());

        Match updatedMatch = matchRepository.save(match);
        return matchMapper.toResponse(updatedMatch);
    }

    @Override
    @Transactional
    public void updateMatchStatus(Long id, UpdateMatchStatusRequest request) {
        Match match = findMatchById(id);

        MatchStatus newStatus = parseMatchStatus(request.status());
        match.updateStatus(newStatus);

        matchRepository.save(match);
    }

    private Match findMatchById(Long id) {
        return matchRepository.findById(id).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private void validateDifferentTeams(Long homeTeamId, Long awayTeamId) {
        if (homeTeamId == null || awayTeamId == null) {
            throw new BadRequestException(ValidationMessages.INVALID_MATCH_TEAMS);
        }

        if (homeTeamId.equals(awayTeamId)) {
            throw new BadRequestException(ValidationMessages.INVALID_MATCH_TEAMS);
        }
    }

    private MatchStatus parseMatchStatus(String status) {
        try {
            return MatchStatus.valueOf(status.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_STATUS);
        }
    }
}