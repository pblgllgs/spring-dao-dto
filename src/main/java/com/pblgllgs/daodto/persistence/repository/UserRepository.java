package com.pblgllgs.daodto.persistence.repository;

import com.pblgllgs.daodto.persistence.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User,Long> {
}
