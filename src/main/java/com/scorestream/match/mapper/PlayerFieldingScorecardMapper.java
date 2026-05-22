package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.PlayerFieldingScorecardResponse;
import com.scorestream.match.entity.PlayerFieldingScorecard;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface PlayerFieldingScorecardMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")

    // match-service internal match_players table id
    @Mapping(target = "matchPlayerId", source = "fielder.id")

    // player-service actual player id
    @Mapping(target = "playerId", source = "fielder.playerId")

    @Mapping(
            target = "totalDismissals",
            expression = "java(scorecard.getTotalDismissals())"
    )
    PlayerFieldingScorecardResponse toResponse(
            PlayerFieldingScorecard scorecard
    );
}