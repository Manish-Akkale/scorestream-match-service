package com.scorestream.match.validation;

import com.scorestream.match.enums.SeriesStatus;

import java.util.Map;
import java.util.Set;

public final class SeriesStatusTransitionValidator {

    private SeriesStatusTransitionValidator() {
    }

    private static final Map<SeriesStatus, Set<SeriesStatus>>
            ALLOWED_TRANSITIONS = Map.of(

            SeriesStatus.DRAFT,
            Set.of(
                    SeriesStatus.ANNOUNCED,
                    SeriesStatus.CANCELLED
            ),

            SeriesStatus.ANNOUNCED,
            Set.of(
                    SeriesStatus.SCHEDULED,
                    SeriesStatus.UPCOMING,
                    SeriesStatus.CANCELLED
            ),

            SeriesStatus.SCHEDULED,
            Set.of(
                    SeriesStatus.UPCOMING,
                    SeriesStatus.LIVE,
                    SeriesStatus.POSTPONED,
                    SeriesStatus.CANCELLED
            ),

            SeriesStatus.UPCOMING,
            Set.of(
                    SeriesStatus.LIVE,
                    SeriesStatus.POSTPONED,
                    SeriesStatus.CANCELLED
            ),

            SeriesStatus.LIVE,
            Set.of(
                    SeriesStatus.COMPLETED,
                    SeriesStatus.SUSPENDED,
                    SeriesStatus.CANCELLED
            )
    );

    public static boolean canTransition(
            SeriesStatus current,
            SeriesStatus next
    ) {

        return ALLOWED_TRANSITIONS
                .getOrDefault(current, Set.of())
                .contains(next);
    }
}