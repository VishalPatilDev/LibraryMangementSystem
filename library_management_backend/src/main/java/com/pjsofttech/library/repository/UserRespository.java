package com.pjsofttech.library.repository;

import com.pjsofttech.library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRespository  extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);

}
