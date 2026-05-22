package com.scorestream.match.entity;

import com.scorestream.match.constant.db.DbLength;
import com.scorestream.match.constant.schema.MatchWeatherSchema;
import com.scorestream.match.enums.WeatherCondition;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(
        name = MatchWeatherSchema.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = MatchWeatherSchema.UK_MATCH,
                        columnNames = MatchWeatherSchema.COL_MATCH_ID
                ),
                @UniqueConstraint(
                        name = MatchWeatherSchema.UK_EXTERNAL_REF_ID,
                        columnNames = MatchWeatherSchema.COL_EXTERNAL_REF_ID
                )
        },
        indexes = {
                @Index(
                        name = MatchWeatherSchema.IDX_MATCH,
                        columnList = MatchWeatherSchema.COL_MATCH_ID
                ),
                @Index(
                        name = MatchWeatherSchema.IDX_CONDITION,
                        columnList = MatchWeatherSchema.COL_CONDITION
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(
        callSuper = true,
        onlyExplicitlyIncluded = true
)
public class MatchWeather extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = MatchWeatherSchema.COL_MATCH_ID,
            nullable = false
    )
    private Match match;

    @Enumerated(EnumType.STRING)
    @Column(
            name = MatchWeatherSchema.COL_CONDITION,
            nullable = false,
            length = DbLength.ENUM
    )
    private WeatherCondition condition;

    @Column(
            name = MatchWeatherSchema.COL_TEMPERATURE_CELSIUS,
            precision = 5,
            scale = 2
    )
    private BigDecimal temperatureCelsius;

    @Column(name = MatchWeatherSchema.COL_HUMIDITY_PERCENTAGE)
    private Integer humidityPercentage;

    @Column(
            name = MatchWeatherSchema.COL_WIND_SPEED_KMPH,
            precision = 5,
            scale = 2
    )
    private BigDecimal windSpeedKmph;

    @Column(name = MatchWeatherSchema.COL_RAIN_PROBABILITY_PERCENTAGE)
    private Integer rainProbabilityPercentage;

    @Column(
            name = MatchWeatherSchema.COL_DESCRIPTION,
            length = DbLength.DESCRIPTION
    )
    private String description;

    @Column(
            name = MatchWeatherSchema.COL_IS_ACTIVE,
            nullable = false
    )
    private boolean active;

    @Column(
            name = MatchWeatherSchema.COL_EXTERNAL_REF_ID,
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID externalRefId;

    @PrePersist
    private void prePersist() {

        if (this.externalRefId == null) {
            this.externalRefId = UUID.randomUUID();
        }

        if (this.condition == null) {
            this.condition = WeatherCondition.UNKNOWN;
        }

        validateMatchWeather();

        this.active = true;
    }

    @PreUpdate
    private void preUpdate() {
        validateMatchWeather();
    }

    public void updateWeather(
            WeatherCondition condition,
            BigDecimal temperatureCelsius,
            Integer humidityPercentage,
            BigDecimal windSpeedKmph,
            Integer rainProbabilityPercentage,
            String description
    ) {
        this.condition = condition;
        this.temperatureCelsius = temperatureCelsius;
        this.humidityPercentage = humidityPercentage;
        this.windSpeedKmph = windSpeedKmph;
        this.rainProbabilityPercentage = rainProbabilityPercentage;
        this.description = description;
    }

    public boolean hasRainThreat() {
        return this.condition == WeatherCondition.RAIN
                || this.condition == WeatherCondition.DRIZZLE
                || this.condition == WeatherCondition.STORM
                || (
                this.rainProbabilityPercentage != null
                        && this.rainProbabilityPercentage >= 50
        );
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateMatchWeather() {

        if (this.condition == null) {
            throw new IllegalStateException(
                    "Weather condition is required"
            );
        }

        if (humidityPercentage != null
                && (humidityPercentage < 0 || humidityPercentage > 100)) {

            throw new IllegalStateException(
                    "Humidity percentage must be between 0 and 100"
            );
        }

        if (rainProbabilityPercentage != null
                && (rainProbabilityPercentage < 0 || rainProbabilityPercentage > 100)) {

            throw new IllegalStateException(
                    "Rain probability percentage must be between 0 and 100"
            );
        }

        if (windSpeedKmph != null
                && windSpeedKmph.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalStateException(
                    "Wind speed cannot be negative"
            );
        }
    }
}