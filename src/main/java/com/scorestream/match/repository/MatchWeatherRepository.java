package com.scorestream.match.repository;

import com.scorestream.match.entity.MatchWeather;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchWeatherRepository
        extends BaseRepository<MatchWeather, Long> {
}
