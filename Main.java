package Bank;

import java.util.*;
public class Main {
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		BankService bank = new BankService();
		
		while(true)
		{
			 System.out.println("\n1.Create 2.Deposit 3.Withdraw 4.Balance 5.Transfer 6.Search 7.Display 8.Exit");
			 
			 int choice = sc.nextInt();
			 
			 if(choice ==1)
			 {
				 System.out.println("Enter AccNo Name Balance Type Email:");
				 int accNo = sc.nextInt();
				 sc.nextLine();
				 String name = sc.nextLine();
				 double bal = sc.nextDouble();
				 String type = sc.next();
	             String email = sc.next();
	             
	             bank.createAccount(accNo, name, bal, type, email);
			 }
			   else if (choice == 6) {
	                System.out.println("Enter AccNo:");
	                Customer c = bank.searchCustomer(sc.nextInt());

	                if (c != null) {
	                    System.out.println("Customer Found: " + c.getName());
	                } else {
	                    System.out.println("Customer Not Found");
	                }
	            }
			 

	            else if (choice == 7) {
	                bank.displayAll();
	            }	
			 
		}
	}

}
