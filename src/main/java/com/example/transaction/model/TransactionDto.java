package com.example.transaction.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class TransactionDto {
	
	@NotNull
	 private String accountId;
	@NotNull 
	@Min(value=1,message="Transaction amount should be greated than Zero")
	 private double amount;
	@NotNull
	@Pattern(regexp="D|W",message="Transaction type must be D or W")
	 private String txnType; // DEPOSIT, WITHDRAWAL
	
	private String result;
	
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public int getRecId() {
		return recId;
	}
	public void setRecId(int recId) {
		this.recId = recId;
	}

	private int recId;
	 
	 public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	 public String getAccountId() {
			return accountId;
		}
		public void setAccountId(String accountId) {
			this.accountId = accountId;
		}
	
	 public double getAmount() {
		 return amount;
	 }
	 public void setAmount(double amount) {
		 this.amount = amount;
	 }
	 
	 
	 
	 @Override
	 public String toString()
	 {
		return ("RecId:" + recId+" AccountId:"+accountId+" Txn Amount:"+amount+" Txn Type:"+txnType +" Status:"+result);
		 
	 }
	
}
