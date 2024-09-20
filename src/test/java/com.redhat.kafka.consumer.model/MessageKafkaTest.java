package com.redhat.kafka.consumer.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MessageKafkaTest {

    @Test
    public void testConstructorMessageKafka() {
        String message = "{ \"eventType\": \"REGISTER\", \"clientId\":\"portal\", \"userId\":\"9a78a04d-b1d0-4008-8942-750faa888a6c\", \"username\":\"10290789710\", \"time\":\"1709157778031\", \"details\":{identity_provider=idp.rj, register_method=broker, identity_provider_identity=10290789710, code_id=26191037-8b31-408d-9702-71a8cf6d3af7, email=rcamargo1011@gmail.com, username=10290789710} }";

        MessageKafka result = new MessageKafka("idp.portal-rj-prd", message);
        assertEquals("10290789710", result.getUsername());
    }

    @Test
    public void testEmptyFields() {
        String message = "{ \"eventType\": \"REGISTER\", \"clientId\":\"portal\", \"userId\":\"9a78a04d-b1d0-4008-8942-750faa888a6c\", \"username\":\"\", \"time\":\"\", \"details\":{identity_provider=idp.rj, register_method=broker, identity_provider_identity=10290789710, code_id=26191037-8b31-408d-9702-71a8cf6d3af7, email=rcamargo1011@gmail.com, username=10290789710} }";

        MessageKafka result = new MessageKafka("idp.portal-rj-prd", message);
        assertEquals(0L, result.getTime());
        assertEquals("", result.getUsername());
    }
}
