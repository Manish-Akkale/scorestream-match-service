package com.scorestream.match.service.impl;

import com.scorestream.match.client.response.OfficialClientResponse;
import com.scorestream.match.constant.message.ValidationMessages;
import com.scorestream.match.dto.request.AssignMatchOfficialsRequest;
import com.scorestream.match.dto.request.MatchOfficialAssignmentDto;
import com.scorestream.match.entity.Match;
import com.scorestream.match.entity.MatchOfficial;
import com.scorestream.match.enums.MatchOfficialRole;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.external.OfficialLookupService;
import com.scorestream.match.repository.MatchOfficialRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.service.MatchOfficialService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MatchOfficialServiceImpl implements MatchOfficialService {

    private final MatchRepository matchRepository;
    private final MatchOfficialRepository matchOfficialRepository;
    private final OfficialLookupService officialLookupService;

    @Override
    @Transactional
    public void assignOfficials(
            Long matchId,
            AssignMatchOfficialsRequest request
    ) {
        Match match = findMatchById(matchId);

        if (!match.getActive()) {
            throw new BadRequestException(ValidationMessages.MATCH_NOT_ACTIVE);
        }

        for (MatchOfficialAssignmentDto dto : request.officials()) {
            OfficialClientResponse official =
                    officialLookupService.getActiveOfficial(dto.officialId());

            MatchOfficialRole role = parseRole(dto.role());

            validateDuplicateOfficialAssignment(
                    matchId,
                    official.id(),
                    role
            );

            MatchOfficial matchOfficial = MatchOfficial.builder()
                    .match(match)
                    .officialId(official.id())
                    .officialName(official.name())
                    .role(role)
                    .displayOrder(dto.displayOrder())
                    .build();

            matchOfficialRepository.save(matchOfficial);
        }
    }

    private Match findMatchById(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(ExceptionFactory::matchNotFound);
    }

    private void validateDuplicateOfficialAssignment(
            Long matchId,
            Long officialId,
            MatchOfficialRole role
    ) {
        boolean alreadyAssigned = matchOfficialRepository
                .existsByMatch_IdAndOfficialIdAndRole(
                        matchId,
                        officialId,
                        role
                );

        if (alreadyAssigned) {
            throw ExceptionFactory.duplicateMatchOfficial();
        }
    }

    private MatchOfficialRole parseRole(String role) {
        if (role == null || role.isBlank()) {
            throw new BadRequestException(ValidationMessages.OFFICIAL_ROLE_REQUIRED);
        }

        try {
            return MatchOfficialRole.valueOf(role.trim().toUpperCase());
        } catch (Exception exception) {
            throw new BadRequestException(ValidationMessages.INVALID_ROLE);
        }
    }
}