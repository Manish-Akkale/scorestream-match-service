package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.TossRequest;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.TossResult;
import com.scorestream.match.enums.MatchStatus;
import com.scorestream.match.enums.TossDecision;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.TeamLookupService;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.TossResultRepository;
import com.scorestream.match.service.TossService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TossServiceImpl implements TossService {

    private final MatchRepository matchRepository;
    private final TossResultRepository tossResultRepository;
    private final TeamLookupService teamLookupService;

    @Override
    @Transactional
    public void recordToss(Long matchId, TossRequest request) {
        Match match = findMatchById(matchId);

        validateTossCanBeRecorded(match);

        TeamClientResponse tossWinnerTeam = teamLookupService.getActiveTeam(request.tossWinnerTeamId());

        validateTeamBelongsToMatch(match, tossWinnerTeam.id());

        TossDecision tossDecision = parseTossDecision(request.decision());

        match.updateToss(tossWinnerTeam.id(), tossWinnerTeam.name(), tossDecision);

        match.updateStatus(MatchStatus.TOSS_DONE);
        matchRepository.save(match);

        TossResult tossResult = tossResultRepository.findByMatch_Id(matchId).orElse(TossResult.builder().match(match).build());

        tossResult.updateTossResult(tossWinnerTeam.id(), tossWinnerTeam.name(), tossDecision, buildTossDescription(tossWinnerTeam.name(), tossDecision));

        tossResultRepository.save(tossResult);
    }

    private Match findMatchById(Long id) {
        return matchRepository.findById(id).orElseThrow(ExceptionFactory::matchNotFound);
    }

    private void validateTossCanBeRecorded(Match match) {
        if (!match.getActive()) {
            throw new BadRequestException(ValidationMessages.MATCH_NOT_ACTIVE);
        }

        if (match.getStatus() == MatchStatus.COMPLETED || match.getStatus() == MatchStatus.CANCELLED || match.getStatus() == MatchStatus.ABANDONED) {
            throw new BadRequestException(ValidationMessages.TOSS_NOT_ALLOWED_FOR_CLOSED_MATCH);
        }
    }

    private void validateTeamBelongsToMatch(Match match, Long teamId) {
        if (!match.involvesTeam(teamId)) {
            throw ExceptionFactory.teamDoesNotBelongToMatch();
        }
    }

    private TossDecision parseTossDecision(String decision) {
        try {
            return TossDecision.valueOf(decision.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_DECISION);
        }
    }

    private String buildTossDescription(String teamName, TossDecision tossDecision) {
        return teamName + " won the toss and chose to " + tossDecision.name().toLowerCase();
    }
}