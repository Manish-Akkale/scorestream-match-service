package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.MatchAwardResponse;
import com.scorestream.match.entity.MatchAward;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface MatchAwardMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "matchPlayerId", source = "matchPlayer.id")
    @Mapping(
            target = "awardType",
            expression = "java(matchAward.getAwardType() != null ? matchAward.getAwardType().name() : null)"
    )
    MatchAwardResponse toResponse(MatchAward matchAward);
}