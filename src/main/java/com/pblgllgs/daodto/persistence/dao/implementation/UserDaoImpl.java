package com.pblgllgs.daodto.persistence.dao.implementation;
/*
 *
 * @author pblgl
 * Created on 06-05-2024
 *
 */

import com.pblgllgs.daodto.persistence.dao.interfaces.IUserDAO;
import com.pblgllgs.daodto.persistence.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class UserDaoImpl implements IUserDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsers() {
        return this.em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findUserById(long id) {
        return Optional.ofNullable(this.em.find(User.class, id));
    }

    @Override
    @Transactional
    public void saveUser(User user) {
        this.em.persist(user);
        this.em.flush();
    }

    @Override
    @Transactional
    public void updateUser(User user) {
        this.em.merge(user);
    }

    @Override
    @Transactional
    public void deleteUser(User user) {
    this.em.remove(user);
    }
}
