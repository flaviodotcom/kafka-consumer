package io.github.flaviodotcom.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@CompoundIndex(name = "legacy_id_idx", def = "{'metadata.legacy_id': 1}")
@Document("kafka_events_rhsso")
public class KafkaEvent {

    @Id
    @Field("_id")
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

    @Override
    public String toString() {
        return "KafkaEvent{" + "message='" + message + "'" +
                '}';
    }
}
