package com.example.demo.Repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Transfer;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    List<Transfer> findByUserId(Long userId);

    Optional<Transfer> findByReference(String reference);
}