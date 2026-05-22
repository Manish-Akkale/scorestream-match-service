package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.PlayerBowlingScorecardResponse;
import com.scorestream.match.entity.PlayerBowlingScorecard;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface PlayerBowlingScorecardMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")

    // match-service internal match_players table id
    @Mapping(target = "matchPlayerId", source = "bowler.id")

    // player-service actual player id
    @Mapping(target = "playerId", source = "bowler.playerId")

    @Mapping(target = "status", expression = "java(scorecard.getStatus() != null ? scorecard.getStatus().name() : null)")
    PlayerBowlingScorecardResponse toResponse(PlayerBowlingScorecard scorecard);
}