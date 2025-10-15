package com.example.transaction.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.auth.util.UserValidationUtil;
import com.example.transaction.model.Transaction;
import com.example.transaction.model.TransactionDto;
import com.example.transaction.service.TransactionCSVProcessor;
import com.example.transaction.service.TransactionService;

import ch.qos.logback.classic.Logger;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/transaction")
@Validated
public class TransctionController {
	
	private Logger LOGGER =(Logger)LoggerFactory.getLogger(TransctionController.class);

	@Autowired
	private TransactionCSVProcessor txnUploadService;
	
	@Autowired
	private TransactionService txnService;
	
	@Autowired
	private UserValidationUtil userValidationUtil;

	@PostMapping(value="/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public List<TransactionDto> upload(@RequestPart MultipartFile file)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_TXN_MANAGER"));
		List<TransactionDto> txns = txnUploadService.processBulkTransactions(file);
		return txns;

	}

	@GetMapping("/between")
	public ResponseEntity<List<Transaction>> fetchTransactionsBetween(
			@RequestParam("start") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDt,
	@RequestParam("end") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDt)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_TXN_MANAGER","ROLE_USER"));
		List<Transaction> txns = txnService.fetchTRansactionsBetween(startDt,endDt);
		return  ResponseEntity.ok(txns);

	}
	
	@GetMapping("/{accId}/between")
	public List<Transaction> fetchTransactionForAccId(@PathVariable  @Pattern(regexp="^ACC[0-9]{1,6}$") String accId,
			@RequestParam("start") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate startDt,
			@RequestParam("end") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate endDt)
	{
		LOGGER.info("Inside fetchTransactionForAccId ");
		userValidationUtil.validateRole(Arrays.asList("ROLE_TXN_MANAGER","ROLE_USER"));
		return txnService.fetchTRansactionsBetweenForAccId(accId, startDt, endDt);
		
	}
	
	@GetMapping("/all")
	public Page<Transaction> fetchAll(Pageable pa)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_TXN_MANAGER","ROLE_USER"));
		return txnService.fetchAll(pa);
	}

}
