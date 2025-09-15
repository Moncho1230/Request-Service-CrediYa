package co.com.pragma.api.loanapplication.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

public record UpdateState(
        @NotNull
        @Pattern(regexp = "aprobada|rechazada", message = "State must be 'aprobada' or 'rechazada'")
        String state,
        @NotNull(message = "id: should not be empty an UUID format")
        UUID id
) {
}
