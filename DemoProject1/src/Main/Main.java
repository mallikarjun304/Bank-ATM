package Main;

import java.util.Scanner;

import Controller.BankingController;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		BankingController bc=new BankingController();
		while(true) {
			System.out.println("======= WELCOME TO ATM======");
			System.out.println("Enter 1 for Register...");
			System.out.println("Enter 2 for Login...");
			System.out.println("____________________________");
			int n=sc.nextInt();
			switch(n) {
			case 1:{
				bc.Register();
				break;
			}
			case 2:{
				bc.Login();
			}
			
			}
		}
	}

}
