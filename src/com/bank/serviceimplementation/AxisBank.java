package com.bank.serviceimplementation;

import java.util.Scanner;

import com.bank.model.Account;
import com.bank.service.RBI;

public class AxisBank implements RBI {

	Account ac = null;
	Scanner sc = new Scanner(System.in);

	public void createAccount() {

		System.out.println(" ^-^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^");
		System.out.println("  Welcome to Account Opening Section ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

		System.out.println();
		ac = new Account();

		System.out.println("Enter Account Number To Register : ");
		int acno = sc.nextInt();
		ac.setAccountNo(acno);

		System.out.println("Enter Your Name : ");
		ac.setName(sc.next() + sc.nextLine());

		System.out.println("Enter Your Address : ");
		ac.setAddress(sc.next());

		System.out.println("Enter Your AadharNo : ");
		ac.setAadharNo(sc.nextLong());

		System.out.println("Enter Your PANNO : ");
		ac.setPanNo(sc.next());

		System.out.println("Enter Your MobileNO : ");
		ac.setMobileNo(sc.nextLong());

		System.out.println("Enter Your Gender : ");
		ac.setGender(sc.next());

		System.out.println("Enter your Account opening Balance : ");
		ac.setBalance(sc.nextDouble());

		System.out.println();
		System.out.println("   Account Has Been Created SuccessFully...!  ");
		System.out.println();
	}

	public void viewAccountDetails() {

		System.out.println();
		System.out.println("Account details as follows :");
		System.out.println();

		System.out.println("Account No :" + ac.getAccountNo());
		System.out.println("Account Holder's Name :" + ac.getName());
		System.out.println("Address : " + ac.getAddress());
		System.out.println("Aadhar No: " + ac.getAadharNo());
		System.out.println("Pancard No : " + ac.getPanNo());
		System.out.println("Mobile No : " + ac.getMobileNo());
		System.out.println("Gender : " + ac.getGender());
		System.out.println("Balance :" + ac.getBalance());
		System.out.println();
		System.out.println("--------------------------------------------");

		System.out.println();
		System.out.println(" Please create Account first , then come back again ");
		System.out.println();

	}

	public void depositMoney() {
		if (ac != null) {
			double avbal = ac.getBalance();
			System.out.println(" Enter Amount to Deposit ");
			int damo = sc.nextInt();

			if (damo >= 100 && damo <= 10000) {
				double newBalance = avbal + damo;

				ac.setBalance(newBalance);
				System.out.println(" Amount has been deposited successfully.. ");
				System.out.println();
			} else {
				System.out.println();
				System.out.println(" Please enter Amount between 100 to 10,000. ");
				System.out.println();
			}
		}

	}

	public void withdrawlMoney() {
		if (ac != null) {
			double aval = ac.getBalance();
			System.out.println(" Enter Amount to withdraw :");
			int wamo = sc.nextInt();

			if (wamo >= 100 && wamo <= 500000) {

				if (wamo <= ac.getBalance() - 500) {
					double newbalance = aval - wamo;

					ac.setBalance(newbalance);
					System.out.println(" Amount has been withdrawn successfully..  ");
					System.out.println();
				} else {
					System.out.println("Insufficient Funds...");
				}
			} else
				System.out.println();
		} else {
			System.out.println(" Insufficent balance. ");
			System.out.println();
			System.out.println(" Please enter amount between 100 to 5,00,000.");
		}
	}

	public void showBalance() {
		if (ac != null) {
			double bal = ac.getBalance();
			System.out.println(" Your current balance is : rupees " + bal);
		} else {
			System.out.println();
			System.out.println(" No account found. Please fill your account number carefully. ");
			System.out.println();
		}

	}

	public void updateDetails() {

		// while switch case

		if (ac != null) {
			System.out.println("Update your details here");
			System.out.println();
			System.out.println(" Enter new name :");
			String newName = sc.next();
			ac.setName(newName);
			System.out.println();

			System.out.println(" Enter new Mobile Number :");
			long newNo = sc.nextLong();
			ac.setMobileNo(newNo);
			System.out.println();

			System.out.println(" Enter new Address :");
			String newAddress = sc.next();
			ac.setAddress(newAddress);
			System.out.println();

			System.out.println(" Details updated succesfully. ");
		} else {
			System.out.println();
			System.out.println(" No account found to update. ");

		}

	}

}
