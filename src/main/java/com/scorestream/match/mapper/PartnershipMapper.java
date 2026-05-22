package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.PartnershipResponse;
import com.scorestream.match.entity.Partnership;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface PartnershipMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "inningsId", source = "innings.id")

    @Mapping(target = "batsmanOneMatchPlayerId", source = "batsmanOne.id")
    @Mapping(target = "batsmanOnePlayerId", source = "batsmanOne.playerId")
    @Mapping(target = "batsmanOneName", source = "batsmanOneName")

    @Mapping(target = "batsmanTwoMatchPlayerId", source = "batsmanTwo.id")
    @Mapping(target = "batsmanTwoPlayerId", source = "batsmanTwo.playerId")
    @Mapping(target = "batsmanTwoName", source = "batsmanTwoName")
    PartnershipResponse toResponse(Partnership partnership);
}