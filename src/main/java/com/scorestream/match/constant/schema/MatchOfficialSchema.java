package com.scorestream.match.constant.schema;

public final class MatchOfficialSchema {

    private MatchOfficialSchema() {
    }

    public static final String TABLE_NAME = "match_officials";

    public static final String COL_MATCH_ID = "match_id";

    public static final String COL_OFFICIAL_ID = "official_id";
    public static final String COL_OFFICIAL_NAME = "official_name";

    public static final String COL_ROLE = "role";
    public static final String COL_DISPLAY_ORDER = "display_order";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    public static final String UK_MATCH_OFFICIAL_ROLE = "uk_match_official_role";
    public static final String UK_EXTERNAL_REF_ID = "uk_match_official_external_ref_id";

    public static final String IDX_MATCH = "idx_match_official_match";
    public static final String IDX_OFFICIAL = "idx_match_official_official";
    public static final String IDX_ROLE = "idx_match_official_role";
}