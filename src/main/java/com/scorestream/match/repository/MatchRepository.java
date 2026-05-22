package com.scorestream.match.repository;

import com.scorestream.match.entity.Match;
import com.scorestream.match.enums.MatchStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface MatchRepository extends BaseRepository<Match, Long> {

    Page<Match> findByStatus(MatchStatus status, Pageable pageable);

    Page<Match> findBySeriesId(Long seriesId, Pageable pageable);

    Page<Match> findByVenueId(Long venueId, Pageable pageable);

    Page<Match> findByHomeTeamIdOrAwayTeamId(Long homeTeamId, Long awayTeamId, Pageable pageable);

    Page<Match> findByStartTimeBetween(LocalDateTime startTime, LocalDateTime endTime, Pageable pageable);


}