package com.scorestream.match.service.impl;

import com.scorestream.match.dto.response.PartnershipResponse;
import com.scorestream.match.entity.Partnership;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.mapper.PartnershipMapper;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.repository.PartnershipRepository;
import com.scorestream.match.service.PartnershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PartnershipServiceImpl implements PartnershipService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final PartnershipRepository partnershipRepository;
    private final PartnershipMapper partnershipMapper;

    @Override
    public List<PartnershipResponse> getMatchPartnerships(Long matchId) {
        validateMatchExists(matchId);

        return partnershipRepository
                .findByMatch_IdOrderByWicketNumberAsc(matchId)
                .stream()
                .map(partnershipMapper::toResponse)
                .toList();
    }

    @Override
    public List<PartnershipResponse> getInningsPartnerships(Long inningsId) {
        validateInningsExists(inningsId);

        return partnershipRepository
                .findByInnings_IdOrderByWicketNumberAsc(inningsId)
                .stream()
                .map(partnershipMapper::toResponse)
                .toList();
    }

    @Override
    public PartnershipResponse getCurrentPartnership(Long inningsId) {
        validateInningsExists(inningsId);

        Partnership partnership = partnershipRepository
                .findFirstByInnings_IdAndActiveTrueOrderByWicketNumberDesc(inningsId)
                .orElseThrow(ExceptionFactory::partnershipNotFound);

        return partnershipMapper.toResponse(partnership);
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
}