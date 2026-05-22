package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.PlayerBattingScorecardResponse;
import com.scorestream.match.entity.PlayerBattingScorecard;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface PlayerBattingScorecardMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")

    // match-service internal match_players table id
    @Mapping(target = "matchPlayerId", source = "batter.id")

    // player-service actual player id
    @Mapping(target = "playerId", source = "batter.playerId")

    @Mapping(target = "bowlerMatchPlayerId", source = "bowlerId")
    @Mapping(target = "bowlerPlayerId", source = "bowlerId")
    @Mapping(target = "bowlerName", source = "bowlerName")

    @Mapping(target = "fielderMatchPlayerId", source = "fielderId")
    @Mapping(target = "fielderPlayerId", source = "fielderId")
    @Mapping(target = "fielderName", source = "fielderName")

    @Mapping(
            target = "status",
            expression = "java(scorecard.getStatus() != null ? scorecard.getStatus().name() : null)"
    )
    PlayerBattingScorecardResponse toResponse(PlayerBattingScorecard scorecard);
}