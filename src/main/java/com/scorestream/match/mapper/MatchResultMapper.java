package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.MatchResultResponse;
import com.scorestream.match.entity.MatchResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface MatchResultMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "resultType", expression = "java(matchResult.getResultType() != null ? matchResult.getResultType().name() : null)")
    MatchResultResponse toResponse(MatchResult matchResult);
}