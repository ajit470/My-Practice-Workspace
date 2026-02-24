package Pack1;

public class ThisTest2 
{
	ThisTest2 meth1()
   {
	   System.out.println("meth1() called");
	   return this;
   }
	ThisTest2 meth2()
	{
		System.out.println("meth2() called");
		return this;
	}
	void meth3()
	{
		System.out.println("meth3() called");
		
	}
   public static void main(String[] args) 
   {
	   
        new ThisTest2().meth1().meth2().meth3(); //method chaining
   }
}
