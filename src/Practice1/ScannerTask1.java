package Practice1;
import java.util.*;
public class ScannerTask1 
{
	static Scanner sc = new Scanner(System.in);
  void meth1()
  {
	  System.out.println("Enter EmpName : ");
	  String EmpName = sc.nextLine();
	  
	  System.out.println("Enter EmpId : ");
	  int EmpId = Integer.parseInt(sc.nextLine());
	  
	  System.out.println("Enter EmpSal : ");
	  double EmpSal = Double.parseDouble(sc.nextLine());
	
	   
	   
	  System.out.println("Enter EmpAddress : ");
	//  sc.nextLine();
	  String EmpAddress = sc.nextLine();
	 
	  
	  System.out.println("\nDetails enter by user");
	  System.out.println("EmpName : "+EmpName);
	  System.out.println("EmpId : "+EmpId);
	  System.out.println("EmpSal : "+EmpSal);
	  System.out.println("EmpAddress : "+EmpAddress);
	  
	 
  }
  public static void main(String[] args) 
  {
	  ScannerTask1 s1 = new ScannerTask1();
	  s1.meth1();
	  
  }
}

