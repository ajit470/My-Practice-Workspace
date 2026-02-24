package Pack1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadpoolDemo extends Thread
{
   private String msg;
   public ThreadpoolDemo(String s)
   {
	   this.msg = s;
   }
   @Override
   synchronized public void run()
   {
      System.out.println(Thread.currentThread().getName() + "(begining) message = " +msg);
      processMessage();
      System.out.println(Thread.currentThread().getName() + "(Ending)");
      processMessage();
   }
   private void processMessage()
   {
	   try
	   {
		   Thread.sleep(10000);
	   }
	   catch(Exception e)
	   {
		   e.printStackTrace();
	   }
   }
   public static void main(String[] args) 
   {
	  ExecutorService executor = Executors.newFixedThreadPool(3);
	  
	  for (int i=1; i<=5; i++)
	  {
		  ThreadpoolDemo tpd = new ThreadpoolDemo(""+i);
		  Thread t = new Thread(tpd);
		  executor.execute(t);
	  }
	  executor.shutdown();
	  while(!executor.isTerminated()) //(true)==>false
	  {
		  
	  }
	  System.out.println("Finished all Thread");
   }
}
