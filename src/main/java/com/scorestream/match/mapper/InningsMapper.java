package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.InningsResponse;
import com.scorestream.match.entity.Innings;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface InningsMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "status", expression = "java(innings.getStatus() != null ? innings.getStatus().name() : null)")
    InningsResponse toResponse(Innings innings);
}