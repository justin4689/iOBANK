package com.iobank.IOBANK.repositories;

import com.iobank.IOBANK.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

    Optional<UserEntity> findByUserName(String userName);

    boolean existsByUserName(String userName);
}
