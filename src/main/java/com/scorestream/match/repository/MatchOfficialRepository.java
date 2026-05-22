package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchOfficial;
import com.scorestream.match.enums.MatchOfficialRole;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchOfficialRepository
        extends BaseRepository<MatchOfficial, Long> {

    boolean existsByMatch_IdAndOfficialIdAndRole(
            Long matchId,
            Long officialId,
            MatchOfficialRole role
    );

    List<MatchOfficial> findByMatch_IdOrderByDisplayOrderAsc(
            Long matchId
    );
}