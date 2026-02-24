// A company decided to give bonus of 5% to employee if his/her year of service is more than 5 years.
// Take a parameterized method which takes users salary and year of service and print the bonus
// amount & Updated Salaray.

package Practice1;

public class Ifelsetest6 
{
   void employee(int salary, int service)
   {
	   double bonus;
	   if(service>5)
	   {
		   bonus = salary * 0.05;  // 5% bonus
           System.out.println("Bonus Amount: " + bonus);
	   }
	   else
	   {
		   System.out.println("No bonus, as the years of service are 5 or less.");
	   }
   }
   public static void main(String[] args) 
   {
	Ifelsetest6 i6 = new Ifelsetest6();
	i6.employee(100, 6);
   }
}
