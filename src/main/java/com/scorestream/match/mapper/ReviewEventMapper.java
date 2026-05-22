package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.ReviewEventResponse;
import com.scorestream.match.entity.ReviewEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface ReviewEventMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")
    @Mapping(target = "ballEventId", source = "ballEvent.id")
    @Mapping(
            target = "type",
            expression = "java(reviewEvent.getType() != null ? reviewEvent.getType().name() : null)"
    )
    @Mapping(
            target = "decision",
            expression = "java(reviewEvent.getDecision() != null ? reviewEvent.getDecision().name() : null)"
    )
    ReviewEventResponse toResponse(ReviewEvent reviewEvent);
}