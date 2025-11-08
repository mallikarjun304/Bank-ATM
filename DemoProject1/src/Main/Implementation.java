package Main;

import java.util.Scanner;

import Controller.BankingController;

public class Implementation {
	public void loginCon() {
		BankingController bc=new BankingController();
		Scanner sc=new Scanner(System.in);
		while(true) {
		System.out.println("Enter 1 for Deposit...");
		System.out.println("Enter 2 for Withdraw...");
		System.out.println("Enter 3 for Balance...");
		System.out.println("_____________________________");
		int n=sc.nextInt();
		switch(n) {
		case 1: {
			bc.Deposit();
			break;
			
		}
		case 2:{
			bc.Withdraw();
			break;
		}
		case 3:{
			bc.Balance();
			break;
		}
		default : {
			return;
		}
		}
	}
		
	}

}
