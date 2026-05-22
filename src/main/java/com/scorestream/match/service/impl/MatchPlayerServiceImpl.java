package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.PlayerClientResponse;
import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.AnnouncePlayingXiRequest;
import com.scorestream.match.dto.request.AssignCaptainRequest;
import com.scorestream.match.dto.request.AssignMatchPlayersRequest;
import com.scorestream.match.dto.request.AssignWicketKeeperRequest;
import com.scorestream.match.dto.request.MatchPlayerAssignmentDto;
import com.scorestream.match.dto.response.MatchPlayerResponse;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.MatchPlayer;
import com.scorestream.match.enums.MatchPlayerRole;
import com.scorestream.match.enums.MatchPlayerStatus;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.PlayerLookupService;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.mapper.MatchPlayerMapper;
import com.scorestream.match.repository.MatchPlayerRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.service.MatchPlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MatchPlayerServiceImpl implements MatchPlayerService {

    private static final int PLAYING_XI_SIZE = 11;

    private final MatchRepository matchRepository;
    private final MatchPlayerRepository matchPlayerRepository;

    private final MatchPlayerMapper matchPlayerMapper;

    private final TeamLookupService teamLookupService;
    private final PlayerLookupService playerLookupService;

    @Override
    @Transactional
    public void assignPlayers(Long matchId, AssignMatchPlayersRequest request) {
        Match match = findMatchById(matchId);

        validateMatchIsActive(match);

        for (MatchPlayerAssignmentDto dto : request.players()) {

            TeamClientResponse team = teamLookupService.getActiveTeam(dto.teamId());

            validateTeamBelongsToMatch(match, team.id());

            PlayerClientResponse player = playerLookupService.getActivePlayer(dto.playerId());

            validateDuplicatePlayer(matchId, player.id());

            MatchPlayer matchPlayer = MatchPlayer.builder().match(match).teamId(team.id()).teamName(team.name()).playerId(player.id()).playerName(player.name()).role(parseRole(dto.role())).status(parseStatus(dto.status())).battingPosition(dto.battingPosition()).bowlingPosition(dto.bowlingPosition()).build();

            matchPlayerRepository.save(matchPlayer);
        }
    }

    @Override
    @Transactional
    public void announcePlayingXi(Long matchId, AnnouncePlayingXiRequest request) {
        Match match = findMatchById(matchId);

        validateMatchIsActive(match);
        validateTeamBelongsToMatch(match, request.teamId());

        List<MatchPlayer> teamPlayers = matchPlayerRepository.findByMatch_IdAndTeamId(matchId, request.teamId());

        if (teamPlayers.size() < PLAYING_XI_SIZE) {
            throw new BadRequestException(ValidationMessages.INSUFFICIENT_MATCH_PLAYERS);
        }

        resetPlayingXi(teamPlayers);

        for (Long playerId : request.playerIds()) {

            MatchPlayer matchPlayer = findMatchPlayer(matchId, playerId);

            validatePlayerBelongsToTeam(matchPlayer, request.teamId());

            matchPlayer.markAsPlayingXi();

            matchPlayerRepository.save(matchPlayer);
        }
    }

    @Override
    @Transactional
    public void assignCaptain(Long matchId, AssignCaptainRequest request) {
        Match match = findMatchById(matchId);

        validateMatchIsActive(match);
        validateTeamBelongsToMatch(match, request.teamId());

        MatchPlayer captain = findMatchPlayer(matchId, request.playerId());

        validatePlayerBelongsToTeam(captain, request.teamId());

        removeExistingCaptain(matchId, request.teamId());

        captain.markCaptain();
        matchPlayerRepository.save(captain);
    }

    @Override
    @Transactional
    public void assignWicketKeeper(Long matchId, AssignWicketKeeperRequest request) {
        Match match = findMatchById(matchId);

        validateMatchIsActive(match);
        validateTeamBelongsToMatch(match, request.teamId());

        MatchPlayer wicketKeeper = findMatchPlayer(matchId, request.playerId());

        validatePlayerBelongsToTeam(wicketKeeper, request.teamId());

        removeExistingWicketKeeper(matchId, request.teamId());

        wicketKeeper.markWicketKeeper();
        matchPlayerRepository.save(wicketKeeper);
    }

    @Override
    public List<MatchPlayerResponse> getMatchPlayers(Long matchId) {
        return matchPlayerRepository.findByMatch_Id(matchId).stream().map(matchPlayerMapper::toResponse).toList();
    }

    @Override
    public List<MatchPlayerResponse> getTeamPlayers(Long matchId, Long teamId) {
        return matchPlayerRepository.findByMatch_IdAndTeamId(matchId, teamId).stream().map(matchPlayerMapper::toResponse).toList();
    }

    @Override
    public List<MatchPlayerResponse> getPlayingXi(Long matchId, Long teamId) {
        return matchPlayerRepository.findByMatch_IdAndTeamIdAndPlayingXiTrue(matchId, teamId).stream().map(matchPlayerMapper::toResponse).toList();
    }

    /*
     * =========================================
     * PRIVATE HELPERS
     * =========================================
     */

    private Match findMatchById(Long id) {
        return matchRepository.findById(id).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private MatchPlayer findMatchPlayer(Long matchId, Long playerId) {
        return matchPlayerRepository.findByMatch_IdAndPlayerId(matchId, playerId).orElseThrow(ExceptionFactory::matchPlayerNotFound);
    }

    private void validateMatchIsActive(Match match) {
        if (!match.getActive()) {
            throw new BadRequestException(ValidationMessages.MATCH_NOT_ACTIVE);
        }
    }

    private void validateTeamBelongsToMatch(Match match, Long teamId) {
        if (!match.involvesTeam(teamId)) {
            throw ExceptionFactory.teamDoesNotBelongToMatch();
        }
    }

    private void validateDuplicatePlayer(Long matchId, Long playerId) {
        boolean alreadyAssigned = matchPlayerRepository.existsByMatch_IdAndPlayerId(matchId, playerId);

        if (alreadyAssigned) {
            throw ExceptionFactory.duplicateMatchPlayer();
        }
    }

    private void validatePlayerBelongsToTeam(MatchPlayer matchPlayer, Long teamId) {
        if (!matchPlayer.getTeamId().equals(teamId)) {
            throw new BadRequestException(ValidationMessages.PLAYER_DOES_NOT_BELONG_TO_TEAM);
        }
    }

    private void resetPlayingXi(List<MatchPlayer> players) {
        for (MatchPlayer player : players) {
            player.markAsBenched();
            matchPlayerRepository.save(player);
        }
    }

    private void removeExistingCaptain(Long matchId, Long teamId) {
        List<MatchPlayer> players = matchPlayerRepository.findByMatch_IdAndTeamId(matchId, teamId);

        for (MatchPlayer player : players) {
            if (player.isCaptain()) {
                player.removeCaptain();
                matchPlayerRepository.save(player);
            }
        }
    }

    private void removeExistingWicketKeeper(Long matchId, Long teamId) {
        List<MatchPlayer> players = matchPlayerRepository.findByMatch_IdAndTeamId(matchId, teamId);

        for (MatchPlayer player : players) {
            if (player.isWicketKeeper()) {
                player.removeWicketKeeper();
                matchPlayerRepository.save(player);
            }
        }
    }

    private MatchPlayerRole parseRole(String role) {

        if (role == null || role.isBlank()) {
            return MatchPlayerRole.PLAYER;
        }

        try {
            return MatchPlayerRole.valueOf(role.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_ROLE);
        }
    }

    private MatchPlayerStatus parseStatus(String status) {

        if (status == null || status.isBlank()) {
            return MatchPlayerStatus.SELECTED;
        }

        try {
            return MatchPlayerStatus.valueOf(status.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_STATUS);
        }
    }
}