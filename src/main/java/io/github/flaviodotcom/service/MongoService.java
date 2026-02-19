package io.github.flaviodotcom.service;

import io.github.flaviodotcom.dto.KafkaEventDTO;
import io.github.flaviodotcom.model.KafkaEvent;
import io.github.flaviodotcom.repository.ItemRepository;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@NoArgsConstructor
public class MongoService {

    @Autowired
    ItemRepository messageItemRepo;

    public void createMessage(String topic, String type, String message) {
        KafkaEventDTO dto = new KafkaEventDTO(topic, message);
        KafkaEvent msg = dto.createKafkaEvent();
        log.info("Mensagem criada: {}", msg);
        log.debug("Iniciando cadastramento de mensagem no banco de dado mongoDB");
        messageItemRepo.save(msg);
        log.info("Mensagem salva no banco mongoDB");
    }

}
