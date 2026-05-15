package rocketseat.com.passin.dto.attendee;

public record AttendeeBadgeDTO(String name, String email, String checkInUrl, String eventId) {
        Objects.requireNonNull(eventId, "eventId cannot be null");
        Objects.requireNonNull(checkInUrl, "checkInUrl cannot be null");
        Objects.requireNonNull(email, "email cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
}
