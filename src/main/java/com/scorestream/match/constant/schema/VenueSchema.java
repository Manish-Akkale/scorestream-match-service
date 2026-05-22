package com.scorestream.match.constant.schema;

public final class VenueSchema {

    private VenueSchema() {
    }

    /*
     * TABLE
     */

    public static final String TABLE_NAME = "venues";

    /*
     * UNIQUE CONSTRAINTS
     */

    public static final String UK_NAME_CITY = "uk_venue_name_city";

    public static final String UK_EXTERNAL_REF_ID = "uk_venue_external_ref_id";

    /*
     * INDEXES
     */

    public static final String IDX_COUNTRY = "idx_venue_country";

    public static final String IDX_ACTIVE = "idx_venue_active";

    public static final String IDX_EXTERNAL_REF = "idx_venue_external_ref";

    /*
     * COLUMNS
     */

    public static final String COL_NAME = "name";

    public static final String COL_CITY = "city";

    public static final String COL_COUNTRY_CODE = "country_code";

    public static final String COL_TIMEZONE = "timezone";

    public static final String COL_CAPACITY = "capacity";

    public static final String COL_IMAGE_URL = "image_url";

    public static final String COL_IS_ACTIVE = "is_active";

    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";

    public static final String COL_VERSION = "version";
}