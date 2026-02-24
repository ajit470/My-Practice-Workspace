package Pack1;

public class GarbageDemo
{
   void meth1()
   {
	   System.out.println("meth1() called");
	   GarbageDemo gd = new GarbageDemo();
   }
   @Override
   protected void finalize()
   {
	   System.out.println("\nGarbage has been collected");
   }
   public static void main(String[] args) 
   {
	   GarbageDemo gd1 = new GarbageDemo(); //1st Object
	   GarbageDemo gd2 = new GarbageDemo(); //2nd Object
	   
	   gd1.meth1();
	   
	   System.out.println("\ngd1 : "+gd1.hashCode());
	   System.out.println("\ngd2 : "+gd2.hashCode());
	   
	   gd2=gd1;  //Re-assigning the reference variable
	   gd1=null; //Nullifying the reference variable
	    
	   System.gc();
	   
	 //  System.out.println("\ngd1 : "+gd1.hashCode());
	 //  System.out.println("\ngd2 : "+gd1.hashCode());
   }
}
