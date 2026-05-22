package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.PowerplayResponse;
import com.scorestream.match.entity.Powerplay;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface PowerplayMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")
    @Mapping(
            target = "type",
            expression = "java(powerplay.getType() != null ? powerplay.getType().name() : null)"
    )
    PowerplayResponse toResponse(Powerplay powerplay);
}