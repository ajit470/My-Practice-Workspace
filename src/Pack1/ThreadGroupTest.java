package Pack1;

public class ThreadGroupTest implements Runnable
{
  @Override
  public void run()
  {
	System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().getPriority());
  }
  public static void main(String[] args) 
  {
	  ThreadGroupTest tgt = new ThreadGroupTest(); //class object
	  
	  ThreadGroup tg = new ThreadGroup("parent ThreadGroup");
	  
	  tg.setMaxPriority(10);
	  
	  Thread t1 = new Thread(tg, tgt, "one");
	  t1.start();
	  
	  Thread t2 = new Thread(tg, tgt, "two");
	  t2.start();
	  
	  Thread t3 = new Thread(tg, tgt, "three");
	  t3.start();
	  
	  System.out.println("Active Thread : "+tg.activeCount());
	  System.out.println("Thread Group Name : "+tg.getName());
  }
}
