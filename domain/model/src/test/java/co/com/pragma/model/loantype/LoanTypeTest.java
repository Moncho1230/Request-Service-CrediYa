package co.com.pragma.model.loantype;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoanTypeTest {

    @Test
    void testGettersAndSetters() {
        LoanType loanType = new LoanType();
        loanType.setId(1);
        loanType.setName("Hipotecario");

        assertEquals(1, loanType.getId());
        assertEquals("Hipotecario", loanType.getName());
    }

    @Test
    void testBuilder() {
        LoanType loanType = LoanType.builder()
                .id(2)
                .name("Consumo")
                .build();

        assertEquals(2, loanType.getId());
        assertEquals("Consumo", loanType.getName());
    }
}