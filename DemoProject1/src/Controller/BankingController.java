package Controller;

import java.util.Scanner;

import Main.Implementation;
import Model.BankingModel;
import View.BankingEntity;
import View.TransactionEntity;

public class BankingController implements BankingModel {
	
	
	Implementation i=new Implementation();
	Scanner sc=new Scanner(System.in);

	@Override
	public void Login() {
		// TODO Auto-generated method stub

		System.out.println("Enter the Email...");
		String email=sc.nextLine();
		System.out.println("Enter the Password...");
		String password=sc.nextLine();
		if(be.getEmail().equals(email)&&be.getPassword().equals(password)) {
			System.out.println("Login Successful..");
			System.out.println("============================");
			i.loginCon();
			return;
		}else {
			System.out.println("Enter the Valid Email and Password...");
			System.out.println("============================");
		}
		
		
	}
	BankingEntity be= new BankingEntity();
	@Override
	public void Register() {
		// TODO Auto-generated method stub
		System.out.println("Enter the Username...");
		be.setUsername(sc.nextLine());
		System.out.println("Enter the Email...");
		be.setEmail(sc.nextLine());
		System.out.println("Enter the Password...");
		be.setPassword(sc.nextLine()); 
		System.out.println("Registation Successful...");
		System.out.println("_________________________");
		return;
		
	}
	TransactionEntity te=new TransactionEntity();
	@Override
	public void Deposit() {
		// TODO Auto-generated method stub
		double b=te.getBalance();
		System.out.println("Enter the Deposite Amount...");
		double d=sc.nextDouble();
		double f=b+d;
		te.setBalance(f);
		System.out.println(d+" Deposit Successful ");
		System.out.println("============================");

		
	}

	@Override
	public void Withdraw() {
		// TODO Auto-generated method stub
		double b=te.getBalance();
		System.out.println("Enter the Withdraw Amount...");
		double w=sc.nextDouble();
		double f=b-w;
		te.setBalance(f);
		System.out.println(w+" Withdraw Successful ");
		System.out.println("============================");


		
	}

	@Override
	public void Balance() {
		// TODO Auto-generated method stub
		System.out.println("Your Current Balance is :"+te.getBalance());
		System.out.println("============================");

		
	}
	

}
