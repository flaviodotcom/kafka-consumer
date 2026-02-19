package io.github.flaviodotcom.listener;

import io.github.flaviodotcom.service.MongoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumer {

    @Autowired
    MongoService service;

    @KafkaListener(topics = "#{'${spring.kafka.topics}'.split(',')}")
    public void consume(String message, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        String type = "event-login";
        log.info("Identificado Evento no Kafka topico: {}",topic);
        if (topic.equals("keycloak.admin")) {
            type = "event-admin";
        }

        log.debug("Requisitando criação de nova mensagem recebida: topico: {}, type: {}, message: {}",topic,type,message);
        service.createMessage(topic, type, message);
        log.debug("Finalização do processo de consumo de mensagem.");

    }
}
