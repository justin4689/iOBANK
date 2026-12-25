package com.iobank.IOBANK.repositories;

import com.iobank.IOBANK.entities.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, String> {

    Optional<AccountEntity> findByAccountNumber(String accountNumber);

    List<AccountEntity> findByOwnerId(String ownerId);

    boolean existsByAccountNumber(String accountNumber);
}
