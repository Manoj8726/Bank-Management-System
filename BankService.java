package Bank;

import java.util.*;

public class BankService {
	
	private ArrayList<Customer> customers = new ArrayList<>();
	
	public void createAccount(int accNo,String name, double balance, String type, String email)
	{
		Customer c = new Customer(accNo,name,balance,type,email);
		
		customers.add(c);
		System.out.println("Account created successfully");
	}
	
	  public Customer searchCustomer(int accNo) {
	        for (Customer c : customers) {
	            if (c.getAccountNumber() == accNo) {
	                return c;
	            }
	        }
	        return null;
	    }
	  
	  public void displayAll() {
	        for (Customer c : customers) {
	            System.out.println("Account No: " + c.getAccountNumber());
	            System.out.println("Name: " + c.getName());
	            System.out.println("Balance: " + c.getBalance());
	            System.out.println("Type: " + c.getAccountType());
	            System.out.println("Email: " + c.getEmail());
	            System.out.println("----------------------");
	        }
	    }

}
