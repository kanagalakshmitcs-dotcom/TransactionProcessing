package com.example.transaction.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.Check;
import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;

@Entity
@Check(constraints = "txn_type IN ('D', 'W')")

public class Transaction {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long txnId;
	@Column(name="account_id",nullable=false,length=32)
	private String accountId;
	@Column(name="txn_amount",nullable=false)
	@Min(1)
	private double txnAmount;
	@Column(name="txn_type",nullable=false,length=1)
	private String txnType;
	@CreatedDate
	@Column(name = "txn_time", nullable = false, updatable = false)
	private LocalDateTime txnTime;
	@Column(name="txn_status",nullable=false)
	private String status;
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Column(name="remarks",nullable=true)
	private String remarks;
	
	
	public Long getTxnId() {
		return txnId;
	}

	public void setTxnId(Long tnxId) {
		this.txnId = tnxId;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public double getTxnAmount() {
		return txnAmount;
	}

	public void setTxnAmount(double txnAmount) {
		this.txnAmount = txnAmount;
	}

	public String getTxnType() {
		return txnType;
	}

	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}

	public LocalDateTime getTxnTime() {
		return txnTime;
	}

	public void setTxnTime(LocalDateTime txnTime) {
		this.txnTime = txnTime;
	}

}
