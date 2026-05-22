package com.scorestream.match.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SeriesStatus {

    /*
     * =========================================
     * PREPARATION PHASE
     * =========================================
     */

    DRAFT(
            "Draft",
            false,
            false
    ),

    ANNOUNCED(
            "Announced",
            false,
            false
    ),

    SCHEDULED(
            "Scheduled",
            false,
            false
    ),

    UPCOMING(
            "Upcoming",
            false,
            false
    ),

    /*
     * =========================================
     * ACTIVE PHASE
     * =========================================
     */

    LIVE(
            "Live",
            true,
            false
    ),

    /*
     * =========================================
     * COMPLETION PHASE
     * =========================================
     */

    COMPLETED(
            "Completed",
            false,
            true
    ),

    /*
     * =========================================
     * ADMIN / EXCEPTION STATES
     * =========================================
     */

    POSTPONED(
            "Postponed",
            false,
            false
    ),

    SUSPENDED(
            "Suspended",
            false,
            false
    ),

    CANCELLED(
            "Cancelled",
            false,
            true
    ),

    ARCHIVED(
            "Archived",
            false,
            true
    );

    /*
     * =========================================
     * DISPLAY METADATA
     * =========================================
     */

    private final String displayName;

    /*
     * =========================================
     * STATE FLAGS
     * =========================================
     */

    private final boolean active;

    private final boolean terminal;

    /*
     * =========================================
     * LIGHTWEIGHT HELPERS
     * =========================================
     */

    public boolean isActiveState() {
        return active;
    }

    public boolean isTerminalState() {
        return terminal;
    }

    public boolean isEditableState() {

        return this == DRAFT
                || this == ANNOUNCED
                || this == SCHEDULED
                || this == UPCOMING;
    }

    public boolean isPreLiveState() {

        return this == DRAFT
                || this == ANNOUNCED
                || this == SCHEDULED
                || this == UPCOMING;
    }
}