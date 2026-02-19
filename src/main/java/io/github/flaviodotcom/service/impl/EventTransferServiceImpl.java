package io.github.flaviodotcom.service.impl;

import io.github.flaviodotcom.mapper.EventConverter;
import io.github.flaviodotcom.model.KafkaEvent;
import io.github.flaviodotcom.model.MessageKafka;
import io.github.flaviodotcom.repository.ItemRepository;
import io.github.flaviodotcom.repository.LegacyRepository;
import io.github.flaviodotcom.service.EventTransferService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Service
public class EventTransferServiceImpl implements EventTransferService {

    @Autowired
    LegacyRepository legacyRepository;

    @Autowired
    ItemRepository itemRepository;


    @Override
    @Transactional
    public void transferData(long range) throws RuntimeException {
        List<MessageKafka> oldEvents = legacyRepository.findAll();
        log.info("Iniciando transferência de dados");
        log.info("Total de registros encontrados {}", oldEvents.size());

        AtomicLong count = new AtomicLong(0L);

        oldEvents.stream()
                .parallel()
                .filter(oldEvent -> !itemRepository.isMigrated(oldEvent.getId()))
                .limit(range)
                .forEach(oldEvent -> {
                    KafkaEvent newEvent = EventConverter.convert(oldEvent);
                    itemRepository.save(newEvent);
                    log.debug("Transferência bem-sucedida para o evento com ID legado: {}, novo ID: {}",
                            oldEvent.getId(), newEvent.getId());
                    count.incrementAndGet();
                });

        log.info("Transferência de dados concluída com sucesso.");
        log.info("Total de registros salvos: {}", count);
    }

}
