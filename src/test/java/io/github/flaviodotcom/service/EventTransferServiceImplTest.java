package io.github.flaviodotcom.service;

import io.github.flaviodotcom.model.KafkaEvent;
import io.github.flaviodotcom.model.MessageKafka;
import io.github.flaviodotcom.repository.ItemRepository;
import io.github.flaviodotcom.repository.LegacyRepository;
import io.github.flaviodotcom.service.impl.EventTransferServiceImpl;
import io.github.flaviodotcom.util.DataCreator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.mockito.Mockito.*;

class EventTransferServiceImplTest {

    @Mock
    private LegacyRepository legacyRepository;

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private EventTransferServiceImpl eventTransferService;

    private final long RANGE = 10L;


    @BeforeEach
    void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testTransferData() {
        List<MessageKafka> legacyMessages = DataCreator.createLegacyMessages(2);

        when(legacyRepository.findAll()).thenReturn(legacyMessages);

        eventTransferService.transferData(RANGE);
        verify(itemRepository, times(2)).save(any(KafkaEvent.class));
    }

    @Test
    void testDoesNotTransferDataIfEventAlreadyExists() {
        List<MessageKafka> legacyMessages = DataCreator.createLegacyMessages(1);

        when(legacyRepository.findAll()).thenReturn(legacyMessages);
        when(itemRepository.isMigrated(any())).thenReturn(true);

        eventTransferService.transferData(RANGE);
        verify(itemRepository, never()).save(any(KafkaEvent.class));
    }
}