package org.academy.exception;

import lombok.Getter;
import lombok.Setter;
import org.academy.entity.enums.ErrorCode;

@Getter
@Setter
public class AuthenticationException extends RuntimeException {

    private ErrorCode errorCode;

    public AuthenticationException(String message) {
        super(message);

    }

    public AuthenticationException(String message, ErrorCode code) {
        super(message);
        this.errorCode = code;
    }

}
