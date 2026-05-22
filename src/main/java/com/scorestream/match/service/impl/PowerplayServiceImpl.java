package com.scorestream.match.service.impl;

import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CreatePowerplayRequest;
import com.scorestream.match.dto.response.PowerplayResponse;
import com.scorestream.match.entity.Innings;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.Powerplay;
import com.scorestream.match.enums.PowerplayType;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.mapper.PowerplayMapper;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.PowerplayRepository;
import com.scorestream.match.service.PowerplayService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PowerplayServiceImpl implements PowerplayService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final PowerplayRepository powerplayRepository;
    private final PowerplayMapper powerplayMapper;

    @Transactional
    @Override
    public PowerplayResponse createPowerplay(
            Long matchId,
            CreatePowerplayRequest request
    ) {
        Match match = findMatchById(matchId);
        Innings innings = findInningsById(request.inningsId());

        validateInningsBelongsToMatch(
                innings,
                matchId
        );

        validatePowerplayOvers(
                request.startOver(),
                request.endOver()
        );

        PowerplayType type = parsePowerplayType(request.type());

        validateDuplicatePowerplay(
                innings.getId(),
                type
        );

        Powerplay powerplay = Powerplay.builder()
                .match(match)
                .innings(innings)
                .type(type)
                .startOver(request.startOver())
                .endOver(request.endOver())
                .runs(0)
                .wickets(0)
                .build();

        Powerplay savedPowerplay = powerplayRepository.save(powerplay);

        return powerplayMapper.toResponse(savedPowerplay);
    }

    @Override
    public List<PowerplayResponse> getMatchPowerplays(Long matchId) {
        validateMatchExists(matchId);

        return powerplayRepository
                .findByMatch_IdOrderByStartOverAsc(matchId)
                .stream()
                .map(powerplayMapper::toResponse)
                .toList();
    }

    @Override
    public List<PowerplayResponse> getInningsPowerplays(Long inningsId) {
        validateInningsExists(inningsId);

        return powerplayRepository
                .findByInnings_IdOrderByStartOverAsc(inningsId)
                .stream()
                .map(powerplayMapper::toResponse)
                .toList();
    }

    @Transactional
    @Override
    public void deactivatePowerplay(Long powerplayId) {
        Powerplay powerplay = powerplayRepository.findById(powerplayId)
                .orElseThrow(ExceptionFactory::powerplayNotFound);

        powerplay.deactivate();

        powerplayRepository.save(powerplay);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId)
                .orElseThrow(ExceptionFactory::matchNotFound);
    }

    private Innings findInningsById(Long inningsId) {
        return inningsRepository.findById(inningsId)
                .orElseThrow(ExceptionFactory::inningsNotFound);
    }

    private void validateMatchExists(Long matchId) {
        if (!matchRepository.existsById(matchId)) {
            throw ExceptionFactory.matchNotFound();
        }
    }

    private void validateInningsExists(Long inningsId) {
        if (!inningsRepository.existsById(inningsId)) {
            throw ExceptionFactory.inningsNotFound();
        }
    }

    private void validateInningsBelongsToMatch(
            Innings innings,
            Long matchId
    ) {
        if (!innings.getMatch().getId().equals(matchId)) {
            throw new BadRequestException(
                    ValidationMessages.INNINGS_DOES_NOT_BELONG_TO_MATCH
            );
        }
    }

    private void validatePowerplayOvers(
            Integer startOver,
            Integer endOver
    ) {
        if (startOver == null || endOver == null) {
            throw new BadRequestException(
                    ValidationMessages.POWERPLAY_OVERS_REQUIRED
            );
        }

        if (startOver < 0 || endOver < 0) {
            throw new BadRequestException(
                    ValidationMessages.POWERPLAY_OVER_NEGATIVE
            );
        }

        if (endOver < startOver) {
            throw new BadRequestException(
                    ValidationMessages.POWERPLAY_END_OVER_BEFORE_START
            );
        }
    }

    private void validateDuplicatePowerplay(
            Long inningsId,
            PowerplayType type
    ) {
        if (powerplayRepository.existsByInnings_IdAndType(inningsId, type)) {
            throw ExceptionFactory.duplicatePowerplay();
        }
    }

    private PowerplayType parsePowerplayType(String type) {
        if (type == null || type.isBlank()) {
            throw new BadRequestException(
                    ValidationMessages.POWERPLAY_TYPE_REQUIRED
            );
        }

        try {
            return PowerplayType.valueOf(type.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(
                    ValidationMessages.INVALID_POWERPLAY_TYPE
            );
        }
    }
}