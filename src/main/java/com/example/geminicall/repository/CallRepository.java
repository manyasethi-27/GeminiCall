package com.example.geminicall.repository;

import com.example.geminicall.model.CallModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CallRepository extends MongoRepository <CallModel, String> {

}
