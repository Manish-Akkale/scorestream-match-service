package com.scorestream.match.constant.api;

public final class ApiPaths {

    private ApiPaths() {
    }

    /*
     * =========================================
     * BASE API
     * =========================================
     */

    public static final String API_V1 = "/api/v1";

    /*
     * =========================================
     * MATCH
     * =========================================
     */

    public static final String MATCHES = API_V1 + "/matches";

    public static final String ID = "/{id}";
    public static final String STATUS = "/{id}/status";

    /*
     * =========================================
     * TOSS
     * =========================================
     */

    public static final String MATCH_TOSS = MATCHES + "/{matchId}/toss";

    /*
     * =========================================
     * MATCH PLAYERS
     * =========================================
     */

    public static final String MATCH_PLAYERS = MATCHES + "/{matchId}/players";

    public static final String PLAYING_XI = "/playing-xi";

    public static final String CAPTAIN = "/captain";

    public static final String WICKET_KEEPER = "/wicket-keeper";

    public static final String TEAM = "/team/{teamId}";

    public static final String PLAYING_XI_TEAM = "/team/{teamId}/playing-xi";

    /*
     * =========================================
     * MATCH OFFICIALS
     * =========================================
     */

    public static final String MATCH_OFFICIALS = MATCHES + "/{matchId}/officials";

    /*
     * =========================================
     * FUTURE MODULES
     * =========================================
     */

    public static final String MATCH_INNINGS = MATCHES + "/{matchId}/innings";

    public static final String MATCH_SCORECARD = MATCHES + "/{matchId}/scorecard";

    public static final String MATCH_COMMENTARY = MATCHES + "/{matchId}/commentary";

    public static final String MATCH_STATE = MATCHES + "/{matchId}/state";

    public static final String MATCH_RESULT = MATCHES + "/{matchId}/result";

    public static final String MATCH_SCORING = MATCHES + "/{matchId}/scoring";

    public static final String MATCH_PARTNERSHIPS =
            MATCHES + "/{matchId}/partnerships";

    public static final String MATCH_POWERPLAYS =
            MATCHES + "/{matchId}/powerplays";

    public static final String MATCH_REVIEWS =
            MATCHES + "/{matchId}/reviews";

    public static final String MATCH_PENALTIES =
            MATCHES + "/{matchId}/penalties";

    public static final String MATCH_SUPER_OVERS =
            MATCHES + "/{matchId}/super-overs";

    public static final String MATCH_AWARDS =
            MATCHES + "/{matchId}/awards";
}