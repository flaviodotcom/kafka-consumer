package io.github.flaviodotcom.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document("events_rhsso")
public class MessageKafka {

    @Id
    @Field("_id")
    private String id;
    private String topic;
    private String cluster;
    private String realm;
    private String environment;
    private String message;

    @Override
    public String toString() {
        return "MessageKafka{" + "message='" + message + "'" +
                '}';
    }
}