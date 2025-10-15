package com.example.transaction.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.util.UserValidationUtil;
import com.example.transaction.model.Account;
import com.example.transaction.model.AccountDto;
import com.example.transaction.service.AccountService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/account")
@Validated
public class AccountController {
	
	@Autowired
	private AccountService accService;
	
	@Autowired
	private UserValidationUtil userValidationUtil;
	
	@PostMapping
	public String create(@Valid @RequestBody AccountDto acct)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ACCT_MANAGER"));
		AccountDto created = accService.create(acct);
		if(created != null && created.getAccountId() != null && created.getAccountId().length() > 0)
		{
			return ("Account created successfully for the details:" + created.toString());
		}
		else
			return "Error in account creation";
	}
	
	@GetMapping
	public List<Account> getAll()
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ACCT_MANAGER"));
		return accService.getAll();		
	}
	
	@GetMapping("/filter")
	public List<Account> fetchByTxnType(@RequestParam(name="type", required=true) 
	                       @Pattern(regexp="(?i)SAVINGS|CURRENT") String txnType)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ACCT_MANAGER"));
		return accService.fetchByAccType(txnType);
	}
	
	@GetMapping("/{accId}")
	public Account getById(@PathVariable(name="accId",required=true) @Pattern(regexp="^ACC[0-9]{1,6}$") String accId)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ACCT_MANAGER","ROLE_USER"));
		return accService.getById(accId);
	}
	

}
