package rocketseat.com.passin.dto.event;

public record EventIdDTO(String eventId) {
        Objects.requireNonNull(eventId, "eventId cannot be null");
}
