package com.scorestream.match.constant.client;

public final class ExternalApiPaths {

    private ExternalApiPaths() {
    }

    /*
     * =========================================
     * COMMON
     * =========================================
     */

    public static final String API_V1 = "/api/v1";
    public static final String ID_PATH = "/{id}";

    /*
     * =========================================
     * TEAM SERVICE
     * =========================================
     */

    public static final String TEAMS = API_V1 + "/teams";
    public static final String TEAM_BY_ID = TEAMS + ID_PATH;

    /*
     * =========================================
     * PLAYER SERVICE
     * =========================================
     */

    public static final String PLAYERS = API_V1 + "/players";
    public static final String PLAYER_BY_ID = PLAYERS + ID_PATH;
    public static final String PLAYERS_BY_TEAM = PLAYERS + "/team/{teamId}";

    /*
     * =========================================
     * SERIES SERVICE
     * =========================================
     */

    public static final String SERIES = API_V1 + "/series";
    public static final String SERIES_BY_ID = SERIES + ID_PATH;

    /*
     * =========================================
     * VENUE SERVICE
     * =========================================
     */

    public static final String VENUES = API_V1 + "/venues";
    public static final String VENUE_BY_ID = VENUES + ID_PATH;

    /*
     * =========================================
     * OFFICIAL SERVICE
     * =========================================
     */

    public static final String OFFICIALS = API_V1 + "/officials";
    public static final String OFFICIAL_BY_ID = OFFICIALS + ID_PATH;
}