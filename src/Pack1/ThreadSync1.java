package Pack1;

public class ThreadSync1 extends Thread
{
  public void run()
  {
	  String name = Thread.currentThread().getName();
	  System.out.println(name+ " has entered run()");
	  for(int i=1;i<5;i++)
	  {
		  System.out.println(name +" "+i);
	  }
	  System.out.println(name+ " Completed run() execution");
  }
  public static void main(String[] args) 
  {
	  ThreadSync1 ts1 = new ThreadSync1();
	  
	  Thread t1 = new Thread(ts1);
	  Thread t2 = new Thread(ts1);
	  
	  t1.setName("First-Thread");
	  t2.setName("Second-Thread");
	  t1.start();
	  t2.start();
  }
}
