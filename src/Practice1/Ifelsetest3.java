// A shop will give discount of 10% if the "cost" of purchased quantity is equal to 
//  (or) more than 1000.Take a Parameterized method which gives the quantity(units)
//   Suppose, one unit will cost 100. Judge and print total cost for user 
package Practice1;

public class Ifelsetest3 
{
  void meth1(int unit)
  {
	 int final_bill = unit*100;
	 if(final_bill>=1000)
	 {
		 int discount=(final_bill/100)*10;
		 System.out.println("Your Total Bill : "+(final_bill-discount));
		 System.out.println("Congratulation!!! you saved "+discount+" discount");
		 System.out.println("Thank you visit again");
	 }
	 else
	 {
		 System.out.println("Your total bill is : "+final_bill);
		 System.out.println("Purchase more "+(1000+final_bill));
		 System.out.println("To receive a discount of 10% in the total bill");
	 }
  }
  public static void main(String[] args) 
  {
	Ifelsetest3 i3 = new Ifelsetest3();
	i3.meth1(11);
  }
}
