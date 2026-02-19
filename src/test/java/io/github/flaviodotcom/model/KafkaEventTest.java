package io.github.flaviodotcom.model;

import io.github.flaviodotcom.util.DataCreator;
import io.github.flaviodotcom.util.EventBuilder;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KafkaEventTest {

    @Test
    void testCreateKafkaEvent() {
        KafkaEvent result = EventBuilder.builder().build().buildMessage();
        List<KafkaEvent> messages = DataCreator.createKafkaEvents(10);

        assertEquals("testCluster", messages.get(0).getCluster());
        assertEquals("testRealm", messages.get(1).getRealm());
        assertEquals("test", messages.get(2).getEnvironment());
        assertEquals(11, result.getUsername().length());
    }

    @Test
    void testEmptyFields() {
        KafkaEvent result = EventBuilder.builder()
                .username("")
                .time("")
                .build().buildMessage();

        assertEquals(0L, result.getTime());
        assertEquals("", result.getUsername());
    }

    @Test
    void testDuplicatedFields() {
        KafkaEvent result = EventBuilder.builder()
                .username("12345678910")
                .username("12345678911")
                .username("12345678912")
                .build().buildMessage();

        assertEquals("12345678912", result.getUsername());
    }


    @Test
    void testDetailsMessageContainsURL() {
        KafkaEvent result = EventBuilder.builder()
                .eventType("LOGIN_ERROR")
                .clientId("randomwebsite")
                .details("{redirect_uri=https://testssdd.random.com/randomwebsite-office/validator.html?comma=working-fine&id=1\",}")
                .build().buildMessage();

        String details = result.getMessage().get("details").toString();

        assertEquals("randomwebsite", result.getClientId());
        assertTrue(details.contains("randomwebsite-office/validator.html?comma=working-fine&id=1"));
    }
}
