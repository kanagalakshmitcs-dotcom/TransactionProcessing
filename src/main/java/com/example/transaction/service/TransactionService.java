package com.example.transaction.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.transaction.model.Transaction;
import com.example.transaction.repository.TransactionRepository;

@Service
public class TransactionService {
	
	//private Logger LOGGER = (Logger) LoggerFactory.getLogger(TransactionService.class);
	
	@Autowired
	private TransactionRepository txnRepo;

	
	public List<Transaction> fetchTRansactionsBetween(LocalDateTime start,LocalDateTime end)
	{
		
		return txnRepo.findTransactionsBetween(start,end);

	}
	
	public List<Transaction> fetchTRansactionsBetweenForAccId(String accId,LocalDate start,LocalDate end)
	{
			
		if(start.isAfter(end))
		{
			throw new IllegalArgumentException("End Date should be greater than Start Date");
		}
		
		return txnRepo.findTransactionsBetweenForAccId(start,end,accId);

	}
	
	public Page<Transaction> fetchAll(Pageable pageable)
	{
		return txnRepo.findAll(PageRequest.of(0,10,Sort.by("txnId").descending()));
	}
	


}
