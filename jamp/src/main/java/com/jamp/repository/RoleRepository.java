package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.Role;

public interface RoleRepository extends MongoRepository<Role, String> {
	
	public Role findByRoleId(int roleId);

}
