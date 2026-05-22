package com.scorestream.match.constant.schema;

public final class MatchPlayerSchema {

    private MatchPlayerSchema() {
    }

    public static final String TABLE_NAME = "match_players";

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    public static final String COL_MATCH_ID = "match_id";

    /*
     * =========================================
     * TEAM SNAPSHOT
     * =========================================
     */

    public static final String COL_TEAM_ID = "team_id";
    public static final String COL_TEAM_NAME = "team_name";

    /*
     * =========================================
     * PLAYER SNAPSHOT
     * =========================================
     */

    public static final String COL_PLAYER_ID = "player_id";
    public static final String COL_PLAYER_NAME = "player_name";

    /*
     * =========================================
     * ROLE / STATUS
     * =========================================
     */

    public static final String COL_ROLE = "role";
    public static final String COL_STATUS = "status";

    /*
     * =========================================
     * ORDERING
     * =========================================
     */

    public static final String COL_BATTING_POSITION = "batting_position";
    public static final String COL_BOWLING_POSITION = "bowling_position";

    /*
     * =========================================
     * FLAGS
     * =========================================
     */

    public static final String COL_IS_PLAYING_XI = "is_playing_xi";
    public static final String COL_IS_SUBSTITUTE = "is_substitute";
    public static final String COL_IS_CAPTAIN = "is_captain";
    public static final String COL_IS_VICE_CAPTAIN = "is_vice_captain";
    public static final String COL_IS_WICKET_KEEPER = "is_wicket_keeper";
    public static final String COL_IS_ACTIVE = "is_active";

    /*
     * =========================================
     * EXTERNAL
     * =========================================
     */

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    /*
     * =========================================
     * UNIQUE CONSTRAINTS
     * =========================================
     */

    public static final String UK_MATCH_PLAYER = "uk_match_player";
    public static final String UK_EXTERNAL_REF_ID = "uk_match_player_external_ref_id";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_MATCH = "idx_match_player_match";
    public static final String IDX_TEAM = "idx_match_player_team";
    public static final String IDX_PLAYER = "idx_match_player_player";
    public static final String IDX_STATUS = "idx_match_player_status";
    public static final String IDX_PLAYING_XI = "idx_match_player_playing_xi";
    public static final String IDX_ACTIVE = "idx_match_player_active";
}