package com.scorestream.match.mapper;

import com.scorestream.match.dto.response.MatchOfficialResponse;
import com.scorestream.match.entity.MatchOfficial;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface MatchOfficialMapper {

    @Mapping(target = "matchId", source = "match.id")
    @Mapping(target = "role", expression = "java(matchOfficial.getRole() != null ? matchOfficial.getRole().name() : null)")
    MatchOfficialResponse toResponse(MatchOfficial matchOfficial);
}