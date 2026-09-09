package com.exampleKafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListeners {

    @KafkaListener(
            topics = "simpleKafka",
            groupId = "groupA"
    )
    void listener(String data){
        System.out.println("Listener Received: " + data + " 🥳🥳🥳"); //windows + . for emojis
    }
}
