package Pack1;

public class ForTest2 
{
  void meth1(int x, int y)
  {
//	  for (int i = 2; i <= 7; i++) 
//	  {
//          System.out.println("table of " + i + ":");
//          
//          
//          for (int j = 1; j <= 10; j++) 
//          {
//              System.out.println(i + " x " + j + " = " + (i * j));
//          }
//          System.out.println("--------"):
//      }
	  
       for(;x<=y;x++)
       {
    	   for(int i=1;i<=10;i++)
    	   {
    		   System.out.println(x+" * "+i+" = "+(x*i));
    	   }
    	   System.out.println("----------");
       }
  }
  void meth2()
  {
	  for (int i = 1; i <= 100; i++) 
	  {
          System.out.println(i);
	  }
  }
  
  
  static int i =1;
  void meth3()
  {
	  if(i<=100)
	  {
		  System.out.println(i++);
		  new ForTest2().meth3();
	  }
  }
  
  void meth4()
  {
	  int a = 0;
	  for (int i = 1; i <= 175; i++) {
          if (i % 2 == 0) 
          {  // Check if the number is even
              System.out.println(i+ " is even");  // Print the even number
              a++;  // Increment the count for each even number
          }
      }
	  System.out.println("Total count of even numbers between 1 and 175: " + a);
  }
  
  void display()
  {
	  int a=10;
	  for(int k=(a++)+(++a)+(++a);k>10;k++)
	  {
		  System.out.println(k);
		  break;
	  }
		  
  }
  public static void main(String[] args) 
  {
	  ForTest2 ft2 = new ForTest2();
	  //ft2.meth1(2,5);
	 // ft2.meth2();
	//  ft2.meth3();
	  //ft2.meth4();
	  ft2.display();
	  
  }
}
