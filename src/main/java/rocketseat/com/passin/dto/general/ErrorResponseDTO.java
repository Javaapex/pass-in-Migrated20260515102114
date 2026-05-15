package rocketseat.com.passin.dto.general;

public record ErrorResponseDTO(String message) {
        Objects.requireNonNull(message, "message cannot be null");
}
