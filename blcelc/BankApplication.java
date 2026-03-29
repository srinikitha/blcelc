package com.blcelc;

public class BankApplication {

	public static void main(String[] args) {
		BankAccount obj=new BankAccount();
		obj.setAccountNumber(23456);
		obj.setAccountHolderName("nikitha");
		obj.setBalance(1000);
		System.out.println(obj.getAccountNumber());
		System.out.println(obj.getAccountHolderName());
		System.out.println(obj.getBalance());
		

	}

}
