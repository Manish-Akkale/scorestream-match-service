package com.scorestream.match.constant.message;

public final class ValidationMessages {

    private ValidationMessages() {
    }

    /*
     * =========================================
     * COMMON
     * =========================================
     */

    public static final String INVALID_BALL_TYPE = "Invalid ball type";

    public static final String INVALID_EXTRA_TYPE = "Invalid extra type";

    public static final String INVALID_WICKET_TYPE = "Invalid wicket type";

    public static final String INNINGS_NOT_STARTED = "Innings is not started";

    public static final String PLAYER_NOT_IN_PLAYING_XI = "Player is not part of playing XI";

    public static final String PLAYER_NOT_ACTIVE = "Player is not active";

    public static final String ACTIVE_INNINGS_REQUIRED = "Active innings is required";

    public static final String STRIKER_REQUIRED = "Striker is required";

    public static final String NON_STRIKER_REQUIRED = "Non-striker is required";

    public static final String BOWLER_REQUIRED = "Bowler is required";

    public static final String DISMISSED_PLAYER_REQUIRED = "Dismissed player is required when wicket is true";

    public static final String DISMISSED_PLAYER_NOT_BATTER = "Dismissed player must be striker or non-striker";

    public static final String FIELDER_MUST_BE_BOWLING_TEAM_PLAYER = "Fielder must belong to bowling team";

    public static final String INVALID_RUNS_FOR_WIDE = "Wide ball must have extra runs";

    public static final String INVALID_RUNS_FOR_NO_BALL = "No ball must have extra runs";

    public static final String NEGATIVE_RUNS_NOT_ALLOWED = "Runs cannot be negative";

    public static final String REQUIRED = "is required";

    public static final String MUST_NOT_BE_BLANK = "must not be blank";

    public static final String MUST_NOT_BE_NULL = "must not be null";

    public static final String MUST_NOT_BE_EMPTY = "must not be empty";

    public static final String INVALID_ID = "Invalid id";

    public static final String INVALID_STATUS = "Invalid status";

    public static final String INVALID_ROLE = "Invalid role";

    public static final String INVALID_FORMAT = "Invalid format";

    public static final String INVALID_DECISION = "Invalid decision";

    public static final String RESULT_TYPE_REQUIRED = "Result type is required";

    public static final String RESULT_TYPE_MAX = "Result type must not exceed 30 characters";

    public static final String WIN_MARGIN_RUNS_MIN = "Win margin runs cannot be negative";

    public static final String WIN_MARGIN_WICKETS_MIN = "Win margin wickets cannot be negative";

    public static final String RESULT_TEXT_MAX = "Result text must not exceed 1000 characters";

    public static final String SHORT_RESULT_TEXT_MAX = "Short result text must not exceed 500 characters";

    public static final String WINNER_AND_LOSER_CANNOT_BE_SAME = "Winner team and loser team cannot be same";
    public static final String WINNER_TEAM_ID_REQUIRED = "Winner team id is required";
    /*
     * =========================================
     * MATCH
     * =========================================
     */

    public static final String SERIES_ID_REQUIRED = "Series id is required";

    public static final String VENUE_ID_REQUIRED = "Venue id is required";

    public static final String HOME_TEAM_ID_REQUIRED = "Home team id is required";

    public static final String AWAY_TEAM_ID_REQUIRED = "Away team id is required";

    public static final String MATCH_NUMBER_POSITIVE = "Match number must be positive";

    public static final String MATCH_TITLE_REQUIRED = "Match title is required";

    public static final String MATCH_TITLE_MAX = "Match title must not exceed 150 characters";

    public static final String MATCH_START_TIME_REQUIRED = "Match start time is required";

    public static final String MATCH_START_TIME_FUTURE_OR_PRESENT = "Match start time must be present or future";

    public static final String MATCH_STATUS_REQUIRED = "Match status is required";

    public static final String MATCH_STATUS_MAX = "Match status must not exceed 30 characters";

    public static final String INVALID_MATCH_TEAMS = "Home team and away team cannot be same";

    public static final String MATCH_NOT_ACTIVE = "Match is not active";

    /*
     * =========================================
     * TOSS
     * =========================================
     */

    public static final String TOSS_WINNER_TEAM_ID_REQUIRED = "Toss winner team id is required";

    public static final String TOSS_DECISION_REQUIRED = "Toss decision is required";

    public static final String TOSS_DECISION_MAX = "Toss decision must not exceed 30 characters";

    public static final String TOSS_NOT_ALLOWED_FOR_CLOSED_MATCH = "Toss cannot be recorded for completed, cancelled or abandoned match";

    /*
     * =========================================
     * MATCH OFFICIALS
     * =========================================
     */

    public static final String OFFICIALS_REQUIRED = "At least one official is required";

    public static final String OFFICIALS_MAX = "Officials list must not exceed 10";

    public static final String OFFICIAL_ID_REQUIRED = "Official id is required";

    public static final String OFFICIAL_ROLE_REQUIRED = "Official role is required";

    public static final String OFFICIAL_ROLE_MAX = "Official role must not exceed 30 characters";

    public static final String DISPLAY_ORDER_MIN = "Display order cannot be negative";

    /*
     * =========================================
     * MATCH PLAYERS
     * =========================================
     */

    public static final String MATCH_PLAYERS_REQUIRED = "At least one match player is required";

    public static final String MATCH_PLAYERS_MAX = "Match players list must not exceed 30";

    public static final String TEAM_ID_REQUIRED = "Team id is required";

    public static final String PLAYER_ID_REQUIRED = "Player id is required";

    public static final String MATCH_PLAYER_ROLE_MAX = "Match player role must not exceed 30 characters";

    public static final String MATCH_PLAYER_STATUS_MAX = "Match player status must not exceed 30 characters";

    public static final String BATTING_POSITION_MIN = "Batting position must be at least 1";

    public static final String BATTING_POSITION_MAX = "Batting position must not exceed 11";

    public static final String BOWLING_POSITION_MIN = "Bowling position must be at least 1";

    public static final String PLAYING_XI_REQUIRED = "Playing XI players are required";

    public static final String PLAYING_XI_SIZE = "Playing XI must contain exactly 11 players";

    public static final String INSUFFICIENT_MATCH_PLAYERS = "Insufficient players available for playing XI";

    public static final String PLAYER_DOES_NOT_BELONG_TO_TEAM = "Player does not belong to the specified team";

    /*
     * =========================================
     * LIVE SCORING / FUTURE
     * =========================================
     */

    public static final String INVALID_BATTING_BOWLING_TEAM = "Batting team and bowling team cannot be same";

    public static final String INVALID_BALL_SEQUENCE = "Ball sequence must be positive";

    public static final String INVALID_OVER_NUMBER = "Over number cannot be negative";

    public static final String INVALID_BALL_NUMBER = "Ball number must be between 1 and 6";

    public static final String STRIKER_ID_REQUIRED = "Striker id is required";

    public static final String NON_STRIKER_ID_REQUIRED = "Non-striker id is required";

    public static final String BOWLER_ID_REQUIRED = "Bowler id is required";

    public static final String STRIKER_NON_STRIKER_CANNOT_BE_SAME = "Striker and non-striker cannot be same";

    public static final String INNINGS_ALREADY_IN_PROGRESS = "An innings is already in progress for this match";

    public static final String INNINGS_ALREADY_COMPLETED = "Innings is already completed";

    public static final String BATTING_TEAM_ID_REQUIRED = "Batting team id is required";

    public static final String BOWLING_TEAM_ID_REQUIRED = "Bowling team id is required";

    public static final String BALL_TYPE_MAX = "Ball type must not exceed 30 characters";

    public static final String EXTRA_TYPE_MAX = "Extra type must not exceed 30 characters";

    public static final String BATSMAN_RUNS_MIN = "Batsman runs cannot be negative";

    public static final String BATSMAN_RUNS_MAX = "Batsman runs cannot exceed 6";

    public static final String EXTRA_RUNS_MIN = "Extra runs cannot be negative";

    public static final String WICKET_TYPE_MAX = "Wicket type must not exceed 30 characters";

    public static final String COMMENTARY_MAX = "Commentary must not exceed 1000 characters";
    public static final String COMMENTARY_TEXT_REQUIRED = "Commentary text is required";

    public static final String COMMENTARY_TEXT_MAX = "Commentary text must not exceed 1000 characters";

    public static final String SHORT_COMMENTARY_TEXT_MAX = "Short commentary text must not exceed 500 characters";
    public static final String INNINGS_ID_REQUIRED = "Innings id is required";
    public static final String SUPER_OVER_NUMBER_MIN = "Super over number must be at least 1";

    public static final String POWERPLAY_TYPE_REQUIRED = "Powerplay type is required";

    public static final String POWERPLAY_TYPE_MAX = "Powerplay type must not exceed 30 characters";

    public static final String POWERPLAY_START_OVER_REQUIRED = "Powerplay start over is required";

    public static final String POWERPLAY_START_OVER_MIN = "Powerplay start over cannot be negative";

    public static final String POWERPLAY_END_OVER_REQUIRED = "Powerplay end over is required";

    public static final String POWERPLAY_END_OVER_MIN = "Powerplay end over cannot be negative";

    public static final String POWERPLAY_END_OVER_BEFORE_START = "Powerplay end over cannot be before start over";

    public static final String INNINGS_DOES_NOT_BELONG_TO_MATCH = "Innings does not belong to this match";

    public static final String POWERPLAY_OVERS_REQUIRED = "Powerplay start over and end over are required";

    public static final String POWERPLAY_OVER_NEGATIVE = "Powerplay over cannot be negative";

    public static final String INVALID_POWERPLAY_TYPE = "Invalid powerplay type";
    public static final String REVIEW_TYPE_REQUIRED = "Review type is required";

    public static final String REVIEW_TYPE_MAX = "Review type must not exceed 30 characters";

    public static final String REVIEW_DECISION_REQUIRED = "Review decision is required";

    public static final String REVIEW_DECISION_MAX = "Review decision must not exceed 30 characters";

    public static final String REVIEW_REASON_MAX = "Review reason must not exceed 1000 characters";
    public static final String BALL_EVENT_DOES_NOT_BELONG_TO_MATCH = "Ball event does not belong to this match";

    public static final String BALL_EVENT_DOES_NOT_BELONG_TO_INNINGS = "Ball event does not belong to this innings";

    public static final String INVALID_REVIEW_TYPE = "Invalid review type";

    public static final String INVALID_REVIEW_DECISION = "Invalid review decision";
    public static final String PENALTY_TYPE_REQUIRED = "Penalty type is required";

    public static final String PENALTY_TYPE_MAX = "Penalty type must not exceed 30 characters";

    public static final String PENALTY_RUNS_REQUIRED = "Penalty runs are required";

    public static final String PENALTY_RUNS_MIN = "Penalty runs cannot be negative";

    public static final String PENALTY_RUNS_MAX = "Penalty runs cannot exceed 10";

    public static final String PENALTY_REASON_MAX = "Penalty reason must not exceed 1000 characters";

    public static final String INVALID_PENALTY_TYPE = "Invalid penalty type";

    public static final String MATCH_AWARD_TYPE_REQUIRED = "Match award type is required";

    public static final String MATCH_AWARD_TYPE_MAX = "Match award type must not exceed 30 characters";

    public static final String MATCH_AWARD_TITLE_REQUIRED = "Match award title is required";

    public static final String MATCH_AWARD_TITLE_MAX = "Match award title must not exceed 150 characters";

    public static final String MATCH_AWARD_DESCRIPTION_MAX = "Match award description must not exceed 1000 characters";

    public static final String INVALID_MATCH_AWARD_TYPE = "Invalid match award type";
}