package Pack1;

public class InterthreadMeth2
{
  public static void main(String[] args) 
  {
	  InterthreadMeth1 itm1 = new InterthreadMeth1();
	  
	  new Thread() //First Thread
	  {//Anonymous Inner Class Starts here
		  @Override
		  public void run()
		  {
			  try
			  {
				  itm1.with_draw(20000);
			  }
			  catch(Exception e)
			  {
				  e.printStackTrace();
			  }
		  }
	  }//Anonymous Inner Class Ends here
	  .start();
	  
	  new Thread() //Second Thread
	  {//Anonymous Inner Class Start here
		  @Override
		  public void run()
		  {
			  itm1.deposite(90000);
		  }
	  }//Anonymous Inner Class Ends here
	  .start();
  }
}
