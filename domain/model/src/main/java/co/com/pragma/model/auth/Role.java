package co.com.pragma.model.auth;

import lombok.Getter;

@Getter
public enum Role {
    ADVISOR("Asesor"),
    ADMNIN("Administrador"),
    CLIENT("Cliente");

    private final String value;
    Role(String value){
        this.value =  value;
    }

}
