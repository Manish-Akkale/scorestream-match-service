package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.MatchResponse;
import com.scorestream.match.entity.Match;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface MatchMapper {

    @Mapping(
            target = "status",
            expression = "java(match.getStatus() != null ? match.getStatus().name() : null)"
    )
    @Mapping(
            target = "tossDecision",
            expression = "java(match.getTossDecision() != null ? match.getTossDecision().name() : null)"
    )
    MatchResponse toResponse(Match match);
}