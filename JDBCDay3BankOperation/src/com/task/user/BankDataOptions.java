package com.task.user;

import java.util.Scanner;

import com.task.bean.BankAccount;
import com.task.service.BankService;

public class BankDataOptions {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		BankAccount bank = new BankAccount();
		BankService service = new BankService();
		
		while(true)
		{
			System.out.println("\u001B[31m"+"Press 1 for ADD BankAccount");
			System.out.println("\u001B[32m"+"Press 2 for Fetch Customer Details");
			System.out.println("\u001B[33m"+"Press 3 for Delete Customer");
			System.out.println("\u001B[34m"+"Press 4 for Deposit Amount");
			System.out.println("\u001B[35m"+"Press 5 for Withdraw Amount");
			System.out.println("\u001B[36m"+"Press 6 for View Balance");
			System.out.println("\u001B[31m"+"Press 7 for Exit");
			
			int choice = sc.nextInt();
			
			
			switch(choice)
			{
			case 1:
				System.out.println("Enter Account Number: ");
				String accno = sc.next();
				System.out.println("Enter Account Holder name: ");
				String name = sc.next();
				System.out.println("Enter Aadhaar of the Account Holder:");
				String aadhar = sc.next();
				System.out.println("Enter Bank Name: ");
				String bankName = sc.next();
				System.out.println("Enter balance: ");
				double balance = sc.nextDouble();
				System.out.println("Enter Address: ");
				String address = sc.next();
				
				bank = new BankAccount(accno, bankName, aadhar, name, balance, address);
				int res = service.addCustomer(bank);
				if(res>=1)
					System.out.println("One row Added");
				else
					System.out.println("Not Added");
				
				break;
				
			case 2:
				System.out.println("Enter Account number to fectch Customer details: ");
				String num = sc.next();
				service.fetchCustDetails(num);
				break;
				

			case 3:
				System.out.println("Enter Acc num to delete the Customer");
				String acc_no = sc.next();
				int deleteresult = service.deleteCustomer(acc_no);
				if(deleteresult>=1)
					System.out.println("Delete Successfully....");
				else
					System.out.println("Not Deleted...");
				
				break;
				
			case 4:
				System.out.println("Enter Account num to deposit");
				String accnum = sc.next();
				System.out.println("Enter amount to deposit");
				double amount = sc.nextDouble();
				
				int DepositResult = service.DepositAmount(accnum, amount);
				if(DepositResult>=1)
					System.out.println("Money Deposit Successfully...");
				else
					System.out.println("Money is not Deposited.....");
				
				break;
			case 5:
				
				System.out.println("Enter Account num to deposit");
				String accnumber = sc.next();
				System.out.println("Enter amount to deposit");
				double withdrawamount = sc.nextDouble();
				
				int WithdrawResult = service.WithdrawAmount(accnumber, withdrawamount);
				if(WithdrawResult>=1)
					System.out.println("Money Withdraw Successfully...");
				else
					System.out.println("Money is not Withdraw.....");
				
				break;
				
			case 6:
				
				System.out.println("Enter Account Number to Check Balance: ");
				String acno = sc.next();
				service.ViewBalance(acno);
				break;
				
			case 7:
				
				System.out.println("Thanks VISIT AGAIN..........");
				System.exit(0);
				
			default:
				
				System.out.println("Invalid Input");
				System.exit(0);
				break;

			}
			
		}
		
		
	}

}
