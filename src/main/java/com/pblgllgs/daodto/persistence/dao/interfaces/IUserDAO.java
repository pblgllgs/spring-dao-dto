package com.pblgllgs.daodto.persistence.dao.interfaces;
/*
 *
 * @author pblgl
 * Created on 06-05-2024
 *
 */

import com.pblgllgs.daodto.persistence.entity.User;

import java.util.List;
import java.util.Optional;

public interface IUserDAO {
    List<User> getUsers();
    Optional<User> findUserById(long id);
    void saveUser(User user);
    void updateUser(User user);
    void deleteUser(User user);
}
