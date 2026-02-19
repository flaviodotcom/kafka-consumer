package io.github.flaviodotcom.repository;

import io.github.flaviodotcom.model.KafkaEvent;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Component;

@Component
public interface ItemRepository extends MongoRepository<KafkaEvent, String> {

    @Query("{'type':'?0'}")
    KafkaEvent findItemByType(String type);

    @Query(value = "{ 'metadata.legacy_id': ?0 }", exists = true)
    boolean isMigrated(String id);

}