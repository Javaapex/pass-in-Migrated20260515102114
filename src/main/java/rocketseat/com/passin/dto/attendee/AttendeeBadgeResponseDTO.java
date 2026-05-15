package rocketseat.com.passin.dto.attendee;

public record AttendeeBadgeResponseDTO(AttendeeBadgeDTO badge) {
        Objects.requireNonNull(badge, "badge cannot be null");
}
