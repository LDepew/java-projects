package ui;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

//import business.User;
//import java.io.Console;
//import db.DAO;
public class LunarBankConsoleApp {
	//private static DAO<User> userDAO = new UserDB();

	public static void main(String[] args) throws FileNotFoundException, IOException {
		System.out.println("Welcome to the Lunar Bank Console App!");
		
		
		ArrayList<String> userData = new ArrayList<String>();
		
		String line = null;
	    try {
	        BufferedReader reader = new BufferedReader(new FileReader("src/ui/users.txt"));
	        while((line = reader.readLine()) != null){
	        	  userData.add(line);
	        	}
	        reader.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    
	    ArrayList<String> userBalance = new ArrayList<String>();
		
		String line2 = null;
	    try {
	        BufferedReader reader2 = new BufferedReader(new FileReader("src/ui/balances.txt"));
	        while((line2 = reader2.readLine()) != null){
	        	  userBalance.add(line2);
	        	}
	        reader2.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    
	    for (int i = 0; i < userData.size(); i++) {
	    	System.out.println(userData.get(i));
	    }
	    
	    for (int i = 0; i < userBalance.size(); i++) {
	    	System.out.println(userBalance.get(i));
	    }
		
		Scanner sc =  new Scanner(System.in);
		int command = 0;
		int account;
		boolean found = false;
		
			System.out.println();
			System.out.println("1.\tSelect account: ");
			System.out.println("2.\tAdd account: ");
			System.out.println("3.\tDelete account: ");
			System.out.println();
			
			System.out.print("Enter Selection: ");
			account = sc.nextInt();
			
			double balance = 0;
			String balanceStr = "";
			String name = "";
			
			if (account == 1) {
				System.out.println();
				System.out.print("Enter account name: ");
				name = sc.next();
				for (int i = 0; i < userData.size(); i++) {
					if (name.equals(userData.get(i).toString())) {
					System.out.println("match!");
					balanceStr = userBalance.get(i);
					balance = Double.parseDouble(balanceStr);
					
					found = true;
					break;
					}
				}
				if (!found) {
					System.out.println();
					System.out.println("User not found!");
				}
				}
			else if (account == 2) {
				System.out.println("Add Account Working");
				System.out.print("Enter name: ");
				//String addName = sc.next();
				name = sc.next();
				
				found = false;
				for (int i = 0; i < userData.size(); i++) {
					if (name.equals(userData.get(i).toString())) {
						found = true;
						break;
					}
				}
				
				if (found) {
					System.out.println();
					System.out.println("User already exists!");
				}
				else {
				userData.add(name);
				userBalance.add("0.0");
				System.out.println();
				System.out.println("Welcome " + name + "!");
				}
			}
			else if (account == 3) {
				System.out.println("Delete account Working");
				System.out.print("Enter name: ");
				//String delName = sc.next();
				name = sc.next();
				
				found = false;
				for (int i = 0; i < userData.size(); i++) {
					if (userData.get(i).equals(name)) {
						userData.remove(i);
						userBalance.remove(i);
						found = true;
						System.out.println();
						System.out.println("Account Removed Successfully!");
						break;
					}
				}				
				if (!found) {
					System.out.println();
					System.out.println("You have no account!");
				}
			}
			
		while (!(command == 5)) {
			
			System.out.println();
			System.out.println("MENU:");
			System.out.println("====================");
			System.out.println("1:\tCheck Balance");
			System.out.println("2:\tDeposit Money");
			System.out.println("3:\tWithdraw Money");
			System.out.println("4:\tLoan Calculator");
			System.out.println("5:\tLogout");
			System.out.println();
			
			System.out.print("Select an option: ");
			command = sc.nextInt();
			
			switch(command) {
			case 1:
				System.out.println("Amount is " + balance);
				System.out.println();
				try {
					TimeUnit.SECONDS.sleep(2);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 2:
				System.out.print("Enter amount of deposit: ");
				double deposit = sc.nextDouble();
				System.out.println(deposit + " has been added to your account");
				balance = balance + deposit;
				System.out.println(balance + " is your new balance");
				System.out.println();
				try {
					TimeUnit.SECONDS.sleep(2);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 3:
				System.out.print("Enter amount to withdraw: ");
				double withdraw = sc.nextDouble();
				System.out.println(withdraw + " has been removed from your account");
				balance = balance - withdraw;
				System.out.println(balance + " is your new balance");
				System.out.println();
				try {
					TimeUnit.SECONDS.sleep(2);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 4:
				double LoanAmt;
				double LoanTerm;
				int CreditScore;
				double LoanInterest = 0;
				System.out.print("Enter amount of loan: ");
				LoanAmt = sc.nextDouble();
				System.out.print("Enter Loan Term: ");
				LoanTerm = sc.nextDouble();
				System.out.print("Enter Credit Score: ");
				CreditScore = sc.nextInt();
				
				if (CreditScore >= 800) {
					LoanInterest = LoanAmt * .1555;
					System.out.println();
					System.out.println("Your loan will be: $" + LoanAmt);
					System.out.println("Your loan term will be: " + LoanTerm + " years");
					System.out.println("The interest on your loan will be: $" + LoanInterest);
					System.out.println();
				}
				else if (CreditScore >= 740) {
					LoanInterest = LoanAmt * .1787;
					System.out.println();
					System.out.println("Your loan will be: $" + LoanAmt);
					System.out.println("Your loan term will be: " + LoanTerm + " years");
					System.out.println("The interest on your loan will be: $" + LoanInterest);
					System.out.println();
				}
				else if (CreditScore >= 670) {
					LoanInterest = LoanAmt * .2026;
					System.out.println();
					System.out.println("Your loan will be: $" + LoanAmt);
					System.out.println("Your loan term will be: " + LoanTerm + " years");
					System.out.println("The interest on your loan will be: $" + LoanInterest);
					System.out.println();
				}
				else if (CreditScore >= 580) {
					LoanInterest = LoanAmt * .2729;
					System.out.println();
					System.out.println("Your loan will be: $" + LoanAmt);
					System.out.println("Your loan term will be: " + LoanTerm + " years");
					System.out.println("The interest on your loan will be: $" + LoanInterest);
					System.out.println();
				}
				else {
					LoanInterest = LoanAmt * .3018;
					System.out.println();
					System.out.println("Your loan will be: $" + LoanAmt);
					System.out.println("Your loan term will be: " + LoanTerm + " years");
					System.out.println("The interest on your loan will be: $" + LoanInterest);
					System.out.println();
				}
				try {
					TimeUnit.SECONDS.sleep(2);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;	
			}
		}

		sc.close();
		
		for (int i = 0; i < userData.size(); i++) {
		//if (account.equals(userData.get(i))) {
		if (name.equals(userData.get(i).toString())) {
			//System.out.println("bala$%" + balance);
		balanceStr = String.valueOf(balance);
			//balanceStr = String.format("%.2f", balance);
		userBalance.set(i, balanceStr);
		}
	}
		
		//System.out.println("idk" + balanceStr);
		
		try (PrintWriter out = new PrintWriter("src/ui/users.txt")) {
			for (int i = 0; i < userData.size(); i++) {
				out.println(userData.get(i));
				//System.out.println(userData.get(i));
			}
			out.flush();
			out.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		try (PrintWriter out2 = new PrintWriter("src/ui/balances.txt")) {
			for (int i = 0; i < userBalance.size(); i++) {
				out2.println(userBalance.get(i));
				//System.out.println(userBalance.get(i));
			}
			out2.flush();
			out2.close();
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("Bye!");
	}
	}
