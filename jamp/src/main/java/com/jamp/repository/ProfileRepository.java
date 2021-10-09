package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.Profile;

public interface ProfileRepository extends MongoRepository<Profile, String>{

	Profile findOneByEmail(String email);
	
}
