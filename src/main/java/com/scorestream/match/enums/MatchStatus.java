package com.scorestream.match.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MatchStatus {

    SCHEDULED("Scheduled"),

    TOSS("Toss"),

    LIVE("Live"),

    INNINGS_BREAK("Innings Break"),

    STUMPED("Stumped"),

    INTERRUPTED("Interrupted"),

    DELAYED("Delayed"),

    COMPLETED("Completed"),

    ABANDONED("Abandoned"),

    NO_RESULT("No Result"),

    CANCELLED("Cancelled"),
    TOSS_DONE("Toss Done");


    private final String displayName;


}