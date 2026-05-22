package com.scorestream.match.repository;

import com.scorestream.match.entity.Powerplay;
import com.scorestream.match.enums.PowerplayType;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PowerplayRepository
        extends BaseRepository<Powerplay, Long> {

    Optional<Powerplay> findByInnings_IdAndType(
            Long inningsId,
            PowerplayType type
    );

    List<Powerplay> findByMatch_IdOrderByStartOverAsc(
            Long matchId
    );

    List<Powerplay> findByInnings_IdOrderByStartOverAsc(
            Long inningsId
    );

    List<Powerplay> findByInnings_IdAndActiveTrueOrderByStartOverAsc(
            Long inningsId
    );

    boolean existsByInnings_IdAndType(
            Long inningsId,
            PowerplayType type
    );
}