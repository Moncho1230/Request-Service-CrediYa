package co.com.pragma.model.dto;

public record SingleErrorResponseDto(
        String message,
        String code
) {
}
