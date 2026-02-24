package Pack1;

public class ThreadSync2 extends Thread
{
	synchronized public void run()
	  {
		  String name = Thread.currentThread().getName();
		  System.out.println(name+ " has entered run()");
		  synchronized (this) {
			  for(int i=1;i<5;i++)
			  {
				  System.out.println(name +" "+i);
			  }
		  }
		  System.out.println(name+ " Completed run() execution");
	  }
	  public static void main(String[] args) 
	  {
		  ThreadSync2 ts2 = new ThreadSync2();
		  
		  Thread t1 = new Thread(ts2);
		  Thread t2 = new Thread(ts2);
		  
		  t1.setName("First-Thread");
		  t2.setName("Second-Thread");
		  t1.start();
		  t2.start();
	  }
}
