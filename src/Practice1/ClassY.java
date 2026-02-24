package Practice1;

public class ClassY extends Thread
{
   @Override
   public void run()
   {
	  for(int i=1;i<=5;i++)
	  {
		  System.out.println("Class-Y : "+i);
	  }
   }
}
