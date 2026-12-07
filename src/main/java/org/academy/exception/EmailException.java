package org.academy.exception;

import lombok.Getter;
import lombok.Setter;
import org.academy.entity.enums.ErrorCode;

@Getter
@Setter
public class EmailException extends RuntimeException {

    private ErrorCode errorCode;

    public EmailException(String message) {
        super(message);

    }

    public EmailException(String message, ErrorCode code) {
        //code
        super(message);
    }

}
