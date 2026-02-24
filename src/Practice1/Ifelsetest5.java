/*  Write a program to check whether an entered character is lowercase (a to z )
 *  or uppercase ( A to Z ).
     Take a parameterized method which takes a single "character" as an input */
package Practice1;

public class Ifelsetest5 
{
  void meth1(char ch)
  {
	 if(ch >='a' && ch<='z')
	 {
		 System.out.println(ch + " is lowercase");
	 }
	 else if(ch >='A' && ch<='Z')
	 {
		 System.out.println(ch + " is upercase");
	 }
	 else
	 {
		 System.out.println(ch + " is not letter");
	 }
	 
  }
  public static void main(String[] args) 
  {
	  Ifelsetest5 i5 = new Ifelsetest5();
	  i5.meth1('D');
  }
}
