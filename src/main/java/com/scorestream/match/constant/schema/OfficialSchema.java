package com.scorestream.match.constant.schema;

public final class OfficialSchema {

    private OfficialSchema() {}

    public static final String TABLE_NAME = "officials";

    public static final String COL_NAME = "name";
    public static final String COL_COUNTRY = "country";
    public static final String COL_COUNTRY_CODE = "country_code";
    public static final String COL_PROFILE_IMAGE_URL = "profile_image_url";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_EXTERNAL_REF_ID =
            "uk_official_external_ref_id";

    public static final String IDX_NAME = "idx_official_name";
    public static final String IDX_COUNTRY = "idx_official_country";
    public static final String IDX_ACTIVE = "idx_official_active";
}