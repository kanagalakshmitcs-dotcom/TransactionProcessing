package com.example.transaction.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.transaction.exception.ResourceNotFoundException;
import com.example.transaction.model.Account;
import com.example.transaction.model.AccountDto;
import com.example.transaction.repository.AccountRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AccountService {

	@Autowired
	private  AccountRepository acctRepo;

	@Autowired
	private  ObjectMapper objectMapper;

	public AccountDto create(AccountDto acctDto)
	{
		
        String accId=generateAccountId();
		Account acctEnt=objectMapper.convertValue(acctDto, Account.class);
		acctEnt.setAccountId(accId);
		acctEnt = acctRepo.save(acctEnt);

		acctDto.setAccountId(acctEnt.getAccountId());
		return acctDto;
	}
	
	public List<Account> getAll()
	{
		return acctRepo.findAll();
	}
	
	public synchronized String generateAccountId()
	{
		String maxId = acctRepo.findMaxAccountId();
		if(maxId == null || maxId.isBlank())
			maxId="ACC1001";
		else
		{
			int id=Integer.valueOf(maxId.substring(3));
			id=id+1;
			maxId="ACC"+String.valueOf(id);			
		}
		
		return maxId;
	}

	
    public List<Account> fetchByAccType(String accType)
    {
    	return acctRepo.fetchByAccType(accType.toUpperCase());	    	
    }
    
    public Account getById(String accId)
    {
    	Account acct=acctRepo.findById(accId)
    			                       .orElseThrow(()->new ResourceNotFoundException("Resource Not Found with Account ID:"+accId));
    	
    	return acct;
    }

}
