package com.taashee.training.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.taashee.training.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{
	 @Query("SELECT u FROM User u JOIN FETCH u.roles WHERE u.username = :username")
	 Optional<User> findByUsername(String username);
}
