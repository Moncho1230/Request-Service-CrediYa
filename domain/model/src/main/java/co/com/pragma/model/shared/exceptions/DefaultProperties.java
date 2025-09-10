package co.com.pragma.model.shared.exceptions;


import lombok.Getter;

@Getter
public enum DefaultProperties {
    INITIAL_STATE_NAME("Invalid credentials");

    private final String property;

    DefaultProperties(String property){
        this.property= property;
    }
}