package io.github.flaviodotcom.dto;

import io.github.flaviodotcom.model.KafkaEvent;
import io.github.flaviodotcom.util.JsonUtil;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static io.github.flaviodotcom.util.JsonUtil.parseJsonToMap;

@NoArgsConstructor
@Getter
@Setter
public class KafkaEventDTO {

    private UUID id;
    private String topic;
    private String cluster;
    private String realm;
    private String environment;
    private Map<String, Object> message;
    private String eventType;
    private String clientId;
    private String username;
    private Long time;
    private Map<String, String> metadata;

    public KafkaEventDTO(String topic, String message) {
        this.id = UUID.randomUUID();
        this.topic = topic;
        this.message = parseJsonToMap(message);
    }

    public KafkaEventDTO(String topic, String message, String legacyId) {
        this(topic, message);
        this.metadata = getMetadata(legacyId);
    }

    public KafkaEvent createKafkaEvent() {
        this.cluster = getCluster();
        this.realm = getRealm();
        this.environment = getEnvironment();
        this.eventType = JsonUtil.getValue(message, "eventType");
        this.clientId = JsonUtil.getValue(message, "clientId");
        this.username = JsonUtil.getValue(message, "username");
        this.time = Long.parseLong(JsonUtil.getValue(message, "time"));

        return new KafkaEvent(id, topic, cluster, realm, environment, message,
                eventType, clientId, username, time, metadata);
    }

    public Map<String, String> getMetadata(String legacyId) {
        HashMap<String, String> metadata = new HashMap<>();
        metadata.put("legacy_id", legacyId);
        metadata.put("time", String.valueOf(System.currentTimeMillis()));
        return metadata;
    }

    public String getCluster() {
        return topic.split("-")[0];
    }

    public String getRealm() {
        return topic.split("-")[1];
    }

    public String getEnvironment() {
        return topic.split("-")[2];
    }
}
