package Pack1;

public class ThreadInterrupt extends Thread
{
  public void run()
  {
	  System.out.println("I am ready for interviews");
	  for(int i=1;i<=5;i++)
	  {
		  System.out.println("this is my "+i+" interview");
	  }
	  System.out.println("I got placed NOW I can relax");
	  try
	  {
		 Thread.sleep(20000); 
	  }
	  catch(Exception e)
	  {
		  System.out.println("My Sleep got disturbed");
	  }
	  System.out.println("Time to go to office");
  }
  public static void main(String[] args) 
  {
	ThreadInterrupt ti = new ThreadInterrupt();
	Thread t=new Thread(ti);
	t.start();
	t.interrupt();
  }
}
