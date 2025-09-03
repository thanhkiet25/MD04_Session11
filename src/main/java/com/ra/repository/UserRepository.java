package com.ra.repository;

import com.ra.model.User;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

public interface UserRepository {
 User register(User user);

 User login(String username, String password);

 boolean isExistUsername(String username);



}

