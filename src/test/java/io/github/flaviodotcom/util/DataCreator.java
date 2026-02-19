package io.github.flaviodotcom.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.flaviodotcom.dto.KafkaEventDTO;
import io.github.flaviodotcom.model.MessageKafka;
import io.github.flaviodotcom.model.KafkaEvent;

import java.util.*;

public class DataCreator {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final Random RANDOM = new Random();

    public static List<MessageKafka> createLegacyMessages(int quantity) {
        List<MessageKafka> legacyMessages = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            String id = UUID.randomUUID().toString();

            MessageKafka legacyMessage = new MessageKafka(
                    id,
                    "testCluster-testRealm-test",
                    "testCluster",
                    "test",
                    "testRealm",
                    generateRandomMessage()
            );

            legacyMessages.add(legacyMessage);
        }

        return legacyMessages;
    }

    public static List<KafkaEvent> createKafkaEvents(int quantity) {
        List<KafkaEvent> kafkaEvents = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            KafkaEventDTO dto = new KafkaEventDTO("testCluster-testRealm-test", generateRandomMessage());
            KafkaEvent kafkaEvent = dto.createKafkaEvent();
            kafkaEvents.add(kafkaEvent);
        }

        return kafkaEvents;
    }

    public static String generateRandomMessage() {
        Map<String, Object> messageMap = new HashMap<>();
        messageMap.put("eventType", "CODE_TO_TOKEN");
        messageMap.put("clientId", "com.example.app");
        messageMap.put("userId", UUID.randomUUID().toString());
        messageMap.put("username", generateRandomUsername());
        messageMap.put("sessionId", UUID.randomUUID().toString());
        messageMap.put("time", String.valueOf(System.currentTimeMillis()));
        messageMap.put("details", generateRandomDetails() + "}");

        try {
            return OBJECT_MAPPER.writeValueAsString(messageMap);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String generateRandomDetails() {
        Map<String, Object> detailsMap = new HashMap<>();
        detailsMap.put("token_id", UUID.randomUUID().toString());
        detailsMap.put("grant_type", "authorization_code");
        detailsMap.put("refresh_token_type", "Refresh");
        detailsMap.put("scope", "openid example-scope profile email phone");
        detailsMap.put("refresh_token_id", UUID.randomUUID().toString());
        detailsMap.put("code_id", UUID.randomUUID().toString());
        detailsMap.put("client_auth_method", "client-secret");

        return detailsMap.toString();
    }

    public static String generateRandomUsername() {
        long randomNumber = 10000000000L + (Math.abs(RANDOM.nextLong()) % 90000000000L);
        return String.format("%011d", randomNumber);
    }
}
