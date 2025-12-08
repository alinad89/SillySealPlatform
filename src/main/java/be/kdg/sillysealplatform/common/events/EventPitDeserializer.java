package be.kdg.sillysealplatform.common.events;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Allows parsing both ISO local date times and ISO offset date times into a LocalDateTime.
 * This prevents failures when event payloads include an offset (e.g. "+00:00").
 */
public class EventPitDeserializer extends JsonDeserializer<LocalDateTime> {

    private static final DateTimeFormatter LOCAL_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private static final DateTimeFormatter OFFSET_FORMATTER = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    @Override
    public LocalDateTime deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException {
        String text = parser.getText();
        if (text == null || text.isBlank()) {
            return null;
        }

        try {
            return LocalDateTime.parse(text, LOCAL_FORMATTER);
        } catch (DateTimeParseException ignored) {
            try {
                return OffsetDateTime.parse(text, OFFSET_FORMATTER).toLocalDateTime();
            } catch (DateTimeParseException ex) {
                throw ctxt.weirdStringException(text, LocalDateTime.class,
                        "Expected ISO local or offset date-time string for eventPit");
            }
        }
    }
}
