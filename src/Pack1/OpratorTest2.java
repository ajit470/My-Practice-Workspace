package Pack1;

public class OpratorTest2 
{
   void meth1(int i)
   {
	   System.out.println("meth2() called");
	   if(i>=10)
	   {
		   System.out.println("if block execute");
	   }
	   else
	   {
		   System.out.println("else block execute");  
	   }
   }
   void checkEligibility(String name, int age)
   {
	   if(age>=29)
	   {
		   System.out.println(name+ "you are eligible for marriage");
		   
	   }
	   else
	   {
		   System.out.println(name+ "you need to wait for"+(29));
	   }
   }
}
