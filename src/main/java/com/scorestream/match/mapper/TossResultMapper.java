package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.TossResultResponse;
import com.scorestream.match.entity.TossResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface TossResultMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "decision", expression = "java(tossResult.getDecision() != null ? tossResult.getDecision().name() : null)")
    TossResultResponse toResponse(TossResult tossResult);
}