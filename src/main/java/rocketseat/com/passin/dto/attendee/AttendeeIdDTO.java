package rocketseat.com.passin.dto.attendee;

public record AttendeeIdDTO(String attendeeId) {
        Objects.requireNonNull(attendeeId, "attendeeId cannot be null");
}
