package com.edigest.journal.repository;

import com.edigest.journal.entity.ConfigJournalAppEntity;
import com.edigest.journal.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

    List<com.edigest.journal.entity.ConfigJournalAppEntity> findAll();
}