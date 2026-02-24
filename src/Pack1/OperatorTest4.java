package Pack1;

public class OperatorTest4 
{
  void meth1()
  {
  int a  = 10, b = 5;
  
  int sum = a + b; //sum = 15;
  int difference = a - b; // difference = 5;
  int product = a * b; // product = 50;
  int quotient = a / b; // quotient = 
  int reminder = a % b;
  
  boolean isEqual = a == b;  // false
  boolean isNotEqual = a !=b; // true
  boolean isGreaterThan = a > b; // true
  boolean isLessThan = a < b; // false
  boolean isGreaterThanOrEqual = a >= b; //
  boolean isLessThanOrEqual = a <= b;
  
  boolean logicalAnd = (a > 0) && (b < 10); //true
  boolean logicalOr = (a < 0) || (b > 10); //
  boolean logicalNotA = !(a > 0);
  boolean logicalNotB = !(b < 10);
  
  int preIncrement = ++a;
  int postIncrement = b++;
  int preDecrement = --a;
  int postDecrement = b--;
 
  System.out.println("Arithmetic operations");
  System.out.println("sum :"+sum);
  System.out.println("Difference:"+difference);
  System.out.println("Product: "+product);
  System.out.println("Quotient: "+quotient);
  System.out.println("Reminder: "+reminder);
  
  System.out.println("\n Relatiional Operation: ");
  System.out.println("Is Equal : "+isEqual);
  System.out.println("Is Not Equal : "+isNotEqual);
  System.out.println("Is GreaterThan : "+isGreaterThan);
  System.out.println("Is LessThan : "+isLessThan);
  System.out.println("Is isGreater Than Or Equal : "+isGreaterThanOrEqual);
  System.out.println("Is isLess Than Or Equal : "+isLessThanOrEqual);
  
  System.out.println("\nLogical operation:");
  System.out.println("Logical AND : "+logicalAnd);
  System.out.println("Logical OR : "+logicalOr);
  System.out.println("Logical NOT for A : "+logicalNotA);
  System.out.println("Logical NOT for B : "+logicalNotB);
  
  System.out.println("\nIncrement and Decrement Operators: ");
  System.out.println("Pre Increment : "+preIncrement);
  System.out.println("Post Increment : "+postIncrement);
  System.out.println("Pre Decrement : "+preDecrement);
  System.out.println("Post Decrement : "+postDecrement);   
 }
  void meth2()
  {
	  int a = 10;
	  int b = 5;
	  
	  //Assignment operator
	  int equalAssignment = a;
	  int addtionAssignment = a += b; //Equivalent to : a = a + b;
	  int substractionAssignment = a -= b; //Equivalent to : a = a - b;
	  int multiplicationAssignment = a *= b; //Equivalent to : a = a * b;
	  int divisionAssignment = a /= b; //Equivalent to : a = a / b;
	  
	  System.out.println("Equal Assignment : "+equalAssignment);
	  System.out.println("Addtion Assignment : "+addtionAssignment);
	  System.out.println("Substraction Assignment : "+substractionAssignment);
	  System.out.println("Multiplication Assignment : "+multiplicationAssignment);
	  System.out.println("Division Assignment : "+divisionAssignment);
  }
  public static void main(String[] args) 
  {
	OperatorTest4 ot4 = new OperatorTest4();
	ot4.meth1();
	System.out.println("==========================");
	ot4.meth2();
}
}
