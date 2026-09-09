package com.mapstruct.SimpleApi.finazon.exception;

public class FailedToFetchDataException extends RuntimeException{

    public FailedToFetchDataException(String message) {
        super(message);
    }
}
