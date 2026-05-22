package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.MatchPlayerResponse;
import com.scorestream.match.entity.MatchPlayer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface MatchPlayerMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "role", expression = "java(matchPlayer.getRole() != null ? matchPlayer.getRole().name() : null)")
    @Mapping(target = "status", expression = "java(matchPlayer.getStatus() != null ? matchPlayer.getStatus().name() : null)")
    MatchPlayerResponse toResponse(MatchPlayer matchPlayer);
}