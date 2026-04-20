package com.praktikumdb.Praktikum7.repository;

import com.praktikumdb.Praktikum7.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
}
