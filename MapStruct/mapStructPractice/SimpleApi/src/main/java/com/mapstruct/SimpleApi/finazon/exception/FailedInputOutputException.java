package com.mapstruct.SimpleApi.finazon.exception;

import java.io.IOException;

public class FailedInputOutputException extends IOException {

    public FailedInputOutputException(String message) {
        super(message);
    }
}
