package com.task.service;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.task.bean.BankAccount;
import com.task.connection.ConnectionProvider;

public class BankService implements IBankService {

	@Override
	public int addCustomer(BankAccount b) {
		String InsertQuery = "INSERT INTO BANKACCOUNT VALUES(?,?,?,?,?,?)";
		Connection con = ConnectionProvider.getConnection(); 
		int Result = 0;
		
		try {
			PreparedStatement pstmt = con.prepareStatement(InsertQuery);
			
			pstmt.setString(1, b.getAccount_no());
			pstmt.setString(2, b.getName());
			pstmt.setString(3, b.getAdhar_no());
			pstmt.setString(4, b.getBank_name());
			pstmt.setDouble(5, b.getBalance()); 
			pstmt.setString(6, b.getAddress());
			
			Result = pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return Result;
	}

	@Override
	public void fetchCustDetails(String num) {
		String SelectQuery = "SELECT *  FROM BANKACCOUNT WHERE ACCOUNT_NO = ?";
		Connection con = ConnectionProvider.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(SelectQuery);
			pstmt.setString(1, num);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next())
			{
				System.out.println("account_no: "+rs.getString(1));
				System.out.println("name: "+rs.getString(2));
				System.out.println("adhar_no: "+rs.getString(3));
				System.out.println("bank: "+rs.getString(4));
				System.out.println("Balance: "+rs.getDouble(5));
				System.out.println("Address: "+rs.getString(6));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public int deleteCustomer(String accno) {
		String deleteQuery = "DELETE FROM BANKACCOUNT WHERE  ACCOUNT_NO = ?";
		Connection con = ConnectionProvider.getConnection();
		int res =0;
		try {
		PreparedStatement pstmt = con.prepareStatement(deleteQuery);
		
		pstmt.setString(1, accno);
		 res = pstmt.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int DepositAmount(String account_no, double amount) {
		String DepositQuery = "UPDATE BANKACCOUNT SET BALANCE=BALANCE+? WHERE ACCOUNT_NO=? ";
		Connection con = ConnectionProvider.getConnection();
		int DepositResult = 0;
		
		try {
			PreparedStatement pstmt = con.prepareStatement(DepositQuery);
			
			pstmt.setDouble(1, amount);
			pstmt.setString(2, account_no);
			DepositResult = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return DepositResult;
	}

	@Override
	public int WithdrawAmount(String account_no, double amount) {
		String WithdrawQuery = "UPDATE BANKACCOUNT SET BALANCE=BALANCE-? WHERE ACCOUNT_NO=? ";
		Connection con = ConnectionProvider.getConnection();
		int WithdrawResult = 0;
		
		try {
			PreparedStatement pstmt = con.prepareStatement(WithdrawQuery);
			
			pstmt.setDouble(1, amount);
			pstmt.setString(2, account_no);
			WithdrawResult = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return WithdrawResult;
	}

	@Override
	public void ViewBalance(String account_no) {
		String CheckBalanceQuery = "SELECT ACCOUNT_NO, NAME,BALANCE FROM BANKACCOUNT WHERE ACCOUNT_NO=?";
		Connection con = ConnectionProvider.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(CheckBalanceQuery);
			
			pstmt.setString(1, account_no);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next())
			{
				System.out.println("Account Number: "+rs.getString(1));
				System.out.println("Name: "+rs.getString(2));
				System.out.println("Balance: "+rs.getDouble(3));
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
	}

}
