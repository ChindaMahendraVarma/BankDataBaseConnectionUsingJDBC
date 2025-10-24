package com.task.service;

import com.task.bean.BankAccount;

public interface IBankService {
	
	public int addCustomer(BankAccount b);
	public void fetchCustDetails(String account_no);
	public int deleteCustomer(String account_no);
	public int DepositAmount(String account_no,double amount);
	public int WithdrawAmount(String account_no,double amount);
	public void ViewBalance(String account_no);
	
}
