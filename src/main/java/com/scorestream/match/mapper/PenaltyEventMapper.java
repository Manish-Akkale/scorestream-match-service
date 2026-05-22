package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.PenaltyEventResponse;
import com.scorestream.match.entity.PenaltyEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface PenaltyEventMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")
    @Mapping(target = "ballEventId", source = "ballEvent.id")
    @Mapping(
            target = "type",
            expression = "java(penaltyEvent.getType() != null ? penaltyEvent.getType().name() : null)"
    )
    PenaltyEventResponse toResponse(PenaltyEvent penaltyEvent);
}