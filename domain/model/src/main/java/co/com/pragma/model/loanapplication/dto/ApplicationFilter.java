package co.com.pragma.model.loanapplication.dto;

import java.util.List;
import java.util.Optional;

public record ApplicationFilter(
        Optional<List<String>> states,
        Optional<Boolean> manualCheck
) {
}
