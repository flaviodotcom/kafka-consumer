package io.github.flaviodotcom.repository;

import io.github.flaviodotcom.model.MessageKafka;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

@Component
public interface LegacyRepository extends MongoRepository<MessageKafka, String> {
}
