package io.github.flaviodotcom.util;

import io.github.flaviodotcom.dto.KafkaEventDTO;
import io.github.flaviodotcom.model.KafkaEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EventBuilder {

    @Builder.Default
    private String topic = "com.homol-test-hml";
    @Builder.Default
    private String eventType = "LOGIN";
    @Builder.Default
    private String clientId = "js-console";
    @Builder.Default
    private String userId = UUID.randomUUID().toString();
    @Builder.Default
    private String username = DataCreator.generateRandomUsername();
    @Builder.Default
    private String time = String.valueOf(System.currentTimeMillis());
    @Builder.Default
    private String details = DataCreator.generateRandomDetails();
    @Builder.Default
    private String legacyId = "DkNtmjfYG/t2yai+AEeWog==";


    public KafkaEvent buildMessage() {
        String message = String.format(
                "{ \"eventType\": \"%s\", \"clientId\":\"%s\", \"userId\":\"%s\", \"username\":\"%s\", \"username\":\"%s\", \"username\":\"%s\", \"time\":\"%s\", \"details\":%s}",
                this.eventType, this.clientId, this.userId, this.username, this.username, this.username, this.time, this.details
        );

        KafkaEventDTO dto = new KafkaEventDTO(this.topic, message, legacyId);
        return dto.createKafkaEvent();
    }

}
