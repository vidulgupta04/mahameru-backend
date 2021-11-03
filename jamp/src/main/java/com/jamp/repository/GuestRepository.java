package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.Guest;

public interface GuestRepository extends MongoRepository<Guest, String> {

}
