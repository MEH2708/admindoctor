package com.slot.admindoctor.repository;

import com.slot.admindoctor.model.AdminUser;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AdminUserRepository extends MongoRepository<AdminUser, String> {
}
