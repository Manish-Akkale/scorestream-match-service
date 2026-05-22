package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.MatchStateResponse;
import com.scorestream.match.entity.MatchState;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface MatchStateMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "currentInningsId", source = "currentInnings.id")

    @Mapping(target = "strikerMatchPlayerId", source = "striker.id")
    @Mapping(target = "strikerPlayerId", source = "striker.playerId")
    @Mapping(target = "strikerName", source = "striker.playerName")

    @Mapping(target = "nonStrikerMatchPlayerId", source = "nonStriker.id")
    @Mapping(target = "nonStrikerPlayerId", source = "nonStriker.playerId")
    @Mapping(target = "nonStrikerName", source = "nonStriker.playerName")

    @Mapping(target = "bowlerMatchPlayerId", source = "bowler.id")
    @Mapping(target = "bowlerPlayerId", source = "bowler.playerId")
    @Mapping(target = "bowlerName", source = "bowler.playerName")

    @Mapping(target = "phase", expression = "java(matchState.getPhase() != null ? matchState.getPhase().name() : null)")
    MatchStateResponse toResponse(MatchState matchState);
}