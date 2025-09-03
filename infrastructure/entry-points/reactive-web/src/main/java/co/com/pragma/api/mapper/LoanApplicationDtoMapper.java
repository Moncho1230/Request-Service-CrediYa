package co.com.pragma.api.mapper;
import co.com.pragma.api.dto.LoanApplicationRequestDto;
import co.com.pragma.api.dto.LoanApplicationResponseDto;
import co.com.pragma.model.loanapplication.LoanApplication;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanApplicationDtoMapper {
    LoanApplication toLoanApplication(LoanApplicationRequestDto createLoanApplicationDto);
    LoanApplicationResponseDto toResponse(LoanApplication loanApplication);
}
