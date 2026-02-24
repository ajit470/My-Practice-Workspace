package Pack1;

public class StaticTest1 
{
   int x;
   static int y;
   
   StaticTest1()
   {
	   x++;
	   y++;
	   
	   System.out.println("Instance variable x : "+x);
	   System.out.println("static variable y : "+y);
   }
   public static void main(String[] args)
   {
	new StaticTest1();
	System.out.println("---------");
	new StaticTest1();
	System.out.println("---------");
	
	new StaticTest1();
	
   }
}
