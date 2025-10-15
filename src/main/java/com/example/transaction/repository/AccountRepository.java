package com.example.transaction.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.transaction.model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account,String> {
	
	@Query(value="SELECT MAX(a.accountId) FROM Account a")
    String findMaxAccountId();
	
	@Query(value="SELECT a from Account a where upper(a.accType)=:type")
	List<Account> fetchByAccType(@Param("type") String type);

}
