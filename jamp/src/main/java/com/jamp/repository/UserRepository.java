package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.jamp.entity.User;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
	public User findByUsernameAndPassword(String username,String password);
	public User findByUsername(String userName);

}
