package com.scorestream.match.constant.schema;

public final class MatchWeatherSchema {

    private MatchWeatherSchema() {}

    public static final String TABLE_NAME = "match_weather";

    public static final String COL_MATCH_ID = "match_id";
    public static final String COL_CONDITION = "condition";

    public static final String COL_TEMPERATURE_CELSIUS = "temperature_celsius";
    public static final String COL_HUMIDITY_PERCENTAGE = "humidity_percentage";
    public static final String COL_WIND_SPEED_KMPH = "wind_speed_kmph";
    public static final String COL_RAIN_PROBABILITY_PERCENTAGE = "rain_probability_percentage";

    public static final String COL_DESCRIPTION = "description";

    public static final String COL_IS_ACTIVE = "is_active";
    public static final String COL_EXTERNAL_REF_ID = "external_ref_id";
    public static final String COL_VERSION = "version";

    public static final String UK_MATCH = "uk_match_weather_match";
    public static final String UK_EXTERNAL_REF_ID = "uk_match_weather_external_ref_id";

    public static final String IDX_MATCH = "idx_match_weather_match";
    public static final String IDX_CONDITION = "idx_match_weather_condition";
}