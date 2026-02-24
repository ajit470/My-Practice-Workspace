
//WAP Take a parameterized constructor with three int values and print greatest among them.
package Practice1;

public class Ifelsetest1 
{
  void meth1(int x, int y, int z)
  {
	  if(x>y)
	  {
		  if(x>z)
		  {
			  System.out.println("largest number "+x);
		  }
		  else
		  {
			  System.out.println("largest number "+y);
		  }
	  }
	  else
	  {
		  if(y>z)
		  {
			  System.out.println("largest number "+y);
		  }
		  else
		  {
			  System.out.println("largest number "+z);
		  }
	  }
  }
  public static void main(String[] args) {
	Ifelsetest1 a1 = new Ifelsetest1();
	a1.meth1(300,78,50);
}
}
