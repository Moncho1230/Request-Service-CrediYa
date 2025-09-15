package co.com.pragma.model.state;

import lombok.Getter;

@Getter
public enum States {
    APROVED("Aprobado"),
    REJECTED("Rechazado");

    private String value;

    States(String value){
        this.value = value;
    }
}
