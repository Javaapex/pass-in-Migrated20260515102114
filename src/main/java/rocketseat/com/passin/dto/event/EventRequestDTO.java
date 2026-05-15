package rocketseat.com.passin.dto.event;

public record EventRequestDTO(String title, String details, Integer maximumAttendees) {
        Objects.requireNonNull(maximumAttendees, "maximumAttendees cannot be null");
        Objects.requireNonNull(details, "details cannot be null");
        Objects.requireNonNull(title, "title cannot be null");
}
