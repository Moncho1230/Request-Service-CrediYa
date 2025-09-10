package co.com.pragma.api.loanapplication.mapper;

import co.com.pragma.api.loanapplication.dto.LoanApplicationResponseDto;
import co.com.pragma.api.loanapplication.dto.CreateLoanApplicationDto;
import co.com.pragma.model.loanapplication.LoanApplication;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanApplicationDtoMapper {

    @Mapping(source ="loanTerm", target = "loanTerm",dateFormat = "yyyy-MM-dd")
    @Mapping(target = "idState", ignore = true)
    @Mapping(target = "idLoanType", ignore = true)
    @Mapping(target = "id", ignore = true)
    LoanApplication toApplication(CreateLoanApplicationDto createApplicationDto);

    LoanApplicationResponseDto toResponseData(LoanApplication application);

}