package com.mapstruct.SimpleApi.finazon.messaging;

public interface MessageProducerContract {

    void message(String topic, String message);
}
