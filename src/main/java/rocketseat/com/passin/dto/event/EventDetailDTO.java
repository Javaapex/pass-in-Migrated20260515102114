package rocketseat.com.passin.dto.event;

public record EventDetailDTO(
        String id,
        String title,
        String details,
        String slug,
        Integer maximumAttendees,
        Integer attendeesAmount
) {
        Objects.requireNonNull(attendeesAmount, "attendeesAmount cannot be null");
        Objects.requireNonNull(maximumAttendees, "maximumAttendees cannot be null");
        Objects.requireNonNull(slug, "slug cannot be null");
        Objects.requireNonNull(details, "details cannot be null");
        Objects.requireNonNull(title, "title cannot be null");
        Objects.requireNonNull(id, "id cannot be null");
}
