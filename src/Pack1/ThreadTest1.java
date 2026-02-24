package Pack1;

public class ThreadTest1 extends Thread
{
   public void run()
   {
	 for(int i=1; i<=5;i++)
	 {
		 System.out.println("i value: "+i);
		 
	 }
   }
   public static void main(String[] args) 
   {
	   ThreadTest1 tt1 = new ThreadTest1();
       Thread t1 = new Thread(tt1);
       t1.start();
       /*
        a new thread will be getting created & that new thread is responsible 
        for a running the run() which is present in ThreadTest1(Because of overriding)
        */
       
       t1.run();
       /*
        no new thread will be created ThreadTest1 run() method will be getting 
        executed because of overriding concept
        */
       
       Thread t2 = new Thread();
       t2.start();
       /*
        a new thread will be getting created & that new thread is responsible 
        for a running the run() which is present in Thread class
        */
       
       t2.run();
       /*
       no new thread will be created ThreadTest1 run() method will be getting 
       executed JUST LIKE NORMAL METHOD CALL
       */
       
   }
}
