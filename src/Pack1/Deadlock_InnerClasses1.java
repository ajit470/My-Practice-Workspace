package Pack1;

public class Deadlock_InnerClasses1 
{
   public static void main(String[] args) 
   {
	final String A="java";
	final String B="python";
	
	Thread t1 = new Thread()
	{//Anononmous Inner Class Starts here
     @Override
     public void run()
     {
    	 synchronized(A) //Thread 1 is holding java
    	 {
    		 System.out.println("Thrad 1 lockeed on A");
    		 try
    		 {
    			 Thread.sleep(100);
    		 }
    		 catch(Exception e)
    		 {
    			 e.printStackTrace();
    		 }
    		 synchronized(B) //Thread 1 will be waiting for B (python)
    		 {
    			 System.out.println("Thread 1 locked in B");
    		 }
    		 System.out.println("No DeadLock");
    	 }
     }
	}//Anononmous Inner Class Ends Here
	;
	Thread t2 = new Thread()
	{
      public void run()
      {
    	  synchronized(B) //Thread 2 is Holding python
    	  {
    		  System.out.println("Thread 2 locked on B");
    		  try
    		  {
    			  Thread.sleep(100);
    		  }
    		  catch(Exception e)
    		  {
    			  e.printStackTrace();
    		  }
    		  synchronized(A) //Thread 2 will be waiting for A (java)
    		  {
    			  System.out.println("Thread 2 locked on A");
    		  }
    	  }
    	  System.out.println("No DeadLock");
      }
	}
	;
	t1.start();
	t2.start();
   }
}
