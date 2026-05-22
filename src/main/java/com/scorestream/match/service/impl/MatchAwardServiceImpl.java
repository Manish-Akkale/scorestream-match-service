package com.scorestream.match.service.impl;

import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.CreateMatchAwardRequest;
import com.scorestream.match.dto.request.UpdateMatchAwardRequest;
import com.scorestream.match.dto.response.MatchAwardResponse;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.MatchAward;
import com.scorestream.match.entity.MatchPlayer;
import com.scorestream.match.enums.MatchAwardType;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.mapper.MatchAwardMapper;
import com.scorestream.match.repository.MatchAwardRepository;
import com.scorestream.match.repository.MatchPlayerRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.service.MatchAwardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MatchAwardServiceImpl implements MatchAwardService {

    private final MatchRepository matchRepository;
    private final MatchPlayerRepository matchPlayerRepository;
    private final MatchAwardRepository matchAwardRepository;
    private final MatchAwardMapper matchAwardMapper;

    @Override
    @Transactional
    public MatchAwardResponse createAward(
            Long matchId,
            CreateMatchAwardRequest request
    ) {
        Match match = findMatchById(matchId);

        MatchAwardType awardType = parseAwardType(request.awardType());

        validateDuplicateAward(matchId, awardType);

        MatchPlayer matchPlayer = resolveMatchPlayer(
                request.matchPlayerId(),
                matchId
        );

        MatchAward matchAward = MatchAward.builder()
                .match(match)
                .matchPlayer(matchPlayer)
                .awardType(awardType)
                .title(request.title())
                .description(request.description())
                .build();

        MatchAward savedAward = matchAwardRepository.save(matchAward);

        return matchAwardMapper.toResponse(savedAward);
    }

    @Override
    @Transactional
    public MatchAwardResponse updateAward(
            Long awardId,
            UpdateMatchAwardRequest request
    ) {
        MatchAward matchAward = findAwardById(awardId);

        MatchAwardType awardType = request.awardType() != null
                && !request.awardType().isBlank()
                ? parseAwardType(request.awardType())
                : matchAward.getAwardType();

        validateDuplicateAwardForUpdate(
                matchAward.getMatch().getId(),
                awardType,
                matchAward.getId()
        );

        String title = request.title() != null
                && !request.title().isBlank()
                ? request.title()
                : matchAward.getTitle();

        String description = request.description() != null
                ? request.description()
                : matchAward.getDescription();

        MatchPlayer matchPlayer = request.matchPlayerId() != null
                ? resolveMatchPlayer(
                request.matchPlayerId(),
                matchAward.getMatch().getId()
        )
                : matchAward.getMatchPlayer();

        matchAward.assignPlayer(matchPlayer);

        matchAward.updateAward(
                awardType,
                title,
                description
        );

        MatchAward savedAward = matchAwardRepository.save(matchAward);

        return matchAwardMapper.toResponse(savedAward);
    }

    @Override
    public List<MatchAwardResponse> getMatchAwards(Long matchId) {
        validateMatchExists(matchId);

        return matchAwardRepository
                .findByMatch_IdAndActiveTrueOrderByAwardTypeAsc(matchId)
                .stream()
                .map(matchAwardMapper::toResponse)
                .toList();
    }

    @Override
    public MatchAwardResponse getAwardById(Long awardId) {
        MatchAward matchAward = findAwardById(awardId);
        return matchAwardMapper.toResponse(matchAward);
    }

    @Override
    @Transactional
    public void deactivateAward(Long awardId) {
        MatchAward matchAward = findAwardById(awardId);
        matchAward.deactivate();
        matchAwardRepository.save(matchAward);
    }

    @Override
    @Transactional
    public void activateAward(Long awardId) {
        MatchAward matchAward = findAwardById(awardId);
        matchAward.activate();
        matchAwardRepository.save(matchAward);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId)
                .orElseThrow(ExceptionFactory::matchNotFound);
    }

    private MatchAward findAwardById(Long awardId) {
        return matchAwardRepository.findById(awardId)
                .orElseThrow(ExceptionFactory::matchAwardNotFound);
    }

    private MatchPlayer resolveMatchPlayer(
            Long matchPlayerId,
            Long matchId
    ) {
        if (matchPlayerId == null) {
            return null;
        }

        MatchPlayer matchPlayer = matchPlayerRepository.findById(matchPlayerId)
                .orElseThrow(ExceptionFactory::matchPlayerNotFound);

        if (!matchPlayer.getMatch().getId().equals(matchId)) {
            throw ExceptionFactory.playerDoesNotBelongToMatch();
        }

        if (!matchPlayer.isActive()) {
            throw new BadRequestException(
                    ValidationMessages.PLAYER_NOT_ACTIVE
            );
        }

        return matchPlayer;
    }

    private MatchAwardType parseAwardType(String awardType) {
        if (awardType == null || awardType.isBlank()) {
            throw new BadRequestException(
                    ValidationMessages.MATCH_AWARD_TYPE_REQUIRED
            );
        }

        try {
            return MatchAwardType.valueOf(
                    awardType.trim().toUpperCase()
            );
        } catch (Exception exception) {
            throw new BadRequestException(
                    ValidationMessages.INVALID_MATCH_AWARD_TYPE
            );
        }
    }

    private void validateDuplicateAward(
            Long matchId,
            MatchAwardType awardType
    ) {
        if (matchAwardRepository.existsByMatch_IdAndAwardType(
                matchId,
                awardType
        )) {
            throw ExceptionFactory.duplicateMatchAward();
        }
    }

    private void validateDuplicateAwardForUpdate(
            Long matchId,
            MatchAwardType awardType,
            Long currentAwardId
    ) {
        matchAwardRepository.findByMatch_IdAndAwardType(
                matchId,
                awardType
        ).ifPresent(existingAward -> {
            if (!existingAward.getId().equals(currentAwardId)) {
                throw ExceptionFactory.duplicateMatchAward();
            }
        });
    }

    private void validateMatchExists(Long matchId) {
        if (!matchRepository.existsById(matchId)) {
            throw ExceptionFactory.matchNotFound();
        }
    }
}