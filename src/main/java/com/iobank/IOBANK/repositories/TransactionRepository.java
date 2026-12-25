package com.iobank.IOBANK.repositories;

import com.iobank.IOBANK.entities.TransactionEntity;
import com.iobank.IOBANK.enums.Status;
import com.iobank.IOBANK.enums.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, String> {

    List<TransactionEntity> findByOwnerId(String ownerId);

    List<TransactionEntity> findByAccountId(String accountId);

    List<TransactionEntity> findByStatus(Status status);

    List<TransactionEntity> findByType(Type type);
}
