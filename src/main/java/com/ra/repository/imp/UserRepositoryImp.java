package com.ra.repository.imp;

import com.ra.model.User;
import com.ra.repository.UserRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class UserRepositoryImp implements UserRepository {
    @PersistenceContext
    private EntityManager entityManager;

@Transactional
    @Override
    public User register(User user) {
        try{
            entityManager.persist(user);
            return  user;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public User login(String username, String password) {
try{
    return entityManager.createQuery("from User u where u.userName=:userName AND u.passWord=: passWord",User.class)
            .setParameter("userName",username)
            .setParameter("passWord",password)
            .getSingleResult();
}catch (Exception e){
    e.printStackTrace();
}
return null;
    }

    @Override
    public boolean isExistUsername(String username) {
        List<User> userList = entityManager.createQuery("from User where userName=: userName",User.class)
                .setParameter("userName",username)
                .getResultList();
        return userList.isEmpty();
    }
}
