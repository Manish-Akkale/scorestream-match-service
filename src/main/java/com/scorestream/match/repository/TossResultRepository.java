package com.scorestream.match.repository;

import com.scorestream.match.entity.TossResult;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TossResultRepository extends BaseRepository<TossResult, Long> {

    Optional<TossResult> findByMatch_Id(Long matchId);

    boolean existsByMatch_Id(Long matchId);
}