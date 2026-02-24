package Pack1;
import java.util.*;
public class ScannerTest1 
{
	static Scanner sc = new Scanner(System.in);
	void meth1() 
	{
		System.out.println("meth1() called");
		
		
		System.out.println("enter your 1st number");
		int x = sc.nextInt();
		System.out.println("user enter x :"+x);
		
		System.out.println("enter your 2nd number");
		int y = sc.nextInt();
		System.out.println("user enter y :"+y);
		
		int z=x+y;
		System.out.println("x+y = "+z);
		
	}
	
	String meth2(int i)
	{
		System.out.println("meth2() called");
		if(i % 2 == 0)
		{
			System.out.println("if block executed");
			System.out.println("condition satisfied please give your feedback");
			return sc.nextLine();
		}
		else
		{
			System.out.println("if block executed");
			System.out.println("condition is NOT satisfied please give your feedback");
			return sc.nextLine();
		}
	}
	
	void meth3(String name, String gender)
	{
	  System.out.println("meth3() called");
	  switch(gender)
	  {
	  case "female":
		  System.out.println("you are eligible for maternity leave");
		  break;
		  
	  case "male":
		  System.out.println("you are eligible for paternity leave");
		  break;
		  
	  default:
		  System.out.println("invalid input");
		  break;
	  }
	}
	public static void main(String[] args) 
	{
	  ScannerTest1 sc1 = new ScannerTest1();
	 // sc1.meth1();
	 
	 // System.out.println("===>"+sc1.meth2(5));
//	  
	  System.out.println("What is your name :");
	  String Uname =sc.next();
	  
	  
	  System.out.println("Enter your gender");
	  String Ugender =sc.next();
	  sc1.meth3(Uname, Ugender);
	}
   
}
