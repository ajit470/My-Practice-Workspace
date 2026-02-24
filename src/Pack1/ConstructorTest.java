package Pack1;

public class ConstructorTest 
{
   void meth1()
   {
	   System.out.println("meth1() called");
	   int i=100;
	   System.out.println(i); //100  i=100
	   System.out.println(i++);//      i=101
	   System.out.println(i);  //  i = 101
	   System.out.println(++i); // i=102
	   System.out.println(i);// i=102
	   System.out.println(i--);
	   System.out.println(i);
	   System.out.println(--i);
	   System.out.println(i);
   }
   void meth2()
   {
	   System.out.println("meth2() called");  
	   int x = 10;
	   System.out.println(x++);
	   System.out.println(x++);
	   System.out.println(x++);
	   x++;
	   System.out.println(--x);
	   System.out.println(x++);
	   System.out.println(++x);
	   --x;
	   System.out.println(x--);
	   ++x;
	   System.out.println(x);
	   System.out.println(x++);
	   x++;
	   System.out.println(x--);
	   System.out.println(x);
	   System.out.println(x++);
	   
   }
   public static void main(String[] args) 
   {
	   ConstructorTest aobj = new ConstructorTest();
	   aobj.meth1();
	   System.out.println("------------");
	   aobj.meth2
	   ();
	   }
}
