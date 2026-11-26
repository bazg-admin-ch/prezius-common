package ch.admin.bazg.prezius.common.datetime;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.*;
import java.time.format.DateTimeFormatter;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PreziusDateTimeService {

    public static final String TIMESTAMP_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    public static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern(TIMESTAMP_FORMAT);
    public static final ZoneId ZONE_ZURICH = ZoneId.of("Europe/Zurich");

    public static LocalDateTime toLocalDateTimeInZurichZone(final Instant instant) {
        return instant != null ? LocalDateTime.ofInstant(instant, ZONE_ZURICH) : null;
    }

    public static Instant toInstantWithZurichZone(final LocalDateTime localDateTime) {
        return localDateTime != null ? toZonedDateTimeWithZurichZone(localDateTime).toInstant() : null;
    }

    public static ZonedDateTime toZonedDateTimeWithZurichZone(final LocalDateTime localDateTime) {
        return localDateTime != null ? ZonedDateTime.of(localDateTime, ZONE_ZURICH) : null;
    }

    public static LocalDateTime toLocalDateTimeInZurichZone(final String timestamp) {
        return timestamp != null ? LocalDateTime.parse(timestamp, TIMESTAMP_FORMATTER) : null;
    }

    public static String toFormattedDateStringInZurichZone(final LocalDateTime timestamp) {
        return timestamp != null ? TIMESTAMP_FORMATTER.format(timestamp) : null;
    }

}
