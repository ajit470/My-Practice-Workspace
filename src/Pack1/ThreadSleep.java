package Pack1;

public class ThreadSleep extends Thread
{
  public static void main(String[] args)throws InterruptedException 
  {
  	System.out.print("A");
  	Thread.sleep(10000);
  	
  	System.out.print("J");
  	Thread.sleep(5000);
  	
  	System.out.print("I");
  	Thread.sleep(5000,500);
  	
  	System.out.print("T");
  	
  }
}
