package com.example.transaction.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.Callable;

import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import com.example.transaction.model.Account;
import com.example.transaction.model.Transaction;
import com.example.transaction.model.TransactionDto;
import com.example.transaction.repository.AccountRepository;
import com.example.transaction.repository.TransactionRepository;

import ch.qos.logback.classic.Logger;
import jakarta.validation.Valid;

public class TransactionTask implements Callable<TransactionDto>{

	private static Logger LOGGER = (Logger) LoggerFactory.getLogger(TransactionTask.class);

	private final TransactionRepository txnRepository;

	private final AccountRepository accRepo;

	private final TransactionDto currTxn;
	private int threadId;

	public TransactionTask(TransactionDto inpTxn,int threadId,TransactionRepository txnRepository,AccountRepository accRepo)

	{
		this.currTxn=inpTxn;
		this.threadId=threadId;
		this.txnRepository=txnRepository;
		this.accRepo=accRepo;

		LOGGER.info("Thread Id:"+threadId+" Initiated for the Transaction details:"+currTxn.toString());

	}

	@SuppressWarnings("null")
	@Override
	@Transactional
	public TransactionDto call() throws Exception {
		
		TransactionDto res = new TransactionDto();
		Transaction auditTxn=new Transaction();

		try
		{
			res.setRecId(currTxn.getRecId());
			res.setAccountId(currTxn.getAccountId());
			res.setAmount(currTxn.getAmount());
			res.setTxnType(currTxn.getTxnType());
			
			auditTxn.setAccountId(currTxn.getAccountId());
			auditTxn.setTxnType(currTxn.getTxnType());
			auditTxn.setTxnAmount(currTxn.getAmount());
			auditTxn.setTxnTime(LocalDateTime.now());
						
			Account acct=checkIfAccExist(currTxn.getAccountId());
			
			if( acct == null)
			{
				res.setResult("Account does not exist");
				auditTxn.setStatus("Failed");
				auditTxn.setRemarks("Account does not exist");
				txnRepository.save(auditTxn);
				return res;
			}
			
			String validationSts = validateBal(currTxn,acct.getBalance(),threadId);

			if("Success".equals(validationSts))
			{
				LOGGER.info("Thread Id:" + threadId + " " + acct.toString());
				auditTxn.setStatus("Success");
				double updatedAmt = (currTxn.getTxnType().equals("D")) ? (acct.getBalance() + currTxn.getAmount())
				: (acct.getBalance() - currTxn.getAmount());
				acct.setBalance(updatedAmt);
				accRepo.save(acct);
				txnRepository.save(auditTxn);

			}
			else
			{
				auditTxn.setStatus("Failed");
				auditTxn.setRemarks(validationSts);
				txnRepository.save(auditTxn);
			}
			res.setResult(validationSts);
		}
		catch(Exception e)
		{
			LOGGER.error("Thread Id:" + threadId + " Exception:" + e.getMessage());
		}
		return res;
	}

	public String validateBal(@Valid TransactionDto t1,double currBalance,int threadId)
	{
		String status = "Success";
	
		if(t1.getTxnType().equals("W") && !(currBalance> t1.getAmount()))
		{
			status= "Insufficient Balance for Withdrawl";
		}				
		LOGGER.info("Thread Id:" + threadId + " AccountId:" + t1.getAccountId() + " " + status);
		
		return status;
	}

	public Account checkIfAccExist(String accid)
	{
		Account a1 = null;
		Optional<Account> res=accRepo.findById(accid);
		if(res.isPresent())
		{
			a1=res.get();
			return a1;
		}
			
		return a1;		
	}

	public void updateAccountBalance(Account acc,String txnType,double amount)
	{
		if("D".equals(txnType))
			acc.setBalance(acc.getBalance()+amount);
		else if ("W".equals(txnType))
			acc.setBalance(acc.getBalance()-amount);
	}
}
