package com.mr360.inter;
import java.util.Scanner;
public class Mainjob {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.println("Enter Mobile: ");
	        long mob = sc.nextLong();
	        sc.nextLine(); 

	        System.out.println("Enter Email: ");
	        String email = sc.nextLine();

	        System.out.println("Enter Pincode ");
	        short pincode = sc.nextShort();

	        System.out.println("Enter Qualification Code (0 if not available): ");
	        int qual = sc.nextInt();
	        sc.nextLine(); 

	        System.out.println("Enter Skill (leave blank if none): ");
	        String skill = sc.nextLine();
	       /* System.out.println("\nChoose constructor type:");
	        System.out.println("1. Name, Mobile, Email, Pincode, Qualification, Skill");
	        System.out.println("2. Name, Mobile, Email");
	        System.out.println("3. Name, Mobile, Email, pincode, qual");//String name,long mob,String email,short pincode,int qual
	        System.out.println("4. Name, Mobile, Email, pincode, skill");//String name,long mob,String email,short pincode,String skill
	        System.out.println("5. Name, Mobile, Email, qual, skill");//(String name,long mob,String email,int qual,String skill
	        int n=sc.nextInt();
	        
	        jobapplication ab;
	        switch (n) {
	            case 1:
	                ab = new jobapplication(name, mob, email, pincode, qual, skill);
	                break;
	            case 2:
	                ab = new jobapplication(name, mob, email);
	                break;
	            case 3:
	                ab = new jobapplication(name, mob, email, pincode, qual);
	                break;
	            case 4:
	                ab = new jobapplication(name, mob, email, pincode, skill);
	                break;
	            case 5:
	                ab = new jobapplication(name, mob, email, qual, skill);
	                break;
	            default:
	                System.out.println("Invalid choice!");
	                return;
	        }
	        */
	        sc.close();
	        
	        
	      
	        	
	        
	        	jobapplication ab=new jobapplication(name,mob,email,pincode,qual,skill);
	        	ab.display();
	    }
}


