// A student will not be allowed to sit in exam if his/her attendance is less than 75%.
//    Take a parameterized method which takes
//    ===> Number of classes held
//    ===> Number of classes attended.
//    And print percentage of class attended
//    Is student is allowed to sit in exam or not
package Practice1;

public class Ifelsetest7
{
   void student(int attended, int totalclass)
   {
	   double percentage = ((double)attended/totalclass)*100;
	   System.out.println("Attendance Percentage: " + percentage + "%");
	   if(percentage>=75)
	   {
		   System.out.println("Is student is allowed to sit in exam");
	   }
	   else
	   {
		   System.out.println("Is student is not allowed to sit in exam");
	   }
		   
   }
   public static void main(String[] args) 
   {
	Ifelsetest7 i7 = new Ifelsetest7();
	i7.student(73, 100);
	
   }
}
