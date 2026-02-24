package Practice1;

public class ClassX 
{
   public static void main(String[] args)throws InterruptedException 
   {
	ClassY aobj = new ClassY();
	//aobj.start();
	
	aobj.join();
	aobj.start();
	for(int i=0;i<=5;i++)
	{
	  System.out.println("Class-X main() : " +i);	
	}
   }
}
