package com.bank.app;

import java.util.Scanner;

import com.bank.service.RBI;
import com.bank.serviceimplementation.AxisBank;

public class BankApp {

	static {
		System.out.println("Wel-Come to the Axis Bank...!!");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		RBI r = new AxisBank();

		while (true) {

			System.out.println("Enter 1 to Create Account : ");
			System.out.println("Enter 2 to View Account : ");
			System.out.println("Enter 3 to Deposite Money : ");
			System.out.println("Enter 4 to Withdrawl Money : ");
			System.out.println("Enter 5 to Show Balance : ");
			System.out.println("Enter 6 to Update Details : ");
			System.out.println("Enter 7 For Exit");

			int ch = sc.nextInt();

			switch (ch) {
			case 1:
				r.createAccount();
				break;
			case 2:
				r.viewAccountDetails();
				break;
			case 3:
				r.depositMoney();
				break;
			case 4:
				r.withdrawlMoney();
				break;
			case 5:
				r.showBalance();
				break;
			case 6:
				r.updateDetails();
				break;
			case 7:
				System.out.println("Thanks For Visting Us...");
				System.exit(0);
				break;

			default:
				System.out.println("Wrong Choice");
				break;
			}
		}

	}

}
