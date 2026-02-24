package Pack1;

public class InterthreadMeth1 
{
  int amount=10000;
  
 synchronized void with_draw(int amount) throws InterruptedException
  {
	  if(this.amount<amount)
	  {
		  System.out.println("Insufficient Balance");
		  
		  wait();
		  Thread.sleep(20000);
		  
		  System.out.println("Amount credited");
		  this.amount-=amount;
		  System.out.println("with_draw successful \nBalance is "+this.amount);
	  }
	  else
	  {
		  this.amount-=amount;
		  System.out.println("with_draw successful \nBalance is "+this.amount);
	  }
  }
  synchronized void deposite(int amount)
  {
	  this.amount+=amount;
	  System.out.println("Deposited succesfully \nBalance is "+this.amount);
	// notify();
	 notifyAll();
  }
}
