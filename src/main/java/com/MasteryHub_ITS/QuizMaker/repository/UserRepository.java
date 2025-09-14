package com.MasteryHub_ITS.QuizMaker.repository;

import com.MasteryHub_ITS.QuizMaker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User , Long> {
    Optional<User> findByEmail(String email);
}
