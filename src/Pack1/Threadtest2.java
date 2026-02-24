package Pack1;

public class Threadtest2 extends Thread
{
    public void run()
    {
    	System.out.println("hello world");
    }
    public static void main(String[] args) 
    {
		Threadtest2 tt2 = new Threadtest2();
		Thread tt = new Thread(tt2);
		//tt.start();
		tt.run();
	}
}
