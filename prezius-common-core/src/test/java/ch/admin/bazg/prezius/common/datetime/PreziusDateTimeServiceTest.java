package ch.admin.bazg.prezius.common.datetime;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class PreziusDateTimeServiceTest {

    @Test
    void toLocalDateTimeInZurichZone_whenLocalDateTimeIsNotNull_thenReturnInstant() {
        final Instant instant = Instant.ofEpochSecond(1740127323);

        final var result = PreziusDateTimeService.toLocalDateTimeInZurichZone(instant);

        assertThat(result).isEqualTo(LocalDateTime.of(2025, 2, 21, 9, 42, 3));
    }

    @Test
    void toInstantWithZurichZone_whenLocalDateTimeIsNotNull_thenReturnInstant() {
        final LocalDateTime localDateTime = LocalDateTime.of(2020, 1, 1, 1, 1);

        final var result = PreziusDateTimeService.toInstantWithZurichZone(localDateTime);

        assertThat(result).hasToString("2020-01-01T00:01:00Z");
    }

    @Test
    void toInstantWithZurichZone_whenLocalDateTimeIsNull_thenReturnNull() {
        assertThat(PreziusDateTimeService.toInstantWithZurichZone(null)).isNull();
    }

    @Test
    void toFormattedDateStringInZurichZone_whenLocalDateTimeIsNotNull_thenReturnFormattedDate() {
        final LocalDateTime localDateTime = LocalDateTime.of(2025, 3, 9, 10, 22);

        final var result = PreziusDateTimeService.toFormattedDateStringInZurichZone(localDateTime);

        assertThat(result).isEqualTo("2025-03-09T10:22:00.000Z");
    }

    @Test
    void toFormattedDateStringInZurichZone_whenLocalDateTimeIsNull_thenReturnNull() {
        assertThat(PreziusDateTimeService.toFormattedDateStringInZurichZone(null)).isNull();
    }

    @Test
    void toLocalDateTimeInZurichZone_whenFormattedDateIsNotNull_thenReturnLocalDateTime() {
        final String formattedDate = "2025-02-15T10:22:00.000Z";

        final var result = PreziusDateTimeService.toLocalDateTimeInZurichZone(formattedDate);

        assertThat(result).isEqualTo(LocalDateTime.of(2025, 2, 15, 10, 22));
    }

    @Test
    void toLocalDateTimeInZurichZone_whenFormattedDateTimeIsNull_thenReturnNull() {
        final String stringDate = null;
        assertThat(PreziusDateTimeService.toLocalDateTimeInZurichZone(stringDate)).isNull();
    }

}