package com.example.transaction.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AccountDto {
	
	@NotNull
	@Size(max = 100, min=3, message = "Maximum length is 100 characters")

	@Pattern(regexp="^[A-Za-z][A-Za-z0-9]*$")
	private String accountHolderName;

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getAccType() {
		return accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	private double balance;
	
	@NotNull
	@Pattern(regexp="(?i)SAVING|CURRENT", message="Account type must be SAVING or CURREN")
	private String accType;
	
	private String accountId;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}
	
	@Override
	public String toString()
	{
		return "Account{" +
                "accountId='" + accountId + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                ", accType='" + accType + '\'' +
                '}';		
	}
	


}
