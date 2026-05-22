package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.CommentaryEventResponse;
import com.scorestream.match.entity.CommentaryEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface CommentaryEventMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")
    @Mapping(target = "ballEventId", source = "ballEvent.id")
    CommentaryEventResponse toResponse(CommentaryEvent commentaryEvent);
}