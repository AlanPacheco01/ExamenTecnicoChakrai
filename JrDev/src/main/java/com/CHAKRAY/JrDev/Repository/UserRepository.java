package com.CHAKRAY.JrDev.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.CHAKRAY.JrDev.Model.User;

@org.springframework.stereotype.Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional <User> findByName(String name);
	Optional <User>findByEmail(String email);
	Optional<User> findById(Long id);
	boolean existsByName(String name);
    boolean existsByEmail(String email);
}
