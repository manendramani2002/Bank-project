package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.example.demo.model.Account;

import jakarta.persistence.LockModeType;

public interface AccountRepository extends JpaRepository<Account,Long>{
	
	
	
//	Optional<Account> findByUserId(Long userId);
//	
//	Optional<Account> findByAccNum(Long accum);
	
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Account> findByUserId(Long userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Account> findByAccNum(Long accNum);

}
