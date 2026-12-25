package com.iobank.IOBANK.repositories;

import com.iobank.IOBANK.entities.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<CardEntity, Long> {

    Optional<CardEntity> findByCardNumber(String cardNumber);

    Optional<CardEntity> findByOwnerId(String ownerId);
}
