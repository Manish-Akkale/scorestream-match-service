package com.scorestream.match.constant.schema;

public final class PlayerSchema {

    private PlayerSchema() {}

    public static final String TABLE_NAME = "players";

    public static final String COL_TEAM_ID = "team_id";

    public static final String COL_NAME = "name";
    public static final String COL_SHORT_NAME = "short_name";
    public static final String COL_DISPLAY_NAME = "display_name";

    public static final String COL_ROLE = "role";
    public static final String COL_BATTING_STYLE = "batting_style";
    public static final String COL_BOWLING_STYLE = "bowling_style";

    public static final String COL_JERSEY_NUMBER = "jersey_number";
    public static final String COL_COUNTRY = "country";
    public static final String COL_COUNTRY_CODE = "country_code";

    public static final String COL_DATE_OF_BIRTH = "date_of_birth";
    public static final String COL_PROFILE_IMAGE_URL = "profile_image_url";

    public static final String COL_IS_CAPTAIN = "is_captain";
    public static final String COL_IS_VICE_CAPTAIN = "is_vice_captain";
    public static final String COL_IS_WICKET_KEEPER = "is_wicket_keeper";
    public static final String COL_IS_ACTIVE = "is_active";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_EXTERNAL_REF_ID = "uk_player_external_ref_id";
    public static final String UK_TEAM_JERSEY = "uk_player_team_jersey";

    public static final String IDX_TEAM = "idx_player_team";
    public static final String IDX_NAME = "idx_player_name";
    public static final String IDX_ROLE = "idx_player_role";
    public static final String IDX_ACTIVE = "idx_player_active";
}