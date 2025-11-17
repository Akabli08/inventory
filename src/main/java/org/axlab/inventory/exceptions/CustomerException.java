package org.axlab.inventory.exceptions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Setter
@Getter
public class CustomerException extends RuntimeException {

    private String code = "200";
    private HttpStatus httpStatus = HttpStatus.OK;

    public CustomerException(String message) {
        super(message);
    }

    public CustomerException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public CustomerException(String message, String code, HttpStatus httpStatus) {
        super(message);
        this.code = code;
        this.httpStatus = httpStatus;
    }

    public CustomerException(String message, String code, HttpStatus httpStatus, boolean isAlert) {
        super(message);
        this.code = code;
        this.httpStatus = httpStatus;
    }
}
