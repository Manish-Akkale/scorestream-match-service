package com.scorestream.match.constant.message;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    /*
     * =========================================
     * COMMON
     * =========================================
     */

    public static final String SOMETHING_WENT_WRONG = "Something went wrong";

    /*
     * =========================================
     * NOT FOUND
     * =========================================
     */

    public static final String MATCH_NOT_FOUND = "Match not found";

    public static final String MATCH_PLAYER_NOT_FOUND = "Match player not found";

    public static final String MATCH_OFFICIAL_NOT_FOUND = "Match official not found";

    public static final String INNINGS_NOT_FOUND = "Innings not found";

    public static final String MATCH_STATE_NOT_FOUND = "Match state not found";

    public static final String MATCH_RESULT_NOT_FOUND = "Match result not found";

    public static final String TOSS_RESULT_NOT_FOUND = "Toss result not found";
    public static final String PARTNERSHIP_NOT_FOUND = "Partnership not found";
    public static final String BALL_EVENT_NOT_FOUND = "Ball event not found";

    /*
     * =========================================
     * DUPLICATE / CONFLICT
     * =========================================
     */

    public static final String DUPLICATE_MATCH_PLAYER = "Player is already assigned to this match";

    public static final String DUPLICATE_MATCH_OFFICIAL = "Official is already assigned to this match with same role";

    public static final String DUPLICATE_MATCH_INNINGS = "Innings already exists for this match and team";

    public static final String DUPLICATE_BALL_SEQUENCE = "Ball sequence already exists";

    /*
     * =========================================
     * BUSINESS RULES
     * =========================================
     */

    public static final String INVALID_STATUS_TRANSITION = "Invalid match status transition";

    public static final String TEAM_DOES_NOT_BELONG_TO_MATCH = "Team does not belong to this match";

    public static final String PLAYER_DOES_NOT_BELONG_TO_MATCH = "Player does not belong to this match";

    public static final String OFFICIAL_ROLE_REQUIRED = "Official role is required";

    public static final String TOSS_DECISION_REQUIRED = "Toss decision is required";

    public static final String RESULT_TYPE_REQUIRED = "Result type is required";


    public static final String COMMENTARY_EVENT_NOT_FOUND = "Commentary event not found";

    public static final String BATTING_SCORECARD_NOT_FOUND = "Batting scorecard not found";

    public static final String BOWLING_SCORECARD_NOT_FOUND = "Bowling scorecard not found";

    public static final String DUPLICATE_BATTING_SCORECARD = "Batting scorecard already exists for this innings and batter";

    public static final String DUPLICATE_BOWLING_SCORECARD = "Bowling scorecard already exists for this innings and bowler";

    public static final String INNINGS_ALREADY_IN_PROGRESS = "An innings is already in progress for this match";

    public static final String INNINGS_ALREADY_COMPLETED = "Innings is already completed";

    public static final String MATCH_STATE_ALREADY_INITIALIZED = "Match state already initialized";

    public static final String POWERPLAY_NOT_FOUND = "Powerplay not found";

    public static final String DUPLICATE_POWERPLAY = "Powerplay already exists for this innings and type";
    public static final String REVIEW_EVENT_NOT_FOUND = "Review event not found";
    public static final String PENALTY_EVENT_NOT_FOUND = "Penalty event not found";

    public static final String SUPER_OVER_NOT_FOUND = "Super over not found";

    public static final String DUPLICATE_SUPER_OVER = "Super over already exists for this match and number";
    public static final String MATCH_AWARD_NOT_FOUND = "Match award not found";

    public static final String DUPLICATE_MATCH_AWARD = "Award already exists for this match and award type";
}