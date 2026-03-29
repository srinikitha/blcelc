package com.blcelc;

public class BankAccount {
private long accountNumber;
private String accountHolderName;
private double balance;
//getters
public long getAccountNumber() {
	return accountNumber;
}
public String getAccountHolderName() {
	return accountHolderName;
}
public double getBalance() {
	return balance;
}
//setters
public void setAccountNumber(long AccountNumber) {
	accountNumber=AccountNumber;
}
public void setAccountHolderName(String AccountHolderName) {
	accountHolderName=AccountHolderName;
}
public void setBalance(double Balance) {
	balance=Balance;
}
public void getData() {
	System.out.println(accountNumber);
	System.out.println(accountHolderName);
	System.out.println(balance);
}
}
