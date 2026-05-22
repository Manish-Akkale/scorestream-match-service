package com.scorestream.match.constant.schema;

public final class SeriesSchema {

    private SeriesSchema() {
        throw new IllegalStateException(
                "Utility class"
        );
    }

    /*
     * =========================================
     * TABLE
     * =========================================
     */

    public static final String TABLE_NAME =
            "series";

    /*
     * =========================================
     * CONSTRAINTS
     * =========================================
     */

    public static final String UK_NAME_SEASON =
            "uk_series_name_season";

    /*
     * =========================================
     * INDEXES
     * =========================================
     */

    public static final String IDX_STATUS =
            "idx_series_status";

    public static final String IDX_FORMAT =
            "idx_series_format";

    public static final String IDX_SEASON =
            "idx_series_season";

    public static final String IDX_ACTIVE =
            "idx_series_active";

    /*
     * =========================================
     * COLUMN NAMES
     * =========================================
     */

    public static final String COL_ID =
            "id";

    public static final String COL_NAME =
            "name";

    public static final String COL_SHORT_NAME =
            "short_name";

    public static final String COL_FORMAT =
            "format";

    public static final String COL_SEASON =
            "season";

    public static final String COL_COUNTRY =
            "country";

    public static final String COL_STATUS =
            "status";

    public static final String COL_START_DATE =
            "start_date";

    public static final String COL_END_DATE =
            "end_date";

    public static final String COL_TOTAL_TEAMS =
            "total_teams";

    public static final String COL_TOTAL_MATCHES =
            "total_matches";

    public static final String COL_DESCRIPTION =
            "description";

    public static final String COL_LOGO_URL =
            "logo_url";

    public static final String COL_BANNER_URL =
            "banner_url";

    public static final String COL_IS_FEATURED =
            "is_featured";

    public static final String COL_IS_ACTIVE =
            "is_active";

    public static final String COL_EXTERNAL_REF_ID =
            "external_ref_id";

    public static final String COL_VERSION =
            "version";

    /*
     * =========================================
     * COLUMN LENGTHS
     * =========================================
     */

    public static final int NAME_LENGTH =
            150;

    public static final int SHORT_NAME_LENGTH =
            50;

    public static final int SEASON_LENGTH =
            10;

    public static final int COUNTRY_LENGTH =
            100;

    public static final int ENUM_LENGTH =
            20;

    public static final int URL_LENGTH =
            1000;

    public static final int DESCRIPTION_LENGTH =
            2000;
}