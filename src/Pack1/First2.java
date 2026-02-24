package Pack1;

public class First2 
{
   void meth1()
   {
	   System.out.println("hello world");
   }
   protected void finalize()
   {
	   System.out.println("garbage has been collected");
   }
   public static void main(String[] args) 
   {
	First2 aobj1=new First2();
	aobj1.meth1();
	
	aobj1=null;
	
	System.gc(); //way to call the garbage collector
}
}

/*
1) finalize() will be called internally by the garbage collector
2) garbage collector is going to act on our program if there is an object eligible for destruction.
*/