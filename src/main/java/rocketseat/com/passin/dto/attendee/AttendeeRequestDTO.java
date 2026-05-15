package rocketseat.com.passin.dto.attendee;

public record AttendeeRequestDTO(String name, String email) {
        Objects.requireNonNull(email, "email cannot be null");
        Objects.requireNonNull(name, "name cannot be null");}
