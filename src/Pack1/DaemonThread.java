package Pack1;

public class DaemonThread extends Thread
{
   @Override
   public void run()
   {
	   int i=1;
	   while(true)
	   {
		   System.out.println("Thread =====>:"+i++);
		  
	   }
   }
   public static void main(String[] args) 
   { 
	   DaemonThread dt = new DaemonThread();
	   Thread t = new Thread(dt);
	   t.setDaemon(true);
	   t.start();
	   for(int i = 1; i  <= 20; i++)
	   {
		   System.out.println("main() : "+i);
	   }
   }
}
