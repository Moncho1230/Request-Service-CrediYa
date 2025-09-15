package co.com.pragma.model.shared.exceptions;

import lombok.Getter;

@Getter
public enum ResponseCode implements ResponseMessage {
    APPLICATION_CREATED("201-00", "Application created successfully"),
    STATES_PAGINATED("200-00", "States retrieved successfully"),;

    private final String businessCode;
    private final String message;

    ResponseCode(String businessCode, String message) {
        this.businessCode = businessCode;
        this.message = message;
    }
}