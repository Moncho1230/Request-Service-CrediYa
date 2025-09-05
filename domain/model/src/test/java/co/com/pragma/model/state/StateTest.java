package co.com.pragma.model.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StateTest {

    @Test
    void testGettersAndSetters() {
        State state = new State();
        state.setId(String.valueOf(1));
        state.setName("Pendiente");

        assertEquals("1", state.getId());
        assertEquals("Pendiente", state.getName());
    }

    @Test
    void testBuilder() {
        State state = State.builder()
                .id("2")
                .name("Aprobado")
                .build();

        assertEquals("2", state.getId());
        assertEquals("Aprobado", state.getName());
    }
}