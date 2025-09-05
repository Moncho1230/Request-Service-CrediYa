package co.com.pragma.model.loanapplication;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

class LoanApplicationTest {

    @Test
    void testGettersAndSetters() {
        LoanApplication loanApplication = new LoanApplication();
        loanApplication.setId(1);
        loanApplication.setIdClient("12345");
        loanApplication.setAmount(new BigDecimal("5000.00"));
        loanApplication.setLoanTerm("12 meses");
        loanApplication.setEmail("test@email.com");
        loanApplication.setIdState(2);
        loanApplication.setIdLoanType(3);
        loanApplication.setNameLoanType("Hipotecario");

        assertEquals(1, loanApplication.getId());
        assertEquals("12345", loanApplication.getIdClient());
        assertEquals(new BigDecimal("5000.00"), loanApplication.getAmount());
        assertEquals("12 meses", loanApplication.getLoanTerm());
        assertEquals("test@email.com", loanApplication.getEmail());
        assertEquals(2, loanApplication.getIdState());
        assertEquals(3, loanApplication.getIdLoanType());
        assertEquals("Hipotecario", loanApplication.getNameLoanType());
    }

    @Test
    void testBuilder() {
        LoanApplication loanApplication = LoanApplication.builder()
                .id(10)
                .idClient("54321")
                .amount(new BigDecimal("10000.00"))
                .loanTerm("24 meses")
                .email("builder@email.com")
                .idState(1)
                .idLoanType(2)
                .nameLoanType("Consumo")
                .build();

        assertEquals(10, loanApplication.getId());
        assertEquals("54321", loanApplication.getIdClient());
        assertEquals(new BigDecimal("10000.00"), loanApplication.getAmount());
        assertEquals("24 meses", loanApplication.getLoanTerm());
        assertEquals("builder@email.com", loanApplication.getEmail());
        assertEquals(1, loanApplication.getIdState());
        assertEquals(2, loanApplication.getIdLoanType());
        assertEquals("Consumo", loanApplication.getNameLoanType());
    }
}