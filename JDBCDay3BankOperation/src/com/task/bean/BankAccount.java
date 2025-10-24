package com.task.bean;

public class BankAccount {

	private String account_no;
	private String name;
	private String adhar_no;
	private String bank_name;
	private double balance;
	private String address;
	
	public BankAccount()
	{
		
	}
	
	
	public BankAccount(String account_no, String name, String adhar_no, String bank_name, double balance,
			String address) {
		super();
		this.account_no = account_no;
		this.name = name;
		this.adhar_no = adhar_no;
		this.bank_name = bank_name;
		this.balance = balance;
		this.address = address;
	}
	public String getAccount_no() {
		return account_no;
	}
	public void setAccount_no(String account_no) {
		this.account_no = account_no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAdhar_no() {
		return adhar_no;
	}
	public void setAdhar_no(String adhar_no) {
		this.adhar_no = adhar_no;
	}
	public String getBank_name() {
		return bank_name;
	}
	public void setBank_name(String bank_name) {
		this.bank_name = bank_name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "BankAccount [account_no=" + account_no + ", name=" + name + ", adhar_no=" + adhar_no + ", bank_name="
				+ bank_name + ", balance=" + balance + ", address=" + address + "]";
	}
	
	
}
