package com.example.transaction.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.transaction.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
	
	@Query(value="select * from  transaction t where t.txn_time between :start and :end",nativeQuery=true)
	List<Transaction> findTransactionsBetween(@Param("start") LocalDateTime start ,@Param("end") LocalDateTime end);
	
	@Query(value="select * from  transaction t where (Date(t.txn_time) between Date(:start) and Date(:end) ) and account_id=:accId",nativeQuery=true)
	List<Transaction> findTransactionsBetweenForAccId(@Param("start") LocalDate start,
			              @Param("end") LocalDate end,@Param("accId") String accId);

}
