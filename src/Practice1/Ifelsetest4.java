// A school has following rules for grading system:
//
//a. Below 25 - F
//b. 25 to Below 45 - E
//c. 45 to Below 50 - D
//d. 50 to Below 60 - C
//e. 60 to Below 80 - B
//f. Above 80 - A
//Take a parameterized method which takes marks as input  and print the corresponding grade. 

package Practice1;

public class Ifelsetest4 
{
  void grade(int marks)
  {
   if(marks<25)
   {
	   System.out.println("the Grade is : F");
   }
   else if(marks>=25 && marks<45)
   {
	   System.out.println("the Grade is : E");
   }
   else if(marks>=45 && marks<50)
   {
	   System.out.println("the Grade is : D");
   }
   else if(marks>=50 && marks<60)
   {
	   System.out.println("the Grade is : C");
   }
   else if(marks>=60 && marks<80)
   {
	   System.out.println("the Grade is : B");
   }
   else if(marks>=80 && marks<100)
   {
	   System.out.println("the Grade is : A");
   }
   
  }
  public static void main(String[] args) 
  {
	  Ifelsetest4 i4 = new Ifelsetest4();
	 i4.grade(80);
  }
}
