package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchTimeline;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchTimelineRepository
        extends BaseRepository<MatchTimeline, Long> {
}
