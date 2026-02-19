package io.github.flaviodotcom.mapper;

import io.github.flaviodotcom.dto.KafkaEventDTO;
import io.github.flaviodotcom.model.KafkaEvent;
import io.github.flaviodotcom.model.MessageKafka;

public class EventConverter {

    public static KafkaEvent convert(MessageKafka messageKafka) {
        String topic = messageKafka.getTopic();
        String message = messageKafka.getMessage();
        String legacyId = messageKafka.getId();

        KafkaEventDTO dto = new KafkaEventDTO(topic, message, legacyId);
        return dto.createKafkaEvent();
    }
}
