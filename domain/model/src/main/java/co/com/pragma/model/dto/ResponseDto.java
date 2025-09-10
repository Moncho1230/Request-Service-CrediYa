package co.com.pragma.model.dto;

public record ResponseDto<T>(
        String message,
        String code,
        T data
) {
}
